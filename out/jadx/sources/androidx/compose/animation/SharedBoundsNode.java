package androidx.compose.animation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.ApproachIntrinsicMeasureScope;
import androidx.compose.p005ui.layout.ApproachLayoutModifierNode;
import androidx.compose.p005ui.layout.ApproachMeasureScope;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.modifier.AbstractC1633a;
import androidx.compose.p005ui.modifier.ModifierLocal;
import androidx.compose.p005ui.modifier.ModifierLocalMap;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNode;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J&\u0010\u001d\u001a\u00020\u000f*\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J&\u0010%\u001a\u00020\u000f*\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020\u0012*\u00020'H\u0016¢\u0006\u0004\b(\u0010)R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00058\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\bR(\u00105\u001a\u0004\u0018\u0001002\b\u0010*\u001a\u0004\u0018\u0001008\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u000bR\u0014\u0010?\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u000bR\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H"}, m150671d2 = {"Landroidx/compose/animation/SharedBoundsNode;", "Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/animation/SharedElementInternalState;", "state", "<init>", "(Landroidx/compose/animation/SharedElementInternalState;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "E2", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Placeable;", "placeable", "Landroidx/compose/ui/layout/MeasureResult;", "C2", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;)Landroidx/compose/ui/layout/MeasureResult;", "", "H2", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "b2", "()V", "c2", "d2", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/unit/IntSize;", "lookaheadSize", "", "j1", "(J)Z", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "g0", "(Landroidx/compose/ui/layout/ApproachMeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "value", TtmlNode.TAG_P, "Landroidx/compose/animation/SharedElementInternalState;", "B2", "()Landroidx/compose/animation/SharedElementInternalState;", "G2", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "F2", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "layer", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "r", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "Z", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "providedValues", "y2", "rootCoords", "z2", "rootLookaheadCoords", "Landroidx/compose/animation/BoundsAnimation;", "x2", "()Landroidx/compose/animation/BoundsAnimation;", "boundsAnimation", "Landroidx/compose/animation/SharedElement;", "A2", "()Landroidx/compose/animation/SharedElement;", "sharedElement", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SharedBoundsNode extends Modifier.Node implements ApproachLayoutModifierNode, DrawModifierNode, ModifierLocalModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private SharedElementInternalState state;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private GraphicsLayer layer;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ModifierLocalMap providedValues;

    public SharedBoundsNode(SharedElementInternalState sharedElementInternalState) {
        this.state = sharedElementInternalState;
        this.layer = sharedElementInternalState.m3056i();
        this.providedValues = ModifierLocalModifierNodeKt.m19896b(TuplesKt.m150704a(SharedContentNodeKt.m3020a(), sharedElementInternalState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A2 */
    public final SharedElement m2987A2() {
        return this.state.m3063p();
    }

    /* JADX INFO: renamed from: C2 */
    private final MeasureResult m2988C2(MeasureScope measureScope, final Placeable placeable) {
        long jMo3076a = this.state.m3060m().mo3076a(m2989E2().mo19651a(), IntSizeKt.m23642a(placeable.getWidth(), placeable.getHeight()));
        return AbstractC1627e.m19872b(measureScope, IntSize.m23637g(jMo3076a), IntSize.m23636f(jMo3076a), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.SharedBoundsNode$place$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3016b(Placeable.PlacementScope placementScope) {
                long jM17501t;
                LayoutCoordinates layoutCoordinatesMo19742d;
                if (!this.f4608g.m2987A2().m3029d()) {
                    LayoutCoordinates layoutCoordinatesMo19742d2 = placementScope.mo19742d();
                    if (layoutCoordinatesMo19742d2 != null) {
                        this.f4608g.m2991H2(layoutCoordinatesMo19742d2);
                    }
                    Placeable.PlacementScope.m19798i(placementScope, placeable, 0, 0, 0.0f, 4, null);
                    return;
                }
                if (this.f4608g.m2987A2().m3033h() != null) {
                    BoundsAnimation boundsAnimationM2998x2 = this.f4608g.m2998x2();
                    Rect rectM3028c = this.f4608g.m2987A2().m3028c();
                    Intrinsics.m151741g(rectM3028c);
                    Rect rectM3033h = this.f4608g.m2987A2().m3033h();
                    Intrinsics.m151741g(rectM3033h);
                    boundsAnimationM2998x2.m2795a(rectM3028c, rectM3033h);
                }
                Rect rectM2801h = this.f4608g.m2998x2().m2801h();
                LayoutCoordinates layoutCoordinatesMo19742d3 = placementScope.mo19742d();
                Offset offsetM17453d = layoutCoordinatesMo19742d3 != null ? Offset.m17453d(this.f4608g.m2999y2().mo19645K(layoutCoordinatesMo19742d3, Offset.INSTANCE.m17474c())) : null;
                if (rectM2801h != null) {
                    if (this.f4608g.m2998x2().m2799f()) {
                        this.f4608g.m2987A2().m3039p(rectM2801h);
                    }
                    jM17501t = rectM2801h.m17501t();
                } else {
                    if (this.f4608g.m2998x2().m2799f() && (layoutCoordinatesMo19742d = placementScope.mo19742d()) != null) {
                        this.f4608g.m2991H2(layoutCoordinatesMo19742d);
                    }
                    Rect rectM3028c2 = this.f4608g.m2987A2().m3028c();
                    Intrinsics.m151741g(rectM3028c2);
                    jM17501t = rectM3028c2.m17501t();
                }
                long jM17466q = offsetM17453d != null ? Offset.m17466q(jM17501t, offsetM17453d.getPackedValue()) : Offset.INSTANCE.m17474c();
                Placeable.PlacementScope.m19798i(placementScope, placeable, Math.round(Offset.m17462m(jM17466q)), Math.round(Offset.m17463n(jM17466q)), 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3016b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E2 */
    public final LayoutCoordinates m2989E2() {
        return this.state.m3063p().getScope().mo3099n(DelegatableNodeKt.m19994k(this));
    }

    /* JADX INFO: renamed from: F2 */
    private final void m2990F2(GraphicsLayer graphicsLayer) {
        if (graphicsLayer == null) {
            GraphicsLayer graphicsLayer2 = this.layer;
            if (graphicsLayer2 != null) {
                DelegatableNodeKt.m19993j(this).mo17169b(graphicsLayer2);
            }
        } else {
            this.state.m3069w(graphicsLayer);
        }
        this.layer = graphicsLayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H2 */
    public final void m2991H2(LayoutCoordinates layoutCoordinates) {
        m2987A2().m3039p(RectKt.m17511c(m2999y2().mo19645K(layoutCoordinates, Offset.INSTANCE.m17474c()), SizeKt.m17544a(IntSize.m23637g(layoutCoordinates.mo19651a()), IntSize.m23636f(layoutCoordinates.mo19651a()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x2 */
    public final BoundsAnimation m2998x2() {
        return this.state.m3054g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y2 */
    public final LayoutCoordinates m2999y2() {
        return m2987A2().getScope().m3094g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z2 */
    public final LayoutCoordinates m3000z2() {
        return m2987A2().getScope().m3093f();
    }

    /* JADX INFO: renamed from: B2, reason: from getter */
    public final SharedElementInternalState getState() {
        return this.state;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public /* synthetic */ int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20097a(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: D2 */
    public /* synthetic */ void m3002D2(ModifierLocal modifierLocal, Object obj) {
        AbstractC1633a.m19902c(this, modifierLocal, obj);
    }

    /* JADX INFO: renamed from: G2 */
    public final void m3003G2(SharedElementInternalState sharedElementInternalState) {
        if (Intrinsics.m151739e(sharedElementInternalState, this.state)) {
            return;
        }
        this.state = sharedElementInternalState;
        if (getIsAttached()) {
            m3002D2(SharedContentNodeKt.m3020a(), sharedElementInternalState);
            this.state.m3072z((SharedElementInternalState) mo2966p(SharedContentNodeKt.m3020a()));
            this.state.m3069w(this.layer);
            this.state.m3070x(new Function0<LayoutCoordinates>() { // from class: androidx.compose.animation.SharedBoundsNode$state$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final LayoutCoordinates invoke() {
                    return this.f4610g.m2989E2();
                }
            });
        }
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public /* synthetic */ int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20099c(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: N1 */
    public /* synthetic */ boolean mo3004N1(Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates) {
        return ApproachLayoutModifierNode.CC.m19579a(this, placementScope, layoutCoordinates);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: Z, reason: from getter */
    public ModifierLocalMap getProvidedValues() {
        return this.providedValues;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        super.mo2914b2();
        m3002D2(SharedContentNodeKt.m3020a(), this.state);
        this.state.m3072z((SharedElementInternalState) mo2966p(SharedContentNodeKt.m3020a()));
        m2990F2(DelegatableNodeKt.m19993j(this).mo17168a());
        this.state.m3070x(new Function0<LayoutCoordinates>() { // from class: androidx.compose.animation.SharedBoundsNode$onAttach$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LayoutCoordinates invoke() {
                return this.f4606g.m2989E2();
            }
        });
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        super.mo2965c2();
        m2990F2(null);
        this.state.m3072z(null);
        this.state.m3070x(new Function0() { // from class: androidx.compose.animation.SharedBoundsNode$onDetach$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke() {
                return null;
            }
        });
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: d2 */
    public void mo3005d2() {
        super.mo3005d2();
        GraphicsLayer graphicsLayer = this.layer;
        if (graphicsLayer != null) {
            DelegatableNodeKt.m19993j(this).mo17169b(graphicsLayer);
        }
        m2990F2(DelegatableNodeKt.m19993j(this).mo17168a());
    }

    @Override // androidx.compose.p005ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: e1 */
    public /* synthetic */ int mo3006e1(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return ApproachLayoutModifierNode.CC.m19584f(this, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: g0 */
    public MeasureResult mo3007g0(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j3) {
        if (m2987A2().m3029d()) {
            Rect rectM2801h = m2998x2().m2801h();
            if (rectM2801h == null) {
                rectM2801h = m2987A2().m3028c();
            }
            if (rectM2801h != null) {
                long jM23644c = IntSizeKt.m23644c(rectM2801h.m17498q());
                int iM23637g = IntSize.m23637g(jM23644c);
                int iM23636f = IntSize.m23636f(jM23644c);
                if (iM23637g == Integer.MAX_VALUE || iM23636f == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + m2998x2().m2801h() + ", current bounds: " + m2987A2().m3028c()).toString());
                }
                j3 = Constraints.INSTANCE.m23527c(RangesKt.m151903d(iM23637g, 0), RangesKt.m151903d(iM23636f, 0));
            }
        }
        return m2988C2(approachMeasureScope, measurable.mo19637f0(j3));
    }

    @Override // androidx.compose.p005ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: j1 */
    public boolean mo3008j1(long lookaheadSize) {
        return m2987A2().m3029d() && this.state.m3063p().getScope().mo3074m();
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
        final long jM17544a = SizeKt.m17544a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight());
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.SharedBoundsNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3013b(Placeable.PlacementScope placementScope) {
                Offset offsetM17453d;
                LayoutCoordinates layoutCoordinatesMo19742d = placementScope.mo19742d();
                if (layoutCoordinatesMo19742d != null) {
                    SharedBoundsNode sharedBoundsNode = this;
                    long j4 = jM17544a;
                    long jMo19645K = sharedBoundsNode.m3000z2().mo19645K(layoutCoordinatesMo19742d, Offset.INSTANCE.m17474c());
                    if (sharedBoundsNode.m2987A2().m3028c() == null) {
                        sharedBoundsNode.m2987A2().m3039p(RectKt.m17511c(jMo19645K, j4));
                    }
                    offsetM17453d = Offset.m17453d(jMo19645K);
                } else {
                    offsetM17453d = null;
                }
                Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                if (offsetM17453d != null) {
                    SharedBoundsNode sharedBoundsNode2 = this;
                    sharedBoundsNode2.m2987A2().m3036m(sharedBoundsNode2.getState(), jM17544a, offsetM17453d.getPackedValue());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3013b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode, androidx.compose.p005ui.modifier.ModifierLocalReadScope
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object mo2966p(ModifierLocal modifierLocal) {
        return AbstractC1633a.m19900a(this, modifierLocal);
    }

    @Override // androidx.compose.p005ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: p0 */
    public /* synthetic */ int mo3009p0(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return ApproachLayoutModifierNode.CC.m19581c(this, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: q0 */
    public /* synthetic */ int mo3010q0(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return ApproachLayoutModifierNode.CC.m19580b(this, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(final ContentDrawScope contentDrawScope) {
        SharedElementInternalState sharedElementInternalState = this.state;
        SharedTransitionScope.OverlayClip overlayClipM3058k = sharedElementInternalState.m3058k();
        SharedTransitionScope.SharedContentState sharedContentStateM3066t = this.state.m3066t();
        Rect rectM3028c = m2987A2().m3028c();
        Intrinsics.m151741g(rectM3028c);
        sharedElementInternalState.m3068v(overlayClipM3058k.mo3075a(sharedContentStateM3066t, rectM3028c, contentDrawScope.getLayoutDirection(), DelegatableNodeKt.m19992i(this)));
        GraphicsLayer graphicsLayerM3056i = this.state.m3056i();
        if (graphicsLayerM3056i != null) {
            DrawScope.CC.m18476r(contentDrawScope, graphicsLayerM3056i, 0L, new Function1<DrawScope, Unit>() { // from class: androidx.compose.animation.SharedBoundsNode$draw$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m3012b(DrawScope drawScope) {
                    contentDrawScope.mo18457J0();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3012b((DrawScope) obj);
                    return Unit.f175455a;
                }
            }, 1, null);
            if (this.state.m3065s()) {
                GraphicsLayerKt.m18643a(contentDrawScope, graphicsLayerM3056i);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + m2987A2().getKey() + ",target: " + this.state.m3054g().m2799f() + ", is attached: " + getIsAttached()).toString());
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20100d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20098b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    @Override // androidx.compose.p005ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: y0 */
    public /* synthetic */ int mo3011y0(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return ApproachLayoutModifierNode.CC.m19583e(this, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
    }
}
