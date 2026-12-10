package com.smartbook.rs.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject

/** Builds a SmartBook `.sb` JSON payload from line/paragraph-aligned original and translated text. */
internal fun buildParallelSbJson(
    title: String,
    author: String,
    sourceLang: String,
    targetLang: String,
    chapterTitle: String,
    originalText: String,
    translatedText: String,
): ByteArray {
    val origLines = originalText
        .split(Regex("\\r?\\n"))
        .map { it.trim() }
        .filter { it.isNotEmpty() }
    val transLines = translatedText
        .split(Regex("\\r?\\n"))
        .map { it.trim() }
        .filter { it.isNotEmpty() }

    val paragraphs = JSONArray()
    origLines.forEachIndexed { idx, line ->
        val obj = JSONObject()
        obj.put("en", line)
        val tr = transLines.getOrNull(idx)
        if (!tr.isNullOrBlank()) {
            obj.put("ru", tr)
        }
        paragraphs.put(obj)
    }

    val chapter = JSONObject()
    chapter.put("chapterName", chapterTitle.ifBlank { "Chapter 1" })
    chapter.put("paragraphs", paragraphs)

    val root = JSONObject()
    root.put("name", title.ifBlank { "Custom Parallel Book" })
    root.put("author", author.ifBlank { "SmartBook Parallator" })
    root.put("direction", "${sourceLang.trim().lowercase()}-${targetLang.trim().lowercase()}")
    root.put("chapters", JSONArray().put(chapter))
    return root.toString().toByteArray(Charsets.UTF_8)
}

/** Parallel book builder sheet mirroring activity_parallator.xml. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParallatorSheet(
    defaultSourceLang: String,
    defaultTargetLang: String,
    onCreateBook: (filename: String, sbBytes: ByteArray, sourceLang: String, targetLang: String) -> Unit,
    onDismiss: () -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var sourceLang by remember { mutableStateOf(defaultSourceLang) }
    var targetLang by remember { mutableStateOf(defaultTargetLang) }
    var chapterTitle by remember { mutableStateOf("Chapter 1") }
    var originalText by remember { mutableStateOf("") }
    var translatedText by remember { mutableStateOf("") }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("Create Parallel Book", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "Paste original paragraphs and line-aligned translations below to create a parallel SmartBook.",
                style = MaterialTheme.typography.bodySmall,
                color = SmartBookColors.GrayText,
            )

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Book title") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = author,
                    onValueChange = { author = it },
                    label = { Text("Author") },
                    singleLine = true,
                    modifier = Modifier.weight(1.4f),
                )
                OutlinedTextField(
                    value = sourceLang,
                    onValueChange = { sourceLang = it },
                    label = { Text("From") },
                    singleLine = true,
                    modifier = Modifier.weight(0.6f),
                )
                OutlinedTextField(
                    value = targetLang,
                    onValueChange = { targetLang = it },
                    label = { Text("To") },
                    singleLine = true,
                    modifier = Modifier.weight(0.6f),
                )
            }
            OutlinedTextField(
                value = chapterTitle,
                onValueChange = { chapterTitle = it },
                label = { Text("Chapter title") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = originalText,
                onValueChange = { originalText = it },
                label = { Text("Original text (one paragraph per line)") },
                minLines = 3,
                maxLines = 6,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = translatedText,
                onValueChange = { translatedText = it },
                label = { Text("Parallel translation (optional, line-aligned)") },
                minLines = 3,
                maxLines = 6,
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                enabled = title.isNotBlank() && originalText.isNotBlank(),
                onClick = {
                    val safeSlug = title.trim().lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
                        .ifEmpty { "custom_parallel" }
                    val bytes = buildParallelSbJson(
                        title = title.trim(),
                        author = author.trim(),
                        sourceLang = sourceLang,
                        targetLang = targetLang,
                        chapterTitle = chapterTitle.trim(),
                        originalText = originalText,
                        translatedText = translatedText,
                    )
                    onCreateBook(
                        "$safeSlug.sb",
                        bytes,
                        sourceLang.trim().lowercase().ifEmpty { "en" },
                        targetLang.trim().lowercase().ifEmpty { "uk" },
                    )
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = SmartBookColors.BrandBlue),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Save & Open Book")
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
