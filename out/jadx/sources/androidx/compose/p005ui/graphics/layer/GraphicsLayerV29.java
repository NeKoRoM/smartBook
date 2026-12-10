package androidx.compose.p005ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.AbstractC0611f;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidCanvas;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.CanvasHolder;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.RenderEffect;
import androidx.compose.p005ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0010\u001a\u00020\n*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J*\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J@\u0010,\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\n0(¢\u0006\u0002\b*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b\u0019\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010\u001b\u001a\u00020@8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bA\u00106R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR*\u0010S\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\b9\u0010RR0\u0010[\u001a\u00020T2\u0006\u0010M\u001a\u00020T8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR.\u0010c\u001a\u0004\u0018\u00010\\2\b\u0010M\u001a\u0004\u0018\u00010\\8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR0\u0010i\u001a\u00020d2\u0006\u0010M\u001a\u00020d8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\be\u00106\u001a\u0004\bf\u00108\"\u0004\bg\u0010hR*\u0010j\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010O\u001a\u0004\b6\u0010Q\"\u0004\bI\u0010RR*\u0010l\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010O\u001a\u0004\bk\u0010Q\"\u0004\bU\u0010RR*\u0010n\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010O\u001a\u0004\bm\u0010Q\"\u0004\b]\u0010RR*\u0010p\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010O\u001a\u0004\bo\u0010Q\"\u0004\b;\u0010RR*\u0010s\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010O\u001a\u0004\b\u0018\u0010Q\"\u0004\br\u0010RR0\u0010w\u001a\u00020t2\u0006\u0010M\u001a\u00020t8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bu\u00106\u001a\u0004\bV\u00108\"\u0004\bv\u0010hR0\u0010{\u001a\u00020t2\u0006\u0010M\u001a\u00020t8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bx\u00106\u001a\u0004\by\u00108\"\u0004\bz\u0010hR*\u0010}\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010O\u001a\u0004\b|\u0010Q\"\u0004\bA\u0010RR*\u0010\u007f\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010O\u001a\u0004\b~\u0010Q\"\u0004\bC\u0010RR+\u0010\u0080\u0001\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010O\u001a\u0004\bO\u0010Q\"\u0004\bF\u0010RR+\u0010\u0081\u0001\u001a\u00020L2\u0006\u0010M\u001a\u00020L8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010O\u001a\u0004\bq\u0010Q\"\u0004\b=\u0010RR,\u0010\u0083\u0001\u001a\u00020\u00132\u0006\u0010M\u001a\u00020\u00138\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b\u0019\u0010J\u001a\u0004\b5\u0010\u0015\"\u0005\bu\u0010\u0082\u0001R\u0017\u0010\u0084\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010JR\u0017\u0010\u0085\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010JR4\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0086\u00012\t\u0010M\u001a\u0005\u0018\u00010\u0086\u00018\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b,\u0010\u0087\u0001\u001a\u0005\bx\u0010\u0088\u0001\"\u0005\bN\u0010\u0089\u0001R3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020\u000e8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010V\u001a\u0005\b\u008b\u0001\u0010X\"\u0005\b\u008c\u0001\u0010ZR&\u0010\u008d\u0001\u001a\u00020\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0004\b\u001c\u0010J\u001a\u0005\b\u008d\u0001\u0010\u0015\"\u0006\b\u008e\u0001\u0010\u0082\u0001R\u0015\u0010\u008f\u0001\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0090\u0001"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayerV29;", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "", "ownerId", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "canvasDrawScope", "<init>", "(JLandroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "", "P", "()V", "Landroid/graphics/RenderNode;", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "compositingStrategy", "Q", "(Landroid/graphics/RenderNode;I)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "R", "()Z", "S", "", "x", "y", "Landroidx/compose/ui/unit/IntSize;", "size", "D", "(IIJ)V", "Landroid/graphics/Outline;", "outline", C13832nb.f102296q, "(Landroid/graphics/Outline;)V", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "block", "B", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroid/graphics/Matrix;", "w", "()Landroid/graphics/Matrix;", TtmlNode.TAG_P, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getOwnerId", "()J", "c", "Landroidx/compose/ui/graphics/CanvasHolder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "e", "Landroid/graphics/RenderNode;", "renderNode", "Landroidx/compose/ui/geometry/Size;", "f", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "layerPaint", "h", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "", "value", "j", "F", "a", "()F", "(F)V", "alpha", "Landroidx/compose/ui/graphics/BlendMode;", CampaignEx.JSON_KEY_AD_K, "I", CampaignEx.JSON_KEY_AD_Q, "()I", "setBlendMode-s9anfk8", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/ColorFilter;", "l", "Landroidx/compose/ui/graphics/ColorFilter;", "o", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "colorFilter", "Landroidx/compose/ui/geometry/Offset;", "m", "getPivotOffset-F1C5BW0", "M", "(J)V", "pivotOffset", "scaleX", "N", "scaleY", "A", "translationX", "z", "translationY", "r", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "s", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ambientShadowColor", "t", "v", "H", "spotShadowColor", "L", "rotationX", "E", "rotationY", "rotationZ", "cameraDistance", "(Z)V", "clip", "clipToBounds", "clipToOutline", "Landroidx/compose/ui/graphics/RenderEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "()Landroidx/compose/ui/graphics/RenderEffect;", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "C", "O", "isInvalidated", "K", "hasDisplayList", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GraphicsLayerV29 implements GraphicsLayerImpl {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean clipToOutline;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private RenderEffect renderEffect;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int compositingStrategy;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long ownerId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CanvasHolder canvasHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CanvasDrawScope canvasDrawScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final RenderNode renderNode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Paint layerPaint;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Matrix matrix;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean outlineIsProvided;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int blendMode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private ColorFilter colorFilter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long spotShadowColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private float cameraDistance;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean clipToBounds;

    public GraphicsLayerV29(long j3, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope) {
        this.ownerId = j3;
        this.canvasHolder = canvasHolder;
        this.canvasDrawScope = canvasDrawScope;
        RenderNode renderNodeM4410a = AbstractC0611f.m4410a("graphicsLayer");
        this.renderNode = renderNodeM4410a;
        this.size = Size.INSTANCE.m17543b();
        renderNodeM4410a.setClipToBounds(false);
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        m18652Q(renderNodeM4410a, companion.m18539a());
        this.alpha = 1.0f;
        this.blendMode = BlendMode.INSTANCE.m17755B();
        this.pivotOffset = Offset.INSTANCE.m17473b();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        Color.Companion companion2 = Color.INSTANCE;
        this.ambientShadowColor = companion2.m17837a();
        this.spotShadowColor = companion2.m17837a();
        this.cameraDistance = 8.0f;
        this.compositingStrategy = companion.m18539a();
        this.isInvalidated = true;
    }

    public /* synthetic */ GraphicsLayerV29(long j3, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, (i3 & 2) != 0 ? new CanvasHolder() : canvasHolder, (i3 & 4) != 0 ? new CanvasDrawScope() : canvasDrawScope);
    }

    /* JADX INFO: renamed from: P */
    private final void m18651P() {
        boolean z2 = false;
        boolean z3 = getClip() && !this.outlineIsProvided;
        if (getClip() && this.outlineIsProvided) {
            z2 = true;
        }
        if (z3 != this.clipToBounds) {
            this.clipToBounds = z3;
            this.renderNode.setClipToBounds(z3);
        }
        if (z2 != this.clipToOutline) {
            this.clipToOutline = z2;
            this.renderNode.setClipToOutline(z2);
        }
    }

    /* JADX INFO: renamed from: Q */
    private final void m18652Q(RenderNode renderNode, int i3) {
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        if (CompositingStrategy.m18535f(i3, companion.m18541c())) {
            renderNode.setUseCompositingLayer(true, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        } else if (CompositingStrategy.m18535f(i3, companion.m18540b())) {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* JADX INFO: renamed from: R */
    private final boolean m18653R() {
        return CompositingStrategy.m18535f(getCompositingStrategy(), CompositingStrategy.INSTANCE.m18541c()) || m18654S() || getRenderEffect() != null;
    }

    /* JADX INFO: renamed from: S */
    private final boolean m18654S() {
        return (BlendMode.m17724F(getBlendMode(), BlendMode.INSTANCE.m17755B()) && getColorFilter() == null) ? false : true;
    }

    /* JADX INFO: renamed from: T */
    private final void m18655T() {
        if (m18653R()) {
            m18652Q(this.renderNode, CompositingStrategy.INSTANCE.m18541c());
        } else {
            m18652Q(this.renderNode, getCompositingStrategy());
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: A, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: B */
    public void mo18601B(Density density, LayoutDirection layoutDirection, GraphicsLayer layer, Function1 block) {
        RecordingCanvas recordingCanvasBeginRecording = this.renderNode.beginRecording();
        try {
            CanvasHolder canvasHolder = this.canvasHolder;
            Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
            canvasHolder.getAndroidCanvas().m17576z(recordingCanvasBeginRecording);
            AndroidCanvas androidCanvas = canvasHolder.getAndroidCanvas();
            DrawContext drawContext = this.canvasDrawScope.getDrawContext();
            drawContext.mo18440c(density);
            drawContext.mo18438a(layoutDirection);
            drawContext.mo18445h(layer);
            drawContext.mo18443f(this.size);
            drawContext.mo18446i(androidCanvas);
            block.invoke(this.canvasDrawScope);
            canvasHolder.getAndroidCanvas().m17576z(internalCanvas);
            this.renderNode.endRecording();
            mo18610K(false);
        } catch (Throwable th) {
            this.renderNode.endRecording();
            throw th;
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: C, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: D */
    public void mo18603D(int x2, int y2, long size) {
        this.renderNode.setPosition(x2, y2, IntSize.m23637g(size) + x2, IntSize.m23636f(size) + y2);
        this.size = IntSizeKt.m23646e(size);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: E, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: F, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: G */
    public void mo18606G(long j3) {
        this.ambientShadowColor = j3;
        this.renderNode.setAmbientShadowColor(ColorKt.m17856j(j3));
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: H */
    public void mo18607H(long j3) {
        this.spotShadowColor = j3;
        this.renderNode.setSpotShadowColor(ColorKt.m17856j(j3));
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: I, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: J, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: K */
    public void mo18610K(boolean z2) {
        this.isInvalidated = z2;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: L, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: M */
    public void mo18612M(long j3) {
        this.pivotOffset = j3;
        if (OffsetKt.m17478d(j3)) {
            this.renderNode.resetPivot();
        } else {
            this.renderNode.setPivotX(Offset.m17462m(j3));
            this.renderNode.setPivotY(Offset.m17463n(j3));
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: N, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: O */
    public void mo18614O(int i3) {
        this.compositingStrategy = i3;
        m18655T();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: c */
    public void mo18617c(float f3) {
        this.alpha = f3;
        this.renderNode.setAlpha(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: d */
    public void mo18618d(float f3) {
        this.translationY = f3;
        this.renderNode.setTranslationY(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: e */
    public void mo18619e(float f3) {
        this.cameraDistance = f3;
        this.renderNode.setCameraDistance(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: f */
    public void mo18620f(float f3) {
        this.rotationX = f3;
        this.renderNode.setRotationX(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: g */
    public void mo18621g(float f3) {
        this.rotationY = f3;
        this.renderNode.setRotationY(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: h */
    public void mo18622h(float f3) {
        this.rotationZ = f3;
        this.renderNode.setRotationZ(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: i */
    public void mo18623i(float f3) {
        this.scaleX = f3;
        this.renderNode.setScaleX(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: j */
    public void mo18624j(RenderEffect renderEffect) {
        this.renderEffect = renderEffect;
        if (Build.VERSION.SDK_INT >= 31) {
            RenderNodeVerificationHelper.f27050a.m18674a(this.renderNode, renderEffect);
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: k */
    public void mo18625k(float f3) {
        this.scaleY = f3;
        this.renderNode.setScaleY(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: l */
    public void mo18626l(float f3) {
        this.translationX = f3;
        this.renderNode.setTranslationX(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: m */
    public boolean mo18627m() {
        return this.renderNode.hasDisplayList();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: n */
    public void mo18628n(Outline outline) {
        this.renderNode.setOutline(outline);
        this.outlineIsProvided = outline != null;
        m18651P();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: o, reason: from getter */
    public ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: p */
    public void mo18630p() {
        this.renderNode.discardDisplayList();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: q, reason: from getter */
    public int getBlendMode() {
        return this.blendMode;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: r, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: s */
    public void mo18633s(boolean z2) {
        this.clip = z2;
        m18651P();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: t, reason: from getter */
    public RenderEffect getRenderEffect() {
        return this.renderEffect;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: u */
    public void mo18635u(float f3) {
        this.shadowElevation = f3;
        this.renderNode.setElevation(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: v, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: w */
    public Matrix mo18637w() {
        Matrix matrix = this.matrix;
        if (matrix == null) {
            matrix = new Matrix();
            this.matrix = matrix;
        }
        this.renderNode.getMatrix(matrix);
        return matrix;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: x, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: y */
    public void mo18639y(androidx.compose.p005ui.graphics.Canvas canvas) {
        AndroidCanvas_androidKt.m17580d(canvas).drawRenderNode(this.renderNode);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: z, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }
}
