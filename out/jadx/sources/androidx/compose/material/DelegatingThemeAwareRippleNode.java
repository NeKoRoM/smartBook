package androidx.compose.material;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorProducer;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m150671d2 = {"Landroidx/compose/material/DelegatingThemeAwareRippleNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "", "bounded", "Landroidx/compose/ui/unit/Dp;", "radius", "Landroidx/compose/ui/graphics/ColorProducer;", "color", "<init>", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "D2", "()V", "B2", "C2", "b2", "Y0", "r", "Landroidx/compose/foundation/interaction/InteractionSource;", "s", "Z", "t", "F", "u", "Landroidx/compose/ui/graphics/ColorProducer;", "Landroidx/compose/ui/node/DelegatableNode;", "v", "Landroidx/compose/ui/node/DelegatableNode;", "rippleNode", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DelegatingThemeAwareRippleNode extends DelegatingNode implements CompositionLocalConsumerModifierNode, ObserverModifierNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final InteractionSource interactionSource;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final ColorProducer color;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private DelegatableNode rippleNode;

    private DelegatingThemeAwareRippleNode(InteractionSource interactionSource, boolean z2, float f3, ColorProducer colorProducer) {
        this.interactionSource = interactionSource;
        this.bounded = z2;
        this.radius = f3;
        this.color = colorProducer;
    }

    public /* synthetic */ DelegatingThemeAwareRippleNode(InteractionSource interactionSource, boolean z2, float f3, ColorProducer colorProducer, DefaultConstructorMarker defaultConstructorMarker) {
        this(interactionSource, z2, f3, colorProducer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B2 */
    public final void m9521B2() {
        this.rippleNode = m20001r2(androidx.compose.material.ripple.RippleKt.m10656c(this.interactionSource, this.bounded, this.radius, new ColorProducer() { // from class: androidx.compose.material.DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1
            @Override // androidx.compose.p005ui.graphics.ColorProducer
            /* JADX INFO: renamed from: a */
            public final long mo9527a() {
                long jMo9527a = this.f12968a.color.mo9527a();
                if (jMo9527a != 16) {
                    return jMo9527a;
                }
                RippleConfiguration rippleConfiguration = (RippleConfiguration) CompositionLocalConsumerModifierNodeKt.m19983a(this.f12968a, RippleKt.m9985d());
                return (rippleConfiguration == null || rippleConfiguration.getColor() == 16) ? RippleDefaults.f13915a.m9981b(((Color) CompositionLocalConsumerModifierNodeKt.m19983a(this.f12968a, ContentColorKt.m9483a())).getValue(), ((Colors) CompositionLocalConsumerModifierNodeKt.m19983a(this.f12968a, ColorsKt.m9435c())).m9421o()) : rippleConfiguration.getColor();
            }
        }, new Function0<RippleAlpha>() { // from class: androidx.compose.material.DelegatingThemeAwareRippleNode$attachNewRipple$calculateRippleAlpha$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RippleAlpha invoke() {
                RippleAlpha rippleAlpha;
                RippleConfiguration rippleConfiguration = (RippleConfiguration) CompositionLocalConsumerModifierNodeKt.m19983a(this.f12969g, RippleKt.m9985d());
                return (rippleConfiguration == null || (rippleAlpha = rippleConfiguration.getRippleAlpha()) == null) ? RippleDefaults.f13915a.m9980a(((Color) CompositionLocalConsumerModifierNodeKt.m19983a(this.f12969g, ContentColorKt.m9483a())).getValue(), ((Colors) CompositionLocalConsumerModifierNodeKt.m19983a(this.f12969g, ColorsKt.m9435c())).m9421o()) : rippleAlpha;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C2 */
    public final void m9522C2() {
        DelegatableNode delegatableNode = this.rippleNode;
        if (delegatableNode != null) {
            m20004u2(delegatableNode);
        }
    }

    /* JADX INFO: renamed from: D2 */
    private final void m9523D2() {
        ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.material.DelegatingThemeAwareRippleNode$updateConfiguration$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168176invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168176invoke() {
                if (((RippleConfiguration) CompositionLocalConsumerModifierNodeKt.m19983a(this.f12970g, RippleKt.m9985d())) == null) {
                    this.f12970g.m9522C2();
                } else if (this.f12970g.rippleNode == null) {
                    this.f12970g.m9521B2();
                }
            }
        });
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        m9523D2();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        m9523D2();
    }
}
