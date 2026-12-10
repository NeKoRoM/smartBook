package androidx.room;

import androidx.sqlite.p010db.SupportSQLiteProgram;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ \u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ \u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"androidx/room/RoomSQLiteQuery$Companion$copyFrom$1", "Landroidx/sqlite/db/SupportSQLiteProgram;", "", "index", "", "value", "", "x0", "(I[B)V", "", "T0", "(ID)V", "", "u0", "(IJ)V", "C0", "(I)V", "", "f", "(ILjava/lang/String;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RoomSQLiteQuery$Companion$copyFrom$1 implements SupportSQLiteProgram {

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ RoomSQLiteQuery f47261b;

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: C0 */
    public void mo40382C0(int index) {
        this.f47261b.mo40382C0(index);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: T0 */
    public void mo40384T0(int index, double value) {
        this.f47261b.mo40384T0(index, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f47261b.close();
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: f */
    public void mo40386f(int index, String value) {
        Intrinsics.m151744j(value, "value");
        this.f47261b.mo40386f(index, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: u0 */
    public void mo40388u0(int index, long value) {
        this.f47261b.mo40388u0(index, value);
    }

    @Override // androidx.sqlite.p010db.SupportSQLiteProgram
    /* JADX INFO: renamed from: x0 */
    public void mo40390x0(int index, byte[] value) {
        Intrinsics.m151744j(value, "value");
        this.f47261b.mo40390x0(index, value);
    }
}
