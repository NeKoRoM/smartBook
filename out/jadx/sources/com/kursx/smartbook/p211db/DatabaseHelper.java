package com.kursx.smartbook.p211db;

import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J@\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2&\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\nH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/db/DatabaseHelper;", "", "Landroid/database/sqlite/SQLiteDatabase;", "getWritableDatabase", "()Landroid/database/sqlite/SQLiteDatabase;", "", "clear", "()V", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lkotlin/Function4;", "", "", "", "callback", "a", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database", "oldVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/database/sqlite/SQLiteDatabase;I)V", "Lcom/kursx/smartbook/db/dao/BooksDao;", "e", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "c", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/db/dao/WordsDao;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/db/dao/WordsDao;", "sbWordsDao", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface DatabaseHelper {
    /* JADX INFO: renamed from: a */
    Object mo101347a(ReadingTimeRepository readingTimeRepository, Function4 function4, Continuation continuation);

    /* JADX INFO: renamed from: b */
    WordsDao mo101348b();

    /* JADX INFO: renamed from: c */
    BookmarksDao mo101349c();

    void clear();

    /* JADX INFO: renamed from: d */
    void mo101350d(SQLiteDatabase database, int oldVersion);

    /* JADX INFO: renamed from: e */
    BooksDao mo101351e();

    SQLiteDatabase getWritableDatabase();
}
