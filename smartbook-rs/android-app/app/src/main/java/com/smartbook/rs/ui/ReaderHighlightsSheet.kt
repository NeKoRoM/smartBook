package com.smartbook.rs.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import uniffi.smartbook_core.FfiEmphasisSpan

/** Bookmarks & highlights overview sheet matching SmartBook's BookmarksActivity. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderHighlightsSheet(
    highlights: List<FfiEmphasisSpan>,
    onSelectHighlight: (chapterPath: String, paragraphIndex: UInt) -> Unit,
    onDeleteHighlight: (Long) -> Unit,
    onDismiss: () -> Unit,
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                "Highlights & Notes (${highlights.size})",
                style = MaterialTheme.typography.titleLarge,
            )

            if (highlights.isEmpty()) {
                Text(
                    "No highlights yet. Tap the translate icon next to any paragraph to highlight it.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 360.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(highlights, key = { it.id }) { emp ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectHighlight(emp.chapterPath, emp.paragraphIndex) },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(14.dp)
                                    .clip(CircleShape)
                                    .background(parseHighlightColor(emp.colorHex)),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Chapter ${emp.chapterPath} · Paragraph #${emp.paragraphIndex + 1u}",
                                    style = MaterialTheme.typography.titleSmall,
                                )
                                emp.note?.let { note ->
                                    if (note.isNotBlank()) {
                                        Text(note, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                            IconButton(onClick = { onDeleteHighlight(emp.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete highlight")
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}
