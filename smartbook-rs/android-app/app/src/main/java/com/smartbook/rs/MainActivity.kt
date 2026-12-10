package com.smartbook.rs

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.smartbook.rs.ui.ChaptersSheet
import com.smartbook.rs.ui.DictionaryScreen
import com.smartbook.rs.ui.HomeScreen
import com.smartbook.rs.ui.LibraryScreen
import com.smartbook.rs.ui.OnboardingSheet
import com.smartbook.rs.ui.ReaderPreferencesStore
import com.smartbook.rs.ui.ReaderScreen
import com.smartbook.rs.ui.SettingsScreen
import com.smartbook.rs.ui.SmartBookAppTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uniffi.smartbook_core.FfiBookMeta
import uniffi.smartbook_core.FfiChapterConfig
import uniffi.smartbook_core.FfiGlobalReadingStats
import uniffi.smartbook_core.FfiKnownWord
import uniffi.smartbook_core.FfiNarratorMode
import uniffi.smartbook_core.FfiProviderLatency
import uniffi.smartbook_core.FfiReaderChapterView
import uniffi.smartbook_core.FfiReadingStats
import uniffi.smartbook_core.FfiTranslationOutcome
import uniffi.smartbook_core.FfiWordCard
import uniffi.smartbook_core.FfiWordStatus
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val settingsStore = SettingsStore(this)

        setContent {
            SmartBookAppTheme {
                val scope = rememberCoroutineScope()
                val snackbarHostState = remember { SnackbarHostState() }
                var engine by remember { mutableStateOf(EngineProvider.get(this@MainActivity)) }
                var appSettings by remember { mutableStateOf(settingsStore.load()) }
                var readerPreferences by remember {
                    mutableStateOf(ReaderPreferencesStore.load(this@MainActivity))
                }
                var selectedTab by remember { mutableIntStateOf(0) }
                var books by remember { mutableStateOf<List<FfiBookMeta>>(emptyList()) }
                var activeChapter by remember { mutableStateOf<FfiReaderChapterView?>(null) }
                var jumpParagraphIndex by remember { mutableStateOf<UInt?>(null) }
                var toc by remember { mutableStateOf<List<FfiChapterConfig>>(emptyList()) }
                var showToc by remember { mutableStateOf(false) }
                var cards by remember { mutableStateOf<List<FfiWordCard>>(emptyList()) }
                var dueCards by remember { mutableStateOf<List<FfiWordCard>>(emptyList()) }
                var knownWords by remember { mutableStateOf<List<FfiKnownWord>>(emptyList()) }
                var exportedPreview by remember { mutableStateOf<String?>(null) }
                var globalStats by remember { mutableStateOf<FfiGlobalReadingStats?>(null) }
                var bookStats by remember { mutableStateOf<List<FfiReadingStats>>(emptyList()) }
                var offlineDictCount by remember { mutableLongStateOf(0L) }
                var providerStatuses by remember { mutableStateOf<List<FfiProviderLatency>>(emptyList()) }
                var settingsStatus by remember { mutableStateOf<String?>(null) }
                var translationOutcome by remember { mutableStateOf<FfiTranslationOutcome?>(null) }
                var translationError by remember { mutableStateOf<String?>(null) }
                var aiExplanation by remember { mutableStateOf<String?>(null) }
                var translationIsSingleWord by remember { mutableStateOf(true) }
                var isTtsPlaying by remember { mutableStateOf(false) }
                var activeTtsParagraphIndex by remember { mutableStateOf<UInt?>(null) }

                fun showNotice(message: String) {
                    scope.launch { snackbarHostState.showSnackbar(message) }
                }

                val tts = remember {
                    var ref: TextToSpeech? = null
                    ref = TextToSpeech(this@MainActivity) { status ->
                        if (status == TextToSpeech.SUCCESS) {
                            ref?.language = Locale.ENGLISH
                            ref?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                                override fun onStart(utteranceId: String?) {
                                    val paraIdx = utteranceId?.substringAfterLast(':')?.toUIntOrNull()
                                    runOnUiThread { activeTtsParagraphIndex = paraIdx }
                                }

                                override fun onDone(utteranceId: String?) {
                                    if (utteranceId?.endsWith(":last") == true) {
                                        runOnUiThread {
                                            isTtsPlaying = false
                                            activeTtsParagraphIndex = null
                                        }
                                    }
                                }

                                @Deprecated("Deprecated in Java")
                                override fun onError(utteranceId: String?) {
                                    runOnUiThread {
                                        isTtsPlaying = false
                                        activeTtsParagraphIndex = null
                                    }
                                }
                            })
                        }
                    }
                    ref
                }
                DisposableEffect(Unit) {
                    onDispose {
                        tts.stop()
                        tts.shutdown()
                    }
                }

                fun speakSingle(text: String) {
                    tts.setSpeechRate(readerPreferences.ttsSpeechRate)
                    tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "single")
                }

                fun startTtsFrom(ch: FfiReaderChapterView, startParagraph: UInt) {
                    scope.launch(Dispatchers.IO) {
                        runCatching {
                            engine.buildTtsQueueWithMode(
                                ch.bookId,
                                ch.chapterPath,
                                startParagraph,
                                FfiNarratorMode.SOURCE,
                            )
                        }.onSuccess { queue ->
                            withContext(Dispatchers.Main) {
                                if (queue.isEmpty()) {
                                    showNotice("Nothing to read in this chapter")
                                    return@withContext
                                }
                                tts.stop()
                                tts.setSpeechRate(readerPreferences.ttsSpeechRate)
                                isTtsPlaying = true
                                queue.forEachIndexed { idx, item ->
                                    val suffix = if (idx == queue.lastIndex) ":last" else ""
                                    tts.speak(
                                        item.text,
                                        TextToSpeech.QUEUE_ADD,
                                        null,
                                        "${item.chapterPath}:${item.paragraphIndex}$suffix",
                                    )
                                }
                            }
                        }.onFailure { err ->
                            withContext(Dispatchers.Main) {
                                showNotice("TTS failed: ${err.message}")
                            }
                        }
                    }
                }

                fun refreshAll() {
                    val currentEngine = engine
                    val currentSettings = appSettings
                    scope.launch(Dispatchers.IO) {
                        runCatching {
                            val b = currentEngine.listBooks()
                            val c = currentEngine.listWordCards(null, 200u)
                            val due = currentEngine.listDueReviewCards(null, 100u)
                            val known = currentEngine.listWordStatuses(currentSettings.sourceLang)
                            val gStats = currentEngine.getGlobalReadingStats()
                            val bStats = currentEngine.listAllReadingStats()
                            val dictCount = currentEngine.countOfflineDictionaryEntries(
                                currentSettings.sourceLang,
                                currentSettings.targetLang,
                            )
                            val providers = currentEngine.providerStatus()
                            withContext(Dispatchers.Main) {
                                books = b
                                cards = c
                                dueCards = due
                                knownWords = known
                                globalStats = gStats
                                bookStats = bStats
                                offlineDictCount = dictCount.toLong()
                                providerStatuses = providers
                            }
                        }.onFailure { err ->
                            withContext(Dispatchers.Main) {
                                showNotice("Refresh error: ${err.message}")
                            }
                        }
                    }
                }

                LaunchedEffect(engine) { refreshAll() }

                val bookPicker = rememberLauncherForActivityResult(
                    ActivityResultContracts.OpenDocument(),
                ) { uri: Uri? ->
                    if (uri != null) {
                        scope.launch(Dispatchers.IO) {
                            runCatching {
                                val name = resolveDisplayName(uri) ?: "book.txt"
                                val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() }
                                    ?: error("Cannot read selected file")
                                val meta = engine.importBookBytes(
                                    name,
                                    bytes,
                                    appSettings.sourceLang,
                                    appSettings.targetLang,
                                )
                                val chapter = engine.openChapter(meta.id, null)
                                val bookToc = engine.listToc(meta.id)
                                withContext(Dispatchers.Main) {
                                    activeChapter = chapter
                                    jumpParagraphIndex = null
                                    toc = bookToc
                                    selectedTab = 4
                                }
                                refreshAll()
                            }.onFailure { err ->
                                withContext(Dispatchers.Main) {
                                    showNotice("Import failed: ${err.message}")
                                }
                            }
                        }
                    }
                }

                val dictPicker = rememberLauncherForActivityResult(
                    ActivityResultContracts.OpenDocument(),
                ) { uri: Uri? ->
                    if (uri != null) {
                        scope.launch(Dispatchers.IO) {
                            runCatching {
                                val name = resolveDisplayName(uri) ?: "dict.tsv"
                                val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() }
                                    ?: error("Cannot read dictionary file")
                                engine.importOfflineDictionaryBytes(
                                    name,
                                    bytes,
                                    appSettings.sourceLang,
                                    appSettings.targetLang,
                                )
                            }.onSuccess { imported ->
                                withContext(Dispatchers.Main) {
                                    settingsStatus = "Imported $imported dictionary entries."
                                }
                                refreshAll()
                            }.onFailure { err ->
                                withContext(Dispatchers.Main) {
                                    settingsStatus = "Dictionary import failed: ${err.message}"
                                }
                            }
                        }
                    }
                }

                val flatToc = remember(toc) { flattenToc(toc) }

                val hideMainBottomBar = selectedTab == 4

                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    bottomBar = {
                        if (!hideMainBottomBar) {
                            NavigationBar {
                                NavigationBarItem(
                                    selected = selectedTab == 0,
                                    onClick = { selectedTab = 0 },
                                    icon = { Icon(Icons.Default.Home, null) },
                                    label = { Text("Home") },
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 1,
                                    onClick = { selectedTab = 1 },
                                    icon = { Icon(Icons.AutoMirrored.Filled.LibraryBooks, null) },
                                    label = { Text("Books") },
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 2,
                                    onClick = { selectedTab = 2 },
                                    icon = { Icon(Icons.Default.Translate, null) },
                                    label = { Text("Dictionary") },
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 3,
                                    onClick = { selectedTab = 3 },
                                    icon = { Icon(Icons.Default.Settings, null) },
                                    label = { Text("Settings") },
                                )
                            }
                        }
                    },
                ) { innerPadding ->
                    val openBookById: (Long, String?, UInt?) -> Unit = { bookId, chPath, paraIdx ->
                        scope.launch(Dispatchers.IO) {
                            runCatching {
                                val ch = engine.openChapter(bookId, chPath)
                                val bookToc = engine.listToc(bookId)
                                withContext(Dispatchers.Main) {
                                    activeChapter = ch
                                    jumpParagraphIndex = paraIdx
                                    toc = bookToc
                                    selectedTab = 4
                                }
                            }.onFailure { err ->
                                withContext(Dispatchers.Main) {
                                    showNotice("Cannot open book: ${err.message}")
                                }
                            }
                        }
                    }
                    val loadSampleBook: () -> Unit = {
                        scope.launch(Dispatchers.IO) {
                            runCatching {
                                val sampleSb = """
                                    {
                                      "name": "The Starlight Harbor",
                                      "author": "SmartBook Sample",
                                      "direction": "${appSettings.sourceLang}-${appSettings.targetLang}",
                                      "chapters": [{
                                        "chapterName": "Chapter 1: Arrival",
                                        "paragraphs": [
                                          {"en": "The starlight illuminated the quiet harbor.", "ru": "Зоряне світло освітило тиху гавань."},
                                          {"en": "A distant beacon guided the ship home through the mist.", "ru": "Далекий маяк вів корабель додому крізь туман."},
                                          {"en": "Sailors gathered along the stone pier to share stories.", "ru": "Моряки зібралися вздовж кам'яного причалу, щоб поділитися історіями."}
                                        ]
                                      }]
                                    }
                                """.trimIndent().toByteArray(Charsets.UTF_8)
                                val meta = engine.importBookBytes(
                                    "sample_harbor.sb",
                                    sampleSb,
                                    appSettings.sourceLang,
                                    appSettings.targetLang,
                                )
                                val ch = engine.openChapter(meta.id, null)
                                val bookToc = engine.listToc(meta.id)
                                withContext(Dispatchers.Main) {
                                    activeChapter = ch
                                    jumpParagraphIndex = null
                                    toc = bookToc
                                    selectedTab = 4
                                }
                                refreshAll()
                            }.onFailure { err ->
                                withContext(Dispatchers.Main) {
                                    showNotice("Sample load failed: ${err.message}")
                                }
                            }
                        }
                    }

                    when (selectedTab) {
                        0 -> HomeScreen(
                            books = books,
                            bookStats = bookStats,
                            globalStats = globalStats,
                            sourceLang = appSettings.sourceLang,
                            targetLang = appSettings.targetLang,
                            loadCoverBytes = { bookId ->
                                runCatching { engine.getBookCover(bookId) }.getOrNull()
                            },
                            onOpenBook = { bookId -> openBookById(bookId, null, null) },
                            onOpenAllBooks = { selectedTab = 1 },
                            onOpenDictionaryReview = { selectedTab = 2 },
                            onImportClick = { bookPicker.launch(arrayOf("*/*")) },
                            onLoadSampleBook = loadSampleBook,
                            onImportStarterBook = { filename, sbBytes, srcLang, trgLang ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        val meta = engine.importBookBytes(filename, sbBytes, srcLang, trgLang)
                                        val ch = engine.openChapter(meta.id, null)
                                        val bookToc = engine.listToc(meta.id)
                                        withContext(Dispatchers.Main) {
                                            activeChapter = ch
                                            jumpParagraphIndex = null
                                            toc = bookToc
                                            selectedTab = 4
                                        }
                                        refreshAll()
                                    }.onFailure { err ->
                                        withContext(Dispatchers.Main) {
                                            showNotice("Catalog import failed: ${err.message}")
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.padding(innerPadding),
                        )

                        1 -> LibraryScreen(
                            books = books,
                            bookStats = bookStats,
                            loadCoverBytes = { bookId ->
                                runCatching { engine.getBookCover(bookId) }.getOrNull()
                            },
                            onGlobalSearch = { q ->
                                runCatching { engine.searchAllBooks(q, 25u) }.getOrDefault(emptyList())
                            },
                            onOpenSearchHit = { bookId, chPath, paraIdx ->
                                openBookById(bookId, chPath, paraIdx)
                            },
                            onImportClick = { bookPicker.launch(arrayOf("*/*")) },
                            onLoadSampleBook = loadSampleBook,
                            onOpenBook = { bookId -> openBookById(bookId, null, null) },
                            onDeleteBook = { bookId ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching { engine.deleteBook(bookId) }
                                        .onSuccess {
                                            withContext(Dispatchers.Main) {
                                                if (activeChapter?.bookId == bookId) {
                                                    activeChapter = null
                                                    toc = emptyList()
                                                }
                                            }
                                            refreshAll()
                                        }
                                        .onFailure { err ->
                                            withContext(Dispatchers.Main) {
                                                showNotice("Delete failed: ${err.message}")
                                            }
                                        }
                                }
                            },
                            onUpdateBookSettings = { bookId, title, src, trg, parallel ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.updateBookSettings(bookId, title, src, trg, parallel)
                                    }.onSuccess {
                                        refreshAll()
                                    }
                                }
                            },
                            onExportBookSb = { bookId ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching { engine.exportBookSbJson(bookId) }
                                        .onSuccess { sbJson ->
                                            withContext(Dispatchers.Main) {
                                                val send = Intent(Intent.ACTION_SEND).apply {
                                                    type = "application/json"
                                                    putExtra(Intent.EXTRA_TEXT, sbJson)
                                                }
                                                startActivity(Intent.createChooser(send, "Export .sb book"))
                                            }
                                        }
                                }
                            },
                            defaultSourceLang = appSettings.sourceLang,
                            defaultTargetLang = appSettings.targetLang,
                            onCreateParallelBook = { filename, sbBytes, srcLang, trgLang ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        val meta = engine.importBookBytes(filename, sbBytes, srcLang, trgLang)
                                        val ch = engine.openChapter(meta.id, null)
                                        val bookToc = engine.listToc(meta.id)
                                        withContext(Dispatchers.Main) {
                                            activeChapter = ch
                                            jumpParagraphIndex = null
                                            toc = bookToc
                                            selectedTab = 4
                                        }
                                        refreshAll()
                                    }.onFailure { err ->
                                        withContext(Dispatchers.Main) {
                                            showNotice("Parallator failed: ${err.message}")
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.padding(innerPadding),
                        )

                        4 -> ReaderScreen(
                            chapter = activeChapter,
                            toc = flatToc,
                            jumpParagraphIndex = jumpParagraphIndex,
                            preferences = readerPreferences,
                            translationOutcome = translationOutcome,
                            translationError = translationError,
                            aiExplanation = aiExplanation,
                            translationIsSingleWord = translationIsSingleWord,
                            isTtsPlaying = isTtsPlaying,
                            activeTtsParagraphIndex = activeTtsParagraphIndex,
                            onBackToLibrary = { selectedTab = 1 },
                            onPreferencesChange = { updated ->
                                readerPreferences = updated
                                ReaderPreferencesStore.save(this@MainActivity, updated)
                            },
                            onWordTap = { word, contextSentence ->
                                val ch = activeChapter ?: return@ReaderScreen
                                aiExplanation = null
                                translationIsSingleWord = true
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.translateText(
                                            text = word,
                                            sourceLang = ch.sourceLang,
                                            targetLang = ch.targetLang,
                                            contextSentence = contextSentence,
                                            bookId = ch.bookId,
                                            isSingleWord = true,
                                        )
                                    }.onSuccess { out ->
                                        withContext(Dispatchers.Main) {
                                            translationError = null
                                            translationOutcome = out
                                        }
                                        refreshAll()
                                    }.onFailure { e ->
                                        withContext(Dispatchers.Main) {
                                            translationOutcome = null
                                            translationError = e.message ?: "Translation failed"
                                        }
                                    }
                                }
                            },
                            onSpeakText = { text -> speakSingle(text) },
                            onStartTtsFrom = { paraIdx ->
                                activeChapter?.let { startTtsFrom(it, paraIdx) }
                            },
                            onTranslateParagraph = { para ->
                                val ch = activeChapter ?: return@ReaderScreen
                                translationIsSingleWord = false
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.translateText(
                                            text = para.original,
                                            sourceLang = ch.sourceLang,
                                            targetLang = ch.targetLang,
                                            contextSentence = null,
                                            bookId = ch.bookId,
                                            isSingleWord = false,
                                        )
                                    }.onSuccess { out ->
                                        withContext(Dispatchers.Main) {
                                            translationError = null
                                            translationOutcome = out
                                        }
                                        refreshAll()
                                    }.onFailure { e ->
                                        withContext(Dispatchers.Main) {
                                            translationOutcome = null
                                            translationError = e.message ?: "Translation failed"
                                        }
                                    }
                                }
                            },
                            onHighlightParagraph = { para, colorHex ->
                                val ch = activeChapter ?: return@ReaderScreen
                                val endByte = para.original.toByteArray(Charsets.UTF_8).size.toUInt()
                                if (endByte == 0u) return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.addHighlight(
                                            bookId = ch.bookId,
                                            chapterPath = ch.chapterPath,
                                            paragraphIndex = para.index,
                                            startByte = 0u,
                                            endByte = endByte,
                                            colorHex = colorHex,
                                            note = null,
                                        )
                                        engine.openChapter(ch.bookId, ch.chapterPath)
                                    }.onSuccess { updated ->
                                        withContext(Dispatchers.Main) { activeChapter = updated }
                                    }.onFailure { err ->
                                        withContext(Dispatchers.Main) {
                                            showNotice("Highlight error: ${err.message}")
                                        }
                                    }
                                }
                            },
                            onRemoveHighlight = { empId ->
                                val ch = activeChapter ?: return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.removeHighlight(empId)
                                        engine.openChapter(ch.bookId, ch.chapterPath)
                                    }.onSuccess { updated ->
                                        withContext(Dispatchers.Main) { activeChapter = updated }
                                    }
                                }
                            },
                            onSaveCard = { out, ctx ->
                                val ch = activeChapter ?: return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.saveWordCard(
                                            word = out.sourceText,
                                            translation = out.primaryTranslation,
                                            transcription = out.transcription,
                                            contextSentence = ctx,
                                            sourceLang = ch.sourceLang,
                                            targetLang = ch.targetLang,
                                            bookId = ch.bookId,
                                        )
                                        engine.openChapter(ch.bookId, ch.chapterPath)
                                    }.onSuccess { updated ->
                                        withContext(Dispatchers.Main) {
                                            activeChapter = updated
                                            translationOutcome = null
                                            showNotice("Saved \"${out.sourceText}\" to Dictionary")
                                        }
                                        refreshAll()
                                    }.onFailure { err ->
                                        withContext(Dispatchers.Main) {
                                            showNotice("Save card failed: ${err.message}")
                                        }
                                    }
                                }
                            },
                            onMarkKnown = { word ->
                                val ch = activeChapter ?: return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.markWordStatus(word, ch.sourceLang, FfiWordStatus.KNOWN)
                                        engine.openChapter(ch.bookId, ch.chapterPath)
                                    }.onSuccess { updated ->
                                        withContext(Dispatchers.Main) {
                                            activeChapter = updated
                                            translationOutcome = null
                                        }
                                        refreshAll()
                                    }
                                }
                            },
                            onDismissTranslation = {
                                translationOutcome = null
                                translationError = null
                                aiExplanation = null
                            },
                            onToggleTts = {
                                val ch = activeChapter ?: return@ReaderScreen
                                if (isTtsPlaying) {
                                    tts.stop()
                                    isTtsPlaying = false
                                    activeTtsParagraphIndex = null
                                } else {
                                    startTtsFrom(ch, jumpParagraphIndex ?: 0u)
                                }
                            },
                            onOpenToc = { showToc = true },
                            onSelectChapter = { path, paraIdx ->
                                val ch = activeChapter ?: return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching { engine.openChapter(ch.bookId, path) }
                                        .onSuccess { loaded ->
                                            withContext(Dispatchers.Main) {
                                                activeChapter = loaded
                                                jumpParagraphIndex = paraIdx
                                            }
                                        }
                                }
                            },
                            onSearchInBook = { q ->
                                val ch = activeChapter ?: return@ReaderScreen emptyList()
                                runCatching { engine.searchInBook(ch.bookId, q, 25u) }
                                    .getOrDefault(emptyList())
                            },
                            loadMediaBytes = { ref ->
                                val ch = activeChapter ?: return@ReaderScreen null
                                runCatching { engine.getBookMedia(ch.bookId, ref)?.bytes }.getOrNull()
                            },
                            onProgressChanged = { paraIdx, scrollPx ->
                                val ch = activeChapter ?: return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.saveProgress(
                                            bookId = ch.bookId,
                                            chapterPath = ch.chapterPath,
                                            paragraphIndex = paraIdx,
                                            scrollOffsetPx = scrollPx,
                                            deltaSeconds = 5u,
                                            wordsRead = 0u,
                                            finished = false,
                                        )
                                    }
                                }
                            },
                            onEditParagraphTranslation = { para, newTr ->
                                val ch = activeChapter ?: return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.updateParagraphTranslation(
                                            ch.bookId,
                                            ch.chapterPath,
                                            para.index,
                                            newTr,
                                        )
                                        engine.openChapter(ch.bookId, ch.chapterPath)
                                    }.onSuccess { updated ->
                                        withContext(Dispatchers.Main) { activeChapter = updated }
                                        refreshAll()
                                    }
                                }
                            },
                            onLoadTopVocabulary = {
                                val ch = activeChapter ?: return@ReaderScreen emptyList()
                                withContext(Dispatchers.IO) {
                                    runCatching { engine.topUnknownWords(ch.bookId, 50u) }
                                        .getOrDefault(emptyList())
                                }
                            },
                            onSwitchProvider = { text, ctx, singleWord, providerId ->
                                val ch = activeChapter ?: return@ReaderScreen
                                aiExplanation = null
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.translateTextWithProvider(
                                            text = text,
                                            sourceLang = ch.sourceLang,
                                            targetLang = ch.targetLang,
                                            contextSentence = ctx,
                                            bookId = ch.bookId,
                                            isSingleWord = singleWord,
                                            providerId = providerId,
                                        )
                                    }.onSuccess { out ->
                                        withContext(Dispatchers.Main) {
                                            translationError = null
                                            translationOutcome = out
                                        }
                                    }.onFailure { err ->
                                        withContext(Dispatchers.Main) {
                                            translationOutcome = null
                                            translationError = err.message ?: "Provider unavailable"
                                        }
                                    }
                                }
                            },
                            onExplainInContext = { sourceText, contextSentence, mode ->
                                val ch = activeChapter ?: return@ReaderScreen
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.explainInContext(
                                            text = sourceText,
                                            sourceLang = ch.sourceLang,
                                            targetLang = ch.targetLang,
                                            contextSentence = contextSentence,
                                            mode = mode,
                                        )
                                    }.onSuccess { note ->
                                        withContext(Dispatchers.Main) {
                                            aiExplanation = note
                                        }
                                    }.onFailure { err ->
                                        withContext(Dispatchers.Main) {
                                            aiExplanation = err.message ?: "Explanation unavailable"
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.padding(innerPadding),
                        )

                        2 -> DictionaryScreen(
                            cards = cards,
                            dueCards = dueCards,
                            knownWords = knownWords,
                            globalStats = globalStats,
                            bookStats = bookStats,
                            books = books,
                            exportedPreview = exportedPreview,
                            onDeleteCard = { id ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching { engine.deleteWordCard(id) }
                                    refreshAll()
                                }
                            },
                            onReviewCard = { cardId, remembered ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching { engine.recordCardReview(cardId, remembered) }
                                    refreshAll()
                                }
                            },
                            onSetWordStatus = { word, lang, status ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching { engine.markWordStatus(word, lang, status) }
                                    refreshAll()
                                }
                            },
                            onExportCards = { fmt ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching { engine.exportWordCards(null, fmt) }
                                        .onSuccess { exported ->
                                            withContext(Dispatchers.Main) {
                                                exportedPreview = exported
                                                shareText("Export SmartBook Vocabulary", exported)
                                            }
                                        }
                                        .onFailure { err ->
                                            withContext(Dispatchers.Main) {
                                                showNotice("Export failed: ${err.message}")
                                            }
                                        }
                                }
                            },
                            onDismissExport = { exportedPreview = null },
                            onSpeakText = { word -> speakSingle(word) },
                            onAutoTranslateWord = { word ->
                                withContext(Dispatchers.IO) {
                                    runCatching {
                                        engine.translateText(
                                            text = word,
                                            sourceLang = appSettings.sourceLang,
                                            targetLang = appSettings.targetLang,
                                            contextSentence = null,
                                            bookId = null,
                                            isSingleWord = true,
                                        )
                                    }.getOrNull()
                                }
                            },
                            onSaveNewCard = { word, translation, transcription, contextSentence ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.saveWordCard(
                                            word = word,
                                            translation = translation,
                                            transcription = transcription,
                                            contextSentence = contextSentence,
                                            sourceLang = appSettings.sourceLang,
                                            targetLang = appSettings.targetLang,
                                            bookId = activeChapter?.bookId,
                                        )
                                    }
                                    refreshAll()
                                }
                            },
                            onUpdateCard = { cardId, translation, transcription, contextSentence ->
                                scope.launch(Dispatchers.IO) {
                                    runCatching {
                                        engine.updateWordCard(
                                            cardId = cardId,
                                            translation = translation,
                                            transcription = transcription,
                                            contextSentence = contextSentence,
                                        )
                                    }
                                    refreshAll()
                                }
                            },
                            modifier = Modifier.padding(innerPadding),
                        )

                        else -> SettingsScreen(
                            initialSettings = appSettings,
                            offlineDictCount = offlineDictCount,
                            providerStatuses = providerStatuses,
                            statusMessage = settingsStatus,
                            onSaveSettings = { updated ->
                                settingsStore.save(updated)
                                appSettings = updated
                                scope.launch(Dispatchers.IO) {
                                    val reloaded = EngineProvider.reload(this@MainActivity)
                                    withContext(Dispatchers.Main) {
                                        engine = reloaded
                                        settingsStatus = "Settings saved and engine reloaded."
                                    }
                                }
                            },
                            onImportOfflineDict = { dictPicker.launch(arrayOf("*/*")) },
                            modifier = Modifier.padding(innerPadding),
                        )
                    }
                }

                if (showToc && activeChapter != null) {
                    val currentCh = activeChapter!!
                    val bookTitle = books.firstOrNull { it.id == currentCh.bookId }?.title ?: "Book"
                    val currentBookStats = bookStats.firstOrNull { it.bookId == currentCh.bookId }
                    ChaptersSheet(
                        bookTitle = bookTitle,
                        chapters = flatToc,
                        activeChapterPath = currentCh.chapterPath,
                        bookStats = currentBookStats,
                        onSelectChapter = { path ->
                            showToc = false
                            scope.launch(Dispatchers.IO) {
                                runCatching { engine.openChapter(currentCh.bookId, path) }
                                    .onSuccess { ch ->
                                        withContext(Dispatchers.Main) {
                                            activeChapter = ch
                                            jumpParagraphIndex = null
                                        }
                                    }
                            }
                        },
                        onOpenVocabularyStats = { selectedTab = 2 },
                        onDismiss = { showToc = false },
                    )
                }

                if (!appSettings.onboardingCompleted) {
                    OnboardingSheet(
                        initialSourceLang = appSettings.sourceLang,
                        initialTargetLang = appSettings.targetLang,
                        onComplete = { src, dst ->
                            val updated = appSettings.copy(
                                sourceLang = src,
                                targetLang = dst,
                                onboardingCompleted = true,
                            )
                            settingsStore.save(updated)
                            appSettings = updated
                        },
                        onSkip = {
                            val updated = appSettings.copy(onboardingCompleted = true)
                            settingsStore.save(updated)
                            appSettings = updated
                        },
                    )
                }
            }
        }
    }

    private fun shareText(subject: String, body: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        startActivity(Intent.createChooser(intent, subject))
    }

    private fun resolveDisplayName(uri: Uri): String? {
        contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (idx >= 0 && cursor.moveToFirst()) {
                return cursor.getString(idx)
            }
        }
        return uri.lastPathSegment
    }
}

private fun flattenToc(nodes: List<FfiChapterConfig>): List<FfiChapterConfig> {
    val out = mutableListOf<FfiChapterConfig>()
    for (node in nodes) {
        out += node
        if (node.subChapters.isNotEmpty()) {
            out += flattenToc(node.subChapters)
        }
    }
    return out
}
