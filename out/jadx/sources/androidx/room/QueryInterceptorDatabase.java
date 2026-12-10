package androidx.room;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteQuery;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0011\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0018\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b)\u0010*J\u0018\u0010,\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001bH\u0096\u0001¢\u0006\u0004\b,\u0010-JF\u0010.\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0011\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fH\u0096\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b0\u0010\u0017J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u000bJ\u000f\u00107\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\u000bJ\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u000bJ\u0017\u0010;\u001a\u00020:2\u0006\u00109\u001a\u00020\fH\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020:2\u0006\u00109\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u00020:2\u0006\u00109\u001a\u00020=2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\t2\u0006\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010EJ)\u0010G\u001a\u00020\t2\u0006\u00101\u001a\u00020\f2\u0010\u0010F\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00100\u000fH\u0016¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR(\u0010S\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0P\u0018\u00010O8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bT\u0010\u0017R\u0014\u0010W\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bV\u0010\u0017R\u0014\u0010X\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bX\u0010\u0017R\u0014\u0010Z\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bY\u0010\u0017R\u0014\u0010\\\u001a\u00020\u00158WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b[\u0010\u0017R\u0014\u0010_\u001a\u00020\u001b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b]\u0010^R\u001c\u0010c\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b`\u0010^\"\u0004\ba\u0010bR\u0016\u0010f\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001c\u0010j\u001a\u00020\u00128\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010*¨\u0006k"}, m150671d2 = {"Landroidx/room/QueryInterceptorDatabase;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "delegate", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/RoomDatabase$QueryCallback;", "queryCallback", "<init>", "(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$QueryCallback;)V", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", C13832nb.f102275Q, "whereClause", "", "", "whereArgs", "", "L", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "", "W1", "()Z", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "", "A0", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "newVersion", "d0", "(I)Z", "enabled", "t0", "(Z)V", "Ljava/util/Locale;", CommonUrlParts.LOCALE, "l1", "(Ljava/util/Locale;)V", "cacheSize", "d2", "(I)V", "numBytes", "c1", "(J)J", "M1", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "P1", "sql", "Landroidx/sqlite/db/SupportSQLiteStatement;", "E", "(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteStatement;", "z", "V", "D", "B", "query", "Landroid/database/Cursor;", "Q1", "(Ljava/lang/String;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "g0", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "S", "(Landroidx/sqlite/db/SupportSQLiteQuery;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "H", "(Ljava/lang/String;)V", "bindArgs", "a1", "(Ljava/lang/String;[Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/sqlite/db/SupportSQLiteDatabase;", "c", "Ljava/util/concurrent/Executor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/room/RoomDatabase$QueryCallback;", "", "Landroid/util/Pair;", "N", "()Ljava/util/List;", "attachedDbs", "Q0", "isDatabaseIntegrityOk", "a0", "isDbLockedByCurrentThread", "isOpen", "G1", "isReadOnly", "c2", "isWriteAheadLoggingEnabled", "v0", "()J", "maximumSize", "I", "e2", "(J)V", "pageSize", "F", "()Ljava/lang/String;", "path", MobileAdsBridge.versionMethodName, "()I", "z1", "version", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QueryInterceptorDatabase implements SupportSQLiteDatabase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SupportSQLiteDatabase delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Executor queryCallbackExecutor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RoomDatabase.QueryCallback queryCallback;

    public QueryInterceptorDatabase(SupportSQLiteDatabase delegate, Executor queryCallbackExecutor, RoomDatabase.QueryCallback queryCallback) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(queryCallbackExecutor, "queryCallbackExecutor");
        Intrinsics.m151744j(queryCallback, "queryCallback");
        this.delegate = delegate;
        this.queryCallbackExecutor = queryCallbackExecutor;
        this.queryCallback = queryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m40484k(QueryInterceptorDatabase this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a("BEGIN EXCLUSIVE TRANSACTION", CollectionsKt.m151042n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m40485l(QueryInterceptorDatabase this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a("BEGIN DEFERRED TRANSACTION", CollectionsKt.m151042n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m40486m(QueryInterceptorDatabase this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a("END TRANSACTION", CollectionsKt.m151042n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m40487n(QueryInterceptorDatabase this$0, String sql) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(sql, "$sql");
        this$0.queryCallback.m40560a(sql, CollectionsKt.m151042n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m40488p(QueryInterceptorDatabase this$0, String sql, List inputArguments) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(sql, "$sql");
        Intrinsics.m151744j(inputArguments, "$inputArguments");
        this$0.queryCallback.m40560a(sql, inputArguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m40489q(QueryInterceptorDatabase this$0, String query) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(query, "$query");
        this$0.queryCallback.m40560a(query, CollectionsKt.m151042n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m40490r(QueryInterceptorDatabase this$0, SupportSQLiteQuery query, QueryInterceptorProgram queryInterceptorProgram) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(query, "$query");
        Intrinsics.m151744j(queryInterceptorProgram, "$queryInterceptorProgram");
        this$0.queryCallback.m40560a(query.getQuery(), queryInterceptorProgram.getBindArgsCache());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m40491s(QueryInterceptorDatabase this$0, SupportSQLiteQuery query, QueryInterceptorProgram queryInterceptorProgram) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(query, "$query");
        Intrinsics.m151744j(queryInterceptorProgram, "$queryInterceptorProgram");
        this$0.queryCallback.m40560a(query.getQuery(), queryInterceptorProgram.getBindArgsCache());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m40492t(QueryInterceptorDatabase this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a("TRANSACTION SUCCESSFUL", CollectionsKt.m151042n());
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: A0 */
    public long mo40325A0(String table, int conflictAlgorithm, ContentValues values) {
        Intrinsics.m151744j(table, "table");
        Intrinsics.m151744j(values, "values");
        return this.delegate.mo40325A0(table, conflictAlgorithm, values);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: B */
    public void mo40326B() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.j
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40492t(this.f47310b);
            }
        });
        this.delegate.mo40326B();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: D */
    public void mo40327D() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.g
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40486m(this.f47306b);
            }
        });
        this.delegate.mo40327D();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: E */
    public SupportSQLiteStatement mo40328E(String sql) {
        Intrinsics.m151744j(sql, "sql");
        return new QueryInterceptorStatement(this.delegate.mo40328E(sql), sql, this.queryCallbackExecutor, this.queryCallback);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: F */
    public String mo40329F() {
        return this.delegate.mo40329F();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: G1 */
    public boolean mo40330G1() {
        return this.delegate.mo40330G1();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: H */
    public void mo40331H(final String sql) {
        Intrinsics.m151744j(sql, "sql");
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.h
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40487n(this.f47307b, sql);
            }
        });
        this.delegate.mo40331H(sql);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: I */
    public long mo40332I() {
        return this.delegate.mo40332I();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: L */
    public int mo40333L(String table, String whereClause, Object[] whereArgs) {
        Intrinsics.m151744j(table, "table");
        return this.delegate.mo40333L(table, whereClause, whereArgs);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: M1 */
    public int mo40334M1(String table, int conflictAlgorithm, ContentValues values, String whereClause, Object[] whereArgs) {
        Intrinsics.m151744j(table, "table");
        Intrinsics.m151744j(values, "values");
        return this.delegate.mo40334M1(table, conflictAlgorithm, values, whereClause, whereArgs);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: N */
    public List mo40335N() {
        return this.delegate.mo40335N();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: P1 */
    public boolean mo40336P1() {
        return this.delegate.mo40336P1();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: Q0 */
    public boolean mo40337Q0() {
        return this.delegate.mo40337Q0();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: Q1 */
    public Cursor mo40338Q1(final String query) {
        Intrinsics.m151744j(query, "query");
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.o
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40489q(this.f47324b, query);
            }
        });
        return this.delegate.mo40338Q1(query);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: S */
    public Cursor mo40339S(final SupportSQLiteQuery query, CancellationSignal cancellationSignal) {
        Intrinsics.m151744j(query, "query");
        final QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        query.mo40589d(queryInterceptorProgram);
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.n
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40491s(this.f47321b, query, queryInterceptorProgram);
            }
        });
        return this.delegate.mo40350g0(query);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: V */
    public void mo40340V() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.k
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40485l(this.f47311b);
            }
        });
        this.delegate.mo40340V();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: W1 */
    public boolean mo40341W1() {
        return this.delegate.mo40341W1();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: a0 */
    public boolean mo40343a0() {
        return this.delegate.mo40343a0();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: a1 */
    public void mo40344a1(final String sql, Object[] bindArgs) {
        Intrinsics.m151744j(sql, "sql");
        Intrinsics.m151744j(bindArgs, "bindArgs");
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt.m151033e(bindArgs));
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.l
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40488p(this.f47312b, sql, arrayList);
            }
        });
        this.delegate.mo40344a1(sql, new List[]{arrayList});
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: c1 */
    public long mo40345c1(long numBytes) {
        return this.delegate.mo40345c1(numBytes);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: c2 */
    public boolean mo40346c2() {
        return this.delegate.mo40346c2();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: d0 */
    public boolean mo40347d0(int newVersion) {
        return this.delegate.mo40347d0(newVersion);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: d2 */
    public void mo40348d2(int cacheSize) {
        this.delegate.mo40348d2(cacheSize);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: e2 */
    public void mo40349e2(long j3) {
        this.delegate.mo40349e2(j3);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: g0 */
    public Cursor mo40350g0(final SupportSQLiteQuery query) {
        Intrinsics.m151744j(query, "query");
        final QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        query.mo40589d(queryInterceptorProgram);
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.m
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40490r(this.f47315b, query, queryInterceptorProgram);
            }
        });
        return this.delegate.mo40350g0(query);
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
        this.delegate.mo40351l1(locale);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: t0 */
    public void mo40352t0(boolean enabled) {
        this.delegate.mo40352t0(enabled);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: v0 */
    public long mo40353v0() {
        return this.delegate.mo40353v0();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: z */
    public void mo40354z() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.i
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorDatabase.m40484k(this.f47309b);
            }
        });
        this.delegate.mo40354z();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteDatabase
    /* JADX INFO: renamed from: z1 */
    public void mo40355z1(int i3) {
        this.delegate.mo40355z1(i3);
    }
}
