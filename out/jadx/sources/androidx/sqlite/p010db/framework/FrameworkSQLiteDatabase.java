package androidx.sqlite.p010db.framework;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.sqlite.p010db.SimpleSQLiteQuery;
import androidx.sqlite.p010db.SupportSQLiteCompat;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteQuery;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 G2\u00020\u0001:\u0002ijB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\b\"\u0010#J'\u0010)\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J5\u0010/\u001a\u00020%2\u0006\u0010$\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u00062\u0012\u0010.\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010-\u0018\u00010,H\u0016¢\u0006\u0004\b/\u00100JE\u00101\u001a\u00020%2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010\u00062\u0012\u0010.\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010-\u0018\u00010,H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u00104J)\u00106\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u00105\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010-0,H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00112\u0006\u00108\u001a\u00020%H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020%H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u0011H\u0017¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u000bH\u0016¢\u0006\u0004\bE\u0010\rJ\u0015\u0010G\u001a\u00020\u00112\u0006\u0010F\u001a\u00020\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0013R$\u0010Q\u001a\u00020%2\u0006\u0010M\u001a\u00020%8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010AR$\u0010V\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010Y\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bW\u0010S\"\u0004\bX\u0010UR\u0014\u0010[\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010\u0013R\u0014\u0010\\\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010\u0013R\u0016\u0010_\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010\u0013R(\u0010f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060c\u0018\u00010b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010\u0013¨\u0006k"}, m150671d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteDatabase;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "Landroid/database/sqlite/SQLiteDatabase;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "sql", "Landroidx/sqlite/db/SupportSQLiteStatement;", "E", "(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement;", "", "z", "()V", "V", "D", "B", "", "W1", "()Z", "P1", "", "numBytes", "c1", "(J)J", "query", "Landroid/database/Cursor;", "Q1", "(Ljava/lang/String;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "g0", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "S", "(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", C13832nb.f102275Q, "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "A0", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", "", "", "whereArgs", "L", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "M1", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "H", "(Ljava/lang/String;)V", "bindArgs", "a1", "(Ljava/lang/String;[Ljava/lang/Object;)V", "newVersion", "d0", "(I)Z", "Ljava/util/Locale;", CommonUrlParts.LOCALE, "l1", "(Ljava/util/Locale;)V", "cacheSize", "d2", "(I)V", "enabled", "t0", "(Z)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "sqLiteDatabase", "c", "(Landroid/database/sqlite/SQLiteDatabase;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/database/sqlite/SQLiteDatabase;", "a0", "isDbLockedByCurrentThread", "value", MobileAdsBridge.versionMethodName, "()I", "z1", "version", "v0", "()J", "setMaximumSize", "(J)V", "maximumSize", "I", "e2", "pageSize", "G1", "isReadOnly", "isOpen", "F", "()Ljava/lang/String;", "path", "c2", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "N", "()Ljava/util/List;", "attachedDbs", "Q0", "isDatabaseIntegrityOk", "Api30Impl", "Companion", "sqlite-framework_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {

    /* JADX INFO: renamed from: d */
    private static final String[] f47469d = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: f */
    private static final String[] f47470f = new String[0];

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SQLiteDatabase delegate;

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteDatabase$Api30Impl;", "", "<init>", "()V", "Landroid/database/sqlite/SQLiteDatabase;", "sQLiteDatabase", "", "sql", "", "bindArgs", "", "a", "(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/Object;)V", "sqlite-framework_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Api30Impl {

        /* JADX INFO: renamed from: a */
        public static final Api30Impl f47472a = new Api30Impl();

        private Api30Impl() {
        }

        @DoNotInline
        /* JADX INFO: renamed from: a */
        public final void m40736a(@NotNull SQLiteDatabase sQLiteDatabase, @NotNull String sql, @Nullable Object[] bindArgs) {
            Intrinsics.m151744j(sQLiteDatabase, "sQLiteDatabase");
            Intrinsics.m151744j(sql, "sql");
            sQLiteDatabase.execPerConnectionSQL(sql, bindArgs);
        }
    }

    public FrameworkSQLiteDatabase(SQLiteDatabase delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Cursor m40733d(Function4 tmp0, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        return (Cursor) tmp0.mo2346z(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Cursor m40734e(SupportSQLiteQuery query, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.m151744j(query, "$query");
        Intrinsics.m151741g(sQLiteQuery);
        query.mo40589d(new FrameworkSQLiteProgram(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: A0 */
    public long mo40325A0(String table, int conflictAlgorithm, ContentValues values) {
        Intrinsics.m151744j(table, "table");
        Intrinsics.m151744j(values, "values");
        return this.delegate.insertWithOnConflict(table, null, values, conflictAlgorithm);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: B */
    public void mo40326B() {
        this.delegate.setTransactionSuccessful();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: D */
    public void mo40327D() {
        this.delegate.endTransaction();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: E */
    public SupportSQLiteStatement mo40328E(String sql) {
        Intrinsics.m151744j(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.delegate.compileStatement(sql);
        Intrinsics.m151743i(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new FrameworkSQLiteStatement(sQLiteStatementCompileStatement);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: F */
    public String mo40329F() {
        return this.delegate.getPath();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: G1 */
    public boolean mo40330G1() {
        return this.delegate.isReadOnly();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: H */
    public void mo40331H(String sql) {
        Intrinsics.m151744j(sql, "sql");
        this.delegate.execSQL(sql);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: I */
    public long mo40332I() {
        return this.delegate.getPageSize();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: L */
    public int mo40333L(String table, String whereClause, Object[] whereArgs) {
        Intrinsics.m151744j(table, "table");
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM ");
        sb.append(table);
        if (whereClause != null && whereClause.length() != 0) {
            sb.append(" WHERE ");
            sb.append(whereClause);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        SupportSQLiteStatement supportSQLiteStatementMo40328E = mo40328E(string);
        SimpleSQLiteQuery.INSTANCE.m40709b(supportSQLiteStatementMo40328E, whereArgs);
        return supportSQLiteStatementMo40328E.mo40383O();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: M1 */
    public int mo40334M1(String table, int conflictAlgorithm, ContentValues values, String whereClause, Object[] whereArgs) {
        Intrinsics.m151744j(table, "table");
        Intrinsics.m151744j(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = whereArgs == null ? size : whereArgs.length + size;
        Object[] objArr = new Object[length];
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(f47469d[conflictAlgorithm]);
        sb.append(table);
        sb.append(" SET ");
        int i3 = 0;
        for (String str : values.keySet()) {
            sb.append(i3 > 0 ? StringUtils.COMMA : "");
            sb.append(str);
            objArr[i3] = values.get(str);
            sb.append("=?");
            i3++;
        }
        if (whereArgs != null) {
            for (int i4 = size; i4 < length; i4++) {
                objArr[i4] = whereArgs[i4 - size];
            }
        }
        if (!TextUtils.isEmpty(whereClause)) {
            sb.append(" WHERE ");
            sb.append(whereClause);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        SupportSQLiteStatement supportSQLiteStatementMo40328E = mo40328E(string);
        SimpleSQLiteQuery.INSTANCE.m40709b(supportSQLiteStatementMo40328E, objArr);
        return supportSQLiteStatementMo40328E.mo40383O();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: N */
    public List mo40335N() {
        return this.delegate.getAttachedDbs();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: P1 */
    public boolean mo40336P1() {
        return this.delegate.yieldIfContendedSafely();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: Q0 */
    public boolean mo40337Q0() {
        return this.delegate.isDatabaseIntegrityOk();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: Q1 */
    public Cursor mo40338Q1(String query) {
        Intrinsics.m151744j(query, "query");
        return mo40350g0(new SimpleSQLiteQuery(query));
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: S */
    public Cursor mo40339S(final SupportSQLiteQuery query, CancellationSignal cancellationSignal) {
        Intrinsics.m151744j(query, "query");
        SQLiteDatabase sQLiteDatabase = this.delegate;
        String query2 = query.getQuery();
        String[] strArr = f47470f;
        Intrinsics.m151741g(cancellationSignal);
        return SupportSQLiteCompat.Api16Impl.m40713d(sQLiteDatabase, query2, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return FrameworkSQLiteDatabase.m40734e(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        });
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: V */
    public void mo40340V() {
        this.delegate.beginTransactionNonExclusive();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: W1 */
    public boolean mo40341W1() {
        return this.delegate.inTransaction();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: a0 */
    public boolean mo40343a0() {
        return this.delegate.isDbLockedByCurrentThread();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: a1 */
    public void mo40344a1(String sql, Object[] bindArgs) {
        Intrinsics.m151744j(sql, "sql");
        Intrinsics.m151744j(bindArgs, "bindArgs");
        this.delegate.execSQL(sql, bindArgs);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m40735c(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.m151744j(sqLiteDatabase, "sqLiteDatabase");
        return Intrinsics.m151739e(this.delegate, sqLiteDatabase);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: c1 */
    public long mo40345c1(long numBytes) {
        this.delegate.setMaximumSize(numBytes);
        return this.delegate.getMaximumSize();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: c2 */
    public boolean mo40346c2() {
        return SupportSQLiteCompat.Api16Impl.m40712c(this.delegate);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: d0 */
    public boolean mo40347d0(int newVersion) {
        return this.delegate.needUpgrade(newVersion);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: d2 */
    public void mo40348d2(int cacheSize) {
        this.delegate.setMaxSqlCacheSize(cacheSize);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: e2 */
    public void mo40349e2(long j3) {
        this.delegate.setPageSize(j3);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: g0 */
    public Cursor mo40350g0(final SupportSQLiteQuery query) {
        Intrinsics.m151744j(query, "query");
        final Function4<SQLiteDatabase, SQLiteCursorDriver, String, SQLiteQuery, SQLiteCursor> function4 = new Function4<SQLiteDatabase, SQLiteCursorDriver, String, SQLiteQuery, SQLiteCursor>() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase$query$cursorFactory$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SQLiteCursor mo2346z(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                SupportSQLiteQuery supportSQLiteQuery = query;
                Intrinsics.m151741g(sQLiteQuery);
                supportSQLiteQuery.mo40589d(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        Cursor cursorRawQueryWithFactory = this.delegate.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return FrameworkSQLiteDatabase.m40733d(function4, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.getQuery(), f47470f, null);
        Intrinsics.m151743i(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    public int getVersion() {
        return this.delegate.getVersion();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    public boolean isOpen() {
        return this.delegate.isOpen();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: l1 */
    public void mo40351l1(Locale locale) {
        Intrinsics.m151744j(locale, "locale");
        this.delegate.setLocale(locale);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: t0 */
    public void mo40352t0(boolean enabled) {
        SupportSQLiteCompat.Api16Impl.m40714e(this.delegate, enabled);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: v0 */
    public long mo40353v0() {
        return this.delegate.getMaximumSize();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: z */
    public void mo40354z() {
        this.delegate.beginTransaction();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: z1 */
    public void mo40355z1(int i3) {
        this.delegate.setVersion(i3);
    }
}
