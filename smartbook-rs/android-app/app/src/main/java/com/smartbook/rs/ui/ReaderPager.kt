package com.smartbook.rs.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uniffi.smartbook_core.FfiReaderParagraphView
import kotlin.math.roundToInt

/** Splits chapter paragraphs into screen-sized pages based on typography density. */
internal fun paginateParagraphs(
    paragraphs: List<FfiReaderParagraphView>,
    fontSizeSp: Float,
    lineHeightMultiplier: Float,
    showParallel: Boolean,
): List<List<FfiReaderParagraphView>> {
    if (paragraphs.isEmpty()) return emptyList()
    val scale = (18f / fontSizeSp.coerceAtLeast(12f)) * (1.45f / lineHeightMultiplier.coerceAtLeast(1.1f))
    val baseBudget = if (showParallel) 650 else 1050
    val charBudget = (baseBudget * scale).roundToInt().coerceIn(280, 1800)

    val pages = mutableListOf<List<FfiReaderParagraphView>>()
    var currentPage = mutableListOf<FfiReaderParagraphView>()
    var currentChars = 0

    for (p in paragraphs) {
        val pWeight = p.original.length + (if (showParallel) p.translation?.length ?: 0 else 0) + 60
        if (currentPage.isNotEmpty() && currentChars + pWeight > charBudget) {
            pages.add(currentPage)
            currentPage = mutableListOf()
            currentChars = 0
        }
        currentPage.add(p)
        currentChars += pWeight
    }
    if (currentPage.isNotEmpty()) {
        pages.add(currentPage)
    }
    return pages
}

/** Finds the 0-based page index containing [paragraphIndex]. */
internal fun findPageForParagraph(
    pages: List<List<FfiReaderParagraphView>>,
    paragraphIndex: UInt,
): Int {
    val idx = pages.indexOfFirst { page -> page.any { it.index == paragraphIndex } }
    return idx.coerceAtLeast(0)
}

/** Horizontal page-flip reader using Compose [HorizontalPager]. */
@Composable
fun ReaderHorizontalPager(
    paragraphs: List<FfiReaderParagraphView>,
    initialParagraphIndex: UInt,
    preferences: ReaderPreferences,
    showParallel: Boolean,
    activeTtsParagraphIndex: UInt? = null,
    onWordTap: (String, String) -> Unit,
    onParagraphLongPress: (FfiReaderParagraphView) -> Unit,
    onTranslateParagraph: (FfiReaderParagraphView) -> Unit = {},
    onSpeakParagraph: (FfiReaderParagraphView) -> Unit = {},
    onPageChanged: (firstParagraphIndex: UInt) -> Unit,
    loadMediaBytes: (String) -> ByteArray? = { null },
    modifier: Modifier = Modifier,
) {
    val pages = remember(
        paragraphs,
        preferences.fontSizeSp,
        preferences.lineHeightMultiplier,
        showParallel,
    ) {
        paginateParagraphs(
            paragraphs = paragraphs,
            fontSizeSp = preferences.fontSizeSp,
            lineHeightMultiplier = preferences.lineHeightMultiplier,
            showParallel = showParallel,
        )
    }

    if (pages.isEmpty()) return

    val initialPage = remember(pages, initialParagraphIndex) {
        findPageForParagraph(pages, initialParagraphIndex)
    }
    val pagerState = rememberPagerState(initialPage = initialPage) { pages.size }

    LaunchedEffect(pagerState.currentPage, pages) {
        val firstPara = pages.getOrNull(pagerState.currentPage)?.firstOrNull()?.index ?: 0u
        onPageChanged(firstPara)
    }

    Column(modifier = modifier.fillMaxSize()) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) { pageIdx ->
            val pageParagraphs = pages[pageIdx]
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                pageParagraphs.forEach { paragraph ->
                    ReaderParagraphBlock(
                        paragraph = paragraph,
                        preferences = preferences,
                        showParallel = showParallel,
                        isTtsActive = activeTtsParagraphIndex == paragraph.index,
                        onWordTap = { word -> onWordTap(word, paragraph.original) },
                        onParagraphLongPress = onParagraphLongPress,
                        onTranslateParagraph = onTranslateParagraph,
                        onSpeakParagraph = onSpeakParagraph,
                        loadMediaBytes = loadMediaBytes,
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Page ${pagerState.currentPage + 1} / ${pages.size}",
                fontSize = 12.sp,
                color = preferences.theme.textSecondary,
            )
            val progressPct = (((pagerState.currentPage + 1).toFloat() / pages.size) * 100).roundToInt()
            Text(
                text = "$progressPct%",
                fontSize = 12.sp,
                color = preferences.theme.textSecondary,
            )
        }
    }
}
