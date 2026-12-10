package com.kursx.smartbook.reader.binder;

import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.item.ReaderItem;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/reader/binder/SectionChildBinder;", "Lcom/kursx/smartbook/reader/binder/ReaderItemBinder;", "Lcom/kursx/smartbook/reader/item/ReaderItem;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "item", "", "c", "(Lcom/kursx/smartbook/reader/item/ReaderItem;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/reader/item/ReaderItem;)Ljava/lang/Void;", "a", "Lcom/kursx/smartbook/db/table/BookEntity;", "getBookEntity", "()Lcom/kursx/smartbook/db/table/BookEntity;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SectionChildBinder extends ReaderItemBinder<ReaderItem> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookEntity bookEntity;

    public SectionChildBinder(BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        this.bookEntity = bookEntity;
    }

    @Override // com.kursx.smartbook.reader.binder.ReaderItemBinder
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ String mo105243b(Object obj) {
        return (String) m105249d((ReaderItem) obj);
    }

    @Override // com.kursx.smartbook.reader.binder.ReaderItemBinder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String mo105242a(ReaderItem item) {
        Intrinsics.m151744j(item, "item");
        return item.mo105584a();
    }

    /* JADX INFO: renamed from: d */
    public Void m105249d(ReaderItem item) {
        Intrinsics.m151744j(item, "item");
        return null;
    }
}
