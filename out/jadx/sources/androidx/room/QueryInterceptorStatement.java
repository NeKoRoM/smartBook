package androidx.room;

import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00100R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, m150671d2 = {"Landroidx/room/QueryInterceptorStatement;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "delegate", "", "sqlStatement", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/RoomDatabase$QueryCallback;", "queryCallback", "<init>", "(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$QueryCallback;)V", "", "bindIndex", "", "value", "", "j", "(ILjava/lang/Object;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "execute", "O", "()I", "", "u1", "()J", "m0", "e1", "()Ljava/lang/String;", "index", "C0", "(I)V", "u0", "(IJ)V", "", "T0", "(ID)V", "f", "(ILjava/lang/String;)V", "", "x0", "(I[B)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/sqlite/db/SupportSQLiteStatement;", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/concurrent/Executor;", "Landroidx/room/RoomDatabase$QueryCallback;", "", "g", "Ljava/util/List;", "bindArgsCache", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QueryInterceptorStatement implements SupportSQLiteStatement {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SupportSQLiteStatement delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String sqlStatement;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Executor queryCallbackExecutor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final RoomDatabase.QueryCallback queryCallback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List bindArgsCache;

    public QueryInterceptorStatement(SupportSQLiteStatement delegate, String sqlStatement, Executor queryCallbackExecutor, RoomDatabase.QueryCallback queryCallback) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(sqlStatement, "sqlStatement");
        Intrinsics.m151744j(queryCallbackExecutor, "queryCallbackExecutor");
        Intrinsics.m151744j(queryCallback, "queryCallback");
        this.delegate = delegate;
        this.sqlStatement = sqlStatement;
        this.queryCallbackExecutor = queryCallbackExecutor;
        this.queryCallback = queryCallback;
        this.bindArgsCache = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m40500g(QueryInterceptorStatement this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a(this$0.sqlStatement, this$0.bindArgsCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m40501h(QueryInterceptorStatement this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a(this$0.sqlStatement, this$0.bindArgsCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m40502i(QueryInterceptorStatement this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a(this$0.sqlStatement, this$0.bindArgsCache);
    }

    /* JADX INFO: renamed from: j */
    private final void m40503j(int bindIndex, Object value) {
        int i3 = bindIndex - 1;
        if (i3 >= this.bindArgsCache.size()) {
            int size = (i3 - this.bindArgsCache.size()) + 1;
            for (int i4 = 0; i4 < size; i4++) {
                this.bindArgsCache.add(null);
            }
        }
        this.bindArgsCache.set(i3, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m40504k(QueryInterceptorStatement this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a(this$0.sqlStatement, this$0.bindArgsCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m40505l(QueryInterceptorStatement this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.queryCallback.m40560a(this$0.sqlStatement, this$0.bindArgsCache);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: C0 */
    public void mo40382C0(int index) {
        Object[] array = this.bindArgsCache.toArray(new Object[0]);
        Intrinsics.m151742h(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        m40503j(index, Arrays.copyOf(array, array.length));
        this.delegate.mo40382C0(index);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: O */
    public int mo40383O() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.u
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorStatement.m40502i(this.f47331b);
            }
        });
        return this.delegate.mo40383O();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: T0 */
    public void mo40384T0(int index, double value) {
        m40503j(index, Double.valueOf(value));
        this.delegate.mo40384T0(index, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: e1 */
    public String mo40385e1() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.s
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorStatement.m40505l(this.f47329b);
            }
        });
        return this.delegate.mo40385e1();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    public void execute() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.t
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorStatement.m40500g(this.f47330b);
            }
        });
        this.delegate.execute();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: f */
    public void mo40386f(int index, String value) {
        Intrinsics.m151744j(value, "value");
        m40503j(index, value);
        this.delegate.mo40386f(index, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: m0 */
    public long mo40387m0() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.p
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorStatement.m40504k(this.f47326b);
            }
        });
        return this.delegate.mo40387m0();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: u0 */
    public void mo40388u0(int index, long value) {
        m40503j(index, Long.valueOf(value));
        this.delegate.mo40388u0(index, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteStatement
    /* JADX INFO: renamed from: u1 */
    public long mo40389u1() {
        this.queryCallbackExecutor.execute(new Runnable() { // from class: androidx.room.q
            @Override // java.lang.Runnable
            public final void run() {
                QueryInterceptorStatement.m40501h(this.f47328b);
            }
        });
        return this.delegate.mo40389u1();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: x0 */
    public void mo40390x0(int index, byte[] value) {
        Intrinsics.m151744j(value, "value");
        m40503j(index, value);
        this.delegate.mo40390x0(index, value);
    }
}
