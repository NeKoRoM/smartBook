package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\b*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u0011*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\u0011*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\u0016*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\f*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\f*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001eJg\u0010-\u001a\u00020,2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0019\u0010)\u001a\u0015\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%¢\u0006\u0002\b(2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0016¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b6\u00104R\u0014\u0010;\u001a\u0002088VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, m150671d2 = {"Landroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "Landroidx/compose/ui/layout/ApproachIntrinsicMeasureScope;", "intrinsicMeasureScope", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "<init>", "(Landroidx/compose/ui/layout/ApproachIntrinsicMeasureScope;Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/unit/Dp;", "", "b1", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "H1", "(J)I", "S", "(J)F", "", "z0", "(F)F", "w", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "R", "(J)J", "D1", "f1", "G0", "O0", "(F)J", "U", "width", "height", "", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placementBlock", "Landroidx/compose/ui/layout/MeasureResult;", "I1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "getDensity", "()F", "density", "C1", "fontScale", "", "V0", "()Z", "isLookingAhead", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ApproachIntrinsicsMeasureScope implements ApproachMeasureScope, ApproachIntrinsicMeasureScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LayoutDirection layoutDirection;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ ApproachIntrinsicMeasureScope f27991c;

    public ApproachIntrinsicsMeasureScope(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
        this.f27991c = approachIntrinsicMeasureScope;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.f27991c.getFontScale();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public float mo4383D1(float f3) {
        return this.f27991c.mo4383D1(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public long mo4384G0(long j3) {
        return this.f27991c.mo4384G0(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public int mo4385H1(long j3) {
        return this.f27991c.mo4385H1(j3);
    }

    @Override // androidx.compose.p005ui.layout.MeasureScope
    /* JADX INFO: renamed from: I1 */
    public MeasureResult mo6276I1(int width, int height, final Map alignmentLines, final Function1 rulers, Function1 placementBlock) {
        boolean z2 = false;
        final int iD = RangesKt.m151903d(width, 0);
        final int iD2 = RangesKt.m151903d(height, 0);
        if ((iD & (-16777216)) == 0 && ((-16777216) & iD2) == 0) {
            z2 = true;
        }
        if (!z2) {
            InlineClassHelperKt.m19569b("Size(" + iD + " x " + iD2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new MeasureResult() { // from class: androidx.compose.ui.layout.ApproachIntrinsicsMeasureScope$layout$1
            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: getHeight, reason: from getter */
            public int getF27993b() {
                return iD2;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: getWidth, reason: from getter */
            public int getF27992a() {
                return iD;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: n, reason: from getter */
            public Map getF27994c() {
                return alignmentLines;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: o, reason: from getter */
            public Function1 getF27995d() {
                return rulers;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: p */
            public void mo5798p() {
            }
        };
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public long mo4386O0(float f3) {
        return this.f27991c.mo4386O0(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: R */
    public long mo4388R(long j3) {
        return this.f27991c.mo4388R(j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: S */
    public float mo4389S(long j3) {
        return this.f27991c.mo4389S(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: U */
    public long mo4390U(float f3) {
        return this.f27991c.mo4390U(f3);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: V0 */
    public boolean mo6277V0() {
        return this.f27991c.mo6277V0();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public int mo4391b1(float f3) {
        return this.f27991c.mo4391b1(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public float mo4392f1(long j3) {
        return this.f27991c.mo4392f1(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.f27991c.getDensity();
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
    public LayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // androidx.compose.p005ui.layout.MeasureScope
    /* JADX INFO: renamed from: o1 */
    public /* synthetic */ MeasureResult mo6278o1(int i3, int i4, Map map, Function1 function1) {
        return AbstractC1627e.m19871a(this, i3, i4, map, function1);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public float mo4394w(int i3) {
        return this.f27991c.mo4394w(i3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public float mo4395z0(float f3) {
        return this.f27991c.mo4395z0(f3);
    }
}
