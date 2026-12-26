package app.morphe.extension.shared;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Lightweight runtime localization for the Morphe UI strings.
 *
 * The extension UI is built programmatically with hardcoded English literals,
 * so localization is done through an English->Russian map keyed by the original
 * English string. English is always the fallback: any key missing from the map
 * is returned unchanged, so an untranslated string still renders as English.
 *
 * The app ships only English and Russian locales (see the "Remove languages"
 * patch), so a simple {@link Locale#getDefault()} language check is sufficient.
 */
public final class MorpheStrings {

    private MorpheStrings() {
    }

    private static final boolean RUSSIAN =
            "ru".equalsIgnoreCase(Locale.getDefault().getLanguage());

    private static final Map<String, String> RU = new HashMap<>();

    /**
     * Translates a literal English UI string into Russian when the device is set
     * to Russian; otherwise returns the English string unchanged.
     */
    public static String t(String english) {
        if (!RUSSIAN || english == null) {
            return english;
        }
        String translated = RU.get(english);
        return translated == null ? english : translated;
    }

    /**
     * Translates a format template and applies the given arguments.
     * Placeholders (e.g. {@code %s}, {@code %d}, {@code %.1f}) must match
     * between the English and Russian variants.
     */
    public static String f(String english, Object... args) {
        return String.format(Locale.getDefault(), t(english), args);
    }

    /**
     * Translates a source-type display name (the value of
     * {@code StorageScanner.SourceType.displayName}). Source names live in a
     * separate map because a few collide with action labels — notably
     * "Trash", which means "Корзина" as a source but "В корзину" as an action.
     */
    public static String sourceName(String english) {
        if (!RUSSIAN || english == null) {
            return english;
        }
        switch (english) {
            case "Library":
                return "Библиотека";
            case "Search":
                return "Поиск";
            case "Albums":
                return "Альбомы";
            case "Shared":
                return "Общие";
            case "Favorites":
                return "Избранное";
            case "Trash":
                return "Корзина";
            case "Locked Folder":
                return "Защищённая папка";
            default:
                return english;
        }
    }

    static {
        // ────────────────────────────────────────────────────────────────
        // Shared
        // ────────────────────────────────────────────────────────────────
        put("Cancel", "Отмена");
        put("Continue", "Продолжить");
        put("Reset", "Сбросить");
        put("Clear", "Очистить");
        put("Apply", "Применить");
        put("Done", "Готово");
        put("Remove", "Удалить");
        put("All", "Все");
        put("None", "Ничего");
        put("Pause", "Пауза");
        put("Resume", "Продолжить");
        put("Scanning...", "Сканирование...");

        // ────────────────────────────────────────────────────────────────
        // MorpheSettingsScreen
        // ────────────────────────────────────────────────────────────────
        put("Navigate back", "Назад");
        put("Control Hub", "Панель управления");
        put("Search settings, backup, flags, logs...", "Поиск по настройкам, резервному копированию, флагам, журналам...");
        put("Clear search", "Очистить поиск");
        put("Media & Backup", "Медиа и резервное копирование");
        put("Backup Storage Profile", "Профиль резервного хранилища");
        put("Decouple DCIM folders", "Разделять папки DCIM");
        put("ON — Subfolders under DCIM (e.g. bursts) back up separately", "Вкл — подпапки DCIM (например, серии) копируются отдельно");
        put("OFF — Subfolders under DCIM inherit Camera backup", "Выкл — подпапки DCIM наследуют резервное копирование камеры");
        put("DCIM folder decoupling: ON", "Разделение папок DCIM: вкл");
        put("DCIM folder decoupling: OFF", "Разделение папок DCIM: выкл");
        put("Upload photos only", "Загружать только фотографии");
        put("ON — Automatic backup skips videos", "Вкл — автозагрузка пропускает видео");
        put("OFF — Photos and videos back up normally", "Выкл — фото и видео копируются как обычно");
        put("Upload photos only: ON", "Только фотографии: вкл");
        put("Upload photos only: OFF", "Только фотографии: выкл");
        put("Customize timeline folders", "Настроить папки ленты");
        put("USB & External Storage Scanner", "Сканер USB и внешних накопителей");
        put("Index USB OTG drives, SD cards & SAF folders (also lifts >200MB backup cap)", "Индексирует USB OTG, SD-карты и SAF-папки (также снимает лимит резервного копирования в 200 МБ)");
        put("Interface & Experiments", "Интерфейс и эксперименты");
        put("Dynamic Material You Theme", "Динамическая тема Material You");
        put("ON — Match Google Photos Material 3 colors", "Вкл — повторяет цвета Material 3 из Google Photos");
        put("OFF — Use Morphe OLED Dark / Light palette", "Выкл — использовать тёмную/светлую OLED-палитру Morphe");
        put("Floating Menu Bar Style", "Стиль плавающей панели меню");
        put("In-App Flag Manager", "Менеджер флагов в приложении");
        put("Search, filter, and override phenotype feature flags", "Поиск, фильтрация и переопределение флагов phenotype");
        put("Curated Flag Presets", "Готовые наборы флагов");
        put("One-tap Ultra Pixel, Modern UI, and Editor bundles", "Наборы Ultra Pixel, Modern UI и редактора в один тап");
        put("Reset All Flag Overrides", "Сбросить все переопределения флагов");
        put("Clear custom phenotype flags and restore stock defaults", "Очистить пользовательские флаги и вернуть заводские значения");
        put("Privacy & Clean Share", "Конфиденциальность и чистый шеринг");
        put("Strip tracking link params", "Удалять параметры отслеживания из ссылок");
        put("ON — Removes utm_*, fbclid, gclid, si, igsh from shared URLs", "Вкл — удаляет utm_*, fbclid, gclid, si, igsh из ссылок");
        put("OFF — Shared links are left untouched", "Выкл — ссылки передаются без изменений");
        put("Clean Share EXIF & GPS", "Очистка EXIF и GPS при отправке");
        put("ON — Strips GPS, camera EXIF, XMP, IPTC & Motion trailers on JPEG share", "Вкл — удаляет GPS, EXIF камеры, XMP, IPTC и Motion-трейлеры при отправке JPEG");
        put("OFF — Original photo metadata is shared untouched", "Выкл — метаданные фотографии передаются без изменений");
        put("Recents privacy shield (FLAG_SECURE)", "Защита от предпросмотра в «Недавних» (FLAG_SECURE)");
        put("ON — Blurs/hides Photos preview in Recents & screenshots", "Вкл — скрывает/размывает предпросмотр Photos в «Недавних» и на скриншотах");
        put("OFF — System Recents thumbnail is visible", "Выкл — миниатюра в «Недавних» видна");
        put("Biometric app lock", "Биометрическая блокировка");
        put("ON — Requires strong biometrics/PIN when opening Photos", "Вкл — требует надёжную биометрию/PIN при открытии Photos");
        put("OFF — Photos opens directly without extra lock", "Выкл — Photos открывается сразу, без дополнительной блокировки");
        put("AI, Diagnostics & Cache", "ИИ, диагностика и кэш");
        put("AI & ML Model Manager", "Менеджер ИИ и ML-моделей");
        put("Inspect and seed Gemini Nano, Magic Eraser, and segmentation assets", "Просмотр и загрузка Gemini Nano, Magic Eraser и моделей сегментации");
        put("Diagnostics & Session Logs", "Диагностика и журналы сессий");
        put("Live logcat stream, phenotype inspector, and bug report export", "Живой поток logcat, инспектор phenotype и экспорт отчёта об ошибках");
        put("Storage & Cache Cleaner", "Очистка хранилища и кэша");
        put("Purge toolkit thumbnail memory cache and temporary export artifacts", "Очистка кэша миниатюр тулкита и временных файлов экспорта");
        put("Morphe: Thumbnail and temporary cache cleared", "Morphe: кэш миниатюр и временные файлы очищены");
        put("Reset MFY Creations Save Status", "Сбросить статус сохранения Made-For-You");
        put("Restore Made-For-You cards in Create tab without deleting files", "Вернуть карточки Made-For-You во вкладке «Создать» без удаления файлов");
        put("Reset Story Creations Save Status", "Сбросить статус сохранения историй");
        put("Restore download buttons on Memories and Story highlights", "Вернуть кнопки скачивания в «Воспоминаниях» и историях");
        put("About", "О приложении");
        put("Morphe for Google Photos", "Morphe для Google Photos");
        put("GitHub Repository", "Репозиторий GitHub");
        put("Source code, release notes, and issue tracker", "Исходный код, примечания к релизам и баг-трекер");
        put("Unable to open link: ", "Не удалось открыть ссылку: ");
        put("No settings matched your search.", "По вашему запросу ничего не найдено.");
        put("Device Free", "Свободно на устройстве");
        put("Export Folder", "Папка экспорта");
        put("Export Active • ", "Экспорт активен • ");
        put("Export Paused • ", "Экспорт на паузе • ");
        put("Device Ready for Batch Export", "Устройство готово к пакетному экспорту");
        put("item(s) waiting • ", "элементов ожидает • ");
        put(" saved so far", " сохранено");
        put(" safe batch headroom (keeps 5 GB free reserve)", " безопасный запас для пакетной обработки (резерв 5 ГБ)");
        put("files • ", "файлов • ");
        put("Reset Flag Overrides?", "Сбросить переопределения флагов?");
        put("Flag overrides reset! Force close Photos to apply.", "Флаги сброшены! Принудительно закройте Photos для применения.");
        put("Reset MFY Save Status?", "Сбросить статус сохранения MFY?");
        put("Reset MFY Status", "Сбросить статус MFY");
        put("Morphe: MFY creations save status reset", "Morphe: статус сохранения MFY сброшен");
        put("Reset Story Save Status?", "Сбросить статус сохранения историй?");
        put("Reset Story Status", "Сбросить статус историй");
        put("Morphe: Story creations save status reset", "Morphe: статус сохранения историй сброшен");
        put("Select the backup profile to spoof for Google Photos unlimited cloud storage:", "Выберите профиль подмены для безлимитного облачного хранилища Google Photos:");
        put("Auto-Sync Mode (Recommended)", "Авторежим (рекомендуется)");
        put("Dynamic: Original Quality -> Pixel XL, Storage Saver -> Pixel 5", "Динамически: Original Quality → Pixel XL, Storage Saver → Pixel 5");
        put("Hybrid — Pixel XL 4K + Pixel 10 AI", "Гибрид — Pixel XL 4K + Pixel 10 AI");
        put("Unlimited 4K Original backup (Pixel XL) + Pixel 10 Pro XL AI editor identity", "Безлимитный Original 4K (Pixel XL) + ИИ-редактор Pixel 10 Pro XL");
        put("Google Pixel XL", "Google Pixel XL");
        put("Forced unmetered Original Quality • Quality selector hidden in Photos", "Принудительно безлимитный Original • селектор качества скрыт");
        put("Google Pixel 5", "Google Pixel 5");
        put("Forced unmetered Storage Saver • Original Quality locked out", "Принудительно безлимитный Storage Saver • Original недоступен");
        put("Original Device (Disabled)", "Исходное устройство (отключено)");
        put("Spoofing disabled • Real device identity, all backup qualities active", "Подмена отключена • реальное устройство, все качества активны");
        put("Changing profiles restarts Google Photos to apply new device entitlements.", "Смена профиля перезапускает Google Photos для применения новых прав устройства.");
        put("Apply & Restart", "Применить и перезапустить");
        put("Profile updated! Restarting Photos...", "Профиль обновлён! Перезапуск Photos...");
        put("Choose how navigation tabs appear in the bottom floating menu bar:", "Выберите вид вкладок навигации на нижней плавающей панели:");
        put("Stock (Expanded)", "Стандартный (расширенный)");
        put("Classic Google Photos layout with text labels on all navigation tabs", "Классический макет Google Photos с подписями на всех вкладках");
        put("Compact (Recommended)", "Компактный (рекомендуется)");
        put("Active tab shows icon and label; unselected tabs collapse to icons", "Активная вкладка показывает иконку и подпись; остальные сворачиваются в иконки");
        put("Minimal (Icon Only)", "Минимальный (только иконки)");
        put("All navigation tabs display clean icons without text labels", "Все вкладки показывают только иконки без подписей");
        put("Menu bar style: ", "Стиль панели меню: ");
        put("Error opening Morphe Settings: ", "Ошибка открытия настроек Morphe: ");
        put("All stored phenotype overrides will be cleared.\n\n• Reverts to clean stock Google Photos behavior.\n• You can reload recommended presets anytime.\n• Requires restarting Google Photos to take effect.", "Все сохранённые переопределения phenotype будут очищены.\n\n• Возврат к чистому стандартному поведению Google Photos.\n• Вы всегда сможете заново загрузить рекомендуемые наборы.\n• Требуется перезапуск Google Photos.");
        put("This resets the saved status of Made-For-You creation cards in the Create tab.\n\n• Your saved media in storage is NEVER deleted.\n• Saved creation cards will restore 'Save' buttons in the carousel.", "Будут сброшены статусы сохранения карточек Made-For-You во вкладке «Создать».\n\n• Ваши сохранённые медиафайлы НЕ удаляются.\n• У сохранённых карточек снова появятся кнопки «Сохранить» в карусели.");
        put("This resets the saved status of Story and Memory highlight creations.\n\n• Your saved media in storage is NEVER deleted.\n• Story creations will show 'Save' buttons again.", "Будут сброшены статусы сохранения историй и «Воспоминаний».\n\n• Ваши сохранённые медиафайлы НЕ удаляются.\n• У историй снова появятся кнопки «Сохранить».");

        // ────────────────────────────────────────────────────────────────
        // DiagnosticsDialog
        // ────────────────────────────────────────────────────────────────
        put("Diagnostics & Logs", "Диагностика и журналы");
        put("Inspection & Session Analyzer", "Инспектор и анализатор сессий");
        put("Active Log Session", "Активная сессия журнала");
        put("Select session...", "Выберите сессию...");
        put("Search logs (e.g. backup, album, toolkit, exception)...", "Поиск по журналам (бэкап, альбом, тулкит, исключения)...");
        put("Export File", "Экспорт файла");
        put("Copy (GitHub)", "Копировать (GitHub)");
        put("No log session selected.", "Сессия журнала не выбрана.");
        put("No sessions found", "Сессии не найдены");
        put("No sessions found yet.", "Сессий пока нет.");
        put("Log Sessions", "Сессии журнала");
        put("Select a session to inspect", "Выберите сессию для просмотра");
        put("Clear Old Sessions?", "Очистить старые сессии?");
        put("This will delete all previous session logs. The active session log will be kept.", "Будут удалены все предыдущие журналы сессий. Активная сессия сохранится.");
        put("Cleared previous sessions", "Предыдущие сессии очищены");
        put("Previous session crashed", "Предыдущая сессия завершилась аварийно");
        put("Export Filtered Log", "Экспорт отфильтрованного журнала");
        put("Export Log File", "Экспорт файла журнала");
        put("Active Filter: [", "Активный фильтр: [");
        put("]\nSelect format to save into Downloads/Morphe/:", "]\nВыберите формат файла для сохранения в Downloads/Morphe/:");
        put("Select file format to save into Downloads/Morphe/:", "Выберите формат файла для сохранения в Downloads/Morphe/:");
        put("Share Filtered Log", "Поделиться отфильтрованным журналом");
        put("Share Diagnostics", "Поделиться диагностикой");
        put("]\nSelect how to share:", "]\nВыберите способ отправки:");
        put("Select how to share this session:", "Выберите способ отправки этой сессии:");

        // ────────────────────────────────────────────────────────────────
        // SessionLogManager (user-facing toasts/dialogs)
        // ────────────────────────────────────────────────────────────────
        put("Review diagnostics: technical device information remains", "Просмотр диагностики: техническая информация об устройстве останется");
        put("Export failed: ", "Ошибка экспорта: ");
        put("Failed to share: ", "Не удалось отправить: ");
        put("Failed to copy: ", "Не удалось скопировать: ");

        // ────────────────────────────────────────────────────────────────
        // ExportQueueDialog
        // ────────────────────────────────────────────────────────────────
        put("Export Queue", "Очередь экспорта");
        put("Loading the queue…", "Загрузка очереди…");
        put(" total items", " всего элементов");
        put("Retrying failed items...", "Повтор неудачных элементов...");

        // ────────────────────────────────────────────────────────────────
        // UsbScannerActivity
        // ────────────────────────────────────────────────────────────────
        put("USB & External Storage", "USB и внешние накопители");
        put("Add a USB drive or enable Always Mirror first", "Сначала подключите USB-накопитель или включите «Всегда зеркалировать»");
        put("Fast scan started...", "Быстрое сканирование запущено...");
        put("Hashing all USB folders...", "Хеширование всех USB-папок...");
        put("Updating folder labels...", "Обновление меток папок...");
        put("Updating volume_name...", "Обновление volume_name...");
        put("Scanner is in passthrough mode", "Сканер в режиме сквозной передачи");
        put("Full metadata rescan started...", "Полное повторное сканирование метаданных запущено...");
        put("Cleared %.1f MB", "Очищено %.1f МБ");
        put("Files stream directly from your USB drive (not copied to phone). ", "Файлы транслируются напрямую с USB-накопителя (не копируются на телефон). ");
        put("ACTIVE", "АКТИВЕН");
        put("Cannot open Android folder picker: ", "Не удалось открыть выбор папок Android: ");
        put("Failed persisting USB permission: ", "Не удалось сохранить разрешение USB: ");
        put("Added %s — scanning...", "Добавлено %s — сканирование...");
        put("Scanner Idle (Passthrough)", "Сканер в ожидании (сквозной режим)");
        put("Zero overhead mode active. Plug in a USB drive and tap Grant, or tap \"+ Add Any Folder\".", "Активен режим без накладных расходов. Подключите USB-накопитель и нажмите «Разрешить» или «+ Добавить папку».");
        put("Phase 1: Fast Indexing", "Этап 1: быстрое индексирование");
        put("Phase 2: Background EXIF", "Этап 2: фоновый EXIF");
        put("Scanner Ready (Smart Mode)", "Сканер готов (умный режим)");
        put("Hashing Backed-Up Folders", "Хеширование папок с резервной копией");
        put("Caching SHA-1 Fingerprints", "Кэширование SHA-1 отпечатков");
        put("Scanner Ready", "Сканер готов");
        put("Scanner Active", "Сканер активен");
        put("No authorized folders yet. Tap Grant on a detected USB drive above or \"+ Add Any Folder\".", "Пока нет разрешённых папок. Нажмите «Разрешить» на обнаруженном USB-накопителе или «+ Добавить папку».");
        put("Mounted", "Подключено");
        put("Unplugged / Unavailable", "Отключено / недоступно");
        put("Removed folder", "Папка удалена");
        put("USB hashing speed", "Скорость USB-хеширования");
        put("Controls one-time SHA-1 hashing speed & drive heat (Balanced = 1 stream, 35 MB/s + auto thermal backoff). Viewing, playback & uploads stay full speed.", "Управляет скоростью разового SHA-1-хеширования и нагревом накопителя (Сбалансированный = 1 поток, 35 МБ/с + автозамедление при нагреве). Просмотр, воспроизведение и загрузка остаются на полной скорости.");
        put("USB hashing: ", "USB-хеширование: ");

        // ────────────────────────────────────────────────────────────────
        // PhenotypeFlagManager (flag manager + settings card)
        // ────────────────────────────────────────────────────────────────
        put("0 Flags Configured", "Флагов настроено: 0");
        put("0 Flags Matched (%d Total)", "Найдено: 0 (%d всего)");
        put("%d Custom Flags", "Пользовательских флагов: %d");
        put("%d Flags Configured", "Флагов настроено: %d");
        put("%d Found (%d Total)", "Найдено: %d (%d всего)");
        put("Are you sure you want to remove all %d custom flags?\n\nCurated Morphe flags will remain intact.", "Вы действительно хотите удалить все %d пользовательских флагов?\n\nГотовые флаги Morphe останутся нетронутыми.");
        put("Reverted custom flags to official baseline", "Пользовательские флаги возвращены к официальным значениям");
        put("Are you sure you want to delete custom override \"%s\"?\n\nIt will revert to the official baseline value.", "Вы действительно хотите удалить пользовательское переопределение «%s»?\n\nОно вернётся к официальному значению.");
        put("Reverted to official baseline: %s", "Возвращено к официальному значению: %s");
        put("Custom Flags (%d)", "Пользовательские флаги (%d)");
        put("Clear All", "Очистить всё");
        put("Disable all", "Отключить все");
        put("Enable all", "Включить все");
        put("Enabled %d flags in %s", "Включено %d флагов в %s");
        put("Disabled %d flags in %s", "Отключено %d флагов в %s");
        put("Photos Flags", "Флаги Photos");
        put("Loading flags...", "Загрузка флагов...");
        put("Search flags, keys or values...", "Поиск по флагам, ключам или значениям...");
        put("Morphe Flags", "Флаги Morphe");
        put("Custom Flags", "Пользовательские флаги");
        put("Apply and restart", "Применить и перезапустить");
        put("No matching flags to enable", "Нет подходящих флагов для включения");
        put("Enabled %d flags! Tap 'Apply and restart' to apply.", "Включено флагов: %d! Нажмите «Применить и перезапустить» для применения.");
        put("No matching flags to disable", "Нет подходящих флагов для отключения");
        put("Disabled %d flags! Tap 'Apply and restart' to apply.", "Отключено флагов: %d! Нажмите «Применить и перезапустить» для применения.");
        put("Expanded all categories", "Все категории развёрнуты");
        put("Collapsed all categories", "Все категории свёрнуты");
        put("Morphe Flags (%d)", "Флаги Morphe (%d)");
        put("No Flags Configured", "Флаги не настроены");
        put("Google Photos is running in stock mode.\nLoad Morphe presets or tap + to add a custom flag.", "Google Photos работает в стандартном режиме.\nЗагрузите наборы Morphe или нажмите +, чтобы добавить свой флаг.");
        put("Load Recommended Presets", "Загрузить рекомендуемые наборы");
        put("This will activate all %d curated Morphe feature flags across AI tools, Create Tab, Stories, and Navigation.\n\nExisting values will be kept, and missing overrides will be enabled.", "Будут активированы все %d готовых флагов Morphe для ИИ-инструментов, вкладки «Создать», историй и навигации.\n\nСуществующие значения сохранятся, недостающие переопределения будут включены.");
        put("Loaded %d Morphe presets! Restart to take effect.", "Загружено наборов Morphe: %d! Перезапустите для применения.");
        put("Copied %d flags to clipboard", "Скопировано флагов в буфер обмена: %d");
        put("Share failed: ", "Не удалось отправить: ");
        put("✓ Imported %d flags from file!", "✓ Импортировано флагов из файла: %d!");
        put("Could not open file picker", "Не удалось открыть выбор файла");
        put("✓ Exported flags to file!", "✓ Флаги экспортированы в файл!");
        put("Failed to save file", "Не удалось сохранить файл");
        put("Could not open file saver", "Не удалось открыть сохранение файла");
        put("✓ Copied flags to clipboard!", "✓ Флаги скопированы в буфер обмена!");
        put("Paste Key=Value lines, JSON preset, or Phenotype XML:", "Вставьте строки Ключ=Значение, JSON-набор или Phenotype XML:");
        put("Paste from clipboard", "Вставить из буфера обмена");
        put("0 flags detected", "Обнаружено флагов: 0");
        put("Paste flags here...\ne.g.\n45705305=true\n45762698=2\n45531621=true", "Вставьте флаги сюда...\nнапример:\n45705305=true\n45762698=2\n45531621=true");
        put(" flags detected", " флагов обнаружено");
        put("Pasted from clipboard", "Вставлено из буфера обмена");
        put("Clipboard is empty", "Буфер обмена пуст");
        put("Flag Data Type:", "Тип данных флага:");
        put("Flag ID (e.g. 45705305)", "ID флага (например, 45705305)");
        put("Value (true / false)", "Значение (true / false)");
        put("true or false", "true или false");
        put("Integer value (e.g. 2, 3)", "Целое значение (например, 2, 3)");
        put("Decimal value (e.g. 1.5, 2.0)", "Дробное значение (например, 1.5, 2.0)");
        put("String value", "Строковое значение");

        // ────────────────────────────────────────────────────────────────
        // PhenotypeFlagManager — curated category titles
        // ────────────────────────────────────────────────────────────────
        put("Video Remix & AI Styling", "Видео-ремикс и ИИ-стилизация");
        put("Photo Remix (Prompt Art)", "Фото-ремикс (генерация по промпту)");
        put("Highlight Video Recipes", "Видео «Яркие моменты»");
        put("Virtual Outfit Try-On", "Виртуальная примерка одежды");
        put("Collage & Scrapbook", "Коллаж и альбом");
        put("Cinematic 3D Photos", "Кинематографичные 3D-фото");
        put("Animations & GIF Editor", "Анимации и GIF-редактор");
        put("Moods Color Grading", "Цветокоррекция «Настроения»");
        put("Creative Studio Hub", "Центр креативной студии");
        put("Memories: 3D Pop-Out", "Воспоминания: 3D-выделение");
        put("Memories: Player & Music", "Воспоминания: плеер и музыка");
        put("Floating Navigation Bar", "Плавающая панель навигации");
        put("Collections & Shelves V2", "Коллекции и полки V2");
        put("AI Magic Editor Suite", "Набор ИИ Magic Editor");
        put("Subscriber Avatar Ring", "Кольцо аватара подписчика");

        // ────────────────────────────────────────────────────────────────
        // PhenotypeFlagManager — dialog buttons & titles
        // ────────────────────────────────────────────────────────────────
        put("Clear All Custom Flags?", "Очистить все пользовательские флаги?");
        put("Clear all", "Очистить всё");
        put("Delete Custom Flag?", "Удалить пользовательский флаг?");
        put("Delete", "Удалить");
        put("Expand all", "Развернуть все");
        put("Collapse all", "Свернуть все");
        put("Apply presets", "Применить наборы");
        put("Save", "Сохранить");
        put("Close", "Закрыть");
        put("Add Custom Flag", "Добавить пользовательский флаг");
        put("Edit Flag Value", "Изменить значение флага");
        put("Bulk Paste Flags", "Массовая вставка флагов");
        put("Import all", "Импортировать все");
        put("Flag Options", "Параметры флагов");
        put("Importing Flags...", "Импорт флагов...");
        put("Reading file and saving overrides...", "Чтение файла и сохранение переопределений...");
        put("Parsing flags and saving overrides...", "Разбор флагов и сохранение переопределений...");
        put("Import from File", "Импорт из файла");
        put("Load flags from a .json or .txt backup via system file picker", "Загрузить флаги из резервной копии .json или .txt через системный выбор файла");
        put("Export to File", "Экспорт в файл");
        put("Save configured flags to storage via system document creator", "Сохранить настроенные флаги через системное сохранение документа");
        put("Bulk Paste Text", "Массовая вставка текста");
        put("Paste key=value lines, JSON, or XML directly", "Вставить строки ключ=значение, JSON или XML напрямую");
        put("Copy All to Clipboard", "Копировать всё в буфер обмена");
        put("Copy all configured flags to clipboard as JSON", "Скопировать все настроенные флаги в буфер обмена как JSON");
        put("Share Flags Backup", "Поделиться резервной копией флагов");
        put("Share active flags JSON via messaging, cloud, or notes", "Отправить активные флаги JSON через мессенджер, облако или заметки");

        // ────────────────────────────────────────────────────────────────
        // PhenotypeFlagManager — format strings
        // ────────────────────────────────────────────────────────────────
        put("Loaded %d Morphe presets!", "Загружено наборов Morphe: %d!");
        put("No flags matched \"%s\"", "По запросу «%s» флаги не найдены");
        put("Enable %d Custom Flags?", "Включить %d пользовательских флагов?");
        put("Enable %d Flags?", "Включить %d флагов?");
        put("Are you sure you want to enable all %d custom flags?", "Вы действительно хотите включить все %d пользовательских флагов?");
        put("Are you sure you want to enable all %d Morphe flags?", "Вы действительно хотите включить все %d флагов Morphe?");
        put("Are you sure you want to enable %d flags matching \"%s\"?", "Вы действительно хотите включить %d флагов по запросу «%s»?");
        put("Enable (%d)", "Включить (%d)");
        put("Disable %d Custom Flags?", "Отключить %d пользовательских флагов?");
        put("Disable %d Flags?", "Отключить %d флагов?");
        put("Are you sure you want to disable all %d custom flags?", "Вы действительно хотите отключить все %d пользовательских флагов?");
        put("Are you sure you want to disable all %d Morphe flags?", "Вы действительно хотите отключить все %d флагов Morphe?");
        put("Are you sure you want to disable %d flags matching \"%s\"?", "Вы действительно хотите отключить %d флагов по запросу «%s»?");
        put("Disable (%d)", "Отключить (%d)");
        put("Editing %s for:\n%s", "Редактирование %s для:\n%s");
        put("Updated: %s", "Обновлено: %s");
        put("Updated %s", "Обновлено: %s");
        put("✓ Saved custom flag (%s)", "✓ Пользовательский флаг сохранён (%s)");
        put("✓ Imported %d flags!", "✓ Импортировано флагов: %d!");
        put("%d flags detected", "Обнаружено флагов: %d");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog (user-facing)
        // ────────────────────────────────────────────────────────────────
        put("Error opening Toolkit: ", "Ошибка открытия тулкита: ");
        put("Google Photos Toolkit", "Тулкит Google Photos");
        put(" (Active Account)", " (активный аккаунт)");
        put("Keep: ", "Оставить: ");
        put("Scan & Filter (%d)", "Сканировать и фильтровать (%d)");
        put("Scanning media matching filters...", "Сканирование медиа по фильтрам...");
        put("Scan & Filter", "Сканировать и фильтровать");
        put("Scan error: ", "Ошибка сканирования: ");
        put("View Queue", "Просмотр очереди");
        put("Choose Source", "Выберите источник");
        put("Configure Filters (%d)", "Настройка фильтров (%d)");
        put("Biometric authentication required to view Locked Folder", "Для просмотра защищённой папки требуется биометрия");
        put("Configure Filters", "Настройка фильтров");
        put("All Media (No filters)", "Все медиа (без фильтров)");
        put("Reset Filters", "Сбросить фильтры");
        put("Apply & Scan", "Применить и сканировать");
        put("Reset all filters to default", "Все фильтры сброшены к значениям по умолчанию");
        put("Choose Action (16)", "Выберите действие (16)");
        put("0 selected", "Выбрано: 0");
        put("Duplicates", "Дубликаты");
        put("Smart Batch", "Умный пакет");
        put("Grid", "Сетка");
        put("List", "Список");
        put("Scanning items...", "Сканирование элементов...");
        put("Keep one item per duplicate set", "Оставить по одному элементу из каждого набора дубликатов");
        put("Toolkit refreshed", "Тулкит обновлён");
        put("Select Target Albums", "Выбор целевых альбомов");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — sort, filter studio, actions
        // ────────────────────────────────────────────────────────────────
        put("Date (Newest first)", "Дата (сначала новые)");
        put("Newest", "Новые");
        put("Date (Oldest first)", "Дата (сначала старые)");
        put("Oldest", "Старые");
        put("File Size (Largest first)", "Размер (сначала большие)");
        put("Largest", "Большие");
        put("File Size (Smallest first)", "Размер (сначала маленькие)");
        put("Smallest", "Маленькие");
        put("Cloud Quota Impact", "Влияние на квоту");
        put("Quota", "Квота");
        put("File Name (A → Z)", "Имя файла (А → Я)");
        put("Name", "Имя");
        put("No Account", "Нет аккаунта");
        put("Refresh toolkit", "Обновить тулкит");
        put("Close toolkit", "Закрыть тулкит");
        put("Matched Media Results", "Подходящие медиа");
        put("Time & Dimensions (4)", "Время и размеры (4)");
        put("Media & Storage (4)", "Медиа и хранилище (4)");
        put("Status & Flags (6)", "Статус и флаги (6)");
        put("Search & Sort (4)", "Поиск и сортировка (4)");
        put("Date Interval", "Интервал дат");
        put("From: Any Date", "С: любая дата");
        put("To: Any Date", "До: любая дата");
        put("Size (MB)", "Размер (МБ)");
        put("Resolution", "Разрешение");
        put("Min px", "Мин. px");
        put("Max px", "Макс. px");
        put("Duration (s)", "Длительность (с)");
        put("Min s", "Мин. с");
        put("Max s", "Макс. с");
        put("Media Type", "Тип медиа");
        put("Quality", "Качество");
        put("Storage Quota", "Квота хранилища");
        put("Similarity Threshold", "Порог схожести");
        put("Compare Limit (100 - 50000)", "Лимит сравнения (100–50000)");
        put("Backup", "Резервная копия");
        put("Archive", "В архив");
        put("Favorites", "Избранное");
        put("Shared", "Общие");
        put("Ownership", "Владелец");
        put("Location", "Местоположение");
        put("Sort Order", "Порядок сортировки");
        put("Search Query", "Поисковый запрос");
        put("Query keywords...", "Ключевые слова...");
        put("Filename Regex", "Regex имени файла");
        put("Caption / Target", "Подпись / цель");
        put("Caption text...", "Текст подписи...");
        put("Select Albums...", "Выбрать альбомы...");
        put("Filters reset", "Фильтры сброшены");
        put("Include", "Включать");
        put("Exclude", "Исключать");
        put("Taken", "Снято");
        put("Uploaded", "Загружено");
        put("Any", "Любой");
        put("Photo", "Фото");
        put("Video", "Видео");
        put("Live", "Live");
        put("Original", "Оригинал");
        put("Saver", "Экономия");
        put("Consuming", "Занимает");
        put("Free", "Бесплатно");
        put("Cloud", "Облако");
        put("Active", "Активен");
        put("Archived", "В архиве");
        put("Only", "Только");
        put("Omit", "Исключить");
        put("Mine", "Мои");
        put("GPS", "GPS");
        put("Date", "Дата");
        put("Size (Desc)", "Размер (убыв.)");
        put("New Album", "Новый альбом");
        put("Add to Album", "В альбом");
        put("Remove Album", "Убрать из альбома");
        put("Remove from Album", "Убрать из альбома");
        put("Date Name", "Дата из имени");
        put("Date from Name", "Дата из имени");
        put("Un-Archive", "Из архива");
        put("Favorite", "В избранное");
        put("Un-Favorite", "Из избранного");
        put("To Locker", "В защищённую папку");
        put("Move to Locker", "В защищённую папку");
        put("Unlock", "Разблокировать");
        put("Trash", "В корзину");
        put("Restore", "Восстановить");
        put("Export DCIM", "Экспорт в DCIM");
        put("Export to DCIM", "Экспорт в DCIM");
        put("Safe Offload", "Безопасная выгрузка");
        put("Export CSV", "Экспорт CSV");
        put("Export & Space Recovery", "Экспорт и освобождение места");
        put("Safe Offload (Free Cloud Space)", "Безопасная выгрузка (освободить облако)");
        put("Stamp Folder", "Пометить папку");
        put("Offload Folder", "Выгрузить папку");
        put("Safe Local Clean", "Безопасная локальная очистка");
        put("Export Metadata (CSV)", "Экспорт метаданных (CSV)");
        put("Organize & Curate", "Организация");
        put("Privacy & Trash", "Конфиденциальность и корзина");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — hints, confirmations, export flow
        // ────────────────────────────────────────────────────────────────
        put("Items are already in Trash", "Элементы уже в корзине");
        put("Source must be Trash to restore items", "Для восстановления источником должна быть корзина");
        put("Cannot archive items in Locked Folder", "Нельзя архивировать элементы из защищённой папки");
        put("Items are already archived", "Элементы уже в архиве");
        put("Items are not archived", "Элементы не в архиве");
        put("Cannot favorite items in Locked Folder", "Нельзя добавлять в избранное элементы из защищённой папки");
        put("Items are already favorited", "Элементы уже в избранном");
        put("Items are not favorited", "Элементы не в избранном");
        put("Source must be Albums with an active album selected", "Источником должен быть альбом с выбранным активным альбомом");
        put("Items are already in Locked Folder", "Элементы уже в защищённой папке");
        put("Cannot move Trash items to Locked Folder", "Нельзя переместить элементы из корзины в защищённую папку");
        put("Source must be Locked Folder to unlock items", "Для разблокировки источником должна быть защищённая папка");
        put("Cannot update date for items in Trash", "Нельзя обновить дату для элементов в корзине");
        put("Cannot add Trash items to albums", "Нельзя добавлять элементы из корзины в альбомы");
        put("Action not applicable for current source", "Действие неприменимо к текущему источнику");
        put("No matching items to perform ", "Нет подходящих элементов для действия ");
        put("Sort Results By", "Сортировать результаты по");
        put("Choose sorting criteria for matched items:", "Выберите критерий сортировки:");
        put("Action Failed", "Действие не выполнено");
        put("OK", "ОК");
        put("Processing Media", "Обработка медиа");
        put("Move to Locked Folder?", "Переместить в защищённую папку?");
        put("Move out of Locked Folder?", "Вынести из защищённой папки?");
        put("Move", "Переместить");
        put("Move out", "Вынести");
        put("Retry Previous Failures?", "Повторить предыдущие сбои?");
        put("Basic CSV", "Базовый CSV");
        put("Full CSV", "Полный CSV");
        put("Save Full Metadata CSV?", "Сохранить полный CSV метаданных?");
        put("Full CSV contains personal metadata and private media links. Save it to Downloads?", "Полный CSV содержит личные метаданные и приватные ссылки. Сохранить в Downloads?");
        put("Confirm", "Подтвердить");
        put("Export Results", "Результаты экспорта");
        put("Error: ", "Ошибка: ");
        put("Copy Log", "Копировать журнал");
        put("Error report copied to clipboard", "Отчёт об ошибке скопирован в буфер обмена");
        put("Safe Offload to Device", "Безопасная выгрузка на устройство");
        put("Start Safe Offload", "Начать безопасную выгрузку");
        put("Start Offload Folder?", "Начать выгрузку папки?");
        put("Stamp Files", "Пометить файлы");
        put("Randomize", "Случайно");
        put("Folder path", "Путь к папке");
        put("Comment / stamp value", "Комментарий / значение метки");
        put("Enter a folder path and stamp value", "Введите путь к папке и значение метки");
        put("Stamping folder...", "Пометка папки...");
        put("Folder not found: ", "Папка не найдена: ");
        put("No active Google Photos account", "Нет активного аккаунта Google Photos");
        put("No active Google Photos account found.", "Активный аккаунт Google Photos не найден.");
        put("Match & Offload", "Сопоставить и выгрузить");
        put("Scanning folder for quota matches...", "Поиск совпадений по квоте в папке...");
        put("Smart Batch Slicer", "Разбивка умного пакета");
        put("Up to 5 GB Batch", "Пакет до 5 ГБ");
        put("Up to 10 GB Batch", "Пакет до 10 ГБ");
        put("Up to 20 GB Batch", "Пакет до 20 ГБ");
        put("Up to 30 GB Batch", "Пакет до 30 ГБ");
        put("Automatically packs items leaving 5 GB device reserve", "Автоматически упаковывает элементы, оставляя резерв 5 ГБ");
        put("Quick 5 GB download batch", "Быстрый пакет 5 ГБ");
        put("Medium 10 GB download batch", "Средний пакет 10 ГБ");
        put("Large 20 GB download batch", "Большой пакет 20 ГБ");
        put("Extra-large 30 GB download batch", "Огромный пакет 30 ГБ");
        put("Start Safe Offload (Recommended)", "Начать безопасную выгрузку (рекомендуется)");
        put("Export to DCIM Only", "Только экспорт в DCIM");
        put("Keep Selection Highlighted", "Оставить выделение");
        put("Choose how to run this batch:", "Выберите, как выполнить этот пакет:");
        put("No scanned items to slice into a batch.", "Нет отсканированных элементов для разбивки.");
        put("Exporting to DCIM", "Экспорт в DCIM");
        put("Preparing...", "Подготовка...");
        put("Runs safely in the background via Android Foreground Service. Large files resume cleanly if interrupted.", "Работает в фоне через Foreground Service. Большие файлы корректно возобновляются при прерывании.");
        put("Background", "В фоне");
        put("Export continuing in background. Check notifications.", "Экспорт продолжается в фоне. Следите за уведомлениями.");
        put("Cancelling...", "Отмена...");
        put("Export Already Running", "Экспорт уже выполняется");
        put("Unfinished Export Found", "Найден незавершённый экспорт");
        put("Resume & Queue", "Продолжить и в очередь");
        put("No Internet Connection", "Нет подключения к интернету");
        put("No active internet connection detected. You can queue this export now and it will wait for Wi-Fi/internet, or cancel.", "Интернет не обнаружен. Можно поставить экспорт в очередь до появления Wi-Fi/интернета или отменить.");
        put("Queue Anyway", "Всё равно в очередь");
        put("Large Export on Metered Network", "Большой экспорт в мобильной сети");
        put("Proceed", "Продолжить");
        put("Low Device Storage Warning", "Предупреждение о нехватке места");
        put("Proceed Anyway", "Всё равно продолжить");
        put("Unrestricted Background Export", "Неограниченный фоновый экспорт");
        put("For reliable multi-hour exports in the background or with the screen off, Android recommends unrestricted battery usage for Google Photos.", "Для надёжного многочасового экспорта в фоне рекомендуется неограниченное использование батареи.");
        put("Allow Unrestricted", "Разрешить без ограничений");
        put("Start Export", "Начать экспорт");
        put("Unknown", "Неизвестно");
        put("Unknown error", "Неизвестная ошибка");
        put("Standard resolution", "Стандартное разрешение");
        put("In Trash", "В корзине");
        put("Active in Library", "Активно в библиотеке");
        put("Archived • ", "В архиве • ");
        put("Favorite • ", "В избранном • ");
        put("Viewing", "Просмотр");
        put("Candidate", "Кандидат");
        put("Free 0B", "Бесплатно 0 Б");
        put("Date Captured", "Дата съёмки");
        put("MIME Type", "Тип MIME");
        put("No media items matched the selected filters.", "Нет медиа, подходящих под выбранные фильтры.");
        put("First", "Первая");
        put("Prev", "Назад");
        put("Next", "Далее");
        put("Last", "Последняя");
        put("Tap any candidate to inspect details. Keep the best quality photo and delete the rest.", "Нажмите на кандидата для просмотра. Оставьте лучшее фото и удалите остальные.");
        put("Locked Folder", "Защищённая папка");
        put("Authenticate to view private media in Locked Folder", "Аутентификация для просмотра личных медиа");
        put("Burst Duplicates", "Серии снимков");
        put("Old Screenshots", "Старые скриншоты");
        put("Heavy Videos", "Тяжёлые видео");
        put("Quota Hogs", "Пожиратели квоты");
        put("Chat Media", "Медиа из чатов");
        put("Search album...", "Поиск альбома...");
        put("No albums found.", "Альбомы не найдены.");
        put("No albums loaded.", "Альбомы не загружены.");
        put("Please enter an album title", "Введите название альбома");
        put("Album title...", "Название альбома...");
        put("Create & Add", "Создать и добавить");
        put("Cloud Total: ", "Всего в облаке: ");
        put("Device Free: ", "Свободно на устройстве: ");
        put("Photos: ", "Фото: ");
        put("Videos: ", "Видео: ");
        put("Screenshots: ", "Скриншоты: ");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — format strings
        // ────────────────────────────────────────────────────────────────
        put("Scan & Filter (%d)", "Сканировать и фильтровать (%d)");
        put("Configure Filters (%d)", "Настройка фильтров (%d)");
        put("Hashing up to %d items (64-bit dHash)...", "Хеширование до %d элементов (64-битный dHash)...");
        put("Hashing similarity %d / %d...", "Хеширование схожести %d / %d...");
        put("Processing %d items...", "Обработка элементов: %d...");
        put("Delete %d empty album(s)?", "Удалить %d пустых альбомов?");
        put("Remove %d item(s) from album?", "Убрать %d элементов из альбома?");
        put("Update date from filename for %d item(s)?", "Обновить дату из имени файла для %d элементов?");
        put("Move %d items to Locked Folder?", "Переместить %d элементов в защищённую папку?");
        put("Move %d items out of Locked Folder?", "Вынести %d элементов из защищённой папки?");
        put("Retry Failed (%d)", "Повторить сбои (%d)");
        put("Export Selected (%d)", "Экспортировать выбранные (%d)");
        put("Start Offload (%d)", "Начать выгрузку (%d)");
        put("Batch Ready (%s)", "Пакет готов (%s)");
        put("Replace with New (%d)", "Заменить новым (%d)");
        put("Clear Page (%d)", "Снять страницу (%d)");
        put("Select Page (%d)", "Выбрать страницу (%d)");
        put("Select Album (%d items)", "Выбор альбома (%d элементов)");
        put("Add %d items to New Album", "Добавить %d элементов в новый альбом");
        put("Selected %d duplicates for deletion/archive", "Выбрано дубликатов для удаления/архивации: %d");
        put("Dup #%d", "Дубль #%d");
        put("Keep #%d", "Оставить #%d");
        put("Visual Similarity Cluster #%d (%d items)", "Кластер визуальной схожести #%d (%d элементов)");
        put("Unlocking %d item(s) from Locked Folder...", "Разблокировка %d элементов из защищённой папки...");
        put("Successfully unlocked %d item(s)!", "Успешно разблокировано элементов: %d!");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — filter studio cards & badges
        // ────────────────────────────────────────────────────────────────
        put("Full", "Полная");
        put("Partial", "Частичная");
        put("Yes", "Да");
        put("No", "Нет");
        put("Images", "Изображения");
        put("Videos", "Видео");
        put("Live Photos", "Live-фото");
        put("Owned", "Свои");
        put("Not Owned", "Чужие");
        put("Has Location", "С геолокацией");
        put("No Location", "Без геолокации");
        put("Geo Bounded", "Ограничено по гео");
        put("Favorited", "В избранном");
        put("Not Favorited", "Не в избранном");
        put("Consuming Quota", "Занимает квоту");
        put("Non-Consuming", "Не занимает");
        put("Non-Consuming (Free / 0 B)", "Не занимает (бесплатно / 0 Б)");
        put("Storage Saver", "Экономия места");
        put("Resolution set", "Разрешение задано");
        put("Duration set", "Длительность задана");
        put("Sort by size", "Сортировка по размеру");
        put("Include Range", "Включать диапазон");
        put("Exclude Range", "Исключать диапазон");
        put("Date Taken", "Дата съёмки");
        put("Date Uploaded", "Дата загрузки");
        put("Include Matches", "Включать совпадения");
        put("Exclude Matches", "Исключать совпадения");
        put("From Date & Time:", "Дата и время с:");
        put("To Date & Time:", "Дата и время до:");
        put("Select Date", "Выбрать дату");
        put("Select Time", "Выбрать время");
        put("Select Albums", "Выбор альбомов");
        put("Target specific albums (Albums source)", "Целевые альбомы (источник «Альбомы»)");
        put("Query search results", "Поиск по результатам");
        put("Enter search query...", "Введите поисковый запрос...");
        put("Exclude Albums", "Исключить альбомы");
        put("Omit media present in selected albums", "Пропускать медиа из выбранных альбомов");
        put("Filter by capture or upload timestamps", "Фильтр по дате съёмки или загрузки");
        put("Filename", "Имя файла");
        put("Regex matching on file name", "Regex по имени файла");
        put("Description", "Описание");
        put("Regex matching on caption/EXIF", "Regex по подписи/EXIF");
        put("Space", "Место");
        put("Filter storage quota impact", "Фильтр по влиянию на квоту");
        put("Similarity", "Схожесть");
        put("Group visually similar images via perceptual hashing", "Группировка визуально похожих изображений");
        put("Size", "Размер");
        put("Filter by file size (bytes or e.g. 5MB, 1.5GB)", "Фильтр по размеру файла");
        put("More Than (e.g. 5MB, 5000000)", "Больше (например, 5МБ, 5000000)");
        put("Less Than (e.g. 50MB, 50000000)", "Меньше (например, 50МБ, 50000000)");
        put("Width and height in pixels", "Ширина и высота в пикселях");
        put("Min Width (px)", "Мин. ширина (px)");
        put("Max Width (px)", "Макс. ширина (px)");
        put("Min Height (px)", "Мин. высота (px)");
        put("Max Height (px)", "Макс. высота (px)");
        put("Video length in seconds", "Длина видео в секундах");
        put("Min Duration (s)", "Мин. длительность (с)");
        put("Max Duration (s)", "Макс. длительность (с)");
        put("Storage saver vs original quality", "Экономия места или оригинал");
        put("Image, video, or live photo", "Изображение, видео или live-фото");
        put("Upload Status", "Статус загрузки");
        put("Full vs partial backup", "Полная или частичная копия");
        put("Archive status", "Статус архива");
        put("Owned vs not owned", "Свои или чужие");
        put("GPS coordinates & geographic area", "GPS-координаты и геозона");
        put("South Latitude (-90 to 90)", "Южная широта (−90…90)");
        put("North Latitude (-90 to 90)", "Северная широта (−90…90)");
        put("Favorite / starred status", "Статус избранного");
        put("Exclude Shared", "Исключить общие");
        put("Omit shared links", "Пропускать общие ссылки");
        put("Exclude Shared Links", "Исключать общие ссылки");
        put("Exclude Favorites", "Исключить избранное");
        put("Omit favorited items", "Пропускать избранные");
        put("Sorting", "Сортировка");
        put("Result sort order", "Порядок сортировки результатов");
        put("Threshold (0.01 - 1.0, e.g. 0.90)", "Порог (0.01–1.0, напр. 0.90)");
        put("Compare Limit (100 - 50000, default: 5000)", "Лимит сравнения (100–50000, по умолчанию 5000)");
        put("Calculates 64-bit dHash/aHash distances between thumbnails to cluster duplicates.\nTip: Filter by Size, Date or Album first to quickly cluster candidates.", "Вычисляет 64-битные расстояния dHash/aHash между миниатюрами для кластеризации дубликатов.\nСовет: сначала отфильтруйте по размеру, дате или альбому.");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — extra format strings
        // ────────────────────────────────────────────────────────────────
        put("%d Albums Selected", "Выбрано альбомов: %d");
        put("Saved CSV with %d items to Download/%s", "CSV сохранён: %d элементов в Download/%s");
        put("Stamped %d file(s) in %s", "Помечено файлов в %s: %d");
        put("No matching quota-consuming cloud items found in ", "Не найдено занимающих квоту облачных элементов в ");
        put("Safe Offload complete: Exported %d item(s) & freed %d in cloud.", "Безопасная выгрузка завершена: экспортировано %d и освобождено %d в облаке.");
        put("Exported %d item(s) to Pictures/GooglePhotos_Export", "Экспортировано элементов в Pictures/GooglePhotos_Export: %d");
        put("Page %d of %d • %d–%d of %d", "Страница %d из %d • %d–%d из %d");
        put("Free device storage: %s • Reserves 5 GB safely", "Свободно на устройстве: %s • резерв 5 ГБ");
        put("No items fit within %s", "Нет элементов, помещающихся в %s");
        put("Auto-Fit Free Space (<= %s)", "Автоподбор свободного места (≤ %s)");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — remaining UI, inspector, folder dialogs
        // ────────────────────────────────────────────────────────────────
        put("Scanning media...", "Сканирование медиа...");
        put("Media Inspector", "Инспектор медиа");
        put("Offload Existing Folder", "Выгрузить существующую папку");
        put("From ", "С ");
        put("To ", "До ");
        put("Verifying Pictures/GooglePhotos_Export backups...", "Проверка резервных копий Pictures/GooglePhotos_Export...");
        put("Safe Local Clean error: ", "Ошибка безопасной локальной очистки: ");
        put("Pictures/GooglePhotos_Export is already clean.", "Pictures/GooglePhotos_Export уже очищена.");
        put("Inserts a lossless metadata marker into supported JPEG, PNG, GIF, WebP, and ISO-BMFF (MP4/MOV/HEIC) files in place so Photos assigns new dedup keys without re-encoding.",
                "Вставляет метку метаданных без потерь в файлы JPEG, PNG, GIF, WebP и ISO-BMFF (MP4/MOV/HEIC) на месте, чтобы Photos назначал новые ключи дедупликации без перекодирования.");
        put("Matches already-exported files in a folder against quota-consuming cloud originals, stamps them in place, schedules manual re-upload, and trashes originals once verified.",
                "Сопоставляет уже экспортированные файлы в папке с занимающими квоту облачными оригиналами, помечает их, планирует повторную загрузку и удаляет оригиналы после проверки.");
        put("> Min", "> Мин.");
        put("< Max", "< Макс.");
        put("0.01 - 1.0 (e.g. 0.90)", "0.01–1.0 (напр. 0.90)");
        put("e.g. IMG_.*\\.jpg", "напр. IMG_.*\\.jpg");
        put("Regex (e.g. ^IMG_.*\\.jpg$)", "Regex (напр. ^IMG_.*\\.jpg$)");
        put("Regex (e.g. vacation)", "Regex (напр. vacation)");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — action progress titles & result summaries
        // ────────────────────────────────────────────────────────────────
        put("Moving to Trash", "Перемещение в корзину");
        put("Restoring from Trash", "Восстановление из корзины");
        put("Moving to Locked Folder", "Перемещение в защищённую папку");
        put("Moving out of Locked Folder", "Вынос из защищённой папки");
        put("Updating Dates from Filename", "Обновление дат из имени файла");
        put("Archiving Media", "Архивация медиа");
        put("Un-Archiving Media", "Разархивация медиа");
        put("Adding to Favorites", "Добавление в избранное");
        put("Removing from Favorites", "Удаление из избранного");
        put("Adding to Album", "Добавление в альбом");
        put("(Active Account)", "(Активный аккаунт)");

        put("%s for %d items running in background.", "%s: %d элементов выполняется в фоне.");
        put("%d duplicate sets (%d duplicates selected, %d kept) • Total %s (Consumed %s)",
                "Кластеров дубликатов: %d (выбрано дубликатов: %d, оставлено: %d) • Всего %s (занимает %s)");
        put("%d matched (%s) • %d consumed (%s) • %d free (%s)",
                "Совпадений: %d (%s) • занимает: %d (%s) • бесплатно: %d (%s)");
        put("Smart Batch: %d item(s) (%s)", "Умный пакет: %d элементов (%s)");
        put(" • %d already exported skipped", " • пропущено уже экспортированных: %d");
        put("%d Active: %s", "Активно: %d — %s");
        put("%d sel • %s", "Выбрано: %d • %s");
        put(" (%s quota)", " (%s квота)");
        put("18 Available • 0 Active", "Доступно 18 • активно 0");
        put("18 Available • %d Active", "Доступно 18 • активно %d");
        put("%d selected", "Выбрано: %d");
        put("Found %d item(s) that failed in a previous export.\n\nWould you like to retry those failed items now, or export the %d selected items?",
                "Найдено элементов, не удавшихся при предыдущем экспорте: %d.\n\nПовторить эти неудавшиеся элементы сейчас или экспортировать выбранные (%d)?");
        put("Choose the CSV export format for %d selected item(s).\n\n• Basic CSV includes filename, dates, dimensions, and size.\n• Full CSV adds locations, descriptions, and private URLs.",
                "Выберите формат CSV для %d выбранных элементов.\n\n• Базовый CSV: имя файла, даты, размеры и размер.\n• Полный CSV: дополнительно местоположение, описания и приватные ссылки.");
        put("Move %d items to Trash and delete %d album(s)?",
                "Переместить %d элементов в корзину и удалить %d альбомов?");
        put("Move %d items to Trash?\n\nNote: Items only inside shared conversations or un-saved shared albums cannot be trashed here — leave the conversation or use Remove from Album instead.",
                "Переместить %d элементов в корзину?\n\nПримечание: элементы из общих бесед или несохранённых общих альбомов нельзя удалить отсюда — выйдите из беседы или используйте «Убрать из альбома».");
        put("Move %d items to Trash?", "Переместить %d элементов в корзину?");
        put("✅ %d exported  •  ❌ %d failed", "✅ экспортировано: %d • ❌ не удалось: %d");
        put("\n%d file(s) exported unchanged. Backing them up will re-link to the quota-using original.",
                "\n%d файлов экспортировано без изменений. Резервная копия свяжет их с оригиналом, занимающим квоту.");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — filter badges, locked-folder, export report
        // ────────────────────────────────────────────────────────────────
        put("Similarity: %d%%", "Схожесть: %d%%");
        put("Size Range", "Диапазон размера");
        put("These photos & videos will be hidden and won’t show up as you scroll through Google Photos or in other apps.",
                "Эти фото и видео будут скрыты и не будут отображаться при прокрутке Google Photos или в других приложениях.");
        put("These photos & videos will be hidden and won’t show up as you scroll through Google Photos or in other apps, and won’t be backed up.",
                "Эти фото и видео будут скрыты, не будут отображаться при прокрутке Google Photos или в других приложениях и не будут добавлены в резервную копию.");
        put("These photos & videos will be moved out of Locked Folder and will appear in your Google Photos library.",
                "Эти фото и видео будут вынесены из защищённой папки и появятся в вашей библиотеке Google Photos.");
        put("These photos & videos will no longer be hidden and can now show up as you scroll through Google Photos or in other apps.",
                "Эти фото и видео больше не будут скрыты и смогут отображаться при прокрутке Google Photos или в других приложениях.");
        put("⚠️ Storage Notice:\n", "⚠️ Примечание о хранении:\n");
        put("These items are stored locally only without cloud backup. Moving them out will place them into local device storage (under device folders, e.g. DCIM/Pictures) and will not appear in your cloud photos timeline until backed up.",
                "Эти элементы хранятся только локально, без облачной копии. После выноса они окажутся в локальном хранилище устройства (в папках устройства, например DCIM/Pictures) и не появятся в облачной ленте фото, пока не будут добавлены в резервную копию.");
        put("%d of these items are stored locally only without cloud backup. Moving them out will place them into local device storage (under device folders, e.g. DCIM/Pictures) and will not appear in your cloud photos timeline until backed up.",
                "%d из этих элементов хранятся только локально, без облачной копии. После выноса они окажутся в локальном хранилище устройства (в папках устройства, например DCIM/Pictures) и не появятся в облачной ленте фото, пока не будут добавлены в резервную копию.");
        put("=== Morphe Toolkit DCIM Export Failure Report ===\n",
                "=== Отчёт об ошибках экспорта DCIM (Morphe Toolkit) ===\n");
        put("Total Exported: ", "Всего экспортировано: ");
        put("Total Failed: ", "Не удалось: ");
        put("  Reason: ", "  Причина: ");
        put("Toolkit Export Errors", "Ошибки экспорта тулкита");
        put("Safe Offload guarantees zero data loss:\n\n1. Original photos/videos will be exported to Pictures/GooglePhotos_Export.\n2. Download integrity is verified byte-by-byte.\n3. Dedup links are broken so future backups won't consume storage.\n4. Only successfully verified items are moved to Google Cloud Trash to free your storage quota.\n\n",
                "Безопасная выгрузка гарантирует нулевую потерю данных:\n\n1. Оригиналы фото/видео будут экспортированы в Pictures/GooglePhotos_Export.\n2. Целостность загрузки проверяется побайтово.\n3. Связи дедупликации разрываются, чтобы будущие копии не занимали место.\n4. В корзину Google Cloud перемещаются только успешно проверенные элементы, освобождая квоту.\n\n");
        put("Items: %d (%s)\n", "Элементов: %d (%s)\n");
        put("Quota-consuming items: %d\n\n", "Занимающих квоту: %d\n\n");
        put("Would you like to start Safe Offload?", "Начать безопасную выгрузку?");
        put("Matched & stamped %d file(s) against quota-consuming cloud originals.\n\nMorphe will schedule their re-upload and trash each original only after its quota-free copy is verified in Google Photos.",
                "Сопоставлено и помечено файлов: %d (по занимающим квоту облачным оригиналам).\n\nMorphe запланирует их повторную загрузку и удалит каждый оригинал только после проверки его копии без квоты в Google Photos.");
        put("There is an existing export with %d item(s) remaining (%s / %s).",
                "Уже есть запущенный экспорт, осталось элементов: %d (%s / %s).");
        put("Estimated size is %s on a metered connection (mobile data). Proceed?",
                "Оценочный размер %s при тарифицируемом подключении (мобильные данные). Продолжить?");
        put("Exporting requires approx %s, but only %s is free on device. Continuing may fail due to insufficient storage space.\n\nDo you want to proceed anyway?",
                "Для экспорта нужно около %s, но на устройстве свободно только %s. Продолжение может завершиться ошибкой из-за нехватки места.\n\nВсё равно продолжить?");

        // ────────────────────────────────────────────────────────────────
        // NativeToolkitDialog — safe local clean report
        // ────────────────────────────────────────────────────────────────
        put("Scans Pictures/GooglePhotos_Export against cloud backup state:\n\n",
                "Проверяет Pictures/GooglePhotos_Export по состоянию облачной копии:\n\n");
        put("• Safe to clean (Verified 0-quota cloud copy): ",
                "• Безопасно очистить (проверена облачная копия без квоты): ");
        put("%d file(s) (%s)\n", "%d файлов (%s)\n");
        put("• Kept safe (Blocked): ", "• Оставлено (заблокировано): ");
        put("%d file(s)", "%d файлов");
        put("%d un-uploaded", "не загружено: %d");
        put("%d uploading", "загружается: %d");
        put("%d still quota", "ещё занимает квоту: %d");
        put("%d copied original in trash", "копия оригинала в корзине: %d");
        put("\nReminder: ", "\nНапоминание: ");
        put("%d item(s) remain in Google Cloud Trash — empty Cloud Trash to reclaim cloud storage.\n",
                "%d элементов остаются в корзине Google Cloud — очистите корзину, чтобы вернуть облачное место.\n");
        put("Delete %d Safe (%s)", "Удалить %d безопасных (%s)");
        put("🌟 Keep This Photo (Select %d Others for Deletion)",
                "🌟 Оставить это фото (выбрать %d других для удаления)");
        put("✓ Selected (Tap to Deselect)", "✓ Выбрано (нажмите, чтобы снять)");
        put("＋ Select for Batch Action", "＋ Выбрать для пакетного действия");

        // ────────────────────────────────────────────────────────────────
        // StorageScanner (toasts)
        // ────────────────────────────────────────────────────────────────
        put("Failed to unlock items.", "Не удалось разблокировать элементы.");

        // ────────────────────────────────────────────────────────────────
        // UsbScannerActivity (additional UI)
        // ────────────────────────────────────────────────────────────────
        put("Only hash backed-up folders", "Хешировать только папки с резервной копией");
        put("Smart mode: skips hashing unbacked-up USB folders during background scans (0 reads, 0 heat). Tapping Back up now on any single item still works on demand.", "Умный режим: пропускает хеширование папок USB без резервной копии при фоновом сканировании (0 чтений, 0 нагрева). Кнопка «Резервная копия» для отдельного элемента по-прежнему работает по запросу.");
        put("Smart mode: hashing backed-up folders only", "Умный режим: хешируются только папки с резервной копией");
        put("Hashing all USB folders", "Хеширование всех USB-папок");
        put("Background EXIF & video metadata", "Фоновые EXIF и метаданные видео");
        put("Phase 1 indexes in ~2s. Phase 2 gently extracts exact EXIF dates, dimensions & video duration in background.", "Этап 1 индексирует за ~2 с. Этап 2 аккуратно извлекает точные даты EXIF, размеры и длительность видео в фоне.");
        put("Tag USB folders with \"(USB)\"", "Помечать USB-папки меткой «(USB)»");
        put("Shows pendrive folders as \"Photos (USB)\" so they stand out from internal folders.", "Отображает папки флешки как «Photos (USB)», чтобы отличать их от внутренних папок.");
        put("Use USB volume_name (Experimental)", "Использовать volume_name USB (экспериментально)");
        put("Tags pendrive rows with their real volume UUID (e.g. fb76-dff0) instead of external_primary.", "Помечает строки флешки их реальным UUID тома (например, fb76-dff0) вместо external_primary.");
        put("Always mirror OS MediaStore", "Всегда зеркалировать MediaStore системы");
        put("Off = zero-overhead passthrough until a USB folder is added. Turn on for devices with broken MediaStore.", "Выкл = сквозной режим без накладных расходов, пока не добавлена USB-папка. Включите для устройств со сломанным MediaStore.");
        put("Full EXIF Rescan", "Полное повторное сканирование EXIF");
        put("Clear SAF Cache", "Очистить SAF-кэш");
        put("After granting a drive, folders appear in Collections \u2192 On this device in ~2s. ", "После предоставления доступа папки появятся в «Коллекции» → «На этом устройстве» через ~2 с. ");
        put("Enable backup per folder in Backup \u2192 Back up device folders.", "Включите резервное копирование для каждой папки: «Резервное копирование» → «Папки устройства».");
        put("USB Drive", "USB-накопитель");
        put("Authorized \u2022 Auto-syncs on plug/unplug", "Разрешено • автосинхронизация при подключении/отключении");
        put("Mounted \u2022 Tap Grant to open directly in picker", "Подключено • нажмите «Разрешить», чтобы открыть напрямую");
        put("Grant", "Разрешить");
        put("Zero overhead mode active. Plug in a USB drive and tap Grant, or tap \"+ Add Any Folder\".", "Активен режим без накладных расходов. Подключите USB-накопитель и нажмите «Разрешить» или «+ Добавить папку».");
        put("SCANNING", "СКАНИРОВАНИЕ");
        put("ENRICHING", "ОБРАБОТКА");
        put("READY", "ГОТОВО");
        put("PASSTHROUGH", "СКВОЗНОЙ");
        put("Discovered ", "Обнаружено ");
        put(" files", " файлов");
        put(" items already visible in Photos (Phase 1: ", " элементов уже видны в Photos (Этап 1: ");
        put("). Enriching metadata: ", "). Обработка метаданных: ");
        put("%,d total indexed (USB/SAF: %,d", "%,d всего проиндексировано (USB/SAF: %,d");
        put(", Direct: %,d", ", напрямую: %,d");
        put(", Phone: %,d)", ", телефон: %,d)");
        put("\nLast fast scan: %.1fs", "\nПоследнее быстрое сканирование: %.1f с");
        put(" (restored %,d cached)", " (восстановлено из кэша: %,d)");
        put("0 USB backup folders ON (0 background reads \u2022 Back up now works on demand)", "0 USB-папок с резервной копией включено (0 фоновых чтений • «Резервная копия» работает по запросу)");
        put("Backup folders", "Папки с резервной копией");
        put("Backup-ready", "Готовые к резервной копии");
        put("\n%s (SHA-1): %,d / %,d (%d%%) \u2022 %s", "\n%s (SHA-1): %,d / %,d (%d%%) • %s");
        put("\n%s (SHA-1): %,d / %,d (100%% \u2022 instant replug)", "\n%s (SHA-1): %,d / %,d (100%% • мгновенное переподключение)");
        put("No authorized folders yet. Tap Grant on a detected USB drive above or \"+ Add Any Folder\".", "Пока нет разрешённых папок. Нажмите «Разрешить» на обнаруженном USB-накопителе или «+ Добавить папку».");
        put(" items", " элементов");
        put(" \u2022 %,d replug hits", " • %,d быстрых подключений");
        put("SHA-1 cache: %,d / %,d (%d%%)%s", "SHA-1 кэш: %,d / %,d (%d%%)%s");
        put("SHA-1 cache: %,d stored%s", "SHA-1 кэш: %,d сохранено%s");
        put("%s\nSAF temp cache: %.1f MB / %.0f MB (auto LRU, videos always stream)", "%s\nВременный SAF-кэш: %.1f МБ / %.0f МБ (авто LRU, видео всегда транслируются)");
        put("Cool (20)", "Медленный (20)");
        put("Balanced (35)", "Сбалансированный (35)");
        put("Fast (Max)", "Быстрый (макс.)");
        put("+ Add Any Folder", "+ Добавить папку");
        put("Rescan", "Повторное сканирование");
        put("DETECTED USB & SD DRIVES", "ОБНАРУЖЕННЫЕ USB И SD-НАКОПИТЕЛИ");
        put("AUTHORIZED FOLDERS", "РАЗРЕШЁННЫЕ ПАПКИ");
        put("SCANNER SETTINGS", "НАСТРОЙКИ СКАНЕРА");
    }

    private static void put(String en, String ru) {
        RU.put(en, ru);
    }
}
