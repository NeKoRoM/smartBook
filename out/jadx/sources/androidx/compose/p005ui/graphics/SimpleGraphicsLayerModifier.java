package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.node.NodeKind;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010&\u001a\u00020%*\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010,\u001a\u0004\b8\u0010.\"\u0004\b9\u00100R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010,\u001a\u0004\b;\u0010.\"\u0004\b<\u00100R\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010,\u001a\u0004\b>\u0010.\"\u0004\b=\u00100R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010,\u001a\u0004\b@\u0010.\"\u0004\bA\u00100R\"\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010.\"\u0004\bD\u00100R\"\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010,\u001a\u0004\b,\u0010.\"\u0004\bF\u00100R\"\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010,\u001a\u0004\b4\u0010.\"\u0004\bH\u00100R(\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b;\u0010-\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\b7\u0010VR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b]\u0010-\u001a\u0004\b^\u0010J\"\u0004\b_\u0010LR(\u0010\u0018\u001a\u00020\u00168\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\b`\u0010J\"\u0004\ba\u0010LR(\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b,\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR'\u0010k\u001a\u0013\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020\u001d0g¢\u0006\u0002\bi8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010jR\u0014\u0010m\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010U\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006n"}, m150671d2 = {"Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/TransformOrigin;", "transformOrigin", "Landroidx/compose/ui/graphics/Shape;", "shape", "", "clip", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/CompositingStrategy;", "compositingStrategy", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "A2", "()V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "", "toString", "()Ljava/lang/String;", TtmlNode.TAG_P, "F", "J", "()F", "i", "(F)V", CampaignEx.JSON_KEY_AD_Q, "N", CampaignEx.JSON_KEY_AD_K, "r", "s2", "c", "s", "A", "l", "t", "z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "u", "x2", "v", "L", "f", "w", "E", "g", "x", "h", "y", "e", "a1", "()J", "d0", "(J)V", "Landroidx/compose/ui/graphics/Shape;", "y2", "()Landroidx/compose/ui/graphics/Shape;", "B0", "(Landroidx/compose/ui/graphics/Shape;)V", "B", "Z", "u2", "()Z", "(Z)V", "C", "Landroidx/compose/ui/graphics/RenderEffect;", "w2", "()Landroidx/compose/ui/graphics/RenderEffect;", "j", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "D", "t2", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "z2", "H", "I", "v2", "()I", "o", "(I)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "layerBlock", "W1", "shouldAutoInvalidate", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class SimpleGraphicsLayerModifier extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private Shape shape;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private boolean clip;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private RenderEffect renderEffect;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    private long spotShadowColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    private int compositingStrategy;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private Function1 layerBlock;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private float scaleX;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private float scaleY;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private float translationX;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private float translationY;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private float shadowElevation;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private float rotationX;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private float rotationY;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    private float rotationZ;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    private float cameraDistance;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    private long transformOrigin;

    private SimpleGraphicsLayerModifier(float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, long j3, Shape shape, boolean z2, RenderEffect renderEffect, long j4, long j5, int i3) {
        this.scaleX = f3;
        this.scaleY = f4;
        this.alpha = f5;
        this.translationX = f6;
        this.translationY = f7;
        this.shadowElevation = f8;
        this.rotationX = f9;
        this.rotationY = f10;
        this.rotationZ = f11;
        this.cameraDistance = f12;
        this.transformOrigin = j3;
        this.shape = shape;
        this.clip = z2;
        this.renderEffect = renderEffect;
        this.ambientShadowColor = j4;
        this.spotShadowColor = j5;
        this.compositingStrategy = i3;
        this.layerBlock = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m18157b(GraphicsLayerScope graphicsLayerScope) {
                graphicsLayerScope.mo17931i(this.f26707g.getScaleX());
                graphicsLayerScope.mo17933k(this.f26707g.getScaleY());
                graphicsLayerScope.mo17924c(this.f26707g.getAlpha());
                graphicsLayerScope.mo17934l(this.f26707g.getTranslationX());
                graphicsLayerScope.mo17925d(this.f26707g.getTranslationY());
                graphicsLayerScope.mo17938u(this.f26707g.getShadowElevation());
                graphicsLayerScope.mo17928f(this.f26707g.getRotationX());
                graphicsLayerScope.mo17929g(this.f26707g.getRotationY());
                graphicsLayerScope.mo17930h(this.f26707g.getRotationZ());
                graphicsLayerScope.mo17927e(this.f26707g.getCameraDistance());
                graphicsLayerScope.mo17926d0(this.f26707g.getTransformOrigin());
                graphicsLayerScope.mo17914B0(this.f26707g.getShape());
                graphicsLayerScope.mo17937s(this.f26707g.getClip());
                graphicsLayerScope.mo17932j(this.f26707g.getRenderEffect());
                graphicsLayerScope.mo17917G(this.f26707g.getAmbientShadowColor());
                graphicsLayerScope.mo17918H(this.f26707g.getSpotShadowColor());
                graphicsLayerScope.mo17935o(this.f26707g.getCompositingStrategy());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m18157b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        };
    }

    public /* synthetic */ SimpleGraphicsLayerModifier(float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, long j3, Shape shape, boolean z2, RenderEffect renderEffect, long j4, long j5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, j3, shape, z2, renderEffect, j4, j5, i3);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final float getTranslationX() {
        return this.translationX;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m18123A2() {
        NodeCoordinator wrapped = DelegatableNodeKt.m19991h(this, NodeKind.m20631a(2)).getWrapped();
        if (wrapped != null) {
            wrapped.m20607h3(this.layerBlock, true);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m18124B0(Shape shape) {
        this.shape = shape;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public /* synthetic */ int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20097a(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final float getRotationY() {
        return this.rotationY;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final float getRotationZ() {
        return this.rotationZ;
    }

    /* JADX INFO: renamed from: G */
    public final void m18127G(long j3) {
        this.ambientShadowColor = j3;
    }

    /* JADX INFO: renamed from: H */
    public final void m18128H(long j3) {
        this.spotShadowColor = j3;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public /* synthetic */ int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20099c(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final float getScaleX() {
        return this.scaleX;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final float getRotationX() {
        return this.rotationX;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final float getScaleY() {
        return this.scaleY;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final long getTransformOrigin() {
        return this.transformOrigin;
    }

    /* JADX INFO: renamed from: c */
    public final void m18133c(float f3) {
        this.alpha = f3;
    }

    /* JADX INFO: renamed from: d */
    public final void m18134d(float f3) {
        this.translationY = f3;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m18135d0(long j3) {
        this.transformOrigin = j3;
    }

    /* JADX INFO: renamed from: e */
    public final void m18136e(float f3) {
        this.cameraDistance = f3;
    }

    /* JADX INFO: renamed from: f */
    public final void m18137f(float f3) {
        this.rotationX = f3;
    }

    /* JADX INFO: renamed from: g */
    public final void m18138g(float f3) {
        this.rotationY = f3;
    }

    /* JADX INFO: renamed from: h */
    public final void m18139h(float f3) {
        this.rotationZ = f3;
    }

    /* JADX INFO: renamed from: i */
    public final void m18140i(float f3) {
        this.scaleX = f3;
    }

    /* JADX INFO: renamed from: j */
    public final void m18141j(RenderEffect renderEffect) {
        this.renderEffect = renderEffect;
    }

    /* JADX INFO: renamed from: k */
    public final void m18142k(float f3) {
        this.scaleY = f3;
    }

    /* JADX INFO: renamed from: l */
    public final void m18143l(float f3) {
        this.translationX = f3;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m18158b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19805w(placementScope, placeableMo19637f0, 0, 0, 0.0f, this.layerBlock, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m18158b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m18144o(int i3) {
        this.compositingStrategy = i3;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final float getCameraDistance() {
        return this.cameraDistance;
    }

    /* JADX INFO: renamed from: s */
    public final void m18146s(boolean z2) {
        this.clip = z2;
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    public String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", alpha = " + this.alpha + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", shadowElevation=" + this.shadowElevation + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", rotationZ=" + this.rotationZ + ", cameraDistance=" + this.cameraDistance + ", transformOrigin=" + ((Object) TransformOrigin.m18216i(this.transformOrigin)) + ", shape=" + this.shape + ", clip=" + this.clip + ", renderEffect=" + this.renderEffect + ", ambientShadowColor=" + ((Object) Color.m17835u(this.ambientShadowColor)) + ", spotShadowColor=" + ((Object) Color.m17835u(this.spotShadowColor)) + ", compositingStrategy=" + ((Object) CompositingStrategy.m17881h(this.compositingStrategy)) + ')';
    }

    /* JADX INFO: renamed from: u */
    public final void m18149u(float f3) {
        this.shadowElevation = f3;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public /* synthetic */ int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20100d(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final RenderEffect getRenderEffect() {
        return this.renderEffect;
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public final float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public /* synthetic */ int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return LayoutModifierNode.CC.m20098b(this, intrinsicMeasureScope, intrinsicMeasurable, i3);
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final Shape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final float getTranslationY() {
        return this.translationY;
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public final long getSpotShadowColor() {
        return this.spotShadowColor;
    }
}
