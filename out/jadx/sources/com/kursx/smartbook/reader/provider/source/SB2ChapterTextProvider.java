package com.kursx.smartbook.reader.provider.source;

import com.json.C14170v8;
import com.kursx.smartbook.book.text.SBBookTextProvider;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.reader.binder.SbParagraphBinder;
import com.kursx.smartbook.reader.item.ChapterItem;
import com.kursx.smartbook.reader.item.SbParagraphItem;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/SB2ChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "Lcom/kursx/smartbook/shared/model/SB;", "sb", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "<init>", "(Lcom/kursx/smartbook/shared/model/SB;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;Lcom/kursx/smartbook/common/files/FilesManager;)V", "", "e", "()Ljava/util/List;", "", C14170v8.h.f104147L, "i", "(I)Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "c", "Lcom/kursx/smartbook/shared/model/SB;", "getSb", "()Lcom/kursx/smartbook/shared/model/SB;", "Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;", "h", "()Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;", "j", "(Lcom/kursx/smartbook/reader/binder/SbParagraphBinder;)V", "binder", "Lcom/kursx/smartbook/reader/item/ChapterItem;", "Lcom/kursx/smartbook/reader/item/ChapterItem;", "chapter", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SB2ChapterTextProvider extends ChapterTextProvider<SbParagraphItem> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final C15665SB sb;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private SbParagraphBinder binder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private ChapterItem chapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SB2ChapterTextProvider(C15665SB sb, BookEntity bookEntity, Bookmark bookmark, FilesManager filesManager) {
        super(bookEntity, bookmark.m101751d());
        Intrinsics.m151744j(sb, "sb");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        Intrinsics.m151744j(filesManager, "filesManager");
        this.sb = sb;
        this.binder = new SbParagraphBinder(false, 1, null);
        this.chapter = new ChapterItem(SBBookTextProvider.INSTANCE.m100341a(filesManager, bookEntity, bookmark.m101751d()), ((Number) CollectionsKt.m151093G0(bookmark.m101751d())).intValue());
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
    public void m105832j(SbParagraphBinder sbParagraphBinder) {
        Intrinsics.m151744j(sbParagraphBinder, "<set-?>");
        this.binder = sbParagraphBinder;
    }
}
