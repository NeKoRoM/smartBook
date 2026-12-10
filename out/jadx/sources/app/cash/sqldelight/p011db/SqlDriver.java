package app.cash.sqldelight.p011db;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.Transacter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00060\u0001j\u0002`\u0002Jl\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\b2\u0006\u0010\f\u001a\u00020\u00042\u001b\b\u0002\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0002\b\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012JL\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u001b\b\u0002\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0002\b\u000fH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\nH&¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001f\u001a\u00020\u000e2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\u000e2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b!\u0010 J#\u0010\"\u001a\u00020\u000e2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u001b\"\u00020\u0006H&¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m150671d2 = {"Lapp/cash/sqldelight/db/SqlDriver;", "Ljava/io/Closeable;", "Lapp/cash/sqldelight/db/Closeable;", "R", "", "identifier", "", "sql", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "parameters", "Lapp/cash/sqldelight/db/SqlPreparedStatement;", "", "Lkotlin/ExtensionFunctionType;", "binders", "q0", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", "V1", "(Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "Lapp/cash/sqldelight/Transacter$Transaction;", "t1", "()Lapp/cash/sqldelight/db/QueryResult;", "n0", "()Lapp/cash/sqldelight/Transacter$Transaction;", "", "queryKeys", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "U1", "([Ljava/lang/String;Lapp/cash/sqldelight/Query$Listener;)V", "v1", "L1", "([Ljava/lang/String;)V", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface SqlDriver extends Closeable {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ QueryResult m42652a(SqlDriver sqlDriver, Integer num, String str, int i3, Function1 function1, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i4 & 8) != 0) {
                function1 = null;
            }
            return sqlDriver.mo42647V1(num, str, i3, function1);
        }
    }

    /* JADX INFO: renamed from: L1 */
    void mo42645L1(String... queryKeys);

    /* JADX INFO: renamed from: U1 */
    void mo42646U1(String[] queryKeys, Query.Listener listener);

    /* JADX INFO: renamed from: V1 */
    QueryResult mo42647V1(Integer identifier, String sql, int parameters, Function1 binders);

    /* JADX INFO: renamed from: n0 */
    Transacter.Transaction mo42648n0();

    /* JADX INFO: renamed from: q0 */
    QueryResult mo42649q0(Integer identifier, String sql, Function1 mapper, int parameters, Function1 binders);

    /* JADX INFO: renamed from: t1 */
    QueryResult mo42650t1();

    /* JADX INFO: renamed from: v1 */
    void mo42651v1(String[] queryKeys, Query.Listener listener);
}
