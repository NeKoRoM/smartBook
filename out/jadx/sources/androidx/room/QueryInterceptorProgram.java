package androidx.room;

import androidx.sqlite.p010db.SupportSQLiteProgram;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\"\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Landroidx/room/QueryInterceptorProgram;", "Landroidx/sqlite/db/SupportSQLiteProgram;", "<init>", "()V", "", "bindIndex", "", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)V", "index", "C0", "(I)V", "", "u0", "(IJ)V", "", "T0", "(ID)V", "", "f", "(ILjava/lang/String;)V", "", "x0", "(I[B)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "Ljava/util/List;", "a", "()Ljava/util/List;", "bindArgsCache", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QueryInterceptorProgram implements SupportSQLiteProgram {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List bindArgsCache = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final void m40493b(int bindIndex, Object value) {
        int size;
        int i3 = bindIndex - 1;
        if (i3 >= this.bindArgsCache.size() && (size = this.bindArgsCache.size()) <= i3) {
            while (true) {
                this.bindArgsCache.add(null);
                if (size == i3) {
                    break;
                } else {
                    size++;
                }
            }
        }
        this.bindArgsCache.set(i3, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: C0 */
    public void mo40382C0(int index) {
        m40493b(index, null);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: T0 */
    public void mo40384T0(int index, double value) {
        m40493b(index, Double.valueOf(value));
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getBindArgsCache() {
        return this.bindArgsCache;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: f */
    public void mo40386f(int index, String value) {
        Intrinsics.m151744j(value, "value");
        m40493b(index, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: u0 */
    public void mo40388u0(int index, long value) {
        m40493b(index, Long.valueOf(value));
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: x0 */
    public void mo40390x0(int index, byte[] value) {
        Intrinsics.m151744j(value, "value");
        m40493b(index, value);
    }
}
