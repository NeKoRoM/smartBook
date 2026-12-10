package com.smartbook.rs.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import uniffi.smartbook_core.FfiBookMeta
import uniffi.smartbook_core.FfiCardExportFormat
import uniffi.smartbook_core.FfiGlobalReadingStats
import uniffi.smartbook_core.FfiKnownWord
import uniffi.smartbook_core.FfiReadingStats
import uniffi.smartbook_core.FfiTranslationOutcome
import uniffi.smartbook_core.FfiWordCard
import uniffi.smartbook_core.FfiWordStatus

/** Formats elapsed reading seconds into a compact human-readable duration. */
internal fun formatReadingDuration(totalSeconds: Long): String {
    val clamped = totalSeconds.coerceAtLeast(0)
    val hours = clamped / 3600
    val minutes = (clamped % 3600) / 60
    val seconds = clamped % 60
    return when {
        hours > 0 -> "${hours}h ${minutes}m"
        minutes > 0 -> "${minutes}m ${seconds}s"
        else -> "${seconds}s"
    }
}

/** Dictionary screen with Saved Cards, SRS Flashcard Review, Known Words, Stats, and CSV/Anki export. */
@Composable
fun DictionaryScreen(
    cards: List<FfiWordCard>,
    dueCards: List<FfiWordCard>,
    knownWords: List<FfiKnownWord>,
    globalStats: FfiGlobalReadingStats?,
    bookStats: List<FfiReadingStats>,
    books: List<FfiBookMeta>,
    exportedPreview: String?,
    onDeleteCard: (Long) -> Unit,
    onReviewCard: (cardId: Long, remembered: Boolean) -> Unit,
    onSetWordStatus: (word: String, lang: String, status: FfiWordStatus) -> Unit,
    onExportCards: (FfiCardExportFormat) -> Unit,
    onDismissExport: () -> Unit,
    onSpeakText: (String) -> Unit = {},
    onAutoTranslateWord: suspend (String) -> FfiTranslationOutcome? = { null },
    onSaveNewCard: (word: String, translation: String, transcription: String?, contextSentence: String?) -> Unit = { _, _, _, _ -> },
    onUpdateCard: (cardId: Long, translation: String, transcription: String?, contextSentence: String?) -> Unit = { _, _, _, _ -> },
    modifier: Modifier = Modifier,
) {
    var tab by remember { mutableIntStateOf(0) }
    var showAddCard by remember { mutableStateOf(false) }
    var editingCard by remember { mutableStateOf<FfiWordCard?>(null) }

    Column(modifier = modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = tab) {
            Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Cards (${cards.size})") })
            Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Review (${dueCards.size})") })
            Tab(selected = tab == 2, onClick = { tab = 2 }, text = { Text("Known (${knownWords.size})") })
            Tab(selected = tab == 3, onClick = { tab = 3 }, text = { Text("Stats") })
        }

        when (tab) {
            0 -> CardsListTab(
                cards = cards,
                onDeleteCard = onDeleteCard,
                onExportCards = onExportCards,
                onSpeakText = onSpeakText,
                onEditCard = { editingCard = it },
                onAddCardClick = { showAddCard = true },
            )
            1 -> FlashcardReviewTab(dueCards, onReviewCard, onSpeakText)
            2 -> KnownWordsTab(knownWords, onSetWordStatus)
            else -> StatsTab(globalStats = globalStats, bookStats = bookStats, books = books)
        }
    }

    if (showAddCard || editingCard != null) {
        WordEditingSheet(
            existingCard = editingCard,
            onAutoTranslate = onAutoTranslateWord,
            onSpeakText = onSpeakText,
            onSave = { word, translation, transcription, contextSentence ->
                val existing = editingCard
                if (existing == null) {
                    onSaveNewCard(word, translation, transcription, contextSentence)
                } else {
                    onUpdateCard(existing.id, translation, transcription, contextSentence)
                }
            },
            onDelete = { id -> onDeleteCard(id) },
            onDismiss = {
                showAddCard = false
                editingCard = null
            },
        )
    }

    if (exportedPreview != null) {
        AlertDialog(
            onDismissRequest = onDismissExport,
            title = { Text("Exported Cards") },
            text = { Text(exportedPreview.take(1200)) },
            confirmButton = {
                TextButton(onClick = onDismissExport) { Text("Close") }
            },
        )
    }
}

@Composable
private fun CardsListTab(
    cards: List<FfiWordCard>,
    onDeleteCard: (Long) -> Unit,
    onExportCards: (FfiCardExportFormat) -> Unit,
    onSpeakText: (String) -> Unit,
    onEditCard: (FfiWordCard) -> Unit,
    onAddCardClick: () -> Unit,
) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(cards, query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) cards
        else cards.filter {
            it.word.lowercase().contains(q) || it.translation.lowercase().contains(q)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedButton(onClick = { onExportCards(FfiCardExportFormat.CSV) }) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Text(" CSV")
                }
                OutlinedButton(onClick = { onExportCards(FfiCardExportFormat.ANKI_TSV) }) {
                    Text("Anki")
                }
                OutlinedButton(onClick = { onExportCards(FfiCardExportFormat.TXT) }) {
                    Text("TXT")
                }
                Spacer(Modifier.weight(1f))
                Surface(
                    color = SmartBookColors.BrandBlue,
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Text(
                        text = "${cards.size}",
                        color = Color.White,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }
            Spacer(Modifier.height(8.dp))

            if (cards.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Dictionary is empty", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    Text("Tap any word while reading or press + to add a word.")
                }
            } else {
                androidx.compose.material3.OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Filter cards...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                )

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(filtered, key = { it.id }) { card ->
                        // Mirrors item_word.xml: [Lang] [word / transcription] | [translation] + actions
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onEditCard(card) }
                                .padding(horizontal = 4.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = card.sourceLang.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = SmartBookColors.GrayText,
                                modifier = Modifier.padding(end = 10.dp),
                            )
                            Column(modifier = Modifier.weight(1.1f)) {
                                Text(
                                    text = card.word,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium,
                                )
                                card.transcription?.let { ipa ->
                                    Text(
                                        text = "[$ipa]",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SmartBookColors.GrayText,
                                    )
                                }
                            }
                            Text(
                                text = card.translation,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.weight(1.0f).padding(horizontal = 6.dp),
                            )
                            IconButton(onClick = { onSpeakText(card.word) }) {
                                Icon(
                                    Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Speak word",
                                    tint = SmartBookColors.BrandBlue,
                                )
                            }
                            IconButton(onClick = { onDeleteCard(card.id) }) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Delete card",
                                    tint = SmartBookColors.GrayText,
                                )
                            }
                        }
                        HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onAddCardClick,
            containerColor = SmartBookColors.BrandBlue,
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Word")
        }
    }
}

@Composable
private fun FlashcardReviewTab(
    dueCards: List<FfiWordCard>,
    onReviewCard: (Long, Boolean) -> Unit,
    onSpeakText: (String) -> Unit,
) {
    val current = dueCards.firstOrNull()
    var revealed by remember(current?.id) { mutableStateOf(false) }

    if (current == null) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("All caught up!", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            Text("No cards due for SRS review right now.")
        }
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "${dueCards.size} due for review",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(10.dp))
        Card(
            modifier = Modifier.fillMaxWidth().clickable { revealed = !revealed },
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(current.word, style = MaterialTheme.typography.headlineMedium)
                    IconButton(onClick = { onSpeakText(current.word) }) {
                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Speak word")
                    }
                }
                current.transcription?.let { Text("[$it]", style = MaterialTheme.typography.bodyMedium) }
                if (revealed) {
                    Text(
                        current.translation,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    current.contextSentence?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
                } else {
                    Text("Tap card to reveal translation", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { onReviewCard(current.id, false) }) {
                Text("Forgot")
            }
            Button(onClick = { onReviewCard(current.id, true) }) {
                Text("Remembered")
            }
        }
    }
}

@Composable
private fun KnownWordsTab(
    knownWords: List<FfiKnownWord>,
    onSetWordStatus: (String, String, FfiWordStatus) -> Unit,
) {
    if (knownWords.isEmpty()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("No tracked words yet", style = MaterialTheme.typography.titleLarge)
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        items(knownWords, key = { "${it.sourceLang}:${it.normalized}" }) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(item.normalized, style = MaterialTheme.typography.titleMedium)
                        Text(item.sourceLang, style = MaterialTheme.typography.labelSmall)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf(FfiWordStatus.LEARNING, FfiWordStatus.KNOWN, FfiWordStatus.IGNORED).forEach { st ->
                            FilterChip(
                                selected = item.status == st,
                                onClick = { onSetWordStatus(item.normalized, item.sourceLang, st) },
                                label = { Text(st.name.lowercase().replaceFirstChar { it.uppercase() }) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatsTab(
    globalStats: FfiGlobalReadingStats?,
    bookStats: List<FfiReadingStats>,
    books: List<FfiBookMeta>,
) {
    val bookTitles = remember(books) { books.associate { it.id to it.title } }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (globalStats != null) {
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text("Overall Reading Progress", style = MaterialTheme.typography.titleMedium)
                        Text("Books: ${globalStats.totalBooks} (Finished: ${globalStats.finishedBooks})")
                        Text("Reading Time: ${formatReadingDuration(globalStats.totalSeconds.toLong())}")
                        Text("Words Read: ${globalStats.totalWordsRead}")
                        Text("Translation Lookups: ${globalStats.totalTranslationClicks}")
                        Text("Vocabulary Cards: ${globalStats.totalWordCards} (Due: ${globalStats.dueReviewCards})")
                    }
                }
            }
        }

        items(bookStats, key = { it.bookId }) { stat ->
            val title = bookTitles[stat.bookId] ?: "Book #${stat.bookId}"
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(title, style = MaterialTheme.typography.titleSmall)
                    Text(
                        "Time: ${formatReadingDuration(stat.totalSeconds.toLong())} | " +
                            "Words: ${stat.wordsRead} | Lookups: ${stat.translationClicks}",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
    }
}
