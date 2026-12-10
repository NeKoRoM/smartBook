package androidx.compose.material.ripple;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a&\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/geometry/Size;", "size", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)F", "Landroidx/compose/ui/unit/Density;", "", "bounded", "a", "(Landroidx/compose/ui/unit/Density;ZJ)F", "Landroidx/compose/ui/unit/Dp;", "F", "BoundedRippleExtraRadius", "material-ripple_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RippleAnimationKt {

    /* JADX INFO: renamed from: a */
    private static final float f15663a = C1840Dp.m23553h(10);

    /* JADX INFO: renamed from: a */
    public static final float m10637a(Density density, boolean z2, long j3) {
        float fM17460k = Offset.m17460k(OffsetKt.m17475a(Size.m17537i(j3), Size.m17535g(j3))) / 2.0f;
        return z2 ? fM17460k + density.mo4383D1(f15663a) : fM17460k;
    }

    /* JADX INFO: renamed from: b */
    public static final float m10638b(long j3) {
        return Math.max(Size.m17537i(j3), Size.m17535g(j3)) * 0.3f;
    }
}
