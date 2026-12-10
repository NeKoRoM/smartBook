package com.kursx.smartbook.reader.provider.source;

import com.json.C14170v8;
import com.kursx.fb2.Section;
import com.kursx.fb2.Tag;
import com.kursx.smartbook.book.text.EpubBookTextProvider;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import nl.siegmann.epublib.domain.EpubBook;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R&\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/EpubChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/source/XMLChapterTextProvider;", "Lnl/siegmann/epublib/domain/EpubBook;", "epub", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "<init>", "(Lnl/siegmann/epublib/domain/EpubBook;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/prefs/Preferences;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/db/repository/DividingRepository;)V", "Ljava/util/ArrayList;", "Lcom/kursx/fb2/Tag;", "Lkotlin/collections/ArrayList;", CampaignEx.JSON_KEY_AD_Q, "()Ljava/util/ArrayList;", "Lcom/kursx/fb2/Section;", "r", "()Lcom/kursx/fb2/Section;", "", C14170v8.h.f104147L, TtmlNode.TAG_P, "(I)Lcom/kursx/fb2/Tag;", "j", "Lnl/siegmann/epublib/domain/EpubBook;", "getEpub", "()Lnl/siegmann/epublib/domain/EpubBook;", "setEpub", "(Lnl/siegmann/epublib/domain/EpubBook;)V", CampaignEx.JSON_KEY_AD_K, "Ljava/util/ArrayList;", "paragraphs", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EpubChapterTextProvider extends XMLChapterTextProvider {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private EpubBook epub;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private ArrayList paragraphs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpubChapterTextProvider(EpubBook epub, BookEntity bookEntity, Bookmark bookmark, BooksDao booksDao, BookmarksDao bookmarksDao, Preferences prefs, CoroutineScope viewModelScope, DividingRepository dividingRepository) {
        super(bookEntity, bookmark.m101751d(), booksDao, bookmarksDao, prefs, viewModelScope, dividingRepository);
        Intrinsics.m151744j(epub, "epub");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(viewModelScope, "viewModelScope");
        Intrinsics.m151744j(dividingRepository, "dividingRepository");
        this.epub = epub;
        Section sectionM105819r = m105819r();
        m105863o(sectionM105819r.m99314i(", ", ". "));
        this.paragraphs = new ArrayList(m105862l(sectionM105819r, bookmark));
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Tag mo105813d(int position) {
        Object obj = this.paragraphs.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        return (Tag) obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: q, reason: from getter */
    public ArrayList getParagraphs() {
        return this.paragraphs;
    }

    /* JADX INFO: renamed from: r */
    public final Section m105819r() {
        return EpubBookTextProvider.INSTANCE.m100326p(this.epub, getBook(), getChaptersPath());
    }
}
