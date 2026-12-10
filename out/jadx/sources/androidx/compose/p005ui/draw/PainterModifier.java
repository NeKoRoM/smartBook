package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.layout.ScaleFactorKt;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.ui.draw.PainterNode, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b*\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0015J\u0016\u0010\u0019\u001a\u00020\u0006*\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u0006*\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ&\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010'J#\u0010*\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b*\u0010'J#\u0010+\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010'J\u0013\u0010.\u001a\u00020-*\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010<R\u0014\u0010Y\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Z"}, m150671d2 = {"Landroidx/compose/ui/draw/PainterNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/graphics/painter/Painter;", "painter", "", "sizeToIntrinsics", "Landroidx/compose/ui/Alignment;", "alignment", "Landroidx/compose/ui/layout/ContentScale;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/geometry/Size;", "dstSize", "r2", "(J)J", "Landroidx/compose/ui/unit/Constraints;", "constraints", "x2", "w2", "(J)Z", "v2", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "v", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "y", "width", "I", "D", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "", "toString", "()Ljava/lang/String;", TtmlNode.TAG_P, "Landroidx/compose/ui/graphics/painter/Painter;", "s2", "()Landroidx/compose/ui/graphics/painter/Painter;", "B2", "(Landroidx/compose/ui/graphics/painter/Painter;)V", CampaignEx.JSON_KEY_AD_Q, "Z", "t2", "()Z", "C2", "(Z)V", "r", "Landroidx/compose/ui/Alignment;", "getAlignment", "()Landroidx/compose/ui/Alignment;", "y2", "(Landroidx/compose/ui/Alignment;)V", "s", "Landroidx/compose/ui/layout/ContentScale;", "getContentScale", "()Landroidx/compose/ui/layout/ContentScale;", "A2", "(Landroidx/compose/ui/layout/ContentScale;)V", "F", "getAlpha", "()F", "c", "(F)V", "u", "Landroidx/compose/ui/graphics/ColorFilter;", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "z2", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "u2", "useIntrinsicSize", "W1", "shouldAutoInvalidate", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class PainterModifier extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private Painter painter;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private boolean sizeToIntrinsics;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private Alignment alignment;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private ContentScale contentScale;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private float alpha;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private ColorFilter colorFilter;

    public PainterModifier(Painter painter, boolean z2, Alignment alignment, ContentScale contentScale, float f3, ColorFilter colorFilter) {
        this.painter = painter;
        this.sizeToIntrinsics = z2;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f3;
        this.colorFilter = colorFilter;
    }

    /* JADX INFO: renamed from: r2 */
    private final long m17151r2(long dstSize) {
        if (!m17152u2()) {
            return dstSize;
        }
        long jM17544a = SizeKt.m17544a(!m17154w2(this.painter.getIntrinsicSize()) ? Size.m17537i(dstSize) : Size.m17537i(this.painter.getIntrinsicSize()), !m17153v2(this.painter.getIntrinsicSize()) ? Size.m17535g(dstSize) : Size.m17535g(this.painter.getIntrinsicSize()));
        return (Size.m17537i(dstSize) == 0.0f || Size.m17535g(dstSize) == 0.0f) ? Size.INSTANCE.m17543b() : ScaleFactorKt.m19837d(jM17544a, this.contentScale.mo19618a(jM17544a, dstSize));
    }

    /* JADX INFO: renamed from: u2 */
    private final boolean m17152u2() {
        return this.sizeToIntrinsics && this.painter.getIntrinsicSize() != 9205357640488583168L;
    }

    /* JADX INFO: renamed from: v2 */
    private final boolean m17153v2(long j3) {
        if (!Size.m17534f(j3, Size.INSTANCE.m17542a())) {
            float fM17535g = Size.m17535g(j3);
            if (!Float.isInfinite(fM17535g) && !Float.isNaN(fM17535g)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w2 */
    private final boolean m17154w2(long j3) {
        if (!Size.m17534f(j3, Size.INSTANCE.m17542a())) {
            float fM17537i = Size.m17537i(j3);
            if (!Float.isInfinite(fM17537i) && !Float.isNaN(fM17537i)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x2 */
    private final long m17155x2(long constraints) {
        boolean z2 = false;
        boolean z3 = Constraints.m23514h(constraints) && Constraints.m23513g(constraints);
        if (Constraints.m23516j(constraints) && Constraints.m23515i(constraints)) {
            z2 = true;
        }
        if ((!m17152u2() && z3) || z2) {
            return Constraints.m23510d(constraints, Constraints.m23518l(constraints), 0, Constraints.m23517k(constraints), 0, 10, null);
        }
        long intrinsicSize = this.painter.getIntrinsicSize();
        long jM17151r2 = m17151r2(SizeKt.m17544a(ConstraintsKt.m23538i(constraints, m17154w2(intrinsicSize) ? Math.round(Size.m17537i(intrinsicSize)) : Constraints.m23520n(constraints)), ConstraintsKt.m23537h(constraints, m17153v2(intrinsicSize) ? Math.round(Size.m17535g(intrinsicSize)) : Constraints.m23519m(constraints))));
        return Constraints.m23510d(constraints, ConstraintsKt.m23538i(constraints, Math.round(Size.m17537i(jM17151r2))), 0, ConstraintsKt.m23537h(constraints, Math.round(Size.m17535g(jM17151r2))), 0, 10, null);
    }

    /* JADX INFO: renamed from: A2 */
    public final void m17156A2(ContentScale contentScale) {
        this.contentScale = contentScale;
    }

    /* JADX INFO: renamed from: B2 */
    public final void m17157B2(Painter painter) {
        this.painter = painter;
    }

    /* JADX INFO: renamed from: C2 */
    public final void m17158C2(boolean z2) {
        this.sizeToIntrinsics = z2;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        if (!m17152u2()) {
            return intrinsicMeasurable.mo19633I(i3);
        }
        long jM17155x2 = m17155x2(ConstraintsKt.m23531b(0, i3, 0, 0, 13, null));
        return Math.max(Constraints.m23519m(jM17155x2), intrinsicMeasurable.mo19633I(i3));
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        if (!m17152u2()) {
            return intrinsicMeasurable.mo19634W(i3);
        }
        long jM17155x2 = m17155x2(ConstraintsKt.m23531b(0, i3, 0, 0, 13, null));
        return Math.max(Constraints.m23519m(jM17155x2), intrinsicMeasurable.mo19634W(i3));
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m17159c(float f3) {
        this.alpha = f3;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(m17155x2(j3));
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m17164b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m17164b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final Painter getPainter() {
        return this.painter;
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        long intrinsicSize = this.painter.getIntrinsicSize();
        long jM17544a = SizeKt.m17544a(m17154w2(intrinsicSize) ? Size.m17537i(intrinsicSize) : Size.m17537i(contentDrawScope.mo18415b()), m17153v2(intrinsicSize) ? Size.m17535g(intrinsicSize) : Size.m17535g(contentDrawScope.mo18415b()));
        long jM17543b = (Size.m17537i(contentDrawScope.mo18415b()) == 0.0f || Size.m17535g(contentDrawScope.mo18415b()) == 0.0f) ? Size.INSTANCE.m17543b() : ScaleFactorKt.m19837d(jM17544a, this.contentScale.mo19618a(jM17544a, contentDrawScope.mo18415b()));
        long jMo16908a = this.alignment.mo16908a(IntSizeKt.m23642a(Math.round(Size.m17537i(jM17543b)), Math.round(Size.m17535g(jM17543b))), IntSizeKt.m23642a(Math.round(Size.m17537i(contentDrawScope.mo18415b())), Math.round(Size.m17535g(contentDrawScope.mo18415b()))), contentDrawScope.getLayoutDirection());
        float fM23601h = IntOffset.m23601h(jMo16908a);
        float fM23602i = IntOffset.m23602i(jMo16908a);
        contentDrawScope.getDrawContext().getTransform().mo18450b(fM23601h, fM23602i);
        try {
            this.painter.m18754g(contentDrawScope, jM17543b, this.alpha, this.colorFilter);
            contentDrawScope.getDrawContext().getTransform().mo18450b(-fM23601h, -fM23602i);
            contentDrawScope.mo18457J0();
        } catch (Throwable th) {
            contentDrawScope.getDrawContext().getTransform().mo18450b(-fM23601h, -fM23602i);
            throw th;
        }
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    public String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        if (!m17152u2()) {
            return intrinsicMeasurable.mo19635a0(i3);
        }
        long jM17155x2 = m17155x2(ConstraintsKt.m23531b(0, 0, 0, i3, 7, null));
        return Math.max(Constraints.m23520n(jM17155x2), intrinsicMeasurable.mo19635a0(i3));
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        if (!m17152u2()) {
            return intrinsicMeasurable.mo19636c0(i3);
        }
        long jM17155x2 = m17155x2(ConstraintsKt.m23531b(0, 0, 0, i3, 7, null));
        return Math.max(Constraints.m23520n(jM17155x2), intrinsicMeasurable.mo19636c0(i3));
    }

    /* JADX INFO: renamed from: y2 */
    public final void m17162y2(Alignment alignment) {
        this.alignment = alignment;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m17163z2(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
    }
}
