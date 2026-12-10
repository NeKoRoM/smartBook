package app.cash.sqldelight;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\u0004\b\u0001\u0010\b2\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t0\u0003H&¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0010R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lapp/cash/sqldelight/ExecutableQuery;", "", "RowType", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "c", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class ExecutableQuery<RowType> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1 mapper;

    public ExecutableQuery(Function1 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        this.mapper = mapper;
    }

    /* JADX INFO: renamed from: a */
    public abstract QueryResult mo42580a(Function1 mapper);

    /* JADX INFO: renamed from: b */
    public final List m42581b() {
        return (List) mo42580a(new Function1<SqlCursor, QueryResult<List<RowType>>>() { // from class: app.cash.sqldelight.ExecutableQuery$executeAsList$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final QueryResult invoke(SqlCursor cursor) {
                Intrinsics.m151744j(cursor, "cursor");
                ArrayList arrayList = new ArrayList();
                while (((Boolean) cursor.next().getValue()).booleanValue()) {
                    arrayList.add(this.f49457g.getMapper().invoke(cursor));
                }
                return QueryResult.Value.m42639b(QueryResult.Value.m42640c(arrayList));
            }
        }).getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Object m42582c() {
        Object objM42583d = m42583d();
        if (objM42583d != null) {
            return objM42583d;
        }
        throw new NullPointerException("ResultSet returned null for " + this);
    }

    /* JADX INFO: renamed from: d */
    public final Object m42583d() {
        return mo42580a(new Function1<SqlCursor, QueryResult<RowType>>() { // from class: app.cash.sqldelight.ExecutableQuery$executeAsOneOrNull$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final QueryResult invoke(SqlCursor cursor) {
                Intrinsics.m151744j(cursor, "cursor");
                if (!((Boolean) cursor.next().getValue()).booleanValue()) {
                    return QueryResult.Value.m42639b(QueryResult.Value.m42640c(null));
                }
                Object objInvoke = this.f49458g.getMapper().invoke(cursor);
                boolean zBooleanValue = ((Boolean) cursor.next().getValue()).booleanValue();
                ExecutableQuery executableQuery = this.f49458g;
                if (!zBooleanValue) {
                    return QueryResult.Value.m42639b(QueryResult.Value.m42640c(objInvoke));
                }
                throw new IllegalStateException(("ResultSet returned more than 1 row for " + executableQuery).toString());
            }
        }).getValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Function1 getMapper() {
        return this.mapper;
    }
}
