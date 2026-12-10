package androidx.compose.material3.carousel;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR+\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\r\u0010\u0017\"\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0017¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/material3/carousel/CarouselItemInfoImpl;", "Landroidx/compose/material3/carousel/CarouselItemInfo;", "<init>", "()V", "", "<set-?>", "a", "Landroidx/compose/runtime/MutableFloatState;", "getSizeState", "()F", "f", "(F)V", "sizeState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMinSizeState", "e", "minSizeState", "c", "getMaxSizeState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "maxSizeState", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;)V", "maskRectState", "maskRect", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CarouselItemInfoImpl implements CarouselItemInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableFloatState sizeState = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableFloatState minSizeState = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableFloatState maxSizeState = PrimitiveSnapshotStateKt.m15370a(0.0f);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState maskRectState = SnapshotStateKt__SnapshotStateKt.m15856e(Rect.INSTANCE.m17508a(), null, 2, null);

    @Override // androidx.compose.material3.carousel.CarouselItemInfo
    /* JADX INFO: renamed from: a */
    public Rect mo13494a() {
        return m13495b();
    }

    /* JADX INFO: renamed from: b */
    public final Rect m13495b() {
        return (Rect) this.maskRectState.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m13496c(Rect rect) {
        this.maskRectState.setValue(rect);
    }

    /* JADX INFO: renamed from: d */
    public final void m13497d(float f3) {
        this.maxSizeState.mo15325o(f3);
    }

    /* JADX INFO: renamed from: e */
    public final void m13498e(float f3) {
        this.minSizeState.mo15325o(f3);
    }

    /* JADX INFO: renamed from: f */
    public final void m13499f(float f3) {
        this.sizeState.mo15325o(f3);
    }
}
