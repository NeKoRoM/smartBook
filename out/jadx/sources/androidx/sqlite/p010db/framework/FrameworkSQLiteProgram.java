package androidx.sqlite.p010db.framework;

import android.database.sqlite.SQLiteProgram;
import androidx.sqlite.p010db.SupportSQLiteProgram;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteProgram;", "Landroidx/sqlite/db/SupportSQLiteProgram;", "Landroid/database/sqlite/SQLiteProgram;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteProgram;)V", "", "index", "", "C0", "(I)V", "", "value", "u0", "(IJ)V", "", "T0", "(ID)V", "", "f", "(ILjava/lang/String;)V", "", "x0", "(I[B)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/database/sqlite/SQLiteProgram;", "sqlite-framework_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public class FrameworkSQLiteProgram implements SupportSQLiteProgram {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SQLiteProgram delegate;

    public FrameworkSQLiteProgram(SQLiteProgram delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: C0 */
    public void mo40382C0(int index) {
        this.delegate.bindNull(index);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: T0 */
    public void mo40384T0(int index, double value) {
        this.delegate.bindDouble(index, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: f */
    public void mo40386f(int index, String value) {
        Intrinsics.m151744j(value, "value");
        this.delegate.bindString(index, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: u0 */
    public void mo40388u0(int index, long value) {
        this.delegate.bindLong(index, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: x0 */
    public void mo40390x0(int index, byte[] value) {
        Intrinsics.m151744j(value, "value");
        this.delegate.bindBlob(index, value);
    }
}
