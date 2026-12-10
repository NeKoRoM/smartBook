package com.kursx.smartbook.p211db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u0019J$\u0010\u001e\u001a\u00020\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0\u001bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/db/OldDBImport;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/dao/BooksDao;)V", "Landroid/database/sqlite/SQLiteDatabase;", "db", "", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "database", "", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Lkotlin/Function1;", "", "bookFileExisis", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/DatabaseHelper;", "c", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/dao/BooksDao;", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "f", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "dbWordsDao", "Landroid/database/sqlite/SQLiteDatabase;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OldDBImport extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final SBWordsDao dbWordsDao;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OldDBImport(Context context, DatabaseHelper dbHelper, Preferences prefs, BooksDao booksDao) {
        super(context, "old_db.sqlite", (SQLiteDatabase.CursorFactory) null, 127);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(booksDao, "booksDao");
        this.dbHelper = dbHelper;
        this.prefs = prefs;
        this.booksDao = booksDao;
        WordsDao wordsDaoMo101348b = dbHelper.mo101348b();
        Intrinsics.m151742h(wordsDaoMo101348b, "null cannot be cast to non-null type com.kursx.smartbook.db.dao.sb.SBWordsDao");
        SBWordsDao sBWordsDao = (SBWordsDao) wordsDaoMo101348b;
        this.dbWordsDao = sBWordsDao;
        this.database = sBWordsDao.getDatabase();
    }

    /* JADX INFO: renamed from: e */
    public final Object m101380e(Function1 function1, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new OldDBImport$migrateBooks$2(this, function1, null), continuation);
    }

    /* JADX INFO: renamed from: g */
    public final Object m101381g(Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new OldDBImport$migrateTime$2(this, null), continuation);
    }

    /* JADX INFO: renamed from: h */
    public final Object m101382h(Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new OldDBImport$migrateWords$2(this, null), continuation);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion) {
        Intrinsics.m151744j(database, "database");
        this.dbHelper.mo101350d(database, oldVersion);
    }
}
