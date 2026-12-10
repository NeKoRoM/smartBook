package com.smartbook.rs.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.smartbook.rs.AppSettings
import uniffi.smartbook_core.FfiProviderLatency

private val SUPPORTED_LANGS = listOf("en", "uk", "de", "fr", "es", "it", "pl", "pt")

/** Settings screen for language pair, encrypted BYOK keys, provider latency, and offline dictionaries. */
@Composable
fun SettingsScreen(
    initialSettings: AppSettings,
    offlineDictCount: Long,
    providerStatuses: List<FfiProviderLatency>,
    statusMessage: String?,
    onSaveSettings: (AppSettings) -> Unit,
    onImportOfflineDict: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var draft by remember(initialSettings) { mutableStateOf(initialSettings) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Translation & Dictionary Settings", style = MaterialTheme.typography.titleLarge)

        statusMessage?.let { msg ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = msg,
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Default Language Pair", style = MaterialTheme.typography.titleMedium)
                Text("Source language (book language):", style = MaterialTheme.typography.labelMedium)
                LangChipRow(
                    selected = draft.sourceLang,
                    onSelect = { draft = draft.copy(sourceLang = it) },
                )
                Text("Target language (translation):", style = MaterialTheme.typography.labelMedium)
                LangChipRow(
                    selected = draft.targetLang,
                    onSelect = { draft = draft.copy(targetLang = it) },
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("Offline Dictionary", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Entries for ${draft.sourceLang} -> ${draft.targetLang}: $offlineDictCount",
                    style = MaterialTheme.typography.bodyMedium,
                )
                OutlinedButton(onClick = onImportOfflineDict) {
                    Text("Import Offline Dictionary (TSV / JSON)")
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("BYOK Providers (Encrypted Keystore)", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = draft.deeplKey,
                    onValueChange = { draft = draft.copy(deeplKey = it) },
                    label = { Text("DeepL API Key") },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = draft.openaiKey,
                    onValueChange = { draft = draft.copy(openaiKey = it) },
                    label = { Text("OpenAI API Key") },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = draft.openaiModel,
                    onValueChange = { draft = draft.copy(openaiModel = it) },
                    label = { Text("OpenAI Model") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = draft.claudeKey,
                    onValueChange = { draft = draft.copy(claudeKey = it) },
                    label = { Text("Claude API Key") },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = draft.claudeModel,
                    onValueChange = { draft = draft.copy(claudeModel = it) },
                    label = { Text("Claude Model") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = draft.openrouterKey,
                    onValueChange = { draft = draft.copy(openrouterKey = it) },
                    label = { Text("OpenRouter API Key") },
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = draft.openrouterModel,
                    onValueChange = { draft = draft.copy(openrouterModel = it) },
                    label = { Text("OpenRouter Model") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = draft.localServerUrl,
                    onValueChange = { draft = draft.copy(localServerUrl = it) },
                    label = { Text("Local Test Server URL (optional)") },
                    placeholder = { Text("http://10.0.2.2:8080") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = draft.localServerUrl == "http://10.0.2.2:8080",
                        onClick = {
                            val next = if (draft.localServerUrl == "http://10.0.2.2:8080") "" else "http://10.0.2.2:8080"
                            draft = draft.copy(localServerUrl = next)
                        },
                        label = { Text("Use Emulator Server (10.0.2.2:8080)") },
                    )
                }
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = { onSaveSettings(draft) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Save & Apply Settings")
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text("Active Translation Pipeline", style = MaterialTheme.typography.titleMedium)
                providerStatuses.forEach { st ->
                    Text(
                        "${st.providerId}: avg ${st.avgMs} ms | failures: ${st.failureCount}",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
    }
}

@Composable
private fun LangChipRow(
    selected: String,
    onSelect: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        SUPPORTED_LANGS.forEach { lang ->
            FilterChip(
                selected = selected.equals(lang, ignoreCase = true),
                onClick = { onSelect(lang) },
                label = { Text(lang.uppercase()) },
            )
        }
    }
}
