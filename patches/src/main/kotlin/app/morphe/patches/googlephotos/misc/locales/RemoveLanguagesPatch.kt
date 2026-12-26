package app.morphe.patches.googlephotos.misc.locales

import app.morphe.patcher.patch.resourcePatch
import app.morphe.patches.shared.compat.AppCompatibilities
import java.util.logging.Logger

/**
 * Languages kept after stripping locales. English is the implicit default (`values`) and is
 * always preserved; this set lists the additional locale qualifiers that are kept (Russian).
 */
private val keepLanguages = setOf("en", "ru")

/**
 * Android configuration qualifiers that are NOT locales. Used to avoid mistaking
 * UI-mode / version / density qualifiers (e.g. `values-v31`, `values-night`,
 * `values-land`) for language codes.
 */
private val nonLocaleQualifiers = setOf(
    // UI modes
    "car", "desk", "television", "appliance", "watch", "vrheadset", "night", "notnight",
    // orientation / layout direction / shape
    "land", "port", "square", "round", "notround", "ldrtl", "ldltr",
    // screen size / aspect
    "small", "normal", "large", "xlarge", "long", "notlong", "wide", "narrow",
    // densities
    "ldpi", "mdpi", "hdpi", "xhdpi", "xxhdpi", "xxxhdpi", "nodpi", "tvdpi", "anydpi",
    // touchscreen / keyboard / navigation
    "finger", "stylus", "mouse", "keyshidden", "keysexposed", "keyssoft",
    "nonav", "dpad", "trackball", "wheel", "navhidden", "navexposed",
    "anymcr", "nocrunch", "nowidecg",
)

private val versionQualifierRegex = Regex("^v\\d+")
private val dimensionQualifierRegex = Regex("^(sw|w|h)\\d+dp")
private val densityQualifierRegex = Regex("^\\d+dpi")
private val bcp47Regex = Regex("^b\\+[a-z]{2,3}")
private val languageRegex = Regex("^[a-z]{2,3}(-r([A-Z]{2}|\\d{3}))?$")

/**
 * Returns true if [qualifier] is a locale qualifier, e.g. `ru`, `en-rGB`, `es-r419`,
 * `b+sr+Latn`, and not a version/density/UI-mode qualifier.
 */
private fun isLocaleQualifier(qualifier: String): Boolean {
    if (qualifier.isEmpty() || qualifier in nonLocaleQualifiers) return false
    if (versionQualifierRegex.containsMatchIn(qualifier)) return false
    if (dimensionQualifierRegex.containsMatchIn(qualifier)) return false
    if (densityQualifierRegex.containsMatchIn(qualifier)) return false
    return if (qualifier.startsWith("b+")) bcp47Regex.containsMatchIn(qualifier)
    else languageRegex.matches(qualifier)
}

/** Extracts the base language from a locale qualifier, e.g. `en-rGB` -> `en`. */
private fun languageOf(qualifier: String): String =
    if (qualifier.startsWith("b+")) qualifier.removePrefix("b+").substringBefore('+')
    else qualifier.substringBefore('-')

@Suppress("unused")
val removeLanguagesPatch = resourcePatch(
    name = "Remove languages (keep English & Russian)",
    description = "Removes all app locale resources except English and Russian, shrinking the APK. " +
        "Users of other languages fall back to English.",
    default = true,
) {
    compatibleWith(AppCompatibilities.GOOGLE_PHOTOS)

    execute {
        val resDirectory = get("res")
        if (!resDirectory.isDirectory) return@execute

        val removed = resDirectory.listFiles()
            ?.filter { it.isDirectory && it.name.startsWith("values-") }
            ?.filter { dir ->
                val qualifier = dir.name.removePrefix("values-")
                isLocaleQualifier(qualifier) && languageOf(qualifier) !in keepLanguages
            }
            ?.onEach { it.deleteRecursively() }
            ?.size ?: 0

        Logger.getLogger("RemoveLanguagesPatch").info("Removed $removed locale directories")
    }
}
