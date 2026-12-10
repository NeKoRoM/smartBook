package com.kursx.smartbook.p211db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.json.C12918ad;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/LangsDao;", "", "Landroid/database/sqlite/SQLiteDatabase;", "database", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "Lcom/kursx/smartbook/db/table/LangEntity;", C12918ad.f95477p, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/LangEntity;)I", "e", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "", "c", "(Lcom/kursx/smartbook/db/table/BookEntity;)Ljava/util/List;", "a", "Landroid/database/sqlite/SQLiteDatabase;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LangsDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    public LangsDao(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        this.database = database;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final LangEntity m101461d(int i3, int i4, int i5, Cursor cursor, int i6, BookEntity bookEntity, Cursor map) {
        Intrinsics.m151744j(map, "$this$map");
        String string = map.getString(i3);
        Intrinsics.m151743i(string, "getString(...)");
        LangEntity langEntity = new LangEntity(string, map.getString(i4), map.getString(i5));
        langEntity.setId(cursor.getInt(i6));
        langEntity.m101778e(bookEntity);
        return langEntity;
    }

    /* JADX INFO: renamed from: b */
    public final int m101462b(LangEntity lang) {
        Intrinsics.m151744j(lang, "lang");
        ContentValues contentValues = new ContentValues();
        contentValues.put(C12918ad.f95477p, lang.getLang());
        contentValues.put("name", lang.getName());
        contentValues.put("author", lang.getAuthor());
        BookEntity bookEntity = lang.getBookEntity();
        contentValues.put("book", bookEntity != null ? bookEntity.getFilename() : null);
        int iInsert = (int) this.database.insert(C12918ad.f95477p, null, contentValues);
        lang.setId(iInsert);
        return iInsert;
    }

    /* JADX INFO: renamed from: c */
    public final List m101463c(final BookEntity book) {
        Intrinsics.m151744j(book, "book");
        final Cursor cursorRawQuery = this.database.rawQuery("SELECT * FROM lang WHERE book = ?", new String[]{book.getFilename()});
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex(BaseEntity.f107935ID);
            final int columnIndex2 = cursorRawQuery.getColumnIndex(C12918ad.f95477p);
            final int columnIndex3 = cursorRawQuery.getColumnIndex("name");
            final int columnIndex4 = cursorRawQuery.getColumnIndex("author");
            Intrinsics.m151741g(cursorRawQuery);
            List listM108737i = ExtensionsKt.m108737i(cursorRawQuery, new Function1() { // from class: com.kursx.smartbook.db.dao.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LangsDao.m101461d(columnIndex2, columnIndex3, columnIndex4, cursorRawQuery, columnIndex, book, (Cursor) obj);
                }
            });
            CloseableKt.m151481a(cursorRawQuery, null);
            return listM108737i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m101464e(LangEntity lang) {
        Intrinsics.m151744j(lang, "lang");
        ContentValues contentValues = new ContentValues();
        contentValues.put(C12918ad.f95477p, lang.getLang());
        contentValues.put("name", lang.getName());
        contentValues.put("author", lang.getAuthor());
        BookEntity bookEntity = lang.getBookEntity();
        contentValues.put("book", bookEntity != null ? bookEntity.getFilename() : null);
        return this.database.update(C12918ad.f95477p, contentValues, "_id = ?", new String[]{String.valueOf(lang.getId())});
    }
}
