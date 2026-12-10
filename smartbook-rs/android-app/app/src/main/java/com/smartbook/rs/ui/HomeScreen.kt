package com.smartbook.rs.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import uniffi.smartbook_core.FfiBookMeta
import uniffi.smartbook_core.FfiGlobalReadingStats
import uniffi.smartbook_core.FfiReadingStats

/** SmartBook Home dashboard mirroring `HomeFragment` + `HomeAdapterItem` sections. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    books: List<FfiBookMeta>,
    bookStats: List<FfiReadingStats>,
    globalStats: FfiGlobalReadingStats?,
    sourceLang: String,
    targetLang: String,
    loadCoverBytes: suspend (Long) -> ByteArray?,
    onOpenBook: (Long) -> Unit,
    onOpenAllBooks: () -> Unit,
    onOpenDictionaryReview: () -> Unit,
    onImportClick: () -> Unit,
    onLoadSampleBook: () -> Unit,
    onImportStarterBook: (filename: String, sbBytes: ByteArray, sourceLang: String, targetLang: String) -> Unit = { _, _, _, _ -> },
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val statsMap = remember(bookStats) { bookStats.associateBy { it.bookId } }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = SmartBookColors.LightBackground,
        topBar = {
            Column {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = SmartBookColors.CardWhite,
                    ),
                    title = {
                        Text(
                            "SmartBook",
                            fontWeight = FontWeight.Bold,
                            color = SmartBookColors.DarkText,
                        )
                    },
                    actions = {
                        Text(
                            text = "${sourceLang.uppercase()} ⇄ ${targetLang.uppercase()}",
                            style = MaterialTheme.typography.labelLarge,
                            color = SmartBookColors.BrandBlue,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .padding(end = 14.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFEAF4FE))
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    },
                )
                HorizontalDivider(thickness = 0.5.dp, color = SmartBookColors.CardBorder)
            }
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            if (books.isNotEmpty()) {
                item(key = "home_bookmarks_header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            "Continue Reading",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                        TextButton(onClick = onOpenAllBooks) {
                            Text("All books (${books.size})")
                        }
                    }
                }

                item(key = "home_bookmarks_carousel") {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(books.take(6), key = { "home_book_${it.id}" }) { book ->
                            val stat = statsMap[book.id]
                            val progress = when {
                                stat?.finished == true -> 1f
                                book.totalWords > 0u && stat != null ->
                                    (stat.wordsRead.toFloat() / book.totalWords.toFloat()).coerceIn(0f, 1f)
                                else -> 0f
                            }
                            var coverBytes by remember(book.id) { mutableStateOf<ByteArray?>(null) }
                            LaunchedEffect(book.id) {
                                coverBytes = withContext(Dispatchers.IO) { loadCoverBytes(book.id) }
                            }

                            Card(
                                colors = CardDefaults.cardColors(containerColor = SmartBookColors.CardWhite),
                                modifier = Modifier
                                    .width(154.dp)
                                    .clickable { onOpenBook(book.id) },
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(140.dp),
                                    ) {
                                        BookCoverImage(
                                            imageBytes = coverBytes,
                                            imagePath = book.coverPath,
                                            contentDescription = book.title,
                                            modifier = Modifier.fillMaxSize(),
                                        )
                                        Text(
                                            text = "${book.sourceLang.uppercase()}→${book.targetLang.uppercase()}",
                                            color = Color.White,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .align(Alignment.BottomEnd)
                                                .padding(4.dp)
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(SmartBookColors.BadgeOverlay)
                                                .padding(horizontal = 4.dp, vertical = 1.dp),
                                        )
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        book.title,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    LinearProgressIndicator(
                                        progress = { progress },
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item(key = "home_import_card") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SmartBookColors.CardWhite),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = null,
                                tint = SmartBookColors.BrandBlue,
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Import Your Own Book",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                        Text(
                            "Supports FB2, FB2.ZIP, EPUB, TXT, SRT subtitles, SB and SB2.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SmartBookColors.GrayText,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = onImportClick,
                                modifier = Modifier.weight(1f),
                            ) {
                                Text("Add Book")
                            }
                            OutlinedButton(
                                onClick = onLoadSampleBook,
                                modifier = Modifier.weight(1f),
                            ) {
                                Icon(
                                    Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Sample")
                            }
                        }
                    }
                }
            }

            item(key = "home_catalog_section") {
                Text(
                    "Free Starter Catalog",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = SmartBookColors.DarkText,
                )
                Spacer(Modifier.height(8.dp))
                val starterCatalog = remember(sourceLang, targetLang) {
                    builtinStarterCatalog(sourceLang, targetLang)
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(starterCatalog, key = { it.slug }) { entry ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = SmartBookColors.CardWhite),
                            modifier = Modifier
                                .width(176.dp)
                                .clickable {
                                    onImportStarterBook(
                                        "${entry.slug}.sb",
                                        entry.sbJson.toByteArray(Charsets.UTF_8),
                                        entry.sourceLang,
                                        entry.targetLang,
                                    )
                                },
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Surface(
                                        color = SmartBookColors.BrandBlue,
                                        shape = RoundedCornerShape(4.dp),
                                    ) {
                                        Text(
                                            text = entry.level,
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        )
                                    }
                                    Text(
                                        text = "${entry.sourceLang.uppercase()}→${entry.targetLang.uppercase()}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SmartBookColors.GrayText,
                                    )
                                }
                                Text(
                                    text = entry.title,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = entry.author,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SmartBookColors.GrayText,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "Tap to read →",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SmartBookColors.BrandBlue,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                        }
                    }
                }
            }

            if (globalStats != null) {
                item(key = "home_vocab_card") {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = SmartBookColors.CardWhite),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenDictionaryReview() },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f),
                            ) {
                                Icon(
                                    Icons.Default.School,
                                    contentDescription = null,
                                    tint = SmartBookColors.BrandBlue,
                                )
                                Spacer(Modifier.width(10.dp))
                                Column {
                                    Text(
                                        "Vocabulary & Flashcards",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                    )
                                    Text(
                                        "${globalStats.totalWordCards} cards · ${globalStats.dueReviewCards} due for review",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SmartBookColors.GrayText,
                                    )
                                }
                            }
                            TextButton(onClick = onOpenDictionaryReview) { Text("Review") }
                        }
                    }
                }
            }

            item(key = "home_sites_card") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SmartBookColors.CardWhite),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Public,
                                contentDescription = null,
                                tint = SmartBookColors.BrandBlue,
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Free Parallel & E-Book Libraries",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                        listOf(
                            "smart-book.net (75,000+ parallel books)" to "https://smart-book.net/pl",
                            "gutenberg.org (Free EPUB & TXT)" to "https://www.gutenberg.org",
                        ).forEach { (label, url) ->
                            Text(
                                text = label,
                                color = SmartBookColors.BrandBlue,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                                    }
                                    .padding(vertical = 4.dp),
                            )
                        }
                    }
                }
            }

            item(key = "home_all_books_btn") {
                OutlinedButton(
                    onClick = onOpenAllBooks,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(Icons.AutoMirrored.Filled.LibraryBooks, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Open Full Library (${books.size})")
                }
            }
        }
    }
}

private data class StarterCatalogEntry(
    val slug: String,
    val title: String,
    val author: String,
    val level: String,
    val sourceLang: String,
    val targetLang: String,
    val sbJson: String,
)

private fun builtinStarterCatalog(sourceLang: String, targetLang: String): List<StarterCatalogEntry> {
    val src = sourceLang.trim().lowercase().ifEmpty { "en" }
    val dst = targetLang.trim().lowercase().ifEmpty { "uk" }
    val dir = "$src-$dst"
    return listOf(
        StarterCatalogEntry(
            slug = "starlight_harbor",
            title = "The Starlight Harbor",
            author = "SmartBook Classics",
            level = "A2",
            sourceLang = src,
            targetLang = dst,
            sbJson = """{"name":"The Starlight Harbor","author":"SmartBook Classics","direction":"$dir","chapters":[{"chapterName":"Chapter 1: Arrival","paragraphs":[{"en":"The starlight illuminated the quiet harbor.","ru":"Зоряне світло освітило тиху гавань."},{"en":"A distant beacon guided the ship home through the mist.","ru":"Далекий маяк вів корабель додому крізь туман."},{"en":"Sailors gathered along the stone pier to share stories.","ru":"Моряки зібралися вздовж кам'яного причалу, щоб поділитися історіями."}]}]}""",
        ),
        StarterCatalogEntry(
            slug = "coffee_in_kyiv",
            title = "Morning Coffee in Kyiv",
            author = "SmartBook Originals",
            level = "B1",
            sourceLang = src,
            targetLang = dst,
            sbJson = """{"name":"Morning Coffee in Kyiv","author":"SmartBook Originals","direction":"$dir","chapters":[{"chapterName":"Chapter 1: The Bookshop","paragraphs":[{"en":"Rain tapped softly against the tall cafe window.","ru":"Дощ тихо стукав у високе вікно кав'ярні."},{"en":"She opened her notebook and underlined an unfamiliar phrase.","ru":"Вона відкрила нотатник і підкреслила незнайому фразу."},{"en":"A warm aroma of roasted beans filled the quiet room.","ru":"Теплий аромат обсмажених зерен наповнив тиху кімнату."}]}]}""",
        ),
        StarterCatalogEntry(
            slug = "alice_ch1",
            title = "Alice's Adventures — Ch. 1",
            author = "Lewis Carroll",
            level = "B2",
            sourceLang = src,
            targetLang = dst,
            sbJson = """{"name":"Alice's Adventures — Ch. 1","author":"Lewis Carroll","direction":"$dir","chapters":[{"chapterName":"Down the Rabbit-Hole","paragraphs":[{"en":"Alice was beginning to get very tired of sitting by her sister on the bank.","ru":"Аліса вже почала дуже втомлюватися сидіти поруч із сестрою на березі."},{"en":"Suddenly a White Rabbit with pink eyes ran close by her.","ru":"Раптом повз неї пробіг Білий Кролик із рожевими очима."},{"en":"She noticed that the Rabbit actually took a watch out of its waistcoat-pocket.","ru":"Вона помітила, що Кролик справді дістав годинник із кишені жилета."}]}]}""",
        ),
    )
}
