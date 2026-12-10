package androidx.compose.p005ui.graphics.layer;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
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
import androidx.compose.p005ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.p005ui.graphics.layer.view.PlaceholderHardwareCanvas;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 b2\u00020\u0001:\u0002 \u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J*\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J@\u0010.\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000e0*¢\u0006\u0002\b,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b\u001b\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0016¢\u0006\u0004\b6\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010I\u001a\n F*\u0004\u0018\u00010E0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u0004\u0018\u00010R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010>R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R\u001c\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010:R\u0016\u0010`\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010a\u001a\u00020\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010_\u001a\u0004\ba\u0010\u0015\"\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010_R\u0016\u0010g\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010_R\u001a\u0010j\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bh\u0010:\u001a\u0004\bi\u0010<R0\u0010p\u001a\u00020k2\u0006\u0010l\u001a\u00020k8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bm\u0010\\\u001a\u0004\bd\u0010n\"\u0004\bo\u0010\u0010R.\u0010w\u001a\u0004\u0018\u00010q2\b\u0010l\u001a\u0004\u0018\u00010q8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\b^\u0010t\"\u0004\bu\u0010vR0\u0010\r\u001a\u00020\f2\u0006\u0010l\u001a\u00020\f8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bx\u0010\\\u001a\u0004\by\u0010n\"\u0004\bz\u0010\u0010R+\u0010\u0080\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010|\u001a\u0004\b}\u0010~\"\u0004\b9\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010_R6\u0010\u0086\u0001\u001a\u00030\u0082\u00012\u0007\u0010l\u001a\u00030\u0082\u00018\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0004\b\u001b\u0010:\u001a\u0005\b\u0083\u0001\u0010<\"\u0006\b\u0084\u0001\u0010\u0085\u0001R,\u0010\u0088\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0005\b\u0087\u0001\u0010|\u001a\u0004\b:\u0010~\"\u0004\bS\u0010\u007fR-\u0010\u008b\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u0089\u0001\u0010|\u001a\u0005\b\u008a\u0001\u0010~\"\u0004\bY\u0010\u007fR,\u0010\u008c\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b.\u0010|\u001a\u0005\b\u0089\u0001\u0010~\"\u0004\b[\u0010\u007fR,\u0010\u008d\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\by\u0010|\u001a\u0005\b\u0087\u0001\u0010~\"\u0004\b=\u0010\u007fR+\u0010\u008e\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010|\u001a\u0004\b\u001a\u0010~\"\u0004\br\u0010\u007fR6\u0010\u0092\u0001\u001a\u00030\u008f\u00012\u0007\u0010l\u001a\u00030\u008f\u00018\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010:\u001a\u0004\b\\\u0010<\"\u0006\b\u0091\u0001\u0010\u0085\u0001R5\u0010\u0094\u0001\u001a\u00030\u008f\u00012\u0007\u0010l\u001a\u00030\u008f\u00018\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\b|\u0010:\u001a\u0004\bx\u0010<\"\u0006\b\u0093\u0001\u0010\u0085\u0001R-\u0010\u0096\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u0091\u0001\u0010|\u001a\u0005\b\u0095\u0001\u0010~\"\u0004\bG\u0010\u007fR-\u0010\u0097\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u0093\u0001\u0010|\u001a\u0005\b\u0090\u0001\u0010~\"\u0004\bK\u0010\u007fR+\u0010\u0098\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010|\u001a\u0004\b|\u0010~\"\u0004\bO\u0010\u007fR4\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0099\u00012\t\u0010l\u001a\u0005\u0018\u00010\u0099\u00018\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b:\u0010\u009a\u0001\u001a\u0005\bm\u0010\u009b\u0001\"\u0005\bV\u0010\u009c\u0001R%\u0010\u009e\u0001\u001a\u00020{2\u0006\u0010l\u001a\u00020{8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010~\"\u0004\bB\u0010\u007fR%\u0010\u009f\u0001\u001a\u00020\u00132\u0006\u0010l\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010\u0015\"\u0004\bh\u0010c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¡\u0001"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsViewLayer;", "Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "layerContainer", "", "ownerId", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "canvasDrawScope", "<init>", "(Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;JLandroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "compositingStrategy", "", "P", "(I)V", "U", "()V", "", "R", "()Z", "S", "Q", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "x", "y", "Landroidx/compose/ui/unit/IntSize;", "size", "D", "(IIJ)V", "Landroid/graphics/Outline;", "outline", C13832nb.f102296q, "(Landroid/graphics/Outline;)V", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "block", "B", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroid/graphics/Matrix;", "w", "()Landroid/graphics/Matrix;", TtmlNode.TAG_P, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "c", "J", "getOwnerId", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/CanvasHolder;", "getCanvasHolder", "()Landroidx/compose/ui/graphics/CanvasHolder;", "Landroidx/compose/ui/graphics/layer/ViewLayer;", "e", "Landroidx/compose/ui/graphics/layer/ViewLayer;", "viewLayer", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "f", "Landroid/content/res/Resources;", "resources", "Landroid/graphics/Rect;", "g", "Landroid/graphics/Rect;", "clipRect", "Landroid/graphics/Paint;", "h", "Landroid/graphics/Paint;", "layerPaint", "Landroid/graphics/Picture;", "i", "Landroid/graphics/Picture;", "picture", "j", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "pictureDrawScope", CampaignEx.JSON_KEY_AD_K, "pictureCanvasHolder", "l", "I", "m", "o", "Z", "clipBoundsInvalidated", "isInvalidated", "K", "(Z)V", CampaignEx.JSON_KEY_AD_Q, "outlineIsProvided", "r", "clipToBounds", "s", "getLayerId", "layerId", "Landroidx/compose/ui/graphics/BlendMode;", "value", "t", "()I", "setBlendMode-s9anfk8", "blendMode", "Landroidx/compose/ui/graphics/ColorFilter;", "u", "Landroidx/compose/ui/graphics/ColorFilter;", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "colorFilter", "v", "C", "O", "", "F", "a", "()F", "(F)V", "alpha", "shouldManuallySetCenterPivot", "Landroidx/compose/ui/geometry/Offset;", "getPivotOffset-F1C5BW0", "M", "(J)V", "pivotOffset", "z", "scaleX", "A", "N", "scaleY", "translationX", "translationY", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "E", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ambientShadowColor", "H", "spotShadowColor", "L", "rotationX", "rotationY", "rotationZ", "Landroidx/compose/ui/graphics/RenderEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "()Landroidx/compose/ui/graphics/RenderEffect;", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "cameraDistance", "clip", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GraphicsViewLayer implements GraphicsLayerImpl {

    /* JADX INFO: renamed from: L */
    private static final boolean f26987L = !SurfaceUtils.f27054a.m18683a();

    /* JADX INFO: renamed from: M */
    private static final Canvas f26988M;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private long spotShadowColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private RenderEffect renderEffect;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DrawChildContainer layerContainer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long ownerId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CanvasHolder canvasHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ViewLayer viewLayer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Resources resources;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Rect clipRect;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Paint layerPaint;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Picture picture;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final CanvasDrawScope pictureDrawScope;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final CanvasHolder pictureCanvasHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int x;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int y;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean clipBoundsInvalidated;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean outlineIsProvided;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final long layerId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int blendMode;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private ColorFilter colorFilter;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int compositingStrategy;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean shouldManuallySetCenterPivot;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private float scaleX;

    static {
        f26988M = Build.VERSION.SDK_INT >= 23 ? new Canvas() { // from class: androidx.compose.ui.graphics.layer.GraphicsViewLayer$Companion$PlaceholderCanvas$1
            @Override // android.graphics.Canvas
            public boolean isHardwareAccelerated() {
                return true;
            }
        } : (Canvas) new PlaceholderHardwareCanvas();
    }

    public GraphicsViewLayer(DrawChildContainer drawChildContainer, long j3, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope) {
        this.layerContainer = drawChildContainer;
        this.ownerId = j3;
        this.canvasHolder = canvasHolder;
        ViewLayer viewLayer = new ViewLayer(drawChildContainer, canvasHolder, canvasDrawScope);
        this.viewLayer = viewLayer;
        this.resources = drawChildContainer.getResources();
        this.clipRect = new Rect();
        boolean z2 = f26987L;
        this.picture = z2 ? new Picture() : null;
        this.pictureDrawScope = z2 ? new CanvasDrawScope() : null;
        this.pictureCanvasHolder = z2 ? new CanvasHolder() : null;
        drawChildContainer.addView(viewLayer);
        viewLayer.setClipBounds(null);
        this.size = IntSize.INSTANCE.m23641a();
        this.isInvalidated = true;
        this.layerId = View.generateViewId();
        this.blendMode = BlendMode.INSTANCE.m17755B();
        this.compositingStrategy = CompositingStrategy.INSTANCE.m18539a();
        this.alpha = 1.0f;
        this.pivotOffset = Offset.INSTANCE.m17474c();
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        Color.Companion companion = Color.INSTANCE;
        this.ambientShadowColor = companion.m17837a();
        this.spotShadowColor = companion.m17837a();
    }

    public /* synthetic */ GraphicsViewLayer(DrawChildContainer drawChildContainer, long j3, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawChildContainer, j3, (i3 & 4) != 0 ? new CanvasHolder() : canvasHolder, (i3 & 8) != 0 ? new CanvasDrawScope() : canvasDrawScope);
    }

    /* JADX INFO: renamed from: P */
    private final void m18656P(int compositingStrategy) {
        ViewLayer viewLayer = this.viewLayer;
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        boolean z2 = true;
        if (CompositingStrategy.m18535f(compositingStrategy, companion.m18541c())) {
            this.viewLayer.setLayerType(2, this.layerPaint);
        } else if (CompositingStrategy.m18535f(compositingStrategy, companion.m18540b())) {
            this.viewLayer.setLayerType(0, this.layerPaint);
            z2 = false;
        } else {
            this.viewLayer.setLayerType(0, this.layerPaint);
        }
        viewLayer.setCanUseCompositingLayer$ui_graphics_release(z2);
    }

    /* JADX INFO: renamed from: Q */
    private final void m18657Q() {
        try {
            CanvasHolder canvasHolder = this.canvasHolder;
            Canvas canvas = f26988M;
            Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
            canvasHolder.getAndroidCanvas().m17576z(canvas);
            AndroidCanvas androidCanvas = canvasHolder.getAndroidCanvas();
            DrawChildContainer drawChildContainer = this.layerContainer;
            ViewLayer viewLayer = this.viewLayer;
            drawChildContainer.m18723a(androidCanvas, viewLayer, viewLayer.getDrawingTime());
            canvasHolder.getAndroidCanvas().m17576z(internalCanvas);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: R */
    private final boolean m18658R() {
        return CompositingStrategy.m18535f(getCompositingStrategy(), CompositingStrategy.INSTANCE.m18541c()) || m18659S();
    }

    /* JADX INFO: renamed from: S */
    private final boolean m18659S() {
        return (BlendMode.m17724F(getBlendMode(), BlendMode.INSTANCE.m17755B()) && getColorFilter() == null) ? false : true;
    }

    /* JADX INFO: renamed from: T */
    private final void m18660T() {
        Rect rect;
        if (this.clipBoundsInvalidated) {
            ViewLayer viewLayer = this.viewLayer;
            if (!getClip() || this.outlineIsProvided) {
                rect = null;
            } else {
                rect = this.clipRect;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.viewLayer.getWidth();
                rect.bottom = this.viewLayer.getHeight();
            }
            viewLayer.setClipBounds(rect);
        }
    }

    /* JADX INFO: renamed from: U */
    private final void m18661U() {
        if (m18658R()) {
            m18656P(CompositingStrategy.INSTANCE.m18541c());
        } else {
            m18656P(getCompositingStrategy());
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
        if (this.viewLayer.getParent() == null) {
            this.layerContainer.addView(this.viewLayer);
        }
        this.viewLayer.m18688c(density, layoutDirection, layer, block);
        if (this.viewLayer.isAttachedToWindow()) {
            this.viewLayer.setVisibility(4);
            this.viewLayer.setVisibility(0);
            m18657Q();
            Picture picture = this.picture;
            if (picture != null) {
                Canvas canvasBeginRecording = picture.beginRecording(IntSize.m23637g(this.size), IntSize.m23636f(this.size));
                try {
                    CanvasHolder canvasHolder = this.pictureCanvasHolder;
                    if (canvasHolder != null) {
                        Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
                        canvasHolder.getAndroidCanvas().m17576z(canvasBeginRecording);
                        AndroidCanvas androidCanvas = canvasHolder.getAndroidCanvas();
                        CanvasDrawScope canvasDrawScope = this.pictureDrawScope;
                        if (canvasDrawScope != null) {
                            long jM23646e = IntSizeKt.m23646e(this.size);
                            CanvasDrawScope.DrawParams drawParams = canvasDrawScope.getDrawParams();
                            Density density2 = drawParams.getDensity();
                            LayoutDirection layoutDirection2 = drawParams.getLayoutDirection();
                            androidx.compose.p005ui.graphics.Canvas canvas = drawParams.getCanvas();
                            long size = drawParams.getSize();
                            CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.getDrawParams();
                            drawParams2.m18435j(density);
                            drawParams2.m18436k(layoutDirection);
                            drawParams2.m18434i(androidCanvas);
                            drawParams2.m18437l(jM23646e);
                            androidCanvas.mo17556e();
                            block.invoke(canvasDrawScope);
                            androidCanvas.mo17567p();
                            CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope.getDrawParams();
                            drawParams3.m18435j(density2);
                            drawParams3.m18436k(layoutDirection2);
                            drawParams3.m18434i(canvas);
                            drawParams3.m18437l(size);
                        }
                        canvasHolder.getAndroidCanvas().m17576z(internalCanvas);
                        Unit unit = Unit.f175455a;
                    }
                } finally {
                    picture.endRecording();
                }
            }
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
        if (IntSize.m23635e(this.size, size)) {
            int i3 = this.x;
            if (i3 != x2) {
                this.viewLayer.offsetLeftAndRight(x2 - i3);
            }
            int i4 = this.y;
            if (i4 != y2) {
                this.viewLayer.offsetTopAndBottom(y2 - i4);
            }
        } else {
            if (getClip()) {
                this.clipBoundsInvalidated = true;
            }
            this.viewLayer.layout(x2, y2, IntSize.m23637g(size) + x2, IntSize.m23636f(size) + y2);
            this.size = size;
            if (this.shouldManuallySetCenterPivot) {
                this.viewLayer.setPivotX(IntSize.m23637g(size) / 2.0f);
                this.viewLayer.setPivotY(IntSize.m23636f(size) / 2.0f);
            }
        }
        this.x = x2;
        this.y = y2;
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
            ViewLayerVerificationHelper28.f27070a.m18691b(this.viewLayer, ColorKt.m17856j(j3));
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: H */
    public void mo18607H(long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.spotShadowColor = j3;
            ViewLayerVerificationHelper28.f27070a.m18692c(this.viewLayer, ColorKt.m17856j(j3));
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
        if (!OffsetKt.m17478d(j3)) {
            this.shouldManuallySetCenterPivot = false;
            this.viewLayer.setPivotX(Offset.m17462m(j3));
            this.viewLayer.setPivotY(Offset.m17463n(j3));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                ViewLayerVerificationHelper28.f27070a.m18690a(this.viewLayer);
                return;
            }
            this.shouldManuallySetCenterPivot = true;
            this.viewLayer.setPivotX(IntSize.m23637g(this.size) / 2.0f);
            this.viewLayer.setPivotY(IntSize.m23636f(this.size) / 2.0f);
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
        m18661U();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: b */
    public boolean getClip() {
        return this.clipToBounds || this.viewLayer.getClipToOutline();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: c */
    public void mo18617c(float f3) {
        this.alpha = f3;
        this.viewLayer.setAlpha(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: d */
    public void mo18618d(float f3) {
        this.translationY = f3;
        this.viewLayer.setTranslationY(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: e */
    public void mo18619e(float f3) {
        this.viewLayer.setCameraDistance(f3 * this.resources.getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: f */
    public void mo18620f(float f3) {
        this.rotationX = f3;
        this.viewLayer.setRotationX(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: g */
    public void mo18621g(float f3) {
        this.rotationY = f3;
        this.viewLayer.setRotationY(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: h */
    public void mo18622h(float f3) {
        this.rotationZ = f3;
        this.viewLayer.setRotation(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: i */
    public void mo18623i(float f3) {
        this.scaleX = f3;
        this.viewLayer.setScaleX(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: j */
    public void mo18624j(RenderEffect renderEffect) {
        this.renderEffect = renderEffect;
        if (Build.VERSION.SDK_INT >= 31) {
            ViewLayerVerificationHelper31.f27071a.m18693a(this.viewLayer, renderEffect);
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: k */
    public void mo18625k(float f3) {
        this.scaleY = f3;
        this.viewLayer.setScaleY(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: l */
    public void mo18626l(float f3) {
        this.translationX = f3;
        this.viewLayer.setTranslationX(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: m */
    public /* synthetic */ boolean mo18627m() {
        return AbstractC1516a.m18694a(this);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: n */
    public void mo18628n(Outline outline) {
        boolean zM18689d = this.viewLayer.m18689d(outline);
        if (getClip() && outline != null) {
            this.viewLayer.setClipToOutline(true);
            if (this.clipToBounds) {
                this.clipToBounds = false;
                this.clipBoundsInvalidated = true;
            }
        }
        this.outlineIsProvided = outline != null;
        if (zM18689d) {
            return;
        }
        this.viewLayer.invalidate();
        m18657Q();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: o, reason: from getter */
    public ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: p */
    public void mo18630p() {
        this.layerContainer.removeViewInLayout(this.viewLayer);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: q, reason: from getter */
    public int getBlendMode() {
        return this.blendMode;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: r */
    public float getCameraDistance() {
        return this.viewLayer.getCameraDistance() / this.resources.getDisplayMetrics().densityDpi;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: s */
    public void mo18633s(boolean z2) {
        boolean z3 = false;
        this.clipToBounds = z2 && !this.outlineIsProvided;
        this.clipBoundsInvalidated = true;
        ViewLayer viewLayer = this.viewLayer;
        if (z2 && this.outlineIsProvided) {
            z3 = true;
        }
        viewLayer.setClipToOutline(z3);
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
        this.viewLayer.setElevation(f3);
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: v, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: w */
    public Matrix mo18637w() {
        return this.viewLayer.getMatrix();
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: x, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: y */
    public void mo18639y(androidx.compose.p005ui.graphics.Canvas canvas) {
        m18660T();
        Canvas canvasM17580d = AndroidCanvas_androidKt.m17580d(canvas);
        if (canvasM17580d.isHardwareAccelerated()) {
            DrawChildContainer drawChildContainer = this.layerContainer;
            ViewLayer viewLayer = this.viewLayer;
            drawChildContainer.m18723a(canvas, viewLayer, viewLayer.getDrawingTime());
        } else {
            Picture picture = this.picture;
            if (picture != null) {
                canvasM17580d.drawPicture(picture);
            }
        }
    }

    @Override // androidx.compose.p005ui.graphics.layer.GraphicsLayerImpl
    /* JADX INFO: renamed from: z, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }
}
