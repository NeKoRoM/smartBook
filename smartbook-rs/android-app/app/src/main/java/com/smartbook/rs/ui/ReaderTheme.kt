package com.smartbook.rs.ui

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/** Reading color themes matching SmartBook's classic paper/sepia/night/AMOLED modes. */
enum class ReaderThemeMode(
    val label: String,
    val background: Color,
    val surface: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val learningWord: Color,
    val accent: Color,
) {
    LIGHT(
        label = "Light",
        background = Color(0xFFFAFAFA),
        surface = Color(0xFFFFFFFF),
        textPrimary = Color(0xFF1C1B1F),
        textSecondary = Color(0xFF5A5A60),
        learningWord = Color(0xFFD84315),
        accent = Color(0xFF1565C0),
    ),
    SEPIA(
        label = "Sepia",
        background = Color(0xFFF4ECD8),
        surface = Color(0xFFEDE1C5),
        textPrimary = Color(0xFF3E2F1C),
        textSecondary = Color(0xFF6B5740),
        learningWord = Color(0xFFB7410E),
        accent = Color(0xFF8D5524),
    ),
    DARK(
        label = "Dark",
        background = Color(0xFF1A1C1E),
        surface = Color(0xFF25282C),
        textPrimary = Color(0xFFE2E2E6),
        textSecondary = Color(0xFFA0A4AA),
        learningWord = Color(0xFFFFB74D),
        accent = Color(0xFF82B1FF),
    ),
    AMOLED(
        label = "AMOLED",
        background = Color(0xFF000000),
        surface = Color(0xFF121212),
        textPrimary = Color(0xFFDCDCDC),
        textSecondary = Color(0xFF8C8C8C),
        learningWord = Color(0xFFFFB74D),
        accent = Color(0xFF64B5F6),
    ),
}

/** Font family options for reader typography. */
enum class ReaderFontFamily(val label: String, val composeFont: FontFamily) {
    SERIF("Serif", FontFamily.Serif),
    SANS("Sans", FontFamily.SansSerif),
    MONO("Mono", FontFamily.Monospace),
}

/** Persistent user preferences for the reader screen. */
data class ReaderPreferences(
    val theme: ReaderThemeMode = ReaderThemeMode.SEPIA,
    val fontFamily: ReaderFontFamily = ReaderFontFamily.SERIF,
    val fontSizeSp: Float = 18f,
    val lineHeightMultiplier: Float = 1.45f,
    val isPageMode: Boolean = false,
    val ttsSpeechRate: Float = 1.0f,
    val bionicReading: Boolean = false,
)

/** SharedPreferences persistence for [ReaderPreferences]. */
object ReaderPreferencesStore {
    private const val PREFS_NAME = "smartbook_reader_prefs"
    private const val KEY_THEME = "theme"
    private const val KEY_FONT = "font"
    private const val KEY_FONT_SIZE = "font_size"
    private const val KEY_LINE_HEIGHT = "line_height"
    private const val KEY_PAGE_MODE = "page_mode"
    private const val KEY_TTS_RATE = "tts_rate"
    private const val KEY_BIONIC = "bionic_reading"

    fun load(context: Context): ReaderPreferences {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val theme = runCatching {
            ReaderThemeMode.valueOf(prefs.getString(KEY_THEME, ReaderThemeMode.SEPIA.name)!!)
        }.getOrDefault(ReaderThemeMode.SEPIA)
        val font = runCatching {
            ReaderFontFamily.valueOf(prefs.getString(KEY_FONT, ReaderFontFamily.SERIF.name)!!)
        }.getOrDefault(ReaderFontFamily.SERIF)
        return ReaderPreferences(
            theme = theme,
            fontFamily = font,
            fontSizeSp = prefs.getFloat(KEY_FONT_SIZE, 18f).coerceIn(13f, 30f),
            lineHeightMultiplier = prefs.getFloat(KEY_LINE_HEIGHT, 1.45f).coerceIn(1.2f, 1.9f),
            isPageMode = prefs.getBoolean(KEY_PAGE_MODE, false),
            ttsSpeechRate = prefs.getFloat(KEY_TTS_RATE, 1.0f).coerceIn(0.6f, 1.8f),
            bionicReading = prefs.getBoolean(KEY_BIONIC, false),
        )
    }

    fun save(context: Context, value: ReaderPreferences) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_THEME, value.theme.name)
            .putString(KEY_FONT, value.fontFamily.name)
            .putFloat(KEY_FONT_SIZE, value.fontSizeSp)
            .putFloat(KEY_LINE_HEIGHT, value.lineHeightMultiplier)
            .putBoolean(KEY_PAGE_MODE, value.isPageMode)
            .putFloat(KEY_TTS_RATE, value.ttsSpeechRate)
            .putBoolean(KEY_BIONIC, value.bionicReading)
            .apply()
    }
}
