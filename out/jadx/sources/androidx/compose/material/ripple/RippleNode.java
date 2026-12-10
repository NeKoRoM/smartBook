package androidx.compose.material.ripple;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ColorProducer;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.AbstractC1641b;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.DrawModifierNodeKt;
import androidx.compose.p005ui.node.LayoutAwareModifierNode;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B5\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u0014*\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u0014*\u00020&H&¢\u0006\u0004\b'\u0010(J*\u0010-\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020*2\u0006\u0010,\u001a\u00020+H&ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)H&¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010@\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b>\u00104\u001a\u0004\b?\u00106R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00108R*\u0010K\u001a\u00020*2\u0006\u0010F\u001a\u00020*8\u0004@BX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00104R\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00120N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0017\u0010T\u001a\u00020R8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bS\u0010J\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, m150671d2 = {"Landroidx/compose/material/ripple/RippleNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "", "bounded", "Landroidx/compose/ui/unit/Dp;", "radius", "Landroidx/compose/ui/graphics/ColorProducer;", "color", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "rippleAlpha", "<init>", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/PressInteraction;", "pressInteraction", "", "C2", "(Landroidx/compose/foundation/interaction/PressInteraction;)V", "Landroidx/compose/foundation/interaction/Interaction;", "interaction", "Lkotlinx/coroutines/CoroutineScope;", "scope", "E2", "(Landroidx/compose/foundation/interaction/Interaction;Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/compose/ui/unit/IntSize;", "size", "C", "(J)V", "b2", "()V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "x2", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Landroidx/compose/ui/geometry/Size;", "", "targetRadius", "w2", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;JF)V", "D2", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", TtmlNode.TAG_P, "Landroidx/compose/foundation/interaction/InteractionSource;", CampaignEx.JSON_KEY_AD_Q, "Z", "y2", "()Z", "r", "F", "s", "Landroidx/compose/ui/graphics/ColorProducer;", "Lkotlin/jvm/functions/Function0;", "z2", "()Lkotlin/jvm/functions/Function0;", "u", "W1", "shouldAutoInvalidate", "Landroidx/compose/material/ripple/StateLayer;", "v", "Landroidx/compose/material/ripple/StateLayer;", "stateLayer", "w", "<set-?>", "x", "J", "B2", "()J", "rippleSize", "y", "hasValidSize", "Landroidx/collection/MutableObjectList;", "z", "Landroidx/collection/MutableObjectList;", "pendingInteractions", "Landroidx/compose/ui/graphics/Color;", "A2", "rippleColor", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class RippleNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, DrawModifierNode, LayoutAwareModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final InteractionSource interactionSource;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ColorProducer color;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Function0 rippleAlpha;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private StateLayer stateLayer;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private float targetRadius;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private long rippleSize;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean hasValidSize;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final MutableObjectList pendingInteractions;

    private RippleNode(InteractionSource interactionSource, boolean z2, float f3, ColorProducer colorProducer, Function0 function0) {
        this.interactionSource = interactionSource;
        this.bounded = z2;
        this.radius = f3;
        this.color = colorProducer;
        this.rippleAlpha = function0;
        this.rippleSize = Size.INSTANCE.m17543b();
        this.pendingInteractions = new MutableObjectList(0, 1, null);
    }

    public /* synthetic */ RippleNode(InteractionSource interactionSource, boolean z2, float f3, ColorProducer colorProducer, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interactionSource, z2, f3, colorProducer, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C2 */
    public final void m10660C2(PressInteraction pressInteraction) {
        if (pressInteraction instanceof PressInteraction.Press) {
            mo10614w2((PressInteraction.Press) pressInteraction, this.rippleSize, this.targetRadius);
        } else if (pressInteraction instanceof PressInteraction.Release) {
            mo10613D2(((PressInteraction.Release) pressInteraction).getPress());
        } else if (pressInteraction instanceof PressInteraction.Cancel) {
            mo10613D2(((PressInteraction.Cancel) pressInteraction).getPress());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E2 */
    public final void m10661E2(Interaction interaction, CoroutineScope scope) {
        StateLayer stateLayer = this.stateLayer;
        if (stateLayer == null) {
            stateLayer = new StateLayer(this.bounded, this.rippleAlpha);
            DrawModifierNodeKt.m20034a(this);
            this.stateLayer = stateLayer;
        }
        stateLayer.m10686c(interaction, scope);
    }

    /* JADX INFO: renamed from: A2 */
    public final long m10667A2() {
        return this.color.mo9527a();
    }

    /* JADX INFO: renamed from: B2, reason: from getter */
    protected final long getRippleSize() {
        return this.rippleSize;
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: C */
    public void mo4376C(long size) {
        this.hasValidSize = true;
        Density densityM19992i = DelegatableNodeKt.m19992i(this);
        this.rippleSize = IntSizeKt.m23646e(size);
        this.targetRadius = Float.isNaN(this.radius) ? RippleAnimationKt.m10637a(densityM19992i, this.bounded, this.rippleSize) : densityM19992i.mo4383D1(this.radius);
        MutableObjectList mutableObjectList = this.pendingInteractions;
        Object[] objArr = mutableObjectList.content;
        int i3 = mutableObjectList._size;
        for (int i4 = 0; i4 < i3; i4++) {
            m10660C2((PressInteraction) objArr[i4]);
        }
        this.pendingInteractions.m2482o();
    }

    /* JADX INFO: renamed from: D2 */
    public abstract void mo10613D2(PressInteraction.Press interaction);

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new RippleNode$onAttach$1(this, null), 3, null);
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo4377n(LayoutCoordinates layoutCoordinates) {
        AbstractC1641b.m20755a(this, layoutCoordinates);
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        contentDrawScope.mo18457J0();
        StateLayer stateLayer = this.stateLayer;
        if (stateLayer != null) {
            stateLayer.m10685b(contentDrawScope, this.targetRadius, m10667A2());
        }
        mo10615x2(contentDrawScope);
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    /* JADX INFO: renamed from: w2 */
    public abstract void mo10614w2(PressInteraction.Press interaction, long size, float targetRadius);

    /* JADX INFO: renamed from: x2 */
    public abstract void mo10615x2(DrawScope drawScope);

    /* JADX INFO: renamed from: y2, reason: from getter */
    protected final boolean getBounded() {
        return this.bounded;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    protected final Function0 getRippleAlpha() {
        return this.rippleAlpha;
    }
}
