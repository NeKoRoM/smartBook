package com.smartbook.rs.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import uniffi.smartbook_core.FfiTranslationOutcome
import uniffi.smartbook_core.FfiWordCard

/** Word creation/editing bottom sheet mirroring activity_word.xml & dialog_translation_with_context.xml. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordEditingSheet(
    existingCard: FfiWordCard?,
    onAutoTranslate: suspend (String) -> FfiTranslationOutcome?,
    onSpeakText: (String) -> Unit,
    onSave: (word: String, translation: String, transcription: String?, contextSentence: String?) -> Unit,
    onDelete: ((Long) -> Unit)? = null,
    onDismiss: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    var word by remember(existingCard?.id) { mutableStateOf(existingCard?.word ?: "") }
    var translation by remember(existingCard?.id) { mutableStateOf(existingCard?.translation ?: "") }
    var transcription by remember(existingCard?.id) { mutableStateOf(existingCard?.transcription ?: "") }
    var contextSentence by remember(existingCard?.id) { mutableStateOf(existingCard?.contextSentence ?: "") }
    var isTranslating by remember { mutableStateOf(false) }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = if (existingCard == null) "Add Word" else "Edit Word",
                style = MaterialTheme.typography.titleLarge,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                IconButton(
                    enabled = word.isNotBlank(),
                    onClick = { onSpeakText(word.trim()) },
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Speak word",
                        tint = SmartBookColors.BrandBlue,
                    )
                }
                OutlinedTextField(
                    value = word,
                    onValueChange = { word = it },
                    label = { Text("Word or phrase") },
                    singleLine = true,
                    enabled = existingCard == null,
                    modifier = Modifier.weight(1f),
                )
                Button(
                    enabled = word.isNotBlank() && !isTranslating,
                    onClick = {
                        isTranslating = true
                        scope.launch {
                            val out = onAutoTranslate(word.trim())
                            if (out != null) {
                                translation = out.primaryTranslation
                                if (!out.transcription.isNullOrBlank()) {
                                    transcription = out.transcription ?: ""
                                }
                            }
                            isTranslating = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SmartBookColors.BrandBlue),
                ) {
                    Text(if (isTranslating) "..." else "Translate")
                }
            }

            HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)

            OutlinedTextField(
                value = translation,
                onValueChange = { translation = it },
                label = { Text("Translation") },
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = transcription,
                onValueChange = { transcription = it },
                label = { Text("Transcription (optional)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = contextSentence,
                onValueChange = { contextSentence = it },
                label = { Text("Context sentence (optional)") },
                maxLines = 4,
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (existingCard != null && onDelete != null) {
                    OutlinedButton(
                        onClick = {
                            onDelete(existingCard.id)
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("Delete")
                    }
                }
                Button(
                    enabled = word.isNotBlank() && translation.isNotBlank(),
                    onClick = {
                        onSave(
                            word.trim(),
                            translation.trim(),
                            transcription.trim().ifEmpty { null },
                            contextSentence.trim().ifEmpty { null },
                        )
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SmartBookColors.BrandBlue),
                    modifier = Modifier.weight(1f),
                ) {
                    Text("Save")
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
