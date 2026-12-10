package app.cash.sqldelight.logs;

import app.cash.sqldelight.p011db.SqlPreparedStatement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lapp/cash/sqldelight/logs/StatementParameterInterceptor;", "Lapp/cash/sqldelight/db/SqlPreparedStatement;", "<init>", "()V", "", "index", "", "long", "", "c", "(ILjava/lang/Long;)V", "", "string", "f", "(ILjava/lang/String;)V", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "", "Ljava/util/List;", "values", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class StatementParameterInterceptor implements SqlPreparedStatement {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List values = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List m42682b() {
        List listO1 = CollectionsKt.m151137o1(this.values);
        this.values.clear();
        return listO1;
    }

    @Override // app.cash.sqldelight.p011db.SqlPreparedStatement
    /* JADX INFO: renamed from: c */
    public void mo42653c(int index, Long l2) {
        this.values.add(l2);
    }

    @Override // app.cash.sqldelight.p011db.SqlPreparedStatement
    /* JADX INFO: renamed from: f */
    public void mo42654f(int index, String string) {
        this.values.add(string);
    }
}
