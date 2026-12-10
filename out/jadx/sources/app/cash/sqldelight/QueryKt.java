package app.cash.sqldelight;

import app.cash.sqldelight.p011db.SqlDriver;
import com.json.C13474fc;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"", "RowType", "", "identifier", "", "", "queryKeys", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", C13474fc.c.f100190b, "label", "query", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "Lapp/cash/sqldelight/Query;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I[Ljava/lang/String;Lapp/cash/sqldelight/db/SqlDriver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/Query;", "Lapp/cash/sqldelight/ExecutableQuery;", "a", "(ILapp/cash/sqldelight/db/SqlDriver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/ExecutableQuery;", "runtime"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class QueryKt {
    /* JADX INFO: renamed from: a */
    public static final ExecutableQuery m42590a(int i3, SqlDriver driver, String fileName, String label, String query, Function1 mapper) {
        Intrinsics.m151744j(driver, "driver");
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(label, "label");
        Intrinsics.m151744j(query, "query");
        Intrinsics.m151744j(mapper, "mapper");
        return new SimpleExecutableQuery(i3, driver, fileName, label, query, mapper);
    }

    /* JADX INFO: renamed from: b */
    public static final Query m42591b(int i3, String[] queryKeys, SqlDriver driver, String fileName, String label, String query, Function1 mapper) {
        Intrinsics.m151744j(queryKeys, "queryKeys");
        Intrinsics.m151744j(driver, "driver");
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(label, "label");
        Intrinsics.m151744j(query, "query");
        Intrinsics.m151744j(mapper, "mapper");
        return new SimpleQuery(i3, queryKeys, driver, fileName, label, query, mapper);
    }
}
