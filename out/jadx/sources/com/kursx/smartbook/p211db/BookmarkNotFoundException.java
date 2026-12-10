package com.kursx.smartbook.p211db;

import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/db/BookmarkNotFoundException;", "Lcom/kursx/smartbook/db/BookException;", "<init>", "()V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookmarkNotFoundException extends BookException {

    /* JADX INFO: renamed from: d */
    public static final BookmarkNotFoundException f107635d = new BookmarkNotFoundException();

    private BookmarkNotFoundException() {
        super(R.string.f117549K, (BookEntity) null, 2, (DefaultConstructorMarker) null);
    }
}
