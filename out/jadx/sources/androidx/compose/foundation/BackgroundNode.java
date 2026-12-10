package androidx.compose.foundation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.OutlineKt;
import androidx.compose.p005ui.graphics.RectangleShapeKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.DrawModifierNodeKt;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u000f*\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, m150671d2 = {"Landroidx/compose/foundation/BackgroundNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/Brush;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/Shape;", "shape", "<init>", "(JLandroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "s2", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "r2", "Landroidx/compose/ui/graphics/Outline;", "t2", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)Landroidx/compose/ui/graphics/Outline;", "t", "Y0", "()V", TtmlNode.TAG_P, "J", "getColor-0d7_KjU", "()J", "w2", "(J)V", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/graphics/Brush;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "v2", "(Landroidx/compose/ui/graphics/Brush;)V", "r", "F", "getAlpha", "()F", "c", "(F)V", "s", "Landroidx/compose/ui/graphics/Shape;", "u2", "()Landroidx/compose/ui/graphics/Shape;", "B0", "(Landroidx/compose/ui/graphics/Shape;)V", "Landroidx/compose/ui/geometry/Size;", "lastSize", "Landroidx/compose/ui/unit/LayoutDirection;", "u", "Landroidx/compose/ui/unit/LayoutDirection;", "lastLayoutDirection", "v", "Landroidx/compose/ui/graphics/Outline;", "lastOutline", "w", "lastShape", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class BackgroundNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private long color;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Brush brush;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Shape shape;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long lastSize;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private LayoutDirection lastLayoutDirection;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Outline lastOutline;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Shape lastShape;

    private BackgroundNode(long j3, Brush brush, float f3, Shape shape) {
        this.color = j3;
        this.brush = brush;
        this.alpha = f3;
        this.shape = shape;
        this.lastSize = Size.INSTANCE.m17542a();
    }

    public /* synthetic */ BackgroundNode(long j3, Brush brush, float f3, Shape shape, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, brush, f3, shape);
    }

    /* JADX INFO: renamed from: r2 */
    private final void m3855r2(ContentDrawScope contentDrawScope) {
        Outline outlineM3857t2 = m3857t2(contentDrawScope);
        if (!Color.m17828n(this.color, Color.INSTANCE.m17842f())) {
            OutlineKt.m18022d(contentDrawScope, outlineM3857t2, this.color, (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.f26874a : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m18477a() : 0);
        }
        Brush brush = this.brush;
        if (brush != null) {
            OutlineKt.m18021c(contentDrawScope, outlineM3857t2, brush, this.alpha, null, null, 0, 56, null);
        }
    }

    /* JADX INFO: renamed from: s2 */
    private final void m3856s2(ContentDrawScope contentDrawScope) {
        if (!Color.m17828n(this.color, Color.INSTANCE.m17842f())) {
            DrawScope.CC.m18473o(contentDrawScope, this.color, 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        Brush brush = this.brush;
        if (brush != null) {
            DrawScope.CC.m18472n(contentDrawScope, brush, 0L, 0L, this.alpha, null, null, 0, 118, null);
        }
    }

    /* JADX INFO: renamed from: t2 */
    private final Outline m3857t2(final ContentDrawScope contentDrawScope) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (Size.m17534f(contentDrawScope.mo18415b(), this.lastSize) && contentDrawScope.getLayoutDirection() == this.lastLayoutDirection && Intrinsics.m151739e(this.lastShape, this.shape)) {
            Outline outline = this.lastOutline;
            Intrinsics.m151741g(outline);
            objectRef.f175969b = outline;
        } else {
            ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.BackgroundNode$getOutline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168110invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168110invoke() {
                    objectRef.f175969b = this.getShape().mo3980a(contentDrawScope.mo18415b(), contentDrawScope.getLayoutDirection(), contentDrawScope);
                }
            });
        }
        this.lastOutline = (Outline) objectRef.f175969b;
        this.lastSize = contentDrawScope.mo18415b();
        this.lastLayoutDirection = contentDrawScope.getLayoutDirection();
        this.lastShape = this.shape;
        Object obj = objectRef.f175969b;
        Intrinsics.m151741g(obj);
        return (Outline) obj;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m3858B0(Shape shape) {
        this.shape = shape;
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        this.lastSize = Size.INSTANCE.m17542a();
        this.lastLayoutDirection = null;
        this.lastOutline = null;
        this.lastShape = null;
        DrawModifierNodeKt.m20034a(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m3860c(float f3) {
        this.alpha = f3;
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        if (this.shape == RectangleShapeKt.m18089a()) {
            m3856s2(contentDrawScope);
        } else {
            m3855r2(contentDrawScope);
        }
        contentDrawScope.mo18457J0();
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public final Shape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: v2 */
    public final void m3862v2(Brush brush) {
        this.brush = brush;
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m3863w2(long j3) {
        this.color = j3;
    }
}
