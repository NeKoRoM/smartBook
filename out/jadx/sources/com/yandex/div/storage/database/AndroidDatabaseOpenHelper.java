package com.yandex.div.storage.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.Assert;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\f\b\u0010\u0018\u00002\u00020\u0001:\u0003)*+B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100 8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006,"}, m150671d2 = {"Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper;", "Lcom/yandex/div/storage/database/DatabaseOpenHelper;", "Landroid/content/Context;", "context", "", "name", "", "version", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$CreateCallback;", "ccb", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$UpgradeCallback;", "ucb", "<init>", "(Landroid/content/Context;Ljava/lang/String;ILcom/yandex/div/storage/database/DatabaseOpenHelper$CreateCallback;Lcom/yandex/div/storage/database/DatabaseOpenHelper$UpgradeCallback;)V", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$OpenCloseInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/database/sqlite/SQLiteDatabase;)Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$OpenCloseInfo;", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "c", "(Landroid/database/sqlite/SQLiteDatabase;)Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "Landroid/database/sqlite/SQLiteOpenHelper;", "a", "Landroid/database/sqlite/SQLiteOpenHelper;", "mSQLiteOpenHelper", "Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$DatabaseManager;", "Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$DatabaseManager;", "databaseManager", "", "Ljava/lang/Object;", "mOpenCloseLock", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Map;", "mOpenCloseInfoMap", "getReadableDatabase", "()Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "readableDatabase", "getWritableDatabase", "writableDatabase", "AndroidSQLiteDatabase", "DatabaseManager", "OpenCloseInfo", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class AndroidDatabaseOpenHelper implements DatabaseOpenHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteOpenHelper mSQLiteOpenHelper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DatabaseManager databaseManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object mOpenCloseLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map mOpenCloseInfoMap;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJm\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\b2\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m150671d2 = {"Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$AndroidSQLiteDatabase;", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "Landroid/database/sqlite/SQLiteDatabase;", "mDb", "Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$OpenCloseInfo;", "mOpenCloseInfo", "<init>", "(Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper;Landroid/database/sqlite/SQLiteDatabase;Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$OpenCloseInfo;)V", "", "sql", "", "H", "(Ljava/lang/String;)V", C13832nb.f102275Q, "", "columns", "selection", "selectionArgs", "groupBy", "having", "orderBy", "limit", "Landroid/database/Cursor;", "b1", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "query", "rawQuery", "(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;", "z", "()V", "B", "D", "Landroid/database/sqlite/SQLiteStatement;", "E", "(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/database/sqlite/SQLiteDatabase;", "c", "Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$OpenCloseInfo;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private final class AndroidSQLiteDatabase implements DatabaseOpenHelper.Database {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final SQLiteDatabase mDb;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final OpenCloseInfo mOpenCloseInfo;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AndroidDatabaseOpenHelper f136549d;

        public AndroidSQLiteDatabase(AndroidDatabaseOpenHelper androidDatabaseOpenHelper, SQLiteDatabase mDb, OpenCloseInfo mOpenCloseInfo) {
            Intrinsics.m151744j(mDb, "mDb");
            Intrinsics.m151744j(mOpenCloseInfo, "mOpenCloseInfo");
            this.f136549d = androidDatabaseOpenHelper;
            this.mDb = mDb;
            this.mOpenCloseInfo = mOpenCloseInfo;
        }

        @Override // com.yandex.div.storage.database.DatabaseOpenHelper.Database
        /* JADX INFO: renamed from: B */
        public void mo124355B() {
            this.mDb.setTransactionSuccessful();
        }

        @Override // com.yandex.div.storage.database.DatabaseOpenHelper.Database
        /* JADX INFO: renamed from: D */
        public void mo124356D() {
            this.mDb.endTransaction();
        }

        @Override // com.yandex.div.storage.database.DatabaseOpenHelper.Database
        /* JADX INFO: renamed from: E */
        public SQLiteStatement mo124357E(String sql) {
            Intrinsics.m151744j(sql, "sql");
            SQLiteStatement sQLiteStatementCompileStatement = this.mDb.compileStatement(sql);
            Intrinsics.m151743i(sQLiteStatementCompileStatement, "mDb.compileStatement(sql)");
            return sQLiteStatementCompileStatement;
        }

        @Override // com.yandex.div.storage.database.DatabaseOpenHelper.Database
        /* JADX INFO: renamed from: H */
        public void mo124358H(String sql) {
            Intrinsics.m151744j(sql, "sql");
            this.mDb.execSQL(sql);
        }

        @Override // com.yandex.div.storage.database.DatabaseOpenHelper.Database
        /* JADX INFO: renamed from: b1 */
        public Cursor mo124359b1(String table, String[] columns, String selection, String[] selectionArgs, String groupBy, String having, String orderBy, String limit) {
            Intrinsics.m151744j(table, "table");
            Cursor cursorQuery = this.mDb.query(table, columns, selection, selectionArgs, groupBy, having, orderBy, limit);
            Intrinsics.m151743i(cursorQuery, "mDb.query(table, columns…, having, orderBy, limit)");
            return cursorQuery;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f136549d.databaseManager.m124361a(this.mDb);
        }

        @Override // com.yandex.div.storage.database.DatabaseOpenHelper.Database
        public Cursor rawQuery(String query, String[] selectionArgs) {
            Intrinsics.m151744j(query, "query");
            Cursor cursorRawQuery = this.mDb.rawQuery(query, selectionArgs);
            Intrinsics.m151743i(cursorRawQuery, "mDb.rawQuery(query, selectionArgs)");
            return cursorRawQuery;
        }

        @Override // com.yandex.div.storage.database.DatabaseOpenHelper.Database
        /* JADX INFO: renamed from: z */
        public void mo124360z() {
            this.mDb.beginTransaction();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$DatabaseManager;", "", "Landroid/database/sqlite/SQLiteOpenHelper;", "databaseHelper", "<init>", "(Landroid/database/sqlite/SQLiteOpenHelper;)V", "Landroid/database/sqlite/SQLiteDatabase;", "c", "()Landroid/database/sqlite/SQLiteDatabase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mDb", "", "a", "(Landroid/database/sqlite/SQLiteDatabase;)V", "Landroid/database/sqlite/SQLiteOpenHelper;", "", "Ljava/lang/Thread;", "Ljava/util/Set;", "readableUsers", "", "I", "readableUsersCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/database/sqlite/SQLiteDatabase;", "readableDatabase", "e", "writableUsers", "f", "writableUsersCount", "g", "writableDatabase", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class DatabaseManager {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SQLiteOpenHelper databaseHelper;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Set readableUsers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int readableUsersCount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private SQLiteDatabase readableDatabase;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Set writableUsers;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int writableUsersCount;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private SQLiteDatabase writableDatabase;

        public DatabaseManager(SQLiteOpenHelper databaseHelper) {
            Intrinsics.m151744j(databaseHelper, "databaseHelper");
            this.databaseHelper = databaseHelper;
            this.readableUsers = new LinkedHashSet();
            this.writableUsers = new LinkedHashSet();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m124361a(SQLiteDatabase mDb) {
            try {
                Intrinsics.m151744j(mDb, "mDb");
                if (Intrinsics.m151739e(mDb, this.writableDatabase)) {
                    this.writableUsers.remove(Thread.currentThread());
                    if (this.writableUsers.isEmpty()) {
                        while (true) {
                            int i3 = this.writableUsersCount;
                            this.writableUsersCount = i3 - 1;
                            if (i3 <= 0) {
                                break;
                            }
                            SQLiteDatabase sQLiteDatabase = this.writableDatabase;
                            Intrinsics.m151741g(sQLiteDatabase);
                            sQLiteDatabase.close();
                        }
                    }
                } else if (Intrinsics.m151739e(mDb, this.readableDatabase)) {
                    this.readableUsers.remove(Thread.currentThread());
                    if (this.readableUsers.isEmpty()) {
                        while (true) {
                            int i4 = this.readableUsersCount;
                            this.readableUsersCount = i4 - 1;
                            if (i4 <= 0) {
                                break;
                            }
                            SQLiteDatabase sQLiteDatabase2 = this.readableDatabase;
                            Intrinsics.m151741g(sQLiteDatabase2);
                            sQLiteDatabase2.close();
                        }
                    }
                } else {
                    Assert.m123222k("Trying to close unknown database from DatabaseManager");
                    mDb.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public final synchronized SQLiteDatabase m124362b() {
            SQLiteDatabase sQLiteDatabase;
            this.readableDatabase = this.databaseHelper.getReadableDatabase();
            this.readableUsersCount++;
            Set set = this.readableUsers;
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.m151743i(threadCurrentThread, "currentThread()");
            set.add(threadCurrentThread);
            sQLiteDatabase = this.readableDatabase;
            Intrinsics.m151741g(sQLiteDatabase);
            return sQLiteDatabase;
        }

        /* JADX INFO: renamed from: c */
        public final synchronized SQLiteDatabase m124363c() {
            SQLiteDatabase sQLiteDatabase;
            this.writableDatabase = this.databaseHelper.getWritableDatabase();
            this.writableUsersCount++;
            Set set = this.writableUsers;
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.m151743i(threadCurrentThread, "currentThread()");
            set.add(threadCurrentThread);
            sQLiteDatabase = this.writableDatabase;
            Intrinsics.m151741g(sQLiteDatabase);
            return sQLiteDatabase;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/storage/database/AndroidDatabaseOpenHelper$OpenCloseInfo;", "", "<init>", "()V", "", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "currentlyOpenedCount", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class OpenCloseInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int currentlyOpenedCount;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCurrentlyOpenedCount() {
            return this.currentlyOpenedCount;
        }

        /* JADX INFO: renamed from: b */
        public final void m124365b(int i3) {
            this.currentlyOpenedCount = i3;
        }
    }

    public AndroidDatabaseOpenHelper(Context context, String name, int i3, final DatabaseOpenHelper.CreateCallback ccb, final DatabaseOpenHelper.UpgradeCallback ucb) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(ccb, "ccb");
        Intrinsics.m151744j(ucb, "ucb");
        this.mOpenCloseLock = new Object();
        this.mOpenCloseInfoMap = new HashMap();
        SQLiteOpenHelper sQLiteOpenHelper = new SQLiteOpenHelper(context, name, i3) { // from class: com.yandex.div.storage.database.AndroidDatabaseOpenHelper.1
            @Override // android.database.sqlite.SQLiteOpenHelper
            public void onConfigure(SQLiteDatabase db) {
                Intrinsics.m151744j(db, "db");
                db.setForeignKeyConstraintsEnabled(true);
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public void onCreate(SQLiteDatabase sqLiteDatabase) {
                Intrinsics.m151744j(sqLiteDatabase, "sqLiteDatabase");
                ccb.mo124320a(this.m124354c(sqLiteDatabase));
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
                Intrinsics.m151744j(sqLiteDatabase, "sqLiteDatabase");
                ucb.mo124321a(this.m124354c(sqLiteDatabase), oldVersion, newVersion);
            }
        };
        this.mSQLiteOpenHelper = sQLiteOpenHelper;
        this.databaseManager = new DatabaseManager(sQLiteOpenHelper);
    }

    /* JADX INFO: renamed from: b */
    private OpenCloseInfo m124353b(SQLiteDatabase sqLiteDatabase) {
        OpenCloseInfo openCloseInfo;
        synchronized (this.mOpenCloseLock) {
            try {
                openCloseInfo = (OpenCloseInfo) this.mOpenCloseInfoMap.get(sqLiteDatabase);
                if (openCloseInfo == null) {
                    openCloseInfo = new OpenCloseInfo();
                    this.mOpenCloseInfoMap.put(sqLiteDatabase, openCloseInfo);
                }
                openCloseInfo.m124365b(openCloseInfo.getCurrentlyOpenedCount() + 1);
                openCloseInfo.getCurrentlyOpenedCount();
            } catch (Throwable th) {
                throw th;
            }
        }
        return openCloseInfo;
    }

    /* JADX INFO: renamed from: c */
    public DatabaseOpenHelper.Database m124354c(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.m151744j(sqLiteDatabase, "sqLiteDatabase");
        return new AndroidSQLiteDatabase(this, sqLiteDatabase, m124353b(sqLiteDatabase));
    }

    @Override // com.yandex.div.storage.database.DatabaseOpenHelper
    public DatabaseOpenHelper.Database getReadableDatabase() {
        return m124354c(this.databaseManager.m124362b());
    }

    @Override // com.yandex.div.storage.database.DatabaseOpenHelper
    public DatabaseOpenHelper.Database getWritableDatabase() {
        return m124354c(this.databaseManager.m124363c());
    }
}
