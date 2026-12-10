package com.smartbook.rs.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import uniffi.smartbook_core.FfiExplainMode
import uniffi.smartbook_core.FfiTranslationOutcome

/** Bottom sheet displaying word or sentence translation, TTS speak, copy, variants, and Save/Known actions. */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TranslationSheet(
    outcome: FfiTranslationOutcome?,
    error: String?,
    isSingleWord: Boolean,
    contextSentence: String?,
    aiExplanation: String? = null,
    onSpeakText: (String) -> Unit,
    onSaveCard: (FfiTranslationOutcome, String?) -> Unit,
    onMarkKnown: (String) -> Unit,
    onSwitchProvider: (String?) -> Unit = {},
    onExplainInContext: (FfiExplainMode) -> Unit = {},
    onTranslateSentence: (String) -> Unit = {},
    onDismiss: () -> Unit,
) {
    if (outcome == null && error == null) return
    val clipboard = LocalClipboardManager.current
    var savedLocally by remember(outcome?.sourceText) { mutableStateOf(false) }
    var activeExplainMode by remember(outcome?.sourceText) { mutableStateOf<FfiExplainMode?>(null) }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (error != null) {
                val cleanError = error.removePrefix("detail=").trim()
                Text("Translation unavailable", style = MaterialTheme.typography.titleMedium)
                Text(cleanError, color = MaterialTheme.colorScheme.error)
                Text(
                    text = "Tip: You can configure DeepL / OpenAI / Claude keys or import an offline dictionary in Settings.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SmartBookColors.GrayText,
                )
            } else if (outcome != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = { onSpeakText(outcome.sourceText) }) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Speak",
                            tint = SmartBookColors.BrandBlue,
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = outcome.sourceText,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.SemiBold,
                            style = if (isSingleWord) {
                                MaterialTheme.typography.titleLarge
                            } else {
                                MaterialTheme.typography.bodyLarge
                            },
                        )
                        outcome.transcription?.let { ipa ->
                            Text(
                                text = "[$ipa]",
                                style = MaterialTheme.typography.bodySmall,
                                color = SmartBookColors.GrayText,
                            )
                        }
                    }
                    if (isSingleWord) {
                        IconButton(
                            enabled = !savedLocally,
                            onClick = {
                                onSaveCard(outcome, contextSentence)
                                savedLocally = true
                            },
                        ) {
                            Icon(
                                imageVector = if (savedLocally) Icons.Default.Check else Icons.Default.BookmarkAdd,
                                contentDescription = "Save Card",
                                tint = SmartBookColors.BrandBlue,
                            )
                        }
                    }
                    IconButton(onClick = {
                        clipboard.setText(
                            AnnotatedString("${outcome.sourceText} — ${outcome.primaryTranslation}"),
                        )
                    }) {
                        Icon(
                            Icons.Default.ContentCopy,
                            contentDescription = "Copy translation",
                        )
                    }
                }

                HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)

                Text(
                    text = outcome.primaryTranslation,
                    style = if (isSingleWord) {
                        MaterialTheme.typography.headlineSmall
                    } else {
                        MaterialTheme.typography.titleMedium
                    },
                    color = SmartBookColors.BrandBlue,
                )

                outcome.variants.take(5).forEach { variant ->
                    val pos = variant.partOfSpeech?.let { "($it) " } ?: ""
                    Text(
                        text = "$pos${variant.translations.joinToString(", ")}",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }

                Text(
                    text = "Provider: ${outcome.providerId} • ${outcome.latencyMs}ms" +
                        if (outcome.fromCache) " (cached)" else "",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                val explainModes = listOf(
                    FfiExplainMode.EXPLANATION to "Explanation",
                    FfiExplainMode.DEFINITIONS to "Definitions",
                    FfiExplainMode.EXAMPLES to "Examples",
                    FfiExplainMode.SYNONYMS to "Synonyms",
                    FfiExplainMode.GRAMMAR to "Grammar",
                    FfiExplainMode.INITIAL_FORM to "Initial form",
                    FfiExplainMode.ETYMOLOGY to "Etymology",
                    FfiExplainMode.TRANSCRIPTION to "Transcription",
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    explainModes.forEach { (mode, label) ->
                        FilterChip(
                            selected = activeExplainMode == mode && aiExplanation != null,
                            onClick = {
                                activeExplainMode = mode
                                onExplainInContext(mode)
                            },
                            label = { Text(label) },
                        )
                    }
                }

                if (!aiExplanation.isNullOrBlank()) {
                    Surface(
                        color = SmartBookColors.LightBackground,
                        shape = RoundedCornerShape(8.dp),
                        border = androidx.compose.foundation.BorderStroke(0.5.dp, SmartBookColors.CardBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = aiExplanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(10.dp),
                        )
                    }
                }

                if (isSingleWord) {
                    Spacer(Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            enabled = !savedLocally,
                            onClick = {
                                savedLocally = true
                                onSaveCard(outcome, contextSentence)
                            },
                        ) {
                            Icon(
                                if (savedLocally) Icons.Default.CheckCircle else Icons.Default.BookmarkAdd,
                                contentDescription = null,
                                modifier = Modifier.padding(end = 6.dp),
                            )
                            Text(if (savedLocally) "Saved" else "Save Card")
                        }
                        OutlinedButton(onClick = { onMarkKnown(outcome.sourceText) }) {
                            Text("Mark Known")
                        }
                    }
                    if (!contextSentence.isNullOrBlank()) {
                        TextButton(
                            onClick = { onTranslateSentence(contextSentence) },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text("Translate Full Context", color = SmartBookColors.BrandBlue)
                        }
                    }
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)
            Text(
                text = "Translators",
                style = MaterialTheme.typography.labelMedium,
                color = SmartBookColors.GrayText,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                val providers = listOf(
                    "google_direct" to "Google",
                    "lingva_direct" to "Google Dict",
                    "mymemory_direct" to "MyMemory",
                    "reverso_direct" to "Reverso",
                    "deepl_byok" to "DeepL",
                    "openai_byok" to "OpenAI",
                    "claude_byok" to "Claude",
                    "openrouter_byok" to "OpenRouter",
                    "offline_dict" to "Offline",
                )
                providers.forEach { (id, label) ->
                    FilterChip(
                        selected = outcome?.providerId == id,
                        onClick = { onSwitchProvider(id) },
                        label = { Text(label) },
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
