package app.cash.sqldelight;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13474fc;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BS\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00132\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00140\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&¨\u0006'"}, m150671d2 = {"Lapp/cash/sqldelight/SimpleQuery;", "", "RowType", "Lapp/cash/sqldelight/Query;", "", "identifier", "", "", "queryKeys", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", C13474fc.c.f100190b, "label", "query", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(I[Ljava/lang/String;Lapp/cash/sqldelight/db/SqlDriver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "[Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lapp/cash/sqldelight/db/SqlDriver;", "e", "Ljava/lang/String;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class SimpleQuery<RowType> extends Query<RowType> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int identifier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String[] queryKeys;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SqlDriver driver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String fileName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String query;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleQuery(int i3, String[] queryKeys, SqlDriver driver, String fileName, String label, String query, Function1 mapper) {
        super(mapper);
        Intrinsics.m151744j(queryKeys, "queryKeys");
        Intrinsics.m151744j(driver, "driver");
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(label, "label");
        Intrinsics.m151744j(query, "query");
        Intrinsics.m151744j(mapper, "mapper");
        this.identifier = i3;
        this.queryKeys = queryKeys;
        this.driver = driver;
        this.fileName = fileName;
        this.label = label;
        this.query = query;
    }

    @Override // app.cash.sqldelight.ExecutableQuery
    /* JADX INFO: renamed from: a */
    public QueryResult mo42580a(Function1 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return this.driver.mo42649q0(Integer.valueOf(this.identifier), this.query, mapper, 0, null);
    }

    @Override // app.cash.sqldelight.Query
    /* JADX INFO: renamed from: f */
    public void mo42587f(Query.Listener listener) {
        Intrinsics.m151744j(listener, "listener");
        SqlDriver sqlDriver = this.driver;
        String[] strArr = this.queryKeys;
        sqlDriver.mo42646U1((String[]) Arrays.copyOf(strArr, strArr.length), listener);
    }

    @Override // app.cash.sqldelight.Query
    /* JADX INFO: renamed from: g */
    public void mo42588g(Query.Listener listener) {
        Intrinsics.m151744j(listener, "listener");
        SqlDriver sqlDriver = this.driver;
        String[] strArr = this.queryKeys;
        sqlDriver.mo42651v1((String[]) Arrays.copyOf(strArr, strArr.length), listener);
    }

    public String toString() {
        return this.fileName + ':' + this.label;
    }
}
