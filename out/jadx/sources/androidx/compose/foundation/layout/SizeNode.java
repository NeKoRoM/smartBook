package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J#\u0010\u001c\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J#\u0010\u001d\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0019R(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R(\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R(\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00106\u001a\u00020\u000f*\u0002038BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b4\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, m150671d2 = {"Landroidx/compose/foundation/layout/SizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/unit/Dp;", "minWidth", "minHeight", "maxWidth", "maxHeight", "", "enforceIncoming", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "v", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "width", "I", "y", "D", TtmlNode.TAG_P, "F", "getMinWidth-D9Ej5fM", "()F", "w2", "(F)V", CampaignEx.JSON_KEY_AD_Q, "getMinHeight-D9Ej5fM", "v2", "r", "getMaxWidth-D9Ej5fM", "u2", "s", "getMaxHeight-D9Ej5fM", "t2", "t", "Z", "getEnforceIncoming", "()Z", "s2", "(Z)V", "Landroidx/compose/ui/unit/Density;", "r2", "(Landroidx/compose/ui/unit/Density;)J", "targetConstraints", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class SizeNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private float minWidth;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private float minHeight;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private float maxWidth;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float maxHeight;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean enforceIncoming;

    private SizeNode(float f3, float f4, float f5, float f6, boolean z2) {
        this.minWidth = f3;
        this.minHeight = f4;
        this.maxWidth = f5;
        this.maxHeight = f6;
        this.enforceIncoming = z2;
    }

    public /* synthetic */ SizeNode(float f3, float f4, float f5, float f6, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, f5, f6, z2);
    }

    /* JADX INFO: renamed from: r2 */
    private final long m5495r2(Density density) {
        int iD;
        int iD2;
        float f3 = this.maxWidth;
        C1840Dp.Companion companion = C1840Dp.INSTANCE;
        int i3 = 0;
        int iD3 = !C1840Dp.m23555j(f3, companion.m23562c()) ? RangesKt.m151903d(density.mo4391b1(this.maxWidth), 0) : Integer.MAX_VALUE;
        int iD4 = !C1840Dp.m23555j(this.maxHeight, companion.m23562c()) ? RangesKt.m151903d(density.mo4391b1(this.maxHeight), 0) : Integer.MAX_VALUE;
        if (C1840Dp.m23555j(this.minWidth, companion.m23562c()) || (iD = RangesKt.m151903d(RangesKt.m151907h(density.mo4391b1(this.minWidth), iD3), 0)) == Integer.MAX_VALUE) {
            iD = 0;
        }
        if (!C1840Dp.m23555j(this.minHeight, companion.m23562c()) && (iD2 = RangesKt.m151903d(RangesKt.m151907h(density.mo4391b1(this.minHeight), iD4), 0)) != Integer.MAX_VALUE) {
            i3 = iD2;
        }
        return ConstraintsKt.m23530a(iD, iD3, i3, iD4);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        long jM5495r2 = m5495r2(intrinsicMeasureScope);
        return Constraints.m23515i(jM5495r2) ? Constraints.m23517k(jM5495r2) : ConstraintsKt.m23537h(jM5495r2, intrinsicMeasurable.mo19633I(i3));
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        long jM5495r2 = m5495r2(intrinsicMeasureScope);
        return Constraints.m23515i(jM5495r2) ? Constraints.m23517k(jM5495r2) : ConstraintsKt.m23537h(jM5495r2, intrinsicMeasurable.mo19634W(i3));
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        long jM23530a;
        long jM5495r2 = m5495r2(measureScope);
        if (this.enforceIncoming) {
            jM23530a = ConstraintsKt.m23536g(j3, jM5495r2);
        } else {
            float f3 = this.minWidth;
            C1840Dp.Companion companion = C1840Dp.INSTANCE;
            jM23530a = ConstraintsKt.m23530a(!C1840Dp.m23555j(f3, companion.m23562c()) ? Constraints.m23520n(jM5495r2) : RangesKt.m151907h(Constraints.m23520n(j3), Constraints.m23518l(jM5495r2)), !C1840Dp.m23555j(this.maxWidth, companion.m23562c()) ? Constraints.m23518l(jM5495r2) : RangesKt.m151903d(Constraints.m23518l(j3), Constraints.m23520n(jM5495r2)), !C1840Dp.m23555j(this.minHeight, companion.m23562c()) ? Constraints.m23519m(jM5495r2) : RangesKt.m151907h(Constraints.m23519m(j3), Constraints.m23517k(jM5495r2)), !C1840Dp.m23555j(this.maxHeight, companion.m23562c()) ? Constraints.m23517k(jM5495r2) : RangesKt.m151903d(Constraints.m23517k(j3), Constraints.m23519m(jM5495r2)));
        }
        final Placeable placeableMo19637f0 = measurable.mo19637f0(jM23530a);
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.SizeNode$measure$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5501b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5501b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: s2 */
    public final void m5496s2(boolean z2) {
        this.enforceIncoming = z2;
    }

    /* JADX INFO: renamed from: t2 */
    public final void m5497t2(float f3) {
        this.maxHeight = f3;
    }

    /* JADX INFO: renamed from: u2 */
    public final void m5498u2(float f3) {
        this.maxWidth = f3;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        long jM5495r2 = m5495r2(intrinsicMeasureScope);
        return Constraints.m23516j(jM5495r2) ? Constraints.m23518l(jM5495r2) : ConstraintsKt.m23538i(jM5495r2, intrinsicMeasurable.mo19635a0(i3));
    }

    /* JADX INFO: renamed from: v2 */
    public final void m5499v2(float f3) {
        this.minHeight = f3;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m5500w2(float f3) {
        this.minWidth = f3;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        long jM5495r2 = m5495r2(intrinsicMeasureScope);
        return Constraints.m23516j(jM5495r2) ? Constraints.m23518l(jM5495r2) : ConstraintsKt.m23538i(jM5495r2, intrinsicMeasurable.mo19636c0(i3));
    }
}
