package androidx.compose.p005ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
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
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 d2\u00020\u0001:\u0002\u0093\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010 \u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J@\u00100\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000e0,¢\u0006\u0002\b.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b\u001d\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u0010\u0015J\u000f\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\b9\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bD\u0010;R\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010K\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR0\u0010\r\u001a\u00020\f2\u0006\u0010O\u001a\u00020\f8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0010R0\u0010Y\u001a\u00020U2\u0006\u0010O\u001a\u00020U8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010S\"\u0004\bX\u0010\u0010R.\u0010a\u001a\u0004\u0018\u00010Z2\b\u0010O\u001a\u0004\u0018\u00010Z8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010h\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\b>\u0010gR\u0016\u0010i\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010MR0\u0010n\u001a\u00020j2\u0006\u0010O\u001a\u00020j8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b]\u0010;\u001a\u0004\bk\u0010=\"\u0004\bl\u0010mR*\u0010o\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010d\u001a\u0004\b;\u0010f\"\u0004\bL\u0010gR*\u0010q\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010d\u001a\u0004\bp\u0010f\"\u0004\bV\u0010gR*\u0010t\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010d\u001a\u0004\bs\u0010f\"\u0004\b[\u0010gR*\u0010w\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010d\u001a\u0004\bv\u0010f\"\u0004\b@\u0010gR*\u0010z\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010d\u001a\u0004\b\u001c\u0010f\"\u0004\by\u0010gR0\u0010}\u001a\u00020{2\u0006\u0010O\u001a\u00020{8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\by\u0010;\u001a\u0004\bQ\u0010=\"\u0004\b|\u0010mR1\u0010\u0080\u0001\u001a\u00020{2\u0006\u0010O\u001a\u00020{8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b~\u0010;\u001a\u0004\b~\u0010=\"\u0004\b\u007f\u0010mR,\u0010\u0082\u0001\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b6\u0010d\u001a\u0005\b\u0081\u0001\u0010f\"\u0004\bD\u0010gR,\u0010\u0084\u0001\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b\u001c\u0010d\u001a\u0005\b\u0083\u0001\u0010f\"\u0004\bF\u0010gR+\u0010\u0085\u0001\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010d\u001a\u0004\bd\u0010f\"\u0004\bI\u0010gR+\u0010\u0086\u0001\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bv\u0010d\u001a\u0004\br\u0010f\"\u0004\bB\u0010gR,\u0010\u0088\u0001\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u00118\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\bs\u0010M\u001a\u0004\b:\u0010\u0013\"\u0005\bu\u0010\u0087\u0001R\u0017\u0010\u0089\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010MR\u0017\u0010\u008a\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010MR)\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b \u0010\u008c\u0001\u001a\u0005\bx\u0010\u008d\u0001\"\u0005\bP\u0010\u008e\u0001R'\u0010\u0090\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b\u0083\u0001\u0010M\u001a\u0005\b\u0090\u0001\u0010\u0013\"\u0006\b\u0091\u0001\u0010\u0087\u0001R\u0015\u0010\u0092\u0001\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0094\u0001"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayerV23;", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "Landroid/view/View;", "ownerView", "", "ownerId", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "canvasDrawScope", "<init>", "(Landroid/view/View;JLandroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "compositingStrategy", "", "Q", "(I)V", "", "S", "()Z", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()V", "P", "Landroid/view/RenderNode;", "renderNode", "U", "(Landroid/view/RenderNode;)V", "", "x", "y", "Landroidx/compose/ui/unit/IntSize;", "size", "D", "(IIJ)V", "Landroid/graphics/Outline;", "outline", C13832nb.f102296q, "(Landroid/graphics/Outline;)V", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "block", "B", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroid/graphics/Matrix;", "w", "()Landroid/graphics/Matrix;", TtmlNode.TAG_P, "R", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getOwnerId", "()J", "c", "Landroidx/compose/ui/graphics/CanvasHolder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "e", "Landroid/view/RenderNode;", "f", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "layerPaint", "h", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "value", "j", "I", "C", "()I", "O", "Landroidx/compose/ui/graphics/BlendMode;", CampaignEx.JSON_KEY_AD_K, CampaignEx.JSON_KEY_AD_Q, "setBlendMode-s9anfk8", "blendMode", "Landroidx/compose/ui/graphics/ColorFilter;", "l", "Landroidx/compose/ui/graphics/ColorFilter;", "o", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "colorFilter", "", "m", "F", "a", "()F", "(F)V", "alpha", "shouldManuallySetCenterPivot", "Landroidx/compose/ui/geometry/Offset;", "getPivotOffset-F1C5BW0", "M", "(J)V", "pivotOffset", "scaleX", "N", "scaleY", "r", "A", "translationX", "s", "z", "translationY", "t", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ambientShadowColor", "v", "H", "spotShadowColor", "L", "rotationX", "E", "rotationY", "rotationZ", "cameraDistance", "(Z)V", "clip", "clipToBounds", "clipToOutline", "Landroidx/compose/ui/graphics/RenderEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "()Landroidx/compose/ui/graphics/RenderEffect;", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "isInvalidated", "K", "hasDisplayList", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GraphicsLayerV23 implements GraphicsLayerImpl {

    /* JADX INFO: renamed from: G */
    private static boolean f26925G;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean clipToOutline;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private RenderEffect renderEffect;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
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
    private int compositingStrategy;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int blendMode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private ColorFilter colorFilter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean shouldManuallySetCenterPivot;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private long spotShadowColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private float cameraDistance;

    /* JADX INFO: renamed from: H */
    private static final AtomicBoolean f26926H = new AtomicBoolean(true);

    public GraphicsLayerV23(View view, long j3, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope) {
        this.ownerId = j3;
        this.canvasHolder = canvasHolder;
        this.canvasDrawScope = canvasDrawScope;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.renderNode = renderNodeCreate;
        this.size = IntSize.INSTANCE.m23641a();
        if (f26926H.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            m18649U(renderNodeCreate);
            m18650R();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (f26925G) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        m18646Q(companion.m18539a());
        this.compositingStrategy = companion.m18539a();
        this.blendMode = BlendMode.INSTANCE.m17755B();
        this.alpha = 1.0f;
        this.pivotOffset = Offset.INSTANCE.m17473b();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        Color.Companion companion2 = Color.INSTANCE;
        this.ambientShadowColor = companion2.m17837a();
        this.spotShadowColor = companion2.m17837a();
        this.cameraDistance = 8.0f;
        this.isInvalidated = true;
    }

    public /* synthetic */ GraphicsLayerV23(View view, long j3, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, j3, (i3 & 4) != 0 ? new CanvasHolder() : canvasHolder, (i3 & 8) != 0 ? new CanvasDrawScope() : canvasDrawScope);
    }

    /* JADX INFO: renamed from: P */
    private final void m18645P() {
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
    private final void m18646Q(int compositingStrategy) {
        RenderNode renderNode = this.renderNode;
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        if (CompositingStrategy.m18535f(compositingStrategy, companion.m18541c())) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        } else if (CompositingStrategy.m18535f(compositingStrategy, companion.m18540b())) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.layerPaint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.layerPaint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* JADX INFO: renamed from: S */
    private final boolean m18647S() {
        return (!CompositingStrategy.m18535f(getCompositingStrategy(), CompositingStrategy.INSTANCE.m18541c()) && BlendMode.m17724F(getBlendMode(), BlendMode.INSTANCE.m17755B()) && getColorFilter() == null) ? false : true;
    }

    /* JADX INFO: renamed from: T */
    private final void m18648T() {
        if (m18647S()) {
            m18646Q(CompositingStrategy.INSTANCE.m18541c());
        } else {
            m18646Q(getCompositingStrategy());
        }
    }

    /* JADX INFO: renamed from: U */
    private final void m18649U(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            RenderNodeVerificationHelper28 renderNodeVerificationHelper28 = RenderNodeVerificationHelper28.f27053a;
            renderNodeVerificationHelper28.m18679c(renderNode, renderNodeVerificationHelper28.m18677a(renderNode));
            renderNodeVerificationHelper28.m18680d(renderNode, renderNodeVerificationHelper28.m18678b(renderNode));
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
        Canvas canvasStart = this.renderNode.start(IntSize.m23637g(this.size), IntSize.m23636f(this.size));
        try {
            CanvasHolder canvasHolder = this.canvasHolder;
            Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
            canvasHolder.getAndroidCanvas().m17576z(canvasStart);
            AndroidCanvas androidCanvas = canvasHolder.getAndroidCanvas();
            CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
            long jM23646e = IntSizeKt.m23646e(this.size);
            Density density2 = canvasDrawScope.getDrawContext().getDensity();
            LayoutDirection layoutDirection2 = canvasDrawScope.getDrawContext().getLayoutDirection();
            androidx.compose.p005ui.graphics.Canvas canvasMo18442e = canvasDrawScope.getDrawContext().mo18442e();
            long jMo18439b = canvasDrawScope.getDrawContext().mo18439b();
            GraphicsLayer graphicsLayerMo18444g = canvasDrawScope.getDrawContext().getGraphicsLayer();
            DrawContext drawContext = canvasDrawScope.getDrawContext();
            drawContext.mo18440c(density);
            drawContext.mo18438a(layoutDirection);
            drawContext.mo18446i(androidCanvas);
            drawContext.mo18443f(jM23646e);
            drawContext.mo18445h(layer);
            androidCanvas.mo17556e();
            try {
                block.invoke(canvasDrawScope);
                androidCanvas.mo17567p();
                DrawContext drawContext2 = canvasDrawScope.getDrawContext();
                drawContext2.mo18440c(density2);
                drawContext2.mo18438a(layoutDirection2);
                drawContext2.mo18446i(canvasMo18442e);
                drawContext2.mo18443f(jMo18439b);
                drawContext2.mo18445h(graphicsLayerMo18444g);
                canvasHolder.getAndroidCanvas().m17576z(internalCanvas);
                this.renderNode.end(canvasStart);
                mo18610K(false);
            } catch (Throwable th) {
                androidCanvas.mo17567p();
                DrawContext drawContext3 = canvasDrawScope.getDrawContext();
                drawContext3.mo18440c(density2);
                drawContext3.mo18438a(layoutDirection2);
                drawContext3.mo18446i(canvasMo18442e);
                drawContext3.mo18443f(jMo18439b);
                drawContext3.mo18445h(graphicsLayerMo18444g);
                throw th;
            }
        } catch (Throwable th2) {
            this.renderNode.end(canvasStart);
            throw th2;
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
        this.renderNode.setLeftTopRightBottom(x2, y2, IntSize.m23637g(size) + x2, IntSize.m23636f(size) + y2);
        if (IntSize.m23635e(this.size, size)) {
            return;
        }
        if (this.shouldManuallySetCenterPivot) {
            this.renderNode.setPivotX(IntSize.m23637g(size) / 2.0f);
            this.renderNode.setPivotY(IntSize.m23636f(size) / 2.0f);
        }
        this.size = size;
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
        if (Build.VERSION.SDK_INT >= 28) {
            this.ambientShadowColor = j3;
            RenderNodeVerificationHelper28.f27053a.m18679c(this.renderNode, ColorKt.m17856j(j3));
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: H */
    public void mo18607H(long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.spotShadowColor = j3;
            RenderNodeVerificationHelper28.f27053a.m18680d(this.renderNode, ColorKt.m17856j(j3));
        }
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
            this.shouldManuallySetCenterPivot = true;
            this.renderNode.setPivotX(IntSize.m23637g(this.size) / 2.0f);
            this.renderNode.setPivotY(IntSize.m23636f(this.size) / 2.0f);
        } else {
            this.shouldManuallySetCenterPivot = false;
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
        m18648T();
    }

    /* JADX INFO: renamed from: R */
    public final void m18650R() {
        if (Build.VERSION.SDK_INT >= 24) {
            RenderNodeVerificationHelper24.f27052a.m18676a(this.renderNode);
        } else {
            RenderNodeVerificationHelper23.f27051a.m18675a(this.renderNode);
        }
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
        this.renderNode.setCameraDistance(-f3);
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
        this.renderNode.setRotation(f3);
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
        return this.renderNode.isValid();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: n */
    public void mo18628n(Outline outline) {
        this.renderNode.setOutline(outline);
        this.outlineIsProvided = outline != null;
        m18645P();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: o, reason: from getter */
    public ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: p */
    public void mo18630p() {
        m18650R();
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
        m18645P();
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
        DisplayListCanvas displayListCanvasM17580d = AndroidCanvas_androidKt.m17580d(canvas);
        Intrinsics.m151742h(displayListCanvasM17580d, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasM17580d.drawRenderNode(this.renderNode);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: z, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }
}
