package com.smartbook.rs.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uniffi.smartbook_core.FfiAnnotatedWord
import uniffi.smartbook_core.FfiEmphasisSpan
import uniffi.smartbook_core.FfiReaderParagraphView
import uniffi.smartbook_core.FfiWordStatus

/** Converts UTF-8 byte offsets from Rust into UTF-16 char indices for Kotlin/Compose strings. */
internal fun utf8ByteOffsetToCharIndex(text: String, byteOffset: Int): Int {
    if (byteOffset <= 0) return 0
    val bytes = text.toByteArray(Charsets.UTF_8)
    val clamped = byteOffset.coerceAtMost(bytes.size)
    return String(bytes, 0, clamped, Charsets.UTF_8).length
}

/** Parses `#RRGGBB` hex strings safely with a warm yellow fallback. */
internal fun parseHighlightColor(hex: String): Color {
    val clean = hex.trim().removePrefix("#")
    val rgb = clean.toLongOrNull(16) ?: return Color(0x88FFE082)
    return when (clean.length) {
        6 -> Color(0x88000000L or rgb)
        8 -> Color(rgb)
        else -> Color(0x88FFE082)
    }
}

/** Builds an [AnnotatedString] with clickable words, learning-word colors, and user highlights. */
internal fun buildParagraphAnnotatedString(
    text: String,
    words: List<FfiAnnotatedWord>,
    emphases: List<FfiEmphasisSpan>,
    theme: ReaderThemeMode,
    bionicReading: Boolean = false,
    onWordTap: (String) -> Unit,
): AnnotatedString = buildAnnotatedString {
    append(text)

    for (emp in emphases) {
        val start = utf8ByteOffsetToCharIndex(text, emp.startByte.toInt()).coerceIn(0, text.length)
        val end = utf8ByteOffsetToCharIndex(text, emp.endByte.toInt()).coerceIn(start, text.length)
        if (end > start) {
            addStyle(
                style = SpanStyle(background = parseHighlightColor(emp.colorHex)),
                start = start,
                end = end,
            )
        }
    }

    for (word in words) {
        val start = utf8ByteOffsetToCharIndex(text, word.startByte.toInt()).coerceIn(0, text.length)
        val end = utf8ByteOffsetToCharIndex(text, word.endByte.toInt()).coerceIn(start, text.length)
        if (end <= start) continue

        if (word.status == FfiWordStatus.LEARNING) {
            addStyle(
                style = SpanStyle(color = theme.learningWord, fontWeight = FontWeight.Medium),
                start = start,
                end = end,
            )
        }

        if (bionicReading && end - start >= 2) {
            val boldLen = ((end - start + 1) / 2).coerceIn(1, 5)
            addStyle(
                style = SpanStyle(fontWeight = FontWeight.Bold),
                start = start,
                end = (start + boldLen).coerceAtMost(end),
            )
        }

        addLink(
            clickable = LinkAnnotation.Clickable(tag = word.surface) {
                onWordTap(word.surface)
            },
            start = start,
            end = end,
        )
    }
}

/** Renders a clean, distraction-free paragraph with clickable words, highlights, TTS indicator, and inline media. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ReaderParagraphBlock(
    paragraph: FfiReaderParagraphView,
    preferences: ReaderPreferences,
    showParallel: Boolean,
    isTtsActive: Boolean = false,
    onWordTap: (String) -> Unit,
    onParagraphLongPress: (FfiReaderParagraphView) -> Unit = {},
    onTranslateParagraph: (FfiReaderParagraphView) -> Unit = {},
    onSpeakParagraph: (FfiReaderParagraphView) -> Unit = {},
    loadMediaBytes: (String) -> ByteArray? = { null },
    modifier: Modifier = Modifier,
) {
    val theme = preferences.theme
    val annotated = remember(
        paragraph.original,
        paragraph.words,
        paragraph.emphases,
        theme,
        preferences.bionicReading,
    ) {
        buildParagraphAnnotatedString(
            text = paragraph.original,
            words = paragraph.words,
            emphases = paragraph.emphases,
            theme = theme,
            bionicReading = preferences.bionicReading,
            onWordTap = onWordTap,
        )
    }
    var zoomImageBytes by remember { mutableStateOf<ByteArray?>(null) }

    val containerModifier = modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .then(
            if (isTtsActive) {
                Modifier
                    .background(theme.accent.copy(alpha = 0.14f))
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            } else {
                Modifier
            },
        )
        .combinedClickable(
            onClick = {},
            onLongClick = { onParagraphLongPress(paragraph) },
        )

    Column(modifier = containerModifier) {
        if (!paragraph.imageRef.isNullOrBlank()) {
            val mediaBytes = remember(paragraph.imageRef) {
                loadMediaBytes(paragraph.imageRef!!)
            }
            BookCoverImage(
                imageBytes = mediaBytes,
                imagePath = paragraph.imageRef,
                contentDescription = "Book illustration",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(bottom = 8.dp),
                onClick = if (mediaBytes != null) {
                    { zoomImageBytes = mediaBytes }
                } else {
                    null
                },
            )
        }

        // Mirrors item_paragraph_left.xml: [Translate icon] | Paragraph + parallel text | [Play icon]
        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {
            if (!paragraph.isHeading) {
                Icon(
                    imageVector = Icons.Default.Translate,
                    contentDescription = "Translate paragraph",
                    tint = theme.textSecondary.copy(alpha = 0.55f),
                    modifier = Modifier
                        .padding(top = 4.dp, end = 4.dp)
                        .size(18.dp)
                        .clickable { onTranslateParagraph(paragraph) },
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = annotated,
                    color = theme.textPrimary,
                    fontFamily = preferences.fontFamily.composeFont,
                    fontSize = if (paragraph.isHeading) {
                        (preferences.fontSizeSp + 4f).sp
                    } else {
                        preferences.fontSizeSp.sp
                    },
                    fontWeight = if (paragraph.isHeading) FontWeight.Bold else FontWeight.Normal,
                    lineHeight = (preferences.fontSizeSp * preferences.lineHeightMultiplier).sp,
                    modifier = Modifier.fillMaxWidth(),
                )

                if (showParallel && !paragraph.translation.isNullOrBlank()) {
                    Spacer(Modifier.height(4.dp))
                    HorizontalDivider(
                        thickness = 0.5.dp,
                        color = theme.textSecondary.copy(alpha = 0.25f),
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = paragraph.translation!!,
                        fontFamily = preferences.fontFamily.composeFont,
                        fontSize = (preferences.fontSizeSp - 2f).coerceAtLeast(12f).sp,
                        fontStyle = FontStyle.Italic,
                        lineHeight = ((preferences.fontSizeSp - 2f).coerceAtLeast(12f) * 1.35f).sp,
                        color = theme.textSecondary,
                    )
                }
            }

            if (!paragraph.isHeading) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Speak paragraph",
                    tint = if (isTtsActive) theme.accent else theme.textSecondary.copy(alpha = 0.55f),
                    modifier = Modifier
                        .padding(top = 4.dp, start = 4.dp)
                        .size(18.dp)
                        .clickable { onSpeakParagraph(paragraph) },
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        HorizontalDivider(
            thickness = 0.4.dp,
            color = theme.textSecondary.copy(alpha = 0.14f),
        )
    }

    zoomImageBytes?.let { bytes ->
        ZoomableImageDialog(
            imageBytes = bytes,
            onDismiss = { zoomImageBytes = null },
        )
    }
}
