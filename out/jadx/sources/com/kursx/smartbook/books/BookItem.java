package com.kursx.smartbook.books;

import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/books/BookItem;", "", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "size", "", "finished", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;IZ)V", "a", "Lcom/kursx/smartbook/db/table/BookEntity;", "()Lcom/kursx/smartbook/db/table/BookEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "()I", "Z", "()Z", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookEntity bookEntity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean finished;

    public BookItem(BookEntity bookEntity, int i3, boolean z2) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        this.bookEntity = bookEntity;
        this.size = i3;
        this.finished = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final BookEntity getBookEntity() {
        return this.bookEntity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getFinished() {
        return this.finished;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSize() {
        return this.size;
    }
}
