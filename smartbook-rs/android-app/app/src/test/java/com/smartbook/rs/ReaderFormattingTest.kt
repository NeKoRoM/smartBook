package com.smartbook.rs

import com.smartbook.rs.ui.ReaderThemeMode
import com.smartbook.rs.ui.findPageForParagraph
import com.smartbook.rs.ui.paginateParagraphs
import com.smartbook.rs.ui.utf8ByteOffsetToCharIndex
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test
import uniffi.smartbook_core.FfiReaderParagraphView

class ReaderFormattingTest {
    @Test
    fun mapsAsciiAndCyrillicUtf8OffsetsAccurately() {
        val sample = "Привіт world"
        // "Привіт " = 6 Cyrillic chars (12 bytes) + 1 space (1 byte) = 13 bytes
        val start = utf8ByteOffsetToCharIndex(sample, 13)
        val end = utf8ByteOffsetToCharIndex(sample, 18)
        assertEquals("world", sample.substring(start, end))
    }

    @Test
    fun paginatesParagraphsAndFindsTargetPage() {
        val paras = (0 until 5).map { idx ->
            FfiReaderParagraphView(
                index = idx.toUInt(),
                original = "A".repeat(400),
                translation = null,
                imageRef = null,
                isHeading = false,
                words = emptyList(),
                emphases = emptyList(),
            )
        }
        val pages = paginateParagraphs(
            paras,
            fontSizeSp = 18f,
            lineHeightMultiplier = 1.45f,
            showParallel = false,
        )
        assertEquals(3, pages.size)
        assertEquals(2, findPageForParagraph(pages, 4u))
    }

    @Test
    fun readerThemesHaveDistinctBackgrounds() {
        assertNotEquals(ReaderThemeMode.LIGHT.background, ReaderThemeMode.SEPIA.background)
        assertNotEquals(ReaderThemeMode.SEPIA.background, ReaderThemeMode.AMOLED.background)
    }

    @Test
    fun buildsFfiByokConfigsSkippingBlankKeys() {
        val configs = buildFfiByokConfigs(
            AppSettings(
                deeplKey = "  ",
                openaiKey = "sk-test",
                claudeKey = "sk-ant-test",
            ),
        )
        assertEquals(2, configs.size)
        assertEquals("openai", configs[0].provider)
        assertEquals("claude", configs[1].provider)
    }
}
