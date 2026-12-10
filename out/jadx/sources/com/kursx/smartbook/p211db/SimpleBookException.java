package com.kursx.smartbook.p211db;

import com.kursx.smartbook.p211db.table.BookEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0004\u0010\fB\u001f\b\u0016\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/db/SimpleBookException;", "Lcom/kursx/smartbook/db/BookException;", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "defaultMessage", "bookEntity", "Lcom/kursx/smartbook/db/table/BookEntity;", "(Ljava/lang/Exception;Ljava/lang/String;Lcom/kursx/smartbook/db/table/BookEntity;)V", "messageCode", "", "(ILcom/kursx/smartbook/db/table/BookEntity;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SimpleBookException extends BookException {
    public SimpleBookException(int i3, BookEntity bookEntity) {
        super(i3, bookEntity, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ SimpleBookException(int i3, BookEntity bookEntity, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, (i4 & 2) != 0 ? null : bookEntity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleBookException(Exception e3, String defaultMessage, BookEntity bookEntity) {
        super(e3, defaultMessage, bookEntity, (DefaultConstructorMarker) null);
        Intrinsics.m151744j(e3, "e");
        Intrinsics.m151744j(defaultMessage, "defaultMessage");
    }

    public /* synthetic */ SimpleBookException(Exception exc, String str, BookEntity bookEntity, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(exc, str, (i3 & 4) != 0 ? null : bookEntity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleBookException(String errorMessage) {
        super(errorMessage, (DefaultConstructorMarker) null);
        Intrinsics.m151744j(errorMessage, "errorMessage");
    }
}
