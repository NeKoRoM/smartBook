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
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ&\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m150671d2 = {"Landroidx/compose/foundation/layout/OffsetNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/unit/Dp;", "x", "y", "", "rtlAware", "<init>", "(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", TtmlNode.TAG_P, "F", "s2", "()F", "v2", "(F)V", CampaignEx.JSON_KEY_AD_Q, "t2", "w2", "r", "Z", "r2", "()Z", "u2", "(Z)V", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class OffsetNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private float x;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private float y;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean rtlAware;

    private OffsetNode(float f3, float f4, boolean z2) {
        this.x = f3;
        this.y = f4;
        this.rtlAware = z2;
    }

    public /* synthetic */ OffsetNode(float f3, float f4, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, z2);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public /* synthetic */ int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20097a(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public /* synthetic */ int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20099c(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(final MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.OffsetNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5363b(Placeable.PlacementScope placementScope) {
                if (this.f7655g.getRtlAware()) {
                    Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, measureScope.mo4391b1(this.f7655g.getX()), measureScope.mo4391b1(this.f7655g.getY()), 0.0f, 4, null);
                } else {
                    Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, measureScope.mo4391b1(this.f7655g.getX()), measureScope.mo4391b1(this.f7655g.getY()), 0.0f, 4, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5363b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: u2 */
    public final void m5360u2(boolean z2) {
        this.rtlAware = z2;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20100d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m5361v2(float f3) {
        this.x = f3;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m5362w2(float f3) {
        this.y = f3;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20098b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }
}
