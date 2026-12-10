package androidx.compose.animation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.p005ui.modifier.AbstractC1633a;
import androidx.compose.p005ui.modifier.ModifierLocal;
import androidx.compose.p005ui.modifier.ModifierLocalMap;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNode;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00019BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R6\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00104\u001a\b\u0018\u000102R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00103R\u0013\u00108\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, m150671d2 = {"Landroidx/compose/animation/RenderInTransitionOverlayNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "sharedScope", "Lkotlin/Function0;", "", "renderInOverlay", "", "zIndexInOverlay", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Path;", "clipInOverlay", "<init>", "(Landroidx/compose/animation/SharedTransitionScopeImpl;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "b2", "()V", "c2", TtmlNode.TAG_P, "Landroidx/compose/animation/SharedTransitionScopeImpl;", "u2", "()Landroidx/compose/animation/SharedTransitionScopeImpl;", "y2", "(Landroidx/compose/animation/SharedTransitionScopeImpl;)V", CampaignEx.JSON_KEY_AD_Q, "Lkotlin/jvm/functions/Function0;", "t2", "()Lkotlin/jvm/functions/Function0;", "x2", "(Lkotlin/jvm/functions/Function0;)V", "r", "Lkotlin/jvm/functions/Function2;", "r2", "()Lkotlin/jvm/functions/Function2;", "w2", "(Lkotlin/jvm/functions/Function2;)V", "<set-?>", "s", "Landroidx/compose/runtime/MutableFloatState;", "v2", "()F", "z2", "(F)V", "Landroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer;", "Landroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer;", "layerWithRenderer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "s2", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "LayerWithRenderer", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RenderInTransitionOverlayNode extends Modifier.Node implements DrawModifierNode, ModifierLocalModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private SharedTransitionScopeImpl sharedScope;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Function0 renderInOverlay;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Function2 clipInOverlay;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final MutableFloatState zIndexInOverlay;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private LayerWithRenderer layerWithRenderer;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer;", "Landroidx/compose/animation/LayerRenderer;", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "<init>", "(Landroidx/compose/animation/RenderInTransitionOverlayNode;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawScope", "", "e", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "", "a", "()F", "zIndex", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class LayerWithRenderer implements LayerRenderer {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final GraphicsLayer layer;

        public LayerWithRenderer(GraphicsLayer graphicsLayer) {
            this.layer = graphicsLayer;
        }

        @Override // androidx.compose.animation.LayerRenderer
        /* JADX INFO: renamed from: a */
        public float mo2953a() {
            return RenderInTransitionOverlayNode.this.m2972v2();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final GraphicsLayer getLayer() {
            return this.layer;
        }

        @Override // androidx.compose.animation.LayerRenderer
        /* JADX INFO: renamed from: e */
        public void mo2954e(DrawScope drawScope) {
            if (((Boolean) RenderInTransitionOverlayNode.this.getRenderInOverlay().invoke()).booleanValue()) {
                RenderInTransitionOverlayNode renderInTransitionOverlayNode = RenderInTransitionOverlayNode.this;
                long jMo19645K = renderInTransitionOverlayNode.getSharedScope().m3094g().mo19645K(DelegatableNodeKt.m19994k(renderInTransitionOverlayNode), Offset.INSTANCE.m17474c());
                float fM17462m = Offset.m17462m(jMo19645K);
                float fM17463n = Offset.m17463n(jMo19645K);
                Path path = (Path) renderInTransitionOverlayNode.getClipInOverlay().invoke(drawScope.getLayoutDirection(), DelegatableNodeKt.m19992i(renderInTransitionOverlayNode));
                if (path == null) {
                    drawScope.getDrawContext().getTransform().mo18450b(fM17462m, fM17463n);
                    try {
                        GraphicsLayerKt.m18643a(drawScope, this.layer);
                        return;
                    } finally {
                        drawScope.getDrawContext().getTransform().mo18450b(-fM17462m, -fM17463n);
                    }
                }
                int iM17814b = ClipOp.INSTANCE.m17814b();
                DrawContext drawContext = drawScope.getDrawContext();
                long jMo18439b = drawContext.mo18439b();
                drawContext.mo18442e().mo17556e();
                try {
                    drawContext.getTransform().mo18452d(path, iM17814b);
                    drawScope.getDrawContext().getTransform().mo18450b(fM17462m, fM17463n);
                    try {
                        GraphicsLayerKt.m18643a(drawScope, this.layer);
                        drawScope.getDrawContext().getTransform().mo18450b(-fM17462m, -fM17463n);
                        drawContext.mo18442e().mo17567p();
                        drawContext.mo18443f(jMo18439b);
                    } catch (Throwable th) {
                        drawScope.getDrawContext().getTransform().mo18450b(-fM17462m, -fM17463n);
                        throw th;
                    }
                } catch (Throwable th2) {
                    drawContext.mo18442e().mo17567p();
                    drawContext.mo18443f(jMo18439b);
                    throw th2;
                }
            }
        }
    }

    public RenderInTransitionOverlayNode(SharedTransitionScopeImpl sharedTransitionScopeImpl, Function0 function0, float f3, Function2 function2) {
        this.sharedScope = sharedTransitionScopeImpl;
        this.renderInOverlay = function0;
        this.clipInOverlay = function2;
        this.zIndexInOverlay = PrimitiveSnapshotStateKt.m15370a(f3);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: Z */
    public /* synthetic */ ModifierLocalMap getProvidedValues() {
        return AbstractC1633a.m19901b(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        LayerWithRenderer layerWithRenderer = new LayerWithRenderer(DelegatableNodeKt.m19993j(this).mo17168a());
        this.sharedScope.m3095h(layerWithRenderer);
        this.layerWithRenderer = layerWithRenderer;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        LayerWithRenderer layerWithRenderer = this.layerWithRenderer;
        if (layerWithRenderer != null) {
            this.sharedScope.m3096i(layerWithRenderer);
            DelegatableNodeKt.m19993j(this).mo17169b(layerWithRenderer.getLayer());
        }
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode, androidx.compose.p005ui.modifier.ModifierLocalReadScope
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object mo2966p(ModifierLocal modifierLocal) {
        return AbstractC1633a.m19900a(this, modifierLocal);
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public final Function2 getClipInOverlay() {
        return this.clipInOverlay;
    }

    /* JADX INFO: renamed from: s2 */
    public final GraphicsLayer m2968s2() {
        LayerWithRenderer layerWithRenderer = this.layerWithRenderer;
        if (layerWithRenderer != null) {
            return layerWithRenderer.getLayer();
        }
        return null;
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(final ContentDrawScope contentDrawScope) {
        GraphicsLayer graphicsLayerM2968s2 = m2968s2();
        if (graphicsLayerM2968s2 == null) {
            throw new IllegalArgumentException("Error: layer never initialized");
        }
        DrawScope.CC.m18476r(contentDrawScope, graphicsLayerM2968s2, 0L, new Function1<DrawScope, Unit>() { // from class: androidx.compose.animation.RenderInTransitionOverlayNode$draw$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m2979b(DrawScope drawScope) {
                contentDrawScope.mo18457J0();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m2979b((DrawScope) obj);
                return Unit.f175455a;
            }
        }, 1, null);
        if (((Boolean) this.renderInOverlay.invoke()).booleanValue()) {
            return;
        }
        GraphicsLayerKt.m18643a(contentDrawScope, graphicsLayerM2968s2);
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final Function0 getRenderInOverlay() {
        return this.renderInOverlay;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public final SharedTransitionScopeImpl getSharedScope() {
        return this.sharedScope;
    }

    /* JADX INFO: renamed from: v2 */
    public final float m2972v2() {
        return this.zIndexInOverlay.mo15227c();
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m2974w2(Function2 function2) {
        this.clipInOverlay = function2;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m2975x2(Function0 function0) {
        this.renderInOverlay = function0;
    }

    /* JADX INFO: renamed from: y2 */
    public final void m2976y2(SharedTransitionScopeImpl sharedTransitionScopeImpl) {
        this.sharedScope = sharedTransitionScopeImpl;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m2977z2(float f3) {
        this.zIndexInOverlay.mo15325o(f3);
    }
}
