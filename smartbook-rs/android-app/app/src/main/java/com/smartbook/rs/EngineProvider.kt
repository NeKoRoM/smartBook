package com.smartbook.rs

import android.content.Context
import uniffi.smartbook_core.SmartBookEngine
import java.io.File

/** Singleton holder for the Rust-backed [SmartBookEngine] reading [SettingsStore] securely. */
object EngineProvider {
    @Volatile
    private var instance: SmartBookEngine? = null

    fun get(context: Context): SmartBookEngine {
        return instance ?: synchronized(this) {
            instance ?: create(context.applicationContext).also { instance = it }
        }
    }

    fun reload(context: Context): SmartBookEngine {
        return synchronized(this) {
            instance?.close()
            create(context.applicationContext).also { instance = it }
        }
    }

    private fun create(context: Context): SmartBookEngine {
        val dbFile = File(context.filesDir, "smartbook.db")
        val settings = SettingsStore(context).load()
        val byokConfigs = buildFfiByokConfigs(settings)
        val baseUrl = settings.localServerUrl.trim().ifEmpty { null }
        val engine = SmartBookEngine.openWithBaseUrl(dbFile.absolutePath, byokConfigs, baseUrl)
        runCatching {
            if (engine.countOfflineDictionaryEntries("en", "uk") == 0uL) {
                engine.importOfflineDictionaryBytes(
                    "starter_en_uk.tsv",
                    STARTER_EN_UK_TSV.toByteArray(Charsets.UTF_8),
                    "en",
                    "uk",
                )
            }
        }
        return engine
    }
}

private val STARTER_EN_UK_TSV = """
    starlight	зоряне світло	ˈstɑːrlaɪt	noun
    illuminated	освітило	ɪˈluːmɪneɪtɪd	verb
    quiet	тихий	ˈkwaɪət	adjective
    harbor	гавань	ˈhɑːrbər	noun
    distant	далекий	ˈdɪstənt	adjective
    beacon	маяк	ˈbiːkən	noun
    guided	вів	ˈɡaɪdɪd	verb
    ship	корабель	ʃɪp	noun
    home	додому	hoʊm	adverb
    mist	туман	mɪst	noun
    sailors	моряки	ˈseɪlərz	noun
    gathered	зібралися	ˈɡæðərd	verb
    stone	кам'яний	stoʊn	noun
    pier	причал	pɪr	noun
    stories	історії	ˈstɔːriz	noun
    rain	дощ	reɪn	noun
    tapped	стукав	tæpt	verb
    softly	тихо	ˈsɔːftli	adverb
    window	вікно	ˈwɪndoʊ	noun
    notebook	нотатник	ˈnoʊtbʊk	noun
    unfamiliar	незнайомий	ˌʌnfəˈmɪliər	adjective
    phrase	фраза	freɪz	noun
    warm	теплий	wɔːrm	adjective
    aroma	аромат	əˈroʊmə	noun
    rabbit	кролик	ˈræbɪt	noun
    watch	годинник	wɑːtʃ	noun
    pocket	кишеня	ˈpɑːkɪt	noun
""".trimIndent()
