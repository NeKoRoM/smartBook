package androidx.compose.animation.core;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.DpOffset;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\".\u0010\u000b\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0015\u0010\u0010\u001a\u00020\r*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0010\u001a\u00020\u0012*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u0010\u001a\u00020\u0016*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0017\"\u0015\u0010\u0010\u001a\u00020\u0019*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u001a\"\u0015\u0010\u0010\u001a\u00020\u001c*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010\u0010\u001a\u00020 *\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0015\u0010\u0010\u001a\u00020\u0000*\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Landroidx/compose/ui/geometry/Rect;", "a", "Landroidx/compose/ui/geometry/Rect;", "rectVisibilityThreshold", "", "Landroidx/compose/animation/core/TwoWayConverter;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "h", "()Ljava/util/Map;", "visibilityThresholdMap", "Landroidx/compose/ui/unit/IntOffset$Companion;", "Landroidx/compose/ui/unit/IntOffset;", "e", "(Landroidx/compose/ui/unit/IntOffset$Companion;)J", "VisibilityThreshold", "Landroidx/compose/ui/geometry/Offset$Companion;", "Landroidx/compose/ui/geometry/Offset;", "c", "(Landroidx/compose/ui/geometry/Offset$Companion;)J", "Lkotlin/Int$Companion;", "", "(Lkotlin/jvm/internal/IntCompanionObject;)I", "Landroidx/compose/ui/unit/Dp$Companion;", "Landroidx/compose/ui/unit/Dp;", "(Landroidx/compose/ui/unit/Dp$Companion;)F", "Landroidx/compose/ui/geometry/Size$Companion;", "Landroidx/compose/ui/geometry/Size;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/geometry/Size$Companion;)J", "Landroidx/compose/ui/unit/IntSize$Companion;", "Landroidx/compose/ui/unit/IntSize;", "f", "(Landroidx/compose/ui/unit/IntSize$Companion;)J", "Landroidx/compose/ui/geometry/Rect$Companion;", "g", "(Landroidx/compose/ui/geometry/Rect$Companion;)Landroidx/compose/ui/geometry/Rect;", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VisibilityThresholdsKt {

    /* JADX INFO: renamed from: a */
    private static final Rect f5379a;

    /* JADX INFO: renamed from: b */
    private static final Map f5380b;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        f5379a = new Rect(0.5f, 0.5f, 0.5f, 0.5f);
        TwoWayConverter twoWayConverterM3697j = VectorConvertersKt.m3697j(IntCompanionObject.f175958a);
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pairM150704a = TuplesKt.m150704a(twoWayConverterM3697j, fValueOf2);
        Pair pairM150704a2 = TuplesKt.m150704a(VectorConvertersKt.m3695h(IntSize.INSTANCE), fValueOf2);
        Pair pairM150704a3 = TuplesKt.m150704a(VectorConvertersKt.m3694g(IntOffset.INSTANCE), fValueOf2);
        Pair pairM150704a4 = TuplesKt.m150704a(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a), Float.valueOf(0.01f));
        Pair pairM150704a5 = TuplesKt.m150704a(VectorConvertersKt.m3690c(Rect.INSTANCE), fValueOf);
        Pair pairM150704a6 = TuplesKt.m150704a(VectorConvertersKt.m3691d(Size.INSTANCE), fValueOf);
        Pair pairM150704a7 = TuplesKt.m150704a(VectorConvertersKt.m3689b(Offset.INSTANCE), fValueOf);
        TwoWayConverter twoWayConverterM3692e = VectorConvertersKt.m3692e(C1840Dp.INSTANCE);
        Float fValueOf3 = Float.valueOf(0.1f);
        f5380b = MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, pairM150704a6, pairM150704a7, TuplesKt.m150704a(twoWayConverterM3692e, fValueOf3), TuplesKt.m150704a(VectorConvertersKt.m3693f(DpOffset.INSTANCE), fValueOf3));
    }

    /* JADX INFO: renamed from: a */
    public static final float m3745a(C1840Dp.Companion companion) {
        return C1840Dp.m23553h(0.1f);
    }

    /* JADX INFO: renamed from: b */
    public static final int m3746b(IntCompanionObject intCompanionObject) {
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static final long m3747c(Offset.Companion companion) {
        return OffsetKt.m17475a(0.5f, 0.5f);
    }

    /* JADX INFO: renamed from: d */
    public static final long m3748d(Size.Companion companion) {
        return SizeKt.m17544a(0.5f, 0.5f);
    }

    /* JADX INFO: renamed from: e */
    public static final long m3749e(IntOffset.Companion companion) {
        return IntOffsetKt.m23610a(1, 1);
    }

    /* JADX INFO: renamed from: f */
    public static final long m3750f(IntSize.Companion companion) {
        return IntSizeKt.m23642a(1, 1);
    }

    /* JADX INFO: renamed from: g */
    public static final Rect m3751g(Rect.Companion companion) {
        return f5379a;
    }

    /* JADX INFO: renamed from: h */
    public static final Map m3752h() {
        return f5380b;
    }
}
