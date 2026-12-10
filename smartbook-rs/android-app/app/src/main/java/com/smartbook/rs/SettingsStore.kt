package com.smartbook.rs

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import uniffi.smartbook_core.FfiByokConfig

/** User translation & BYOK settings persisted in Android Keystore-backed preferences. */
data class AppSettings(
    val sourceLang: String = "en",
    val targetLang: String = "uk",
    val deeplKey: String = "",
    val openaiKey: String = "",
    val openaiModel: String = "gpt-4o-mini",
    val claudeKey: String = "",
    val claudeModel: String = "claude-3-5-haiku-latest",
    val openrouterKey: String = "",
    val openrouterModel: String = "openai/gpt-4o-mini",
    val localServerUrl: String = "",
    val onboardingCompleted: Boolean = false,
)

/** Converts [AppSettings] into non-empty [FfiByokConfig] entries for Rust `SmartBookEngine`. */
fun buildFfiByokConfigs(settings: AppSettings): List<FfiByokConfig> {
    val result = mutableListOf<FfiByokConfig>()
    if (settings.deeplKey.isNotBlank()) {
        result += FfiByokConfig(
            provider = "deepl",
            apiKey = settings.deeplKey.trim(),
            model = null,
        )
    }
    if (settings.openaiKey.isNotBlank()) {
        result += FfiByokConfig(
            provider = "openai",
            apiKey = settings.openaiKey.trim(),
            model = settings.openaiModel.trim().ifEmpty { null },
        )
    }
    if (settings.claudeKey.isNotBlank()) {
        result += FfiByokConfig(
            provider = "claude",
            apiKey = settings.claudeKey.trim(),
            model = settings.claudeModel.trim().ifEmpty { null },
        )
    }
    if (settings.openrouterKey.isNotBlank()) {
        result += FfiByokConfig(
            provider = "openrouter",
            apiKey = settings.openrouterKey.trim(),
            model = settings.openrouterModel.trim().ifEmpty { null },
        )
    }
    return result
}

/** Securely stores language pair and BYOK API keys using [EncryptedSharedPreferences]. */
class SettingsStore(context: Context) {
    private val prefs: SharedPreferences = createPrefs(context.applicationContext)

    fun load(): AppSettings = AppSettings(
        sourceLang = prefs.getString(KEY_SOURCE_LANG, "en") ?: "en",
        targetLang = prefs.getString(KEY_TARGET_LANG, "uk") ?: "uk",
        deeplKey = prefs.getString(KEY_DEEPL, "") ?: "",
        openaiKey = prefs.getString(KEY_OPENAI, "") ?: "",
        openaiModel = prefs.getString(KEY_OPENAI_MODEL, "gpt-4o-mini") ?: "gpt-4o-mini",
        claudeKey = prefs.getString(KEY_CLAUDE, "") ?: "",
        claudeModel = prefs.getString(KEY_CLAUDE_MODEL, "claude-3-5-haiku-latest")
            ?: "claude-3-5-haiku-latest",
        openrouterKey = prefs.getString(KEY_OPENROUTER, "") ?: "",
        openrouterModel = prefs.getString(KEY_OPENROUTER_MODEL, "openai/gpt-4o-mini")
            ?: "openai/gpt-4o-mini",
        localServerUrl = prefs.getString(KEY_LOCAL_SERVER_URL, "") ?: "",
        onboardingCompleted = prefs.getBoolean(KEY_ONBOARDING_DONE, false),
    )

    fun save(settings: AppSettings) {
        prefs.edit()
            .putString(KEY_SOURCE_LANG, settings.sourceLang.trim().lowercase())
            .putString(KEY_TARGET_LANG, settings.targetLang.trim().lowercase())
            .putString(KEY_DEEPL, settings.deeplKey.trim())
            .putString(KEY_OPENAI, settings.openaiKey.trim())
            .putString(KEY_OPENAI_MODEL, settings.openaiModel.trim())
            .putString(KEY_CLAUDE, settings.claudeKey.trim())
            .putString(KEY_CLAUDE_MODEL, settings.claudeModel.trim())
            .putString(KEY_OPENROUTER, settings.openrouterKey.trim())
            .putString(KEY_OPENROUTER_MODEL, settings.openrouterModel.trim())
            .putString(KEY_LOCAL_SERVER_URL, settings.localServerUrl.trim())
            .putBoolean(KEY_ONBOARDING_DONE, settings.onboardingCompleted)
            .apply()
    }

    private fun createPrefs(context: Context): SharedPreferences {
        return runCatching {
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()
            EncryptedSharedPreferences.create(
                context,
                PREFS_NAME,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
            )
        }.getOrElse {
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        }
    }

    private companion object {
        const val PREFS_NAME = "smartbook_secure_settings"
        const val KEY_SOURCE_LANG = "source_lang"
        const val KEY_TARGET_LANG = "target_lang"
        const val KEY_DEEPL = "deepl_key"
        const val KEY_OPENAI = "openai_key"
        const val KEY_OPENAI_MODEL = "openai_model"
        const val KEY_CLAUDE = "claude_key"
        const val KEY_CLAUDE_MODEL = "claude_model"
        const val KEY_OPENROUTER = "openrouter_key"
        const val KEY_OPENROUTER_MODEL = "openrouter_model"
        const val KEY_LOCAL_SERVER_URL = "local_server_url"
        const val KEY_ONBOARDING_DONE = "onboarding_completed"
    }
}
