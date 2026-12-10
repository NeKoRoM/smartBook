package androidx.compose.animation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.TransformOriginKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.layout.ScaleFactor;
import androidx.compose.p005ui.layout.ScaleFactorKt;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ&\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R/\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m150671d2 = {"Landroidx/compose/animation/SkipToLookaheadNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/animation/ScaleToBoundsImpl;", "scaleToBounds", "Lkotlin/Function0;", "", "isEnabled", "<init>", "(Landroidx/compose/animation/ScaleToBoundsImpl;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", TtmlNode.TAG_P, "Landroidx/compose/ui/unit/Constraints;", "getLookaheadConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "setLookaheadConstraints-_Sx5XlM", "(Landroidx/compose/ui/unit/Constraints;)V", "lookaheadConstraints", "<set-?>", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/runtime/MutableState;", "r2", "()Landroidx/compose/animation/ScaleToBoundsImpl;", "u2", "(Landroidx/compose/animation/ScaleToBoundsImpl;)V", "r", "s2", "()Lkotlin/jvm/functions/Function0;", "t2", "(Lkotlin/jvm/functions/Function0;)V", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class SkipToLookaheadNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Constraints lookaheadConstraints;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableState scaleToBounds;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MutableState isEnabled;

    public SkipToLookaheadNode(ScaleToBoundsImpl scaleToBoundsImpl, Function0 function0) {
        this.scaleToBounds = SnapshotStateKt__SnapshotStateKt.m15856e(scaleToBoundsImpl, null, 2, null);
        this.isEnabled = SnapshotStateKt__SnapshotStateKt.m15856e(function0, null, 2, null);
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
        if (measureScope.mo6277V0()) {
            this.lookaheadConstraints = Constraints.m23507a(j3);
        }
        Constraints constraints = this.lookaheadConstraints;
        Intrinsics.m151741g(constraints);
        final Placeable placeableMo19637f0 = measurable.mo19637f0(constraints.getValue());
        final long jM23642a = IntSizeKt.m23642a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight());
        final long jM23535f = ConstraintsKt.m23535f(j3, jM23642a);
        return AbstractC1627e.m19872b(measureScope, IntSize.m23637g(jM23535f), IntSize.m23636f(jM23535f), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.SkipToLookaheadNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3154b(Placeable.PlacementScope placementScope) {
                ScaleToBoundsImpl scaleToBoundsImplM3150r2 = this.f4742g.m3150r2();
                if (!((Boolean) this.f4742g.m3151s2().invoke()).booleanValue() || scaleToBoundsImplM3150r2 == null) {
                    Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                    return;
                }
                final long jM19834a = (IntSize.m23637g(jM23642a) == 0 || IntSize.m23636f(jM23642a) == 0) ? ScaleFactorKt.m19834a(1.0f, 1.0f) : scaleToBoundsImplM3150r2.getContentScale().mo19618a(IntSizeKt.m23646e(jM23642a), IntSizeKt.m23646e(jM23535f));
                long jMo16908a = scaleToBoundsImplM3150r2.getAlignment().mo16908a(IntSizeKt.m23642a(MathKt.m151831d(IntSize.m23637g(jM23642a) * ScaleFactor.m19829c(jM19834a)), MathKt.m151831d(IntSize.m23636f(jM23642a) * ScaleFactor.m19830d(jM19834a))), jM23535f, measureScope.getLayoutDirection());
                Placeable.PlacementScope.m19805w(placementScope, placeableMo19637f0, IntOffset.m23601h(jMo16908a), IntOffset.m23602i(jMo16908a), 0.0f, new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.SkipToLookaheadNode$measure$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3155b(GraphicsLayerScope graphicsLayerScope) {
                        graphicsLayerScope.mo17931i(ScaleFactor.m19829c(jM19834a));
                        graphicsLayerScope.mo17933k(ScaleFactor.m19830d(jM19834a));
                        graphicsLayerScope.mo17926d0(TransformOriginKt.m18219a(0.0f, 0.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3155b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3154b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: r2 */
    public final ScaleToBoundsImpl m3150r2() {
        return (ScaleToBoundsImpl) this.scaleToBounds.getValue();
    }

    /* JADX INFO: renamed from: s2 */
    public final Function0 m3151s2() {
        return (Function0) this.isEnabled.getValue();
    }

    /* JADX INFO: renamed from: t2 */
    public final void m3152t2(Function0 function0) {
        this.isEnabled.setValue(function0);
    }

    /* JADX INFO: renamed from: u2 */
    public final void m3153u2(ScaleToBoundsImpl scaleToBoundsImpl) {
        this.scaleToBounds.setValue(scaleToBoundsImpl);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20100d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20098b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }
}
