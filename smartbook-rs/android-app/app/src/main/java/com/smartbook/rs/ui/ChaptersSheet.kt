package com.smartbook.rs.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import uniffi.smartbook_core.FfiChapterConfig
import uniffi.smartbook_core.FfiReadingStats

/** SmartBook Chapters & Book Statistics bottom sheet matching activity_chapters.xml & dialog_book_statistics.xml. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChaptersSheet(
    bookTitle: String,
    chapters: List<FfiChapterConfig>,
    activeChapterPath: String,
    bookStats: FfiReadingStats?,
    onSelectChapter: (String) -> Unit,
    onOpenVocabularyStats: () -> Unit,
    onDismiss: () -> Unit,
) {
    var query by remember { mutableStateOf("") }
    var showBookStats by remember { mutableStateOf(false) }

    val totalBookWords = remember(chapters) {
        chapters.sumOf { it.wordsCount.toLong() }.coerceAtLeast(1L)
    }
    val activeIdx = remember(chapters, activeChapterPath) {
        chapters.indexOfFirst { it.path == activeChapterPath }.coerceAtLeast(0)
    }
    val completionPct = remember(chapters, activeIdx) {
        if (chapters.isEmpty()) 0 else (((activeIdx + 1).toFloat() / chapters.size) * 100f).toInt()
    }
    val filtered = remember(chapters, query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) chapters else chapters.filter { it.title.lowercase().contains(q) }
    }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Chapters (${chapters.size})",
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = bookTitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = SmartBookColors.GrayText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                TextButton(onClick = { showBookStats = !showBookStats }) {
                    Text(if (showBookStats) "Chapters" else "Statistics")
                }
            }

            if (showBookStats) {
                BookStatisticsCard(
                    totalWords = totalBookWords,
                    chaptersCount = chapters.size,
                    completionPct = completionPct,
                    bookStats = bookStats,
                    onOpenVocabularyStats = {
                        onDismiss()
                        onOpenVocabularyStats()
                    },
                )
            } else {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Filter chapters...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 360.dp),
                ) {
                    itemsIndexed(filtered, key = { _, item -> item.path }) { idx, item ->
                        val isCurrent = item.path == activeChapterPath
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectChapter(item.path) }
                                .padding(vertical = 10.dp, horizontal = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "${idx + 1}.",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isCurrent) SmartBookColors.BrandBlue else SmartBookColors.GrayText,
                                modifier = Modifier.padding(end = 10.dp),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = if (isCurrent) FontWeight.SemiBold else FontWeight.Normal,
                                    color = if (isCurrent) SmartBookColors.BrandBlue else MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "${item.wordsCount} words",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SmartBookColors.GrayText,
                                )
                            }
                            if (isCurrent) {
                                Icon(
                                    Icons.Default.CheckCircle,
                                    contentDescription = "Current chapter",
                                    tint = SmartBookColors.BrandBlue,
                                )
                            }
                        }
                        HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)
                    }
                }
            }

            // Floating footer pill mirroring @id/chapters_footer in activity_chapters.xml
            Surface(
                onClick = { showBookStats = !showBookStats },
                shape = RoundedCornerShape(8.dp),
                color = SmartBookColors.LightBackground,
                border = BorderStroke(0.8.dp, SmartBookColors.CardBorder),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            Icons.Default.BarChart,
                            contentDescription = "Book Statistics",
                            tint = SmartBookColors.BrandBlue,
                        )
                        Text(
                            text = formatReadingDuration(bookStats?.totalSeconds?.toLong() ?: 0L),
                            style = MaterialTheme.typography.bodyMedium,
                            color = SmartBookColors.BrandBlue,
                            fontWeight = FontWeight.Medium,
                        )
                    }
                    Text(
                        text = "$completionPct%",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SmartBookColors.BrandBlue,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun BookStatisticsCard(
    totalWords: Long,
    chaptersCount: Int,
    completionPct: Int,
    bookStats: FfiReadingStats?,
    onOpenVocabularyStats: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(0.5.dp, SmartBookColors.CardBorder),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Book Statistics", style = MaterialTheme.typography.titleMedium)
            StatLine("Total words", totalWords.toString())
            StatLine("Chapters", chaptersCount.toString())
            StatLine("Progress", "$completionPct%")
            StatLine("Words read", (bookStats?.wordsRead ?: 0u).toString())
            StatLine("Translation lookups", (bookStats?.translationClicks ?: 0u).toString())
            StatLine("Reading time", formatReadingDuration(bookStats?.totalSeconds?.toLong() ?: 0L))
            Spacer(Modifier.height(4.dp))
            OutlinedButton(
                onClick = onOpenVocabularyStats,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Word Statistics", color = SmartBookColors.BrandBlue)
            }
        }
    }
}

@Composable
private fun StatLine(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = SmartBookColors.GrayText)
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
    }
}
