package com.smartbook.rs

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uniffi.smartbook_core.FfiTranslationOutcome

/**
 * Handles Android `ACTION_PROCESS_TEXT` ("Translate in SmartBook") from any external app,
 * mirroring SmartBook's `ContextMenuActivity`.
 */
class ContextTranslateActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val selectedText = intent?.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString()?.trim()
            .orEmpty()
        val settings = SettingsStore(this).load()
        val engine = EngineProvider.get(this)

        setContent {
            MaterialTheme {
                val scope = rememberCoroutineScope()
                var loading by remember { mutableStateOf(true) }
                var outcome by remember { mutableStateOf<FfiTranslationOutcome?>(null) }
                var error by remember { mutableStateOf<String?>(null) }
                var saved by remember { mutableStateOf(false) }

                LaunchedEffect(selectedText) {
                    if (selectedText.isBlank()) {
                        error = "No text selected."
                        loading = false
                        return@LaunchedEffect
                    }
                    withContext(Dispatchers.IO) {
                        runCatching {
                            engine.translateText(
                                text = selectedText,
                                sourceLang = settings.sourceLang,
                                targetLang = settings.targetLang,
                                contextSentence = null,
                                bookId = null,
                                isSingleWord = !selectedText.contains(Regex("\\s")),
                            )
                        }.onSuccess { res ->
                            outcome = res
                        }.onFailure { err ->
                            error = err.message ?: "Translation failed"
                        }
                        loading = false
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text("SmartBook Translate", style = MaterialTheme.typography.titleMedium)
                        Text(selectedText, style = MaterialTheme.typography.titleLarge)

                        if (loading) {
                            CircularProgressIndicator()
                        } else if (error != null) {
                            Text(error!!, color = MaterialTheme.colorScheme.error)
                        } else if (outcome != null) {
                            val res = outcome!!
                            res.transcription?.let { ipa ->
                                Text("[$ipa]", style = MaterialTheme.typography.bodySmall)
                            }
                            Text(
                                res.primaryTranslation,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            res.variants.take(3).forEach { variant ->
                                val pos = variant.partOfSpeech?.let { "($it) " } ?: ""
                                Text("$pos${variant.translations.joinToString(", ")}")
                            }
                            Spacer(Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Button(
                                    enabled = !saved,
                                    onClick = {
                                        scope.launch(Dispatchers.IO) {
                                            engine.saveWordCard(
                                                word = res.sourceText,
                                                translation = res.primaryTranslation,
                                                transcription = res.transcription,
                                                contextSentence = null,
                                                sourceLang = settings.sourceLang,
                                                targetLang = settings.targetLang,
                                                bookId = null,
                                            )
                                            withContext(Dispatchers.Main) { saved = true }
                                        }
                                    },
                                ) {
                                    Text(if (saved) "Saved" else "Save Card")
                                }
                                OutlinedButton(onClick = { finish() }) {
                                    Text("Close")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
