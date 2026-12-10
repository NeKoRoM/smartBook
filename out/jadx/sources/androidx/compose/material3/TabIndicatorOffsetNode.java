package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010,\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u001e\u00101\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b/\u00100R\u001e\u00103\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b2\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m150671d2 = {"Landroidx/compose/material3/TabIndicatorOffsetNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/material3/TabPosition;", "tabPositionsState", "", "selectedTabIndex", "", "followContentSize", "<init>", "(Landroidx/compose/runtime/State;IZ)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", TtmlNode.TAG_P, "Landroidx/compose/runtime/State;", "getTabPositionsState", "()Landroidx/compose/runtime/State;", "t2", "(Landroidx/compose/runtime/State;)V", CampaignEx.JSON_KEY_AD_Q, "I", "getSelectedTabIndex", "()I", "s2", "(I)V", "r", "Z", "getFollowContentSize", "()Z", "r2", "(Z)V", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/animation/core/AnimationVector1D;", "s", "Landroidx/compose/animation/core/Animatable;", "offsetAnimatable", "t", "widthAnimatable", "u", "Landroidx/compose/ui/unit/Dp;", "initialOffset", "v", "initialWidth", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TabIndicatorOffsetNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private State tabPositionsState;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int selectedTabIndex;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean followContentSize;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Animatable offsetAnimatable;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Animatable widthAnimatable;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private C1840Dp initialOffset;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private C1840Dp initialWidth;

    public TabIndicatorOffsetNode(State state, int i3, boolean z2) {
        this.tabPositionsState = state;
        this.selectedTabIndex = i3;
        this.followContentSize = z2;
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
        if (((List) this.tabPositionsState.getValue()).isEmpty()) {
            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabIndicatorOffsetNode$measure$1
                /* JADX INFO: renamed from: b */
                public final void m12997b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12997b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }
        float contentWidth = this.followContentSize ? ((TabPosition) ((List) this.tabPositionsState.getValue()).get(this.selectedTabIndex)).getContentWidth() : ((TabPosition) ((List) this.tabPositionsState.getValue()).get(this.selectedTabIndex)).getWidth();
        if (this.initialWidth != null) {
            Animatable animatable = this.widthAnimatable;
            if (animatable == null) {
                C1840Dp c1840Dp = this.initialWidth;
                Intrinsics.m151741g(c1840Dp);
                animatable = new Animatable(c1840Dp, VectorConvertersKt.m3692e(C1840Dp.INSTANCE), null, null, 12, null);
                this.widthAnimatable = animatable;
            }
            if (!C1840Dp.m23555j(contentWidth, ((C1840Dp) animatable.m3190k()).getValue())) {
                BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new TabIndicatorOffsetNode$measure$2(animatable, contentWidth, null), 3, null);
            }
        } else {
            this.initialWidth = C1840Dp.m23551d(contentWidth);
        }
        final float left = ((TabPosition) ((List) this.tabPositionsState.getValue()).get(this.selectedTabIndex)).getLeft();
        if (this.initialOffset != null) {
            Animatable animatable2 = this.offsetAnimatable;
            if (animatable2 == null) {
                C1840Dp c1840Dp2 = this.initialOffset;
                Intrinsics.m151741g(c1840Dp2);
                animatable2 = new Animatable(c1840Dp2, VectorConvertersKt.m3692e(C1840Dp.INSTANCE), null, null, 12, null);
                this.offsetAnimatable = animatable2;
            }
            if (!C1840Dp.m23555j(left, ((C1840Dp) animatable2.m3190k()).getValue())) {
                BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new TabIndicatorOffsetNode$measure$3(animatable2, left, null), 3, null);
            }
        } else {
            this.initialOffset = C1840Dp.m23551d(left);
        }
        Animatable animatable3 = this.offsetAnimatable;
        if (animatable3 != null) {
            left = ((C1840Dp) animatable3.m3192m()).getValue();
        }
        Animatable animatable4 = this.widthAnimatable;
        if (animatable4 != null) {
            contentWidth = ((C1840Dp) animatable4.m3192m()).getValue();
        }
        final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, measureScope.mo4391b1(contentWidth), measureScope.mo4391b1(contentWidth), 0, 0, 12, null));
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabIndicatorOffsetNode$measure$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12998b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, measureScope.mo4391b1(left), 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12998b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: r2 */
    public final void m12994r2(boolean z2) {
        this.followContentSize = z2;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m12995s2(int i3) {
        this.selectedTabIndex = i3;
    }

    /* JADX INFO: renamed from: t2 */
    public final void m12996t2(State state) {
        this.tabPositionsState = state;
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
