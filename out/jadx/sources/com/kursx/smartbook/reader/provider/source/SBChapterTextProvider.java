package com.kursx.smartbook.reader.provider.source;

import com.json.C14170v8;
import com.kursx.smartbook.p211db.ChapterNotFound;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.reader.binder.SbParagraphBinder;
import com.kursx.smartbook.reader.item.ChapterItem;
import com.kursx.smartbook.reader.item.SbParagraphItem;
import com.kursx.smartbook.shared.model.C15665SB;
import com.kursx.smartbook.shared.model.Chapter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/SBChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "Lcom/kursx/smartbook/shared/model/SB;", "sb", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "<init>", "(Lcom/kursx/smartbook/shared/model/SB;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;)V", "", "e", "()Ljava/util/List;", "", C14170v8.h.f104147L, "i", "(I)Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "c", "Lcom/kursx/smartbook/shared/model/SB;", "getSb", "()Lcom/kursx/smartbook/shared/model/SB;", "Lcom/kursx/smartbook/reader/item/ChapterItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/reader/item/ChapterItem;", "getChapter", "()Lcom/kursx/smartbook/reader/item/ChapterItem;", "setChapter", "(Lcom/kursx/smartbook/reader/item/ChapterItem;)V", "chapter", "Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;", "Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;", "h", "()Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;", "j", "(Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;)V", "binder", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SBChapterTextProvider extends ChapterTextProvider<SbParagraphItem> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final C15665SB sb;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ChapterItem chapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private SbParagraphBinder binder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SBChapterTextProvider(C15665SB sb, BookEntity bookEntity, Bookmark bookmark) throws ChapterNotFound {
        super(bookEntity, bookmark.m101751d());
        Intrinsics.m151744j(sb, "sb");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        this.sb = sb;
        this.binder = new SbParagraphBinder(false, 1, null);
        List listM101751d = bookmark.m101751d();
        if (listM101751d.isEmpty()) {
            throw new ChapterNotFound("Empty bookmark");
        }
        int iIntValue = ((Number) listM101751d.get(0)).intValue();
        List chapters = sb.getChapters();
        Chapter chapterM108838d = (Chapter) CollectionsKt.m151154x0(chapters == null ? CollectionsKt.m151042n() : chapters, iIntValue);
        if (chapterM108838d == null) {
            throw new ChapterNotFound(listM101751d);
        }
        int size = listM101751d.size();
        for (int i3 = 1; i3 < size; i3++) {
            iIntValue = ((Number) listM101751d.get(i3)).intValue();
            chapterM108838d = chapterM108838d.m108838d(((Number) listM101751d.get(i3)).intValue());
            if (chapterM108838d == null) {
                throw new ChapterNotFound(listM101751d);
            }
        }
        this.chapter = new ChapterItem(chapterM108838d, iIntValue);
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: e */
    protected List getParagraphs() {
        return this.chapter.getParagraphs();
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: h, reason: from getter */
    public SbParagraphBinder getBinder() {
        return this.binder;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public SbParagraphItem mo105813d(int position) {
        return (SbParagraphItem) this.chapter.getParagraphs().get(position);
    }

    /* JADX INFO: renamed from: j */
    public void m105835j(SbParagraphBinder sbParagraphBinder) {
        Intrinsics.m151744j(sbParagraphBinder, "<set-?>");
        this.binder = sbParagraphBinder;
    }
}
