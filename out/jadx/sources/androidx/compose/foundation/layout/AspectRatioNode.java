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
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\u00020\n*\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\n*\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ \u0010\u0011\u001a\u00020\n*\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ \u0010\u0012\u001a\u00020\n*\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000fJ&\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ#\u0010\"\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010\u001fJ#\u0010#\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, m150671d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "aspectRatio", "", "matchHeightConstraintsFirst", "<init>", "(FZ)V", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/IntSize;", "r2", "(J)J", "enforceConstraints", "w2", "(JZ)J", "u2", "A2", "y2", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "v", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "y", "width", "I", "D", TtmlNode.TAG_P, "F", "getAspectRatio", "()F", "s2", "(F)V", CampaignEx.JSON_KEY_AD_Q, "Z", "getMatchHeightConstraintsFirst", "()Z", "t2", "(Z)V", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private float aspectRatio;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean matchHeightConstraintsFirst;

    public AspectRatioNode(float f3, boolean z2) {
        this.aspectRatio = f3;
        this.matchHeightConstraintsFirst = z2;
    }

    /* JADX INFO: renamed from: A2 */
    private final long m5053A2(long j3, boolean z2) {
        int iM23520n = Constraints.m23520n(j3);
        int iRound = Math.round(iM23520n / this.aspectRatio);
        if (iRound > 0) {
            long jM23642a = IntSizeKt.m23642a(iM23520n, iRound);
            if (!z2 || ConstraintsKt.m23542m(j3, jM23642a)) {
                return jM23642a;
            }
        }
        return IntSize.INSTANCE.m23641a();
    }

    /* JADX INFO: renamed from: B2 */
    static /* synthetic */ long m5054B2(AspectRatioNode aspectRatioNode, long j3, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return aspectRatioNode.m5053A2(j3, z2);
    }

    /* JADX INFO: renamed from: r2 */
    private final long m5055r2(long j3) {
        if (this.matchHeightConstraintsFirst) {
            long jM5057v2 = m5057v2(this, j3, false, 1, null);
            IntSize.Companion companion = IntSize.INSTANCE;
            if (!IntSize.m23635e(jM5057v2, companion.m23641a())) {
                return jM5057v2;
            }
            long jM5059x2 = m5059x2(this, j3, false, 1, null);
            if (!IntSize.m23635e(jM5059x2, companion.m23641a())) {
                return jM5059x2;
            }
            long jM5061z2 = m5061z2(this, j3, false, 1, null);
            if (!IntSize.m23635e(jM5061z2, companion.m23641a())) {
                return jM5061z2;
            }
            long jM5054B2 = m5054B2(this, j3, false, 1, null);
            if (!IntSize.m23635e(jM5054B2, companion.m23641a())) {
                return jM5054B2;
            }
            long jM5056u2 = m5056u2(j3, false);
            if (!IntSize.m23635e(jM5056u2, companion.m23641a())) {
                return jM5056u2;
            }
            long jM5058w2 = m5058w2(j3, false);
            if (!IntSize.m23635e(jM5058w2, companion.m23641a())) {
                return jM5058w2;
            }
            long jM5060y2 = m5060y2(j3, false);
            if (!IntSize.m23635e(jM5060y2, companion.m23641a())) {
                return jM5060y2;
            }
            long jM5053A2 = m5053A2(j3, false);
            if (!IntSize.m23635e(jM5053A2, companion.m23641a())) {
                return jM5053A2;
            }
        } else {
            long jM5059x3 = m5059x2(this, j3, false, 1, null);
            IntSize.Companion companion2 = IntSize.INSTANCE;
            if (!IntSize.m23635e(jM5059x3, companion2.m23641a())) {
                return jM5059x3;
            }
            long jM5057v3 = m5057v2(this, j3, false, 1, null);
            if (!IntSize.m23635e(jM5057v3, companion2.m23641a())) {
                return jM5057v3;
            }
            long jM5054B3 = m5054B2(this, j3, false, 1, null);
            if (!IntSize.m23635e(jM5054B3, companion2.m23641a())) {
                return jM5054B3;
            }
            long jM5061z3 = m5061z2(this, j3, false, 1, null);
            if (!IntSize.m23635e(jM5061z3, companion2.m23641a())) {
                return jM5061z3;
            }
            long jM5058w3 = m5058w2(j3, false);
            if (!IntSize.m23635e(jM5058w3, companion2.m23641a())) {
                return jM5058w3;
            }
            long jM5056u3 = m5056u2(j3, false);
            if (!IntSize.m23635e(jM5056u3, companion2.m23641a())) {
                return jM5056u3;
            }
            long jM5053A3 = m5053A2(j3, false);
            if (!IntSize.m23635e(jM5053A3, companion2.m23641a())) {
                return jM5053A3;
            }
            long jM5060y3 = m5060y2(j3, false);
            if (!IntSize.m23635e(jM5060y3, companion2.m23641a())) {
                return jM5060y3;
            }
        }
        return IntSize.INSTANCE.m23641a();
    }

    /* JADX INFO: renamed from: u2 */
    private final long m5056u2(long j3, boolean z2) {
        int iRound;
        int iM23517k = Constraints.m23517k(j3);
        if (iM23517k != Integer.MAX_VALUE && (iRound = Math.round(iM23517k * this.aspectRatio)) > 0) {
            long jM23642a = IntSizeKt.m23642a(iRound, iM23517k);
            if (!z2 || ConstraintsKt.m23542m(j3, jM23642a)) {
                return jM23642a;
            }
        }
        return IntSize.INSTANCE.m23641a();
    }

    /* JADX INFO: renamed from: v2 */
    static /* synthetic */ long m5057v2(AspectRatioNode aspectRatioNode, long j3, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return aspectRatioNode.m5056u2(j3, z2);
    }

    /* JADX INFO: renamed from: w2 */
    private final long m5058w2(long j3, boolean z2) {
        int iRound;
        int iM23518l = Constraints.m23518l(j3);
        if (iM23518l != Integer.MAX_VALUE && (iRound = Math.round(iM23518l / this.aspectRatio)) > 0) {
            long jM23642a = IntSizeKt.m23642a(iM23518l, iRound);
            if (!z2 || ConstraintsKt.m23542m(j3, jM23642a)) {
                return jM23642a;
            }
        }
        return IntSize.INSTANCE.m23641a();
    }

    /* JADX INFO: renamed from: x2 */
    static /* synthetic */ long m5059x2(AspectRatioNode aspectRatioNode, long j3, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return aspectRatioNode.m5058w2(j3, z2);
    }

    /* JADX INFO: renamed from: y2 */
    private final long m5060y2(long j3, boolean z2) {
        int iM23519m = Constraints.m23519m(j3);
        int iRound = Math.round(iM23519m * this.aspectRatio);
        if (iRound > 0) {
            long jM23642a = IntSizeKt.m23642a(iRound, iM23519m);
            if (!z2 || ConstraintsKt.m23542m(j3, jM23642a)) {
                return jM23642a;
            }
        }
        return IntSize.INSTANCE.m23641a();
    }

    /* JADX INFO: renamed from: z2 */
    static /* synthetic */ long m5061z2(AspectRatioNode aspectRatioNode, long j3, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return aspectRatioNode.m5060y2(j3, z2);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return i3 != Integer.MAX_VALUE ? Math.round(i3 / this.aspectRatio) : intrinsicMeasurable.mo19633I(i3);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return i3 != Integer.MAX_VALUE ? Math.round(i3 / this.aspectRatio) : intrinsicMeasurable.mo19634W(i3);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        long jM5055r2 = m5055r2(j3);
        if (!IntSize.m23635e(jM5055r2, IntSize.INSTANCE.m23641a())) {
            j3 = Constraints.INSTANCE.m23527c(IntSize.m23637g(jM5055r2), IntSize.m23636f(jM5055r2));
        }
        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioNode$measure$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5064b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5064b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: s2 */
    public final void m5062s2(float f3) {
        this.aspectRatio = f3;
    }

    /* JADX INFO: renamed from: t2 */
    public final void m5063t2(boolean z2) {
        this.matchHeightConstraintsFirst = z2;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return i3 != Integer.MAX_VALUE ? Math.round(i3 * this.aspectRatio) : intrinsicMeasurable.mo19635a0(i3);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return i3 != Integer.MAX_VALUE ? Math.round(i3 * this.aspectRatio) : intrinsicMeasurable.mo19636c0(i3);
    }
}
