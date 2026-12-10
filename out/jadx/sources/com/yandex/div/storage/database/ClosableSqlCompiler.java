package com.yandex.div.storage.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.storage.util.SqlExtensionsKt;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\f\"\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div/storage/database/ClosableSqlCompiler;", "Lcom/yandex/div/storage/database/SqlCompiler;", "Ljava/io/Closeable;", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "db", "<init>", "(Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;)V", "", "sql", "Landroid/database/sqlite/SQLiteStatement;", "E", "(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;", "", "selectionArgs", "Lcom/yandex/div/storage/database/ReadState;", "a", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/yandex/div/storage/database/ReadState;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "", "c", "Ljava/util/List;", "createdStatements", "Landroid/database/Cursor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "createdCursors", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
final class ClosableSqlCompiler implements SqlCompiler, Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DatabaseOpenHelper.Database db;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List createdStatements;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List createdCursors;

    public ClosableSqlCompiler(DatabaseOpenHelper.Database db) {
        Intrinsics.m151744j(db, "db");
        this.db = db;
        this.createdStatements = new ArrayList();
        this.createdCursors = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Cursor m124367c(ClosableSqlCompiler this$0, String sql, String[] selectionArgs) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(sql, "$sql");
        Intrinsics.m151744j(selectionArgs, "$selectionArgs");
        Cursor cursorRawQuery = this$0.db.rawQuery(sql, selectionArgs);
        this$0.createdCursors.add(cursorRawQuery);
        return cursorRawQuery;
    }

    @Override // com.yandex.div.storage.database.SqlCompiler
    /* JADX INFO: renamed from: E */
    public SQLiteStatement mo124368E(String sql) {
        Intrinsics.m151744j(sql, "sql");
        SQLiteStatement sQLiteStatementMo124357E = this.db.mo124357E(sql);
        this.createdStatements.add(sQLiteStatementMo124357E);
        return sQLiteStatementMo124357E;
    }

    @Override // com.yandex.div.storage.database.SqlCompiler
    /* JADX INFO: renamed from: a */
    public ReadState mo124369a(final String sql, final String... selectionArgs) {
        Intrinsics.m151744j(sql, "sql");
        Intrinsics.m151744j(selectionArgs, "selectionArgs");
        return new ReadState(null, new Provider() { // from class: com.yandex.div.storage.database.a
            @Override // javax.inject.Provider
            public final Object get() {
                return ClosableSqlCompiler.m124367c(this.f136604a, sql, selectionArgs);
            }
        }, 1, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Iterator it = this.createdStatements.iterator();
        while (it.hasNext()) {
            SqlExtensionsKt.m124447b((SQLiteStatement) it.next());
        }
        this.createdStatements.clear();
        for (Cursor cursor : this.createdCursors) {
            if (!cursor.isClosed()) {
                SqlExtensionsKt.m124447b(cursor);
            }
        }
        this.createdCursors.clear();
    }
}
