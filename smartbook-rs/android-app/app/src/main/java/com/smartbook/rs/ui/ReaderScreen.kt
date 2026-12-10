package com.smartbook.rs.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uniffi.smartbook_core.FfiChapterConfig
import uniffi.smartbook_core.FfiExplainMode
import uniffi.smartbook_core.FfiParagraphHit
import uniffi.smartbook_core.FfiReaderChapterView
import uniffi.smartbook_core.FfiReaderParagraphView
import uniffi.smartbook_core.FfiTranslationOutcome
import uniffi.smartbook_core.FfiWordFrequency

/** Full-featured SmartBook Reader screen supporting Scroll/Page modes, themes, search, highlights, and TTS. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    chapter: FfiReaderChapterView?,
    toc: List<FfiChapterConfig>,
    jumpParagraphIndex: UInt?,
    preferences: ReaderPreferences,
    translationOutcome: FfiTranslationOutcome?,
    translationError: String?,
    translationIsSingleWord: Boolean,
    isTtsPlaying: Boolean,
    activeTtsParagraphIndex: UInt?,
    onBackToLibrary: () -> Unit,
    onPreferencesChange: (ReaderPreferences) -> Unit,
    onWordTap: (word: String, contextSentence: String) -> Unit,
    onSpeakText: (String) -> Unit,
    onStartTtsFrom: (UInt) -> Unit,
    onTranslateParagraph: (FfiReaderParagraphView) -> Unit,
    onHighlightParagraph: (FfiReaderParagraphView, String) -> Unit,
    onRemoveHighlight: (Long) -> Unit,
    onSaveCard: (FfiTranslationOutcome, String?) -> Unit,
    onMarkKnown: (String) -> Unit,
    onDismissTranslation: () -> Unit,
    onToggleTts: () -> Unit,
    onOpenToc: () -> Unit,
    onSelectChapter: (String, UInt?) -> Unit,
    onSearchInBook: suspend (String) -> List<FfiParagraphHit>,
    loadMediaBytes: (String) -> ByteArray?,
    onProgressChanged: (paragraphIndex: UInt, scrollOffsetPx: Int) -> Unit,
    onEditParagraphTranslation: (FfiReaderParagraphView, String?) -> Unit = { _, _ -> },
    onLoadTopVocabulary: suspend () -> List<FfiWordFrequency> = { emptyList() },
    onSwitchProvider: (sourceText: String, contextSentence: String?, isSingleWord: Boolean, providerId: String?) -> Unit = { _, _, _, _ -> },
    aiExplanation: String? = null,
    onExplainInContext: (sourceText: String, contextSentence: String?, mode: FfiExplainMode) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier,
) {
    if (chapter == null) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("No book open", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            Button(onClick = onBackToLibrary) { Text("Go to Library") }
        }
        return
    }

    val scope = rememberCoroutineScope()
    val theme = preferences.theme
    var showParallel by remember(chapter.bookId) { mutableStateOf(chapter.isParallel) }
    var showChrome by remember { mutableStateOf(true) }
    var showSettingsSheet by remember { mutableStateOf(false) }
    var showSearchSheet by remember { mutableStateOf(false) }
    var showHighlightsSheet by remember { mutableStateOf(false) }
    var searchResults by remember { mutableStateOf<List<FfiParagraphHit>>(emptyList()) }
    var activeContext by remember { mutableStateOf<String?>(null) }
    var lastTappedQuery by remember { mutableStateOf<String?>(null) }
    var longPressedPara by remember { mutableStateOf<FfiReaderParagraphView?>(null) }
    var editingPara by remember { mutableStateOf<FfiReaderParagraphView?>(null) }
    var showTopVocab by remember { mutableStateOf(false) }
    var topVocab by remember { mutableStateOf<List<FfiWordFrequency>>(emptyList()) }

    val currentIdx = remember(toc, chapter.chapterPath) {
        toc.indexOfFirst { it.path == chapter.chapterPath }
    }
    val hasPrevChapter = currentIdx > 0
    val hasNextChapter = currentIdx >= 0 && currentIdx + 1 < toc.size

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = theme.background,
        topBar = {
            Column {
                if (showChrome) {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = theme.surface,
                            titleContentColor = theme.textPrimary,
                            navigationIconContentColor = theme.textPrimary,
                            actionIconContentColor = theme.textPrimary,
                        ),
                        title = {
                            Text(
                                chapter.chapterTitle,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                        navigationIcon = {
                            IconButton(onClick = onBackToLibrary) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Library")
                            }
                        },
                        actions = {
                            IconButton(onClick = onOpenToc) {
                                Icon(Icons.Default.Menu, contentDescription = "Chapters")
                            }
                            IconButton(onClick = { showSearchSheet = true }) {
                                Icon(Icons.Default.Search, contentDescription = "Search")
                            }
                            IconButton(onClick = { showHighlightsSheet = true }) {
                                Icon(Icons.Default.Bookmarks, contentDescription = "Highlights")
                            }
                            IconButton(onClick = {
                                showTopVocab = true
                                scope.launch { topVocab = onLoadTopVocabulary() }
                            }) {
                                Icon(Icons.Default.BarChart, contentDescription = "Top Vocabulary")
                            }
                            IconButton(onClick = onToggleTts) {
                                Icon(
                                    if (isTtsPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = "TTS",
                                )
                            }
                            IconButton(onClick = { showChrome = false }) {
                                Icon(Icons.Default.Fullscreen, contentDescription = "Distraction-free")
                            }
                            IconButton(onClick = { showSettingsSheet = true }) {
                                Icon(Icons.Default.Tune, contentDescription = "Reader Settings")
                            }
                        },
                    )
                }
                val chapterRatio = if (chapter.paragraphs.isNotEmpty()) {
                    ((chapter.bookmark?.paragraphIndex?.toFloat() ?: 0f) + 1f) /
                        chapter.paragraphs.size.toFloat()
                } else {
                    0f
                }.coerceIn(0f, 1f)
                LinearProgressIndicator(
                    progress = { chapterRatio },
                    color = SmartBookColors.BrandBlue,
                    trackColor = theme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp),
                )
            }
        },
        floatingActionButton = {
            if (!showChrome) {
                IconButton(
                    onClick = { showChrome = true },
                    modifier = Modifier.background(theme.surface.copy(alpha = 0.85f)),
                ) {
                    Icon(
                        Icons.Default.FullscreenExit,
                        contentDescription = "Show controls",
                        tint = theme.textPrimary,
                    )
                }
            }
        },
        bottomBar = {
            if (showChrome && (hasPrevChapter || hasNextChapter)) {
                Column(modifier = Modifier.fillMaxWidth().background(theme.surface)) {
                    HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TextButton(
                            enabled = hasPrevChapter,
                            onClick = { onSelectChapter(toc[currentIdx - 1].path, null) },
                        ) {
                            Text("< Prev", color = theme.textPrimary)
                        }
                        TextButton(onClick = { showParallel = !showParallel }) {
                            Text(
                                if (showParallel) "⇄ Parallel" else "Original",
                                color = SmartBookColors.BrandBlue,
                            )
                        }
                        TextButton(
                            enabled = hasNextChapter,
                            onClick = { onSelectChapter(toc[currentIdx + 1].path, null) },
                        ) {
                            Text("Next >", color = theme.textPrimary)
                        }
                    }
                }
            }
        },
    ) { innerPadding ->
        if (preferences.isPageMode) {
            ReaderHorizontalPager(
                paragraphs = chapter.paragraphs,
                initialParagraphIndex = jumpParagraphIndex ?: chapter.bookmark?.paragraphIndex ?: 0u,
                preferences = preferences,
                showParallel = showParallel,
                activeTtsParagraphIndex = activeTtsParagraphIndex,
                onWordTap = { word, ctx ->
                    activeContext = ctx
                    lastTappedQuery = word
                    onWordTap(word, ctx)
                },
                onParagraphLongPress = { para -> longPressedPara = para },
                onTranslateParagraph = { para ->
                    activeContext = para.original
                    lastTappedQuery = para.original
                    onTranslateParagraph(para)
                },
                onSpeakParagraph = { para -> onStartTtsFrom(para.index) },
                onPageChanged = { firstIdx -> onProgressChanged(firstIdx, 0) },
                loadMediaBytes = loadMediaBytes,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        } else {
            val listState = rememberLazyListState()
            LaunchedEffect(chapter.chapterPath, jumpParagraphIndex) {
                val target = (jumpParagraphIndex ?: chapter.bookmark?.paragraphIndex)?.toInt() ?: 0
                if (target > 0 && target < chapter.paragraphs.size) {
                    listState.scrollToItem(target)
                }
            }
            LaunchedEffect(listState) {
                snapshotFlow {
                    listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset
                }
                    .distinctUntilChanged()
                    .collect { (idx, off) ->
                        chapter.paragraphs.getOrNull(idx)?.let { p ->
                            onProgressChanged(p.index, off)
                        }
                    }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(chapter.paragraphs, key = { it.index.toInt() }) { paragraph ->
                    ReaderParagraphBlock(
                        paragraph = paragraph,
                        preferences = preferences,
                        showParallel = showParallel,
                        isTtsActive = activeTtsParagraphIndex == paragraph.index,
                        onWordTap = { word ->
                            activeContext = paragraph.original
                            lastTappedQuery = word
                            onWordTap(word, paragraph.original)
                        },
                        onParagraphLongPress = { para -> longPressedPara = para },
                        onTranslateParagraph = { para ->
                            activeContext = para.original
                            lastTappedQuery = para.original
                            onTranslateParagraph(para)
                        },
                        onSpeakParagraph = { para -> onStartTtsFrom(para.index) },
                        loadMediaBytes = loadMediaBytes,
                    )
                }
            }
        }
    }

    TranslationSheet(
        outcome = translationOutcome,
        error = translationError,
        isSingleWord = translationIsSingleWord,
        contextSentence = activeContext,
        aiExplanation = aiExplanation,
        onSpeakText = onSpeakText,
        onSaveCard = onSaveCard,
        onMarkKnown = onMarkKnown,
        onSwitchProvider = { providerId ->
            val query = translationOutcome?.sourceText ?: lastTappedQuery
            if (!query.isNullOrBlank()) {
                onSwitchProvider(query, activeContext, translationIsSingleWord, providerId)
            }
        },
        onExplainInContext = { mode ->
            translationOutcome?.let { out ->
                onExplainInContext(out.sourceText, activeContext, mode)
            }
        },
        onTranslateSentence = { sentence ->
            onSwitchProvider(sentence, null, false, null)
        },
        onDismiss = onDismissTranslation,
    )

    if (showSettingsSheet) {
        ReaderSettingsSheet(
            preferences = preferences,
            showParallel = showParallel,
            onPreferencesChange = onPreferencesChange,
            onShowParallelChange = { showParallel = it },
            onDismiss = { showSettingsSheet = false },
        )
    }

    if (showSearchSheet) {
        ReaderSearchSheet(
            results = searchResults,
            onSearch = { q ->
                scope.launch {
                    searchResults = withContext(Dispatchers.IO) { onSearchInBook(q) }
                }
            },
            onSelectHit = { chPath, paraIdx ->
                showSearchSheet = false
                onSelectChapter(chPath, paraIdx)
            },
            onDismiss = { showSearchSheet = false },
        )
    }

    if (showHighlightsSheet) {
        val allHighlights = remember(chapter.paragraphs) {
            chapter.paragraphs.flatMap { it.emphases }
        }
        ReaderHighlightsSheet(
            highlights = allHighlights,
            onSelectHighlight = { chPath, paraIdx ->
                showHighlightsSheet = false
                onSelectChapter(chPath, paraIdx)
            },
            onDeleteHighlight = onRemoveHighlight,
            onDismiss = { showHighlightsSheet = false },
        )
    }

    longPressedPara?.let { para ->
        AlertDialog(
            onDismissRequest = { longPressedPara = null },
            title = { Text("Paragraph Actions") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            longPressedPara = null
                            activeContext = para.original
                            onTranslateParagraph(para)
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Translate Paragraph") }

                    OutlinedButton(
                        onClick = {
                            longPressedPara = null
                            onStartTtsFrom(para.index)
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Speak From Here (TTS)") }

                    OutlinedButton(
                        onClick = {
                            longPressedPara = null
                            editingPara = para
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Edit Parallel Translation") }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("#FFE082" to "Yellow", "#A5D6A7" to "Green", "#90CAF9" to "Blue").forEach { (hex, label) ->
                            OutlinedButton(onClick = {
                                longPressedPara = null
                                onHighlightParagraph(para, hex)
                            }) { Text(label) }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { longPressedPara = null }) { Text("Close") }
            },
        )
    }

    editingPara?.let { para ->
        var draft by remember(para.index) { mutableStateOf(para.translation.orEmpty()) }
        AlertDialog(
            onDismissRequest = { editingPara = null },
            title = { Text("Parallator — Paragraph #${para.index + 1u}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(para.original, style = MaterialTheme.typography.bodySmall)
                    OutlinedTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        label = { Text("Parallel translation") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    editingPara = null
                    onEditParagraphTranslation(para, draft.ifBlank { null })
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { editingPara = null }) { Text("Cancel") }
            },
        )
    }

    if (showTopVocab) {
        AlertDialog(
            onDismissRequest = { showTopVocab = false },
            title = { Text("Top Unknown Words") },
            text = {
                if (topVocab.isEmpty()) {
                    Text("No unknown words left in this book.")
                } else {
                    LazyColumn(
                        modifier = Modifier.height(320.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        items(topVocab, key = { it.normalized }) { item ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text("${item.normalized} (${item.occurrences}×)")
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    TextButton(onClick = {
                                        showTopVocab = false
                                        onWordTap(item.normalized, item.normalized)
                                    }) { Text("Translate") }
                                    TextButton(onClick = {
                                        onMarkKnown(item.normalized)
                                        topVocab = topVocab.filterNot { it.normalized == item.normalized }
                                    }) { Text("Known") }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showTopVocab = false }) { Text("Close") }
            },
        )
    }
}
