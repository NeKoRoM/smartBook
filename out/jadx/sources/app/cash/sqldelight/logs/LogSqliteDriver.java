package app.cash.sqldelight.logs;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.Transacter;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\u00020\u00042\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJJ\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014Jj\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00152\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u00022\u0006\u0010\u0010\u001a\u00020\f2\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\"\u001a\u00020\u00042\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u001e\"\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\u00042\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u001e\"\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010#J#\u0010%\u001a\u00020\u00042\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u001e\"\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {"Lapp/cash/sqldelight/logs/LogSqliteDriver;", "Lapp/cash/sqldelight/db/SqlDriver;", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlPreparedStatement;", "", "Lkotlin/ExtensionFunctionType;", "binders", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Transacter$Transaction;", "n0", "()Lapp/cash/sqldelight/Transacter$Transaction;", "", "identifier", "", "sql", "parameters", "Lapp/cash/sqldelight/db/QueryResult;", "", "V1", "(Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "R", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "q0", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "t1", "()Lapp/cash/sqldelight/db/QueryResult;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "queryKeys", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "U1", "([Ljava/lang/String;Lapp/cash/sqldelight/Query$Listener;)V", "v1", "L1", "([Ljava/lang/String;)V", "Lapp/cash/sqldelight/db/SqlDriver;", "sqlDriver", "c", "Lkotlin/jvm/functions/Function1;", "logger", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class LogSqliteDriver implements SqlDriver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SqlDriver sqlDriver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 logger;

    /* JADX INFO: renamed from: b */
    private final void m42681b(Function1 binders) {
        if (binders != null) {
            StatementParameterInterceptor statementParameterInterceptor = new StatementParameterInterceptor();
            binders.invoke(statementParameterInterceptor);
            List listM42682b = statementParameterInterceptor.m42682b();
            if (listM42682b.isEmpty()) {
                return;
            }
            Function1 function1 = this.logger;
            StringBuilder sb = new StringBuilder();
            sb.append(' ');
            sb.append(listM42682b);
            function1.invoke(sb.toString());
        }
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: L1 */
    public void mo42645L1(String... queryKeys) {
        Intrinsics.m151744j(queryKeys, "queryKeys");
        this.logger.invoke("NOTIFYING LISTENERS OF [" + ArraysKt.m150946M0(queryKeys, null, null, null, 0, null, null, 63, null) + ']');
        this.sqlDriver.mo42645L1((String[]) Arrays.copyOf(queryKeys, queryKeys.length));
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: U1 */
    public void mo42646U1(String[] queryKeys, Query.Listener listener) {
        Intrinsics.m151744j(queryKeys, "queryKeys");
        Intrinsics.m151744j(listener, "listener");
        this.logger.invoke("BEGIN " + listener + " LISTENING TO [" + ArraysKt.m150946M0(queryKeys, null, null, null, 0, null, null, 63, null) + ']');
        this.sqlDriver.mo42646U1((String[]) Arrays.copyOf(queryKeys, queryKeys.length), listener);
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: V1 */
    public QueryResult mo42647V1(Integer identifier, String sql, int parameters, Function1 binders) {
        Intrinsics.m151744j(sql, "sql");
        this.logger.invoke("EXECUTE\n " + sql);
        m42681b(binders);
        return this.sqlDriver.mo42647V1(identifier, sql, parameters, binders);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.logger.invoke("CLOSE CONNECTION");
        this.sqlDriver.close();
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: n0 */
    public Transacter.Transaction mo42648n0() {
        return this.sqlDriver.mo42648n0();
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: q0 */
    public QueryResult mo42649q0(Integer identifier, String sql, Function1 mapper, int parameters, Function1 binders) {
        Intrinsics.m151744j(sql, "sql");
        Intrinsics.m151744j(mapper, "mapper");
        this.logger.invoke("QUERY\n " + sql);
        m42681b(binders);
        return this.sqlDriver.mo42649q0(identifier, sql, mapper, parameters, binders);
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: t1 */
    public QueryResult mo42650t1() {
        this.logger.invoke("TRANSACTION BEGIN");
        Transacter.Transaction transaction = (Transacter.Transaction) this.sqlDriver.mo42650t1().getValue();
        transaction.m42595a(new Function0<Unit>() { // from class: app.cash.sqldelight.logs.LogSqliteDriver$newTransaction$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168304invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168304invoke() {
                this.f49628g.logger.invoke("TRANSACTION COMMIT");
            }
        });
        transaction.m42596b(new Function0<Unit>() { // from class: app.cash.sqldelight.logs.LogSqliteDriver$newTransaction$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168305invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168305invoke() {
                this.f49629g.logger.invoke("TRANSACTION ROLLBACK");
            }
        });
        return QueryResult.Value.m42639b(QueryResult.Value.m42640c(transaction));
    }

    @Override // app.cash.sqldelight.p011db.SqlDriver
    /* JADX INFO: renamed from: v1 */
    public void mo42651v1(String[] queryKeys, Query.Listener listener) {
        Intrinsics.m151744j(queryKeys, "queryKeys");
        Intrinsics.m151744j(listener, "listener");
        this.logger.invoke("END " + listener + " LISTENING TO [" + ArraysKt.m150946M0(queryKeys, null, null, null, 0, null, null, 63, null) + ']');
        this.sqlDriver.mo42651v1((String[]) Arrays.copyOf(queryKeys, queryKeys.length), listener);
    }
}
