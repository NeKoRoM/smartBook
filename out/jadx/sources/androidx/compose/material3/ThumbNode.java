package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.material3.tokens.SwitchTokens;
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
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001cR$\u0010(\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u00101\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062"}, m150671d2 = {"Landroidx/compose/material3/ThumbNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "", "checked", "<init>", "(Landroidx/compose/foundation/interaction/InteractionSource;Z)V", "", "b2", "()V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "z2", TtmlNode.TAG_P, "Landroidx/compose/foundation/interaction/InteractionSource;", "w2", "()Landroidx/compose/foundation/interaction/InteractionSource;", "y2", "(Landroidx/compose/foundation/interaction/InteractionSource;)V", CampaignEx.JSON_KEY_AD_Q, "Z", "v2", "()Z", "x2", "(Z)V", "r", "isPressed", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "s", "Landroidx/compose/animation/core/Animatable;", "offsetAnim", "t", "sizeAnim", "u", "F", "initialOffset", "v", "initialSize", "W1", "shouldAutoInvalidate", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class ThumbNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private InteractionSource interactionSource;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean checked;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean isPressed;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Animatable offsetAnim;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Animatable sizeAnim;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private float initialOffset = Float.NaN;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private float initialSize = Float.NaN;

    public ThumbNode(InteractionSource interactionSource, boolean z2) {
        this.interactionSource = interactionSource;
        this.checked = z2;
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

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new ThumbNode$onAttach$1(this, null), 3, null);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        float fM12988i;
        boolean z2 = (measurable.mo19633I(Constraints.m23518l(j3)) == 0 || measurable.mo19636c0(Constraints.m23517k(j3)) == 0) ? false : true;
        if (this.isPressed) {
            fM12988i = SwitchTokens.f24263a.m14663n();
        } else {
            fM12988i = (z2 || this.checked) ? SwitchKt.m12988i() : SwitchKt.m12989j();
        }
        float fMo4383D1 = measureScope.mo4383D1(fM12988i);
        Animatable animatable = this.sizeAnim;
        int iFloatValue = (int) (animatable != null ? ((Number) animatable.m3192m()).floatValue() : fMo4383D1);
        final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.INSTANCE.m23527c(iFloatValue, iFloatValue));
        final float fMo4383D2 = measureScope.mo4383D1(C1840Dp.m23553h(C1840Dp.m23553h(SwitchKt.f20778d - measureScope.mo4395z0(fMo4383D1)) / 2.0f));
        float fMo4383D3 = measureScope.mo4383D1(C1840Dp.m23553h(C1840Dp.m23553h(SwitchKt.f20777c - SwitchKt.m12988i()) - SwitchKt.f20779e));
        boolean z3 = this.isPressed;
        if (z3 && this.checked) {
            fMo4383D2 = fMo4383D3 - measureScope.mo4383D1(SwitchTokens.f24263a.m14670u());
        } else if (z3 && !this.checked) {
            fMo4383D2 = measureScope.mo4383D1(SwitchTokens.f24263a.m14670u());
        } else if (this.checked) {
            fMo4383D2 = fMo4383D3;
        }
        Animatable animatable2 = this.sizeAnim;
        if (!Intrinsics.m151737c(animatable2 != null ? (Float) animatable2.m3190k() : null, fMo4383D1)) {
            BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new ThumbNode$measure$1(this, fMo4383D1, null), 3, null);
        }
        Animatable animatable3 = this.offsetAnim;
        if (!Intrinsics.m151737c(animatable3 != null ? (Float) animatable3.m3190k() : null, fMo4383D2)) {
            BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new ThumbNode$measure$2(this, fMo4383D2, null), 3, null);
        }
        if (Float.isNaN(this.initialSize) && Float.isNaN(this.initialOffset)) {
            this.initialSize = fMo4383D1;
            this.initialOffset = fMo4383D2;
        }
        return AbstractC1627e.m19872b(measureScope, iFloatValue, iFloatValue, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ThumbNode$measure$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13203b(Placeable.PlacementScope placementScope) {
                Placeable placeable = placeableMo19637f0;
                Animatable animatable4 = this.offsetAnim;
                Placeable.PlacementScope.m19800m(placementScope, placeable, (int) (animatable4 != null ? ((Number) animatable4.m3192m()).floatValue() : fMo4383D2), 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13203b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20100d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final InteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m13200x2(boolean z2) {
        this.checked = z2;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20098b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: y2 */
    public final void m13201y2(InteractionSource interactionSource) {
        this.interactionSource = interactionSource;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m13202z2() {
        if (this.sizeAnim == null && !Float.isNaN(this.initialSize)) {
            this.sizeAnim = AnimatableKt.m3200b(this.initialSize, 0.0f, 2, null);
        }
        if (this.offsetAnim != null || Float.isNaN(this.initialOffset)) {
            return;
        }
        this.offsetAnim = AnimatableKt.m3200b(this.initialOffset, 0.0f, 2, null);
    }
}
