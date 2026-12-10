package com.kursx.smartbook.p211db.repository;

import com.google.gson.Gson;
import com.json.C12918ad;
import com.json.C13474fc;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.model.BookConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JW\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/db/repository/BooksRepository;", "", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "<init>", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "", C12918ad.f95477p, "bookName", "author", C13474fc.c.f100190b, "Lcom/kursx/smartbook/shared/model/BookConfig;", "config", "encoding", "", "version", "splitter", "Lcom/kursx/smartbook/db/table/BookEntity;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/model/BookConfig;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/kursx/smartbook/db/table/BookEntity;", "Lcom/kursx/smartbook/db/DatabaseHelper;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BooksRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    public BooksRepository(DatabaseHelper databaseHelper) {
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        this.databaseHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: a */
    public final BookEntity m101566a(String lang, String bookName, String author, String fileName, BookConfig config, String encoding, Float version, String splitter) {
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(bookName, "bookName");
        Intrinsics.m151744j(author, "author");
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(splitter, "splitter");
        String strM87090v = new Gson().m87090v(config);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        BookEntity bookEntity = new BookEntity(lang, bookName, author, fileName, strM87090v, encoding);
        if (version != null) {
            bookEntity.m101699c0(version.floatValue());
        }
        bookEntity.m101692Y(splitter);
        this.databaseHelper.mo101351e().mo101449o(bookEntity);
        return bookEntity;
    }
}
