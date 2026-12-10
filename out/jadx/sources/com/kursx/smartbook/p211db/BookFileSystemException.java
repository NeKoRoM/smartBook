package com.kursx.smartbook.p211db;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/db/BookFileSystemException;", "Lcom/kursx/smartbook/db/BookException;", "<init>", "()V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookFileSystemException extends BookException {

    /* JADX INFO: renamed from: d */
    public static final BookFileSystemException f107633d = new BookFileSystemException();

    private BookFileSystemException() {
        super("File system error", (DefaultConstructorMarker) null);
    }
}
