package com.kursx.smartbook.p211db;

import com.kursx.smartbook.p211db.table.BookEntity;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/db/BookIOException;", "Lcom/kursx/smartbook/db/BookException;", "e", "Ljava/io/IOException;", "bookEntity", "Lcom/kursx/smartbook/db/table/BookEntity;", "<init>", "(Ljava/io/IOException;Lcom/kursx/smartbook/db/table/BookEntity;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookIOException extends BookException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookIOException(IOException e3, BookEntity bookEntity) {
        super(e3, bookEntity, (DefaultConstructorMarker) null);
        Intrinsics.m151744j(e3, "e");
        Intrinsics.m151744j(bookEntity, "bookEntity");
    }
}
