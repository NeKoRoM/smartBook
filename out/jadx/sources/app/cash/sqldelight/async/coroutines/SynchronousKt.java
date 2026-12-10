package app.cash.sqldelight.async.coroutines;

import app.cash.sqldelight.p011db.AfterVersion;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "", "Lapp/cash/sqldelight/db/QueryResult$Value;", "a", "(Lapp/cash/sqldelight/db/SqlSchema;)Lapp/cash/sqldelight/db/SqlSchema;", "sqldelight-async-extensions"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class SynchronousKt {
    /* JADX INFO: renamed from: a */
    public static final SqlSchema m42617a(final SqlSchema sqlSchema) {
        Intrinsics.m151744j(sqlSchema, "<this>");
        return new SqlSchema<QueryResult.Value<Unit>>() { // from class: app.cash.sqldelight.async.coroutines.SynchronousKt$synchronous$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final long version;

            {
                this.version = this.f49512b.getVersion();
            }

            @Override // app.cash.sqldelight.p011db.SqlSchema
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ QueryResult mo42618a(SqlDriver sqlDriver, long j3, long j4, AfterVersion[] afterVersionArr) {
                return QueryResult.Value.m42639b(m42621d(sqlDriver, j3, j4, afterVersionArr));
            }

            @Override // app.cash.sqldelight.p011db.SqlSchema
            /* JADX INFO: renamed from: b */
            public /* bridge */ /* synthetic */ QueryResult mo42619b(SqlDriver sqlDriver) {
                return QueryResult.Value.m42639b(m42620c(sqlDriver));
            }

            /* JADX INFO: renamed from: c */
            public Object m42620c(SqlDriver driver) {
                Intrinsics.m151744j(driver, "driver");
                return QueryResult.Value.m42640c(BuildersKt__BuildersKt.m158290b(null, new SynchronousKt$synchronous$1$create$1(this.f49512b, driver, null), 1, null));
            }

            /* JADX INFO: renamed from: d */
            public Object m42621d(SqlDriver driver, long oldVersion, long newVersion, AfterVersion... callbacks) {
                Intrinsics.m151744j(driver, "driver");
                Intrinsics.m151744j(callbacks, "callbacks");
                return QueryResult.Value.m42640c(BuildersKt__BuildersKt.m158290b(null, new SynchronousKt$synchronous$1$migrate$1(this.f49512b, driver, oldVersion, newVersion, callbacks, null), 1, null));
            }

            @Override // app.cash.sqldelight.p011db.SqlSchema
            public long getVersion() {
                return this.version;
            }
        };
    }
}
