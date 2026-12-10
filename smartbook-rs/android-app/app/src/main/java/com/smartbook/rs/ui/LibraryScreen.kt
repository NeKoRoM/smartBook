package com.smartbook.rs.ui

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import uniffi.smartbook_core.FfiBookMeta
import uniffi.smartbook_core.FfiGlobalSearchHit
import uniffi.smartbook_core.FfiReadingStats

private enum class LibraryFilter(val label: String) {
    ALL("All"),
    PARALLEL("Parallel"),
    UNREAD("Unread"),
    FINISHED("Finished"),
}

private enum class LibrarySort(val label: String) {
    RECENT("Recent"),
    TITLE("Title A–Z"),
    AUTHOR("Author"),
    WORDS("Length"),
}

/** Book catalog screen mirroring SmartBook's library with search, progress, covers, and sample book. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    books: List<FfiBookMeta>,
    bookStats: List<FfiReadingStats>,
    loadCoverBytes: suspend (Long) -> ByteArray?,
    onGlobalSearch: suspend (String) -> List<FfiGlobalSearchHit>,
    onOpenSearchHit: (bookId: Long, chapterPath: String, paragraphIndex: UInt) -> Unit,
    onImportClick: () -> Unit,
    onLoadSampleBook: () -> Unit,
    onOpenBook: (Long) -> Unit,
    onDeleteBook: (Long) -> Unit,
    onUpdateBookSettings: (bookId: Long, title: String, sourceLang: String, targetLang: String, isParallel: Boolean) -> Unit = { _, _, _, _, _ -> },
    onExportBookSb: (Long) -> Unit = {},
    defaultSourceLang: String = "en",
    defaultTargetLang: String = "uk",
    onCreateParallelBook: (filename: String, sbBytes: ByteArray, sourceLang: String, targetLang: String) -> Unit = { _, _, _, _ -> },
    modifier: Modifier = Modifier,
) {
    var searchQuery by remember { mutableStateOf("") }
    var isSearchActive by remember { mutableStateOf(false) }
    var showParallator by remember { mutableStateOf(false) }
    var filter by remember { mutableStateOf(LibraryFilter.ALL) }
    var sortOrder by remember { mutableStateOf(LibrarySort.RECENT) }
    var showSortMenu by remember { mutableStateOf(false) }
    var bookToDelete by remember { mutableStateOf<FfiBookMeta?>(null) }
    var bookToConfigure by remember { mutableStateOf<FfiBookMeta?>(null) }
    var globalHits by remember { mutableStateOf<List<FfiGlobalSearchHit>>(emptyList()) }

    val statsMap = remember(bookStats) { bookStats.associateBy { it.bookId } }

    LaunchedEffect(searchQuery, isSearchActive) {
        if (isSearchActive && searchQuery.trim().length >= 2) {
            globalHits = withContext(Dispatchers.IO) { onGlobalSearch(searchQuery.trim()) }
        } else {
            globalHits = emptyList()
        }
    }

    val filteredBooks = remember(books, searchQuery, filter, sortOrder, statsMap) {
        val q = searchQuery.trim().lowercase()
        val filtered = books.filter { book ->
            val matchesQuery = q.isEmpty() ||
                book.title.lowercase().contains(q) ||
                book.author.lowercase().contains(q)
            val matchesFilter = when (filter) {
                LibraryFilter.ALL -> true
                LibraryFilter.PARALLEL -> book.isParallel
                LibraryFilter.UNREAD -> statsMap[book.id]?.finished != true
                LibraryFilter.FINISHED -> statsMap[book.id]?.finished == true
            }
            matchesQuery && matchesFilter
        }
        when (sortOrder) {
            LibrarySort.RECENT -> filtered
            LibrarySort.TITLE -> filtered.sortedBy { it.title.lowercase() }
            LibrarySort.AUTHOR -> filtered.sortedBy { it.author.lowercase() }
            LibrarySort.WORDS -> filtered.sortedByDescending { it.totalWords }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    if (isSearchActive) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search books & text...") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    } else {
                        Text("SmartBook Library", fontWeight = FontWeight.SemiBold)
                    }
                },
                actions = {
                    IconButton(onClick = { showParallator = true }) {
                        Icon(
                            Icons.Default.EditNote,
                            contentDescription = "Create parallel book",
                        )
                    }
                    IconButton(onClick = {
                        isSearchActive = !isSearchActive
                        if (!isSearchActive) searchQuery = ""
                    }) {
                        Icon(
                            if (isSearchActive) Icons.Default.Close else Icons.Default.Search,
                            contentDescription = "Search library",
                        )
                    }
                },
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onImportClick) {
                Icon(Icons.Default.Add, contentDescription = "Import book")
            }
        },
    ) { innerPadding ->
        if (books.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(16.dp))
                Text("Your SmartBook library is empty", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Import FB2, FB2.ZIP, EPUB, TXT, SB, or SB2 books — or try our built-in parallel sample.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(20.dp))
                Button(onClick = onImportClick) {
                    Text("Import Book File")
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(onClick = onLoadSampleBook) {
                    Text("Load Sample Parallel Book (EN ↔ UK)")
                }
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                LibraryFilter.entries.forEach { item ->
                    FilterChip(
                        selected = filter == item,
                        onClick = { filter = item },
                        label = { Text(item.label) },
                    )
                }
                Spacer(Modifier.weight(1f))
                Box {
                    TextButton(onClick = { showSortMenu = true }) {
                        Text(sortOrder.label, color = SmartBookColors.BrandBlue)
                    }
                    DropdownMenu(
                        expanded = showSortMenu,
                        onDismissRequest = { showSortMenu = false },
                    ) {
                        LibrarySort.entries.forEach { s ->
                            DropdownMenuItem(
                                text = { Text(s.label) },
                                onClick = {
                                    sortOrder = s
                                    showSortMenu = false
                                },
                            )
                        }
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (!isSearchActive && filter == LibraryFilter.ALL && books.isNotEmpty()) {
                    val latest = books.first()
                    item(key = "continue_reading_hero") {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenBook(latest.id) },
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        "CONTINUE READING",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.Bold,
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        latest.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                Button(onClick = { onOpenBook(latest.id) }) {
                                    Text("Read")
                                }
                            }
                        }
                    }
                }

                items(filteredBooks, key = { it.id }) { book ->
                    val stat = statsMap[book.id]
                    val progress = when {
                        stat?.finished == true -> 1f
                        book.totalWords > 0u && stat != null ->
                            (stat.wordsRead.toFloat() / book.totalWords.toFloat()).coerceIn(0f, 1f)
                        else -> 0f
                    }
                    var coverBytes by remember(book.id) { mutableStateOf<ByteArray?>(null) }
                    var menuExpanded by remember(book.id) { mutableStateOf(false) }
                    LaunchedEffect(book.id) {
                        coverBytes = withContext(Dispatchers.IO) { loadCoverBytes(book.id) }
                    }

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenBook(book.id) },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box(modifier = Modifier.size(width = 60.dp, height = 86.dp)) {
                                BookCoverImage(
                                    imageBytes = coverBytes,
                                    imagePath = book.coverPath,
                                    contentDescription = book.title,
                                    modifier = Modifier.fillMaxSize(),
                                )
                                val tag = if (book.isParallel) "⇄" else "→"
                                Text(
                                    text = "${book.sourceLang.uppercase()}$tag${book.targetLang.uppercase()}",
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .padding(3.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(SmartBookColors.BadgeOverlay)
                                        .padding(horizontal = 4.dp, vertical = 1.dp),
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = book.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                if (book.author.isNotBlank()) {
                                    Text(
                                        text = book.author,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = "${book.format.name.uppercase()} · ${book.totalChapters} ch · ${book.totalWords} w",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                if (progress > 0f || stat?.finished == true) {
                                    Spacer(Modifier.height(6.dp))
                                    LinearProgressIndicator(
                                        progress = { progress },
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        text = if (stat?.finished == true) "Finished" else "${(progress * 100).toInt()}% read",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                            }
                            Box {
                                IconButton(onClick = { menuExpanded = true }) {
                                    Icon(Icons.Default.MoreVert, contentDescription = "Book options")
                                }
                                DropdownMenu(
                                    expanded = menuExpanded,
                                    onDismissRequest = { menuExpanded = false },
                                ) {
                                    DropdownMenuItem(
                                        text = { Text("Book Settings") },
                                        onClick = {
                                            menuExpanded = false
                                            bookToConfigure = book
                                        },
                                    )
                                    DropdownMenuItem(
                                        text = { Text("Export .sb parallel") },
                                        onClick = {
                                            menuExpanded = false
                                            onExportBookSb(book.id)
                                        },
                                    )
                                    DropdownMenuItem(
                                        text = { Text("Delete", color = MaterialTheme.colorScheme.error) },
                                        onClick = {
                                            menuExpanded = false
                                            bookToDelete = book
                                        },
                                    )
                                }
                            }
                        }
                    }
                }

                if (globalHits.isNotEmpty()) {
                    item(key = "global_hits_header") {
                        Text(
                            text = "Text matches (${globalHits.size})",
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                        )
                    }
                    items(globalHits, key = { "hit_${it.bookId}_${it.chapterPath}_${it.paragraphIndex}" }) { hit ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onOpenSearchHit(hit.bookId, hit.chapterPath, hit.paragraphIndex)
                                },
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "${hit.bookTitle} • Ch ${hit.chapterPath}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = hit.original,
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    bookToConfigure?.let { target ->
        BookSettingsDialog(
            book = target,
            onSave = { title, src, trg, parallel ->
                onUpdateBookSettings(target.id, title, src, trg, parallel)
            },
            onExportSb = { onExportBookSb(target.id) },
            onDismiss = { bookToConfigure = null },
        )
    }

    bookToDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { bookToDelete = null },
            title = { Text("Delete book?") },
            text = { Text("Remove \"${target.title}\" and its bookmarks/highlights from your library?") },
            confirmButton = {
                TextButton(onClick = {
                    onDeleteBook(target.id)
                    bookToDelete = null
                }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { bookToDelete = null }) {
                    Text("Cancel")
                }
            },
        )
    }

    if (showParallator) {
        ParallatorSheet(
            defaultSourceLang = defaultSourceLang,
            defaultTargetLang = defaultTargetLang,
            onCreateBook = onCreateParallelBook,
            onDismiss = { showParallator = false },
        )
    }
}
