package androidx.compose.foundation.shape;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Landroidx/compose/foundation/shape/CornerBasedShape;", "Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/foundation/shape/CornerSize;", "topStart", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "Landroidx/compose/ui/geometry/Size;", "size", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/graphics/Outline;", "a", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "", "e", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "c", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)Landroidx/compose/foundation/shape/CornerBasedShape;", "all", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/shape/CornerSize;)Landroidx/compose/foundation/shape/CornerBasedShape;", "Landroidx/compose/foundation/shape/CornerSize;", "i", "()Landroidx/compose/foundation/shape/CornerSize;", "h", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class CornerBasedShape implements Shape {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CornerSize topStart;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CornerSize topEnd;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CornerSize bottomEnd;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CornerSize bottomStart;

    public CornerBasedShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        this.topStart = cornerSize;
        this.topEnd = cornerSize2;
        this.bottomEnd = cornerSize3;
        this.bottomStart = cornerSize4;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ CornerBasedShape m6864d(CornerBasedShape cornerBasedShape, CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i3 & 1) != 0) {
            cornerSize = cornerBasedShape.topStart;
        }
        if ((i3 & 2) != 0) {
            cornerSize2 = cornerBasedShape.topEnd;
        }
        if ((i3 & 4) != 0) {
            cornerSize3 = cornerBasedShape.bottomEnd;
        }
        if ((i3 & 8) != 0) {
            cornerSize4 = cornerBasedShape.bottomStart;
        }
        return cornerBasedShape.mo6860c(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    @Override // androidx.compose.p005ui.graphics.Shape
    /* JADX INFO: renamed from: a */
    public final Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
        float fMo6870a = this.topStart.mo6870a(size, density);
        float fMo6870a2 = this.topEnd.mo6870a(size, density);
        float fMo6870a3 = this.bottomEnd.mo6870a(size, density);
        float fMo6870a4 = this.bottomStart.mo6870a(size, density);
        float fM17536h = Size.m17536h(size);
        float f3 = fMo6870a + fMo6870a4;
        if (f3 > fM17536h) {
            float f4 = fM17536h / f3;
            fMo6870a *= f4;
            fMo6870a4 *= f4;
        }
        float f5 = fMo6870a4;
        float f6 = fMo6870a2 + fMo6870a3;
        if (f6 > fM17536h) {
            float f7 = fM17536h / f6;
            fMo6870a2 *= f7;
            fMo6870a3 *= f7;
        }
        if (fMo6870a >= 0.0f && fMo6870a2 >= 0.0f && fMo6870a3 >= 0.0f && f5 >= 0.0f) {
            return mo6861e(size, fMo6870a, fMo6870a2, fMo6870a3, f5, layoutDirection);
        }
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fMo6870a + ", topEnd = " + fMo6870a2 + ", bottomEnd = " + fMo6870a3 + ", bottomStart = " + f5 + ")!").toString());
    }

    /* JADX INFO: renamed from: b */
    public final CornerBasedShape m6865b(CornerSize all) {
        return mo6860c(all, all, all, all);
    }

    /* JADX INFO: renamed from: c */
    public abstract CornerBasedShape mo6860c(CornerSize topStart, CornerSize topEnd, CornerSize bottomEnd, CornerSize bottomStart);

    /* JADX INFO: renamed from: e */
    public abstract Outline mo6861e(long size, float topStart, float topEnd, float bottomEnd, float bottomStart, LayoutDirection layoutDirection);

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CornerSize getBottomEnd() {
        return this.bottomEnd;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final CornerSize getBottomStart() {
        return this.bottomStart;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final CornerSize getTopEnd() {
        return this.topEnd;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final CornerSize getTopStart() {
        return this.topStart;
    }
}
