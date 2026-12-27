package app.morphe.patches.googlephotos.misc.privacy

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.resourcePatch
import app.morphe.patches.shared.compat.AppCompatibilities
import org.w3c.dom.Element

private val STRIP_PERMISSIONS = setOf(
    "com.google.android.gms.permission.AD_ID",
)

private val STRIP_RECEIVERS = setOf(
    "com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver",
    "com.google.android.apps.photos.analytics.install.InstallReceiver",
)

/**
 * Telemetry logging/metrics registrations that are stripped from the manifest entirely.
 *
 * Google Photos (like other first-party Google apps) reports analytics and crashes through
 * Clearcut (log upload), Primes (crash/metric capture), and usage reporting, wired up via
 * Phenotype registration metadata. The Firebase analytics connector bridges the Firebase
 * component graph into that same Clearcut path. Removing these registrations stops the
 * collection while leaving flag delivery (Phenotype) and push/dynamic-links (FCM/FIS) intact.
 */
private val STRIP_METADATA = setOf(
    "com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar",
    "com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.clearcut_client",
    "com.google.android.gms.phenotype.registration.binarypb:com.google.android.gms.clearcut_client",
    "com.google.android.gms.phenotype.registration.xml:com.google.android.gms.clearcut_client",
    "com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.libraries.performance.primes",
    "com.google.android.gms.phenotype.registration.binarypb:com.google.android.libraries.performance.primes",
    "com.google.android.gms.phenotype.registration.xml:com.google.android.libraries.performance.primes",
    "com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.usagereporting",
)

private val TELEMETRY_METADATA = mapOf(
    "android.net.http.EnableTelemetry" to "false",
    "firebase_analytics_collection_enabled" to "false",
    "firebase_analytics_collection_deactivated" to "true",
    "google_analytics_adid_collection_enabled" to "false",
    "google_analytics_auto_screen_reporting_enabled" to "false",
    "firebase_crashlytics_collection_enabled" to "false",
    "firebase_data_collection_default_enabled" to "false",
)

private val telemetryResourcePatch = resourcePatch {
    execute {
        document("AndroidManifest.xml").use { doc ->
            val manifest = doc.getElementsByTagName("manifest").item(0) as? Element ?: return@use
            val application = doc.getElementsByTagName("application").item(0) as? Element ?: return@use

            val permissions = manifest.getElementsByTagName("uses-permission")
            for (i in permissions.length - 1 downTo 0) {
                val el = permissions.item(i) as? Element ?: continue
                if (el.getAttribute("android:name") in STRIP_PERMISSIONS) {
                    el.parentNode?.removeChild(el)
                }
            }

            val receivers = application.getElementsByTagName("receiver")
            for (i in receivers.length - 1 downTo 0) {
                val el = receivers.item(i) as? Element ?: continue
                if (el.getAttribute("android:name") in STRIP_RECEIVERS) {
                    el.parentNode?.removeChild(el)
                }
            }

            // Strip Clearcut/Primes/usage-reporting and Firebase-analytics-connector
            // registrations (nested under services, so scan the whole document).
            val metaDataElements = doc.getElementsByTagName("meta-data")
            for (i in metaDataElements.length - 1 downTo 0) {
                val el = metaDataElements.item(i) as? Element ?: continue
                if (el.getAttribute("android:name") in STRIP_METADATA) {
                    el.parentNode?.removeChild(el)
                }
            }

            // Update every matching meta-data wherever it lives (e.g. EnableTelemetry is
            // declared on the android.net.http.MetaDataHolder service, not on <application>).
            val existingMeta = mutableMapOf<String, MutableList<Element>>()
            val metaNodes = doc.getElementsByTagName("meta-data")
            for (i in 0 until metaNodes.length) {
                val el = metaNodes.item(i) as? Element ?: continue
                val key = el.getAttribute("android:name")
                if (key.isNotEmpty()) {
                    existingMeta.getOrPut(key) { mutableListOf() }.add(el)
                }
            }

            for ((key, value) in TELEMETRY_METADATA) {
                val existing = existingMeta[key]
                if (!existing.isNullOrEmpty()) {
                    existing.forEach { it.setAttribute("android:value", value) }
                } else {
                    application.appendChild(
                        doc.createElement("meta-data").apply {
                            setAttribute("android:name", key)
                            setAttribute("android:value", value)
                        },
                    )
                }
            }
        }
    }
}

@Suppress("unused")
val photosTelemetryPatch = bytecodePatch(
    name = "Remove telemetry, analytics & crash reporting",
    description = "Strips AD_ID permission, Primes/Install analytics receivers, and " +
        "Clearcut/Primes/usage-reporting registrations plus the Firebase analytics connector; " +
        "disables HTTP/Firebase telemetry, Firebase Crashlytics, and analytics collection " +
        "metadata while keeping backups, push, and notifications working.",
    default = true,
) {
    compatibleWith(AppCompatibilities.GOOGLE_PHOTOS)
    dependsOn(telemetryResourcePatch)
}
