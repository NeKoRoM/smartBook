package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\u000f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\nR$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\f¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/material3/BottomAppBarStateImpl;", "Landroidx/compose/material3/BottomAppBarState;", "", "initialHeightOffsetLimit", "initialHeightOffset", "initialContentOffset", "<init>", "(FFF)V", "<set-?>", "a", "Landroidx/compose/runtime/MutableFloatState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "g", "(F)V", "heightOffsetLimit", "e", "f", "contentOffset", "Landroidx/compose/runtime/MutableFloatState;", "c", "_heightOffset", "newOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "heightOffset", "collapsedFraction", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class BottomAppBarStateImpl implements BottomAppBarState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableFloatState heightOffsetLimit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableFloatState contentOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private MutableFloatState _heightOffset;

    public BottomAppBarStateImpl(float f3, float f4, float f5) {
        this.heightOffsetLimit = PrimitiveSnapshotStateKt.m15370a(f3);
        this.contentOffset = PrimitiveSnapshotStateKt.m15370a(f5);
        this._heightOffset = PrimitiveSnapshotStateKt.m15370a(f4);
    }

    @Override // androidx.compose.material3.BottomAppBarState
    /* JADX INFO: renamed from: a */
    public float mo10895a() {
        if (mo10896b() == 0.0f) {
            return 0.0f;
        }
        return mo10898d() / mo10896b();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    /* JADX INFO: renamed from: b */
    public float mo10896b() {
        return this.heightOffsetLimit.mo15227c();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    /* JADX INFO: renamed from: c */
    public void mo10897c(float f3) {
        this._heightOffset.mo15325o(RangesKt.m151911l(f3, mo10896b(), 0.0f));
    }

    @Override // androidx.compose.material3.BottomAppBarState
    /* JADX INFO: renamed from: d */
    public float mo10898d() {
        return this._heightOffset.mo15227c();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    /* JADX INFO: renamed from: e */
    public float mo10899e() {
        return this.contentOffset.mo15227c();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    /* JADX INFO: renamed from: f */
    public void mo10900f(float f3) {
        this.contentOffset.mo15325o(f3);
    }

    @Override // androidx.compose.material3.BottomAppBarState
    /* JADX INFO: renamed from: g */
    public void mo10901g(float f3) {
        this.heightOffsetLimit.mo15325o(f3);
    }
}
