package app.cash.sqldelight.driver.android;

import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00112\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lapp/cash/sqldelight/driver/android/AndroidPreparedStatement;", "Lapp/cash/sqldelight/driver/android/AndroidStatement;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "statement", "<init>", "(Landroidx/sqlite/db/SupportSQLiteStatement;)V", "", "index", "", "long", "", "c", "(ILjava/lang/Long;)V", "", "string", "f", "(ILjava/lang/String;)V", "R", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "Lapp/cash/sqldelight/db/QueryResult;", "mapper", "a", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "execute", "()J", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/sqlite/db/SupportSQLiteStatement;", "sqldelight-android-driver_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class AndroidPreparedStatement implements AndroidStatement {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SupportSQLiteStatement statement;

    public AndroidPreparedStatement(SupportSQLiteStatement statement) {
        Intrinsics.m151744j(statement, "statement");
        this.statement = statement;
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    /* JADX INFO: renamed from: a */
    public Object mo42656a(Function1 mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        throw new UnsupportedOperationException();
    }

    @Override // app.cash.sqldelight.p011db.SqlPreparedStatement
    /* JADX INFO: renamed from: c */
    public void mo42653c(int index, Long l2) {
        if (l2 == null) {
            this.statement.mo40382C0(index + 1);
        } else {
            this.statement.mo40388u0(index + 1, l2.longValue());
        }
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public void close() throws IOException {
        this.statement.close();
    }

    @Override // app.cash.sqldelight.driver.android.AndroidStatement
    public long execute() {
        return this.statement.mo40383O();
    }

    @Override // app.cash.sqldelight.p011db.SqlPreparedStatement
    /* JADX INFO: renamed from: f */
    public void mo42654f(int index, String string) {
        if (string == null) {
            this.statement.mo40382C0(index + 1);
        } else {
            this.statement.mo40386f(index + 1, string);
        }
    }
}
