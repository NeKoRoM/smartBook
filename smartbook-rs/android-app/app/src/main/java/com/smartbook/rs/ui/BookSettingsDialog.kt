package com.smartbook.rs.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import uniffi.smartbook_core.FfiBookMeta

/** Book settings dialog mirroring SmartBook's BookSettingsActivity (title, langs, parallel, export). */
@Composable
fun BookSettingsDialog(
    book: FfiBookMeta,
    onSave: (title: String, sourceLang: String, targetLang: String, isParallel: Boolean) -> Unit,
    onExportSb: () -> Unit,
    onDismiss: () -> Unit,
) {
    var title by remember(book.id) { mutableStateOf(book.title) }
    var sourceLang by remember(book.id) { mutableStateOf(book.sourceLang) }
    var targetLang by remember(book.id) { mutableStateOf(book.targetLang) }
    var isParallel by remember(book.id) { mutableStateOf(book.isParallel) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Book Settings") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = sourceLang,
                        onValueChange = { sourceLang = it },
                        label = { Text("From") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                    )
                    OutlinedTextField(
                        value = targetLang,
                        onValueChange = { targetLang = it },
                        label = { Text("To") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Parallel mode")
                    Switch(checked = isParallel, onCheckedChange = { isParallel = it })
                }
                OutlinedButton(
                    onClick = {
                        onDismiss()
                        onExportSb()
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Export as .sb parallel book")
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() && sourceLang.isNotBlank() && targetLang.isNotBlank(),
                onClick = {
                    onSave(
                        title.trim(),
                        sourceLang.trim().lowercase(),
                        targetLang.trim().lowercase(),
                        isParallel,
                    )
                    onDismiss()
                },
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}
