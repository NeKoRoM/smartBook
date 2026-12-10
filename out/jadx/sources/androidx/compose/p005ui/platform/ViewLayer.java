package androidx.compose.p005ui.platform;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.geometry.MutableRect;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.graphics.AndroidCanvas;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.CanvasHolder;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.CompositingStrategy;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.RectangleShapeKt;
import androidx.compose.p005ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.layout.GraphicLayerInfo;
import androidx.compose.p005ui.node.OwnedLayer;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 12\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u007f\u0080\u0001B_\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020$H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010#J!\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010,J7\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020.2\u0006\u0010&\u001a\u00020.H\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u0010,J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u0010,J\"\u00109\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;2\u0006\u00108\u001a\u00020\u0019H\u0016¢\u0006\u0004\b=\u0010>JW\u0010?\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\b?\u0010@J\u001a\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020AH\u0016ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\u001a\u0010E\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020AH\u0016ø\u0001\u0000¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\u000fH\u0002¢\u0006\u0004\bF\u0010,J\u000f\u0010G\u001a\u00020\u000fH\u0002¢\u0006\u0004\bG\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bC\u0010K\u001a\u0004\bL\u0010MRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010NR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010OR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010QR\u0016\u0010T\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010VR*\u0010\\\u001a\u00020\u00192\u0006\u0010X\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010S\u001a\u0004\bY\u0010\u001b\"\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010SR\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010_R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00010a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001c\u0010h\u001a\u00020e8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010SR\u001a\u0010o\u001a\u00020k8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010g\u001a\u0004\bm\u0010nR\u0016\u0010r\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010t\u001a\u00020k8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010nR$\u0010z\u001a\u00020u2\u0006\u0010X\u001a\u00020u8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0016\u0010~\u001a\u0004\u0018\u00010{8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0081\u0001"}, m150671d2 = {"Landroidx/compose/ui/platform/ViewLayer;", "Landroid/view/View;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Landroidx/compose/ui/platform/DrawChildContainer;", "container", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/DrawChildContainer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "scope", "h", "(Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;)V", "", "hasOverlappingRendering", "()Z", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "g", "(J)Z", "Landroidx/compose/ui/unit/IntSize;", "size", "f", "(J)V", "Landroidx/compose/ui/unit/IntOffset;", "j", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "invalidate", "()V", "changed", "", "l", "t", "r", "onLayout", "(ZIIII)V", "destroy", CampaignEx.JSON_KEY_AD_K, "forceLayout", "point", "inverse", "e", "(JZ)J", "Landroidx/compose/ui/geometry/MutableRect;", "rect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/geometry/MutableRect;Z)V", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/Matrix;", "matrix", "c", "([F)V", "i", "w", "v", "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Landroidx/compose/ui/platform/DrawChildContainer;", "getContainer", "()Landroidx/compose/ui/platform/DrawChildContainer;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/platform/OutlineResolver;", "Landroidx/compose/ui/platform/OutlineResolver;", "outlineResolver", "Z", "clipToBounds", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "clipBoundsCache", "value", "u", "setInvalidated", "(Z)V", "isInvalidated", "drawnWithZ", "Landroidx/compose/ui/graphics/CanvasHolder;", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/platform/LayerMatrixCache;", "m", "Landroidx/compose/ui/platform/LayerMatrixCache;", "matrixCache", "Landroidx/compose/ui/graphics/TransformOrigin;", C13832nb.f102296q, "J", "mTransformOrigin", "o", "mHasOverlappingRendering", "", TtmlNode.TAG_P, "getLayerId", "()J", "layerId", CampaignEx.JSON_KEY_AD_Q, "I", "mutatedFields", "getOwnerViewId", "ownerViewId", "", "getCameraDistancePx", "()F", "setCameraDistancePx", "(F)V", "cameraDistancePx", "Landroidx/compose/ui/graphics/Path;", "getManualClipPath", "()Landroidx/compose/ui/graphics/Path;", "manualClipPath", "Companion", "UniqueDrawingIdApi29", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ViewLayer extends View implements OwnedLayer, GraphicLayerInfo {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s */
    public static final int f29298s = 8;

    /* JADX INFO: renamed from: t */
    private static final Function2 f29299t = new Function2<View, Matrix, Unit>() { // from class: androidx.compose.ui.platform.ViewLayer$Companion$getMatrix$1
        /* JADX INFO: renamed from: b */
        public final void m21436b(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m21436b((View) obj, (Matrix) obj2);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: u */
    private static final ViewOutlineProvider f29300u = new ViewOutlineProvider() { // from class: androidx.compose.ui.platform.ViewLayer$Companion$OutlineProvider$1
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.m151742h(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineM21345b = ((ViewLayer) view).outlineResolver.m21345b();
            Intrinsics.m151741g(outlineM21345b);
            outline.set(outlineM21345b);
        }
    };

    /* JADX INFO: renamed from: v */
    private static Method f29301v;

    /* JADX INFO: renamed from: w */
    private static Field f29302w;

    /* JADX INFO: renamed from: x */
    private static boolean f29303x;

    /* JADX INFO: renamed from: y */
    private static boolean f29304y;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DrawChildContainer container;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Function2 drawBlock;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function0 invalidateParentLayer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final OutlineResolver outlineResolver;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Rect clipBoundsCache;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean drawnWithZ;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final CanvasHolder canvasHolder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final LayerMatrixCache matrixCache;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private long mTransformOrigin;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean mHasOverlappingRendering;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final long layerId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/ui/platform/ViewLayer$Companion;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;)V", "", "<set-?>", "hasRetrievedMethod", "Z", "a", "()Z", "shouldUseDispatchDraw", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "(Z)V", "Lkotlin/Function2;", "Landroid/graphics/Matrix;", "getMatrix", "Lkotlin/jvm/functions/Function2;", "Ljava/lang/reflect/Field;", "recreateDisplayList", "Ljava/lang/reflect/Field;", "Ljava/lang/reflect/Method;", "updateDisplayListIfDirtyMethod", "Ljava/lang/reflect/Method;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m21432a() {
            return ViewLayer.f29303x;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m21433b() {
            return ViewLayer.f29304y;
        }

        /* JADX INFO: renamed from: c */
        public final void m21434c(boolean z2) {
            ViewLayer.f29304y = z2;
        }

        /* JADX INFO: renamed from: d */
        public final void m21435d(View view) {
            try {
                if (!m21432a()) {
                    ViewLayer.f29303x = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        ViewLayer.f29301v = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                        ViewLayer.f29302w = View.class.getDeclaredField("mRecreateDisplayList");
                    } else {
                        ViewLayer.f29301v = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                        ViewLayer.f29302w = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    }
                    Method method = ViewLayer.f29301v;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = ViewLayer.f29302w;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = ViewLayer.f29302w;
                if (field2 != null) {
                    field2.setBoolean(view, true);
                }
                Method method2 = ViewLayer.f29301v;
                if (method2 != null) {
                    method2.invoke(view, null);
                }
            } catch (Throwable unused) {
                m21434c(true);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/platform/ViewLayer$UniqueDrawingIdApi29;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Landroid/view/View;)J", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class UniqueDrawingIdApi29 {

        /* JADX INFO: renamed from: a */
        public static final UniqueDrawingIdApi29 f29321a = new UniqueDrawingIdApi29();

        private UniqueDrawingIdApi29() {
        }

        @JvmStatic
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static final long m21437a(@NotNull View view) {
            return view.getUniqueDrawingId();
        }
    }

    public ViewLayer(AndroidComposeView androidComposeView, DrawChildContainer drawChildContainer, Function2 function2, Function0 function0) {
        super(androidComposeView.getContext());
        this.ownerView = androidComposeView;
        this.container = drawChildContainer;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        this.outlineResolver = new OutlineResolver();
        this.canvasHolder = new CanvasHolder();
        this.matrixCache = new LayerMatrixCache(f29299t);
        this.mTransformOrigin = TransformOrigin.INSTANCE.m18218a();
        this.mHasOverlappingRendering = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.layerId = View.generateViewId();
    }

    private final Path getManualClipPath() {
        if (!getClipToOutline() || this.outlineResolver.m21348e()) {
            return null;
        }
        return this.outlineResolver.m21347d();
    }

    private final void setInvalidated(boolean z2) {
        if (z2 != this.isInvalidated) {
            this.isInvalidated = z2;
            this.ownerView.m20880C0(this, z2);
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m21429v() {
        Rect rect;
        if (this.clipToBounds) {
            Rect rect2 = this.clipBoundsCache;
            if (rect2 == null) {
                this.clipBoundsCache = new Rect(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.m151741g(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.clipBoundsCache;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    /* JADX INFO: renamed from: w */
    private final void m21430w() {
        setOutlineProvider(this.outlineResolver.m21345b() != null ? f29300u : null);
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: a */
    public void mo20669a(Function2 drawBlock, Function0 invalidateParentLayer) {
        if (Build.VERSION.SDK_INT >= 23 || f29304y) {
            this.container.addView(this);
        } else {
            setVisibility(0);
        }
        this.clipToBounds = false;
        this.drawnWithZ = false;
        this.mTransformOrigin = TransformOrigin.INSTANCE.m18218a();
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: b */
    public void mo20670b(Canvas canvas, GraphicsLayer parentLayer) {
        boolean z2 = getElevation() > 0.0f;
        this.drawnWithZ = z2;
        if (z2) {
            canvas.mo17568q();
        }
        this.container.m21261a(canvas, this, getDrawingTime());
        if (this.drawnWithZ) {
            canvas.mo17561j();
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: c */
    public void mo20671c(float[] matrix) {
        androidx.compose.p005ui.graphics.Matrix.m18006n(matrix, this.matrixCache.m21310b(this));
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: d */
    public void mo20672d(MutableRect rect, boolean inverse) {
        if (!inverse) {
            androidx.compose.p005ui.graphics.Matrix.m17999g(this.matrixCache.m21310b(this), rect);
            return;
        }
        float[] fArrM21309a = this.matrixCache.m21309a(this);
        if (fArrM21309a != null) {
            androidx.compose.p005ui.graphics.Matrix.m17999g(fArrM21309a, rect);
        } else {
            rect.m17444g(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    public void destroy() {
        setInvalidated(false);
        this.ownerView.m20883O0();
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        boolean zM20881M0 = this.ownerView.m20881M0(this);
        if (Build.VERSION.SDK_INT >= 23 || f29304y || !zM20881M0) {
            this.container.removeViewInLayout(this);
        } else {
            setVisibility(8);
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        boolean z2;
        CanvasHolder canvasHolder = this.canvasHolder;
        android.graphics.Canvas canvasM17575y = canvasHolder.getAndroidCanvas().getInternalCanvas();
        canvasHolder.getAndroidCanvas().m17576z(canvas);
        AndroidCanvas androidCanvasM17801a = canvasHolder.getAndroidCanvas();
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z2 = false;
        } else {
            androidCanvasM17801a.mo17556e();
            this.outlineResolver.m21344a(androidCanvasM17801a);
            z2 = true;
        }
        Function2 function2 = this.drawBlock;
        if (function2 != null) {
            function2.invoke(androidCanvasM17801a, null);
        }
        if (z2) {
            androidCanvasM17801a.mo17567p();
        }
        canvasHolder.getAndroidCanvas().m17576z(canvasM17575y);
        setInvalidated(false);
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: e */
    public long mo20673e(long point, boolean inverse) {
        if (!inverse) {
            return androidx.compose.p005ui.graphics.Matrix.m17998f(this.matrixCache.m21310b(this), point);
        }
        float[] fArrM21309a = this.matrixCache.m21309a(this);
        return fArrM21309a != null ? androidx.compose.p005ui.graphics.Matrix.m17998f(fArrM21309a, point) : Offset.INSTANCE.m17472a();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: f */
    public void mo20674f(long size) {
        int iM23637g = IntSize.m23637g(size);
        int iM23636f = IntSize.m23636f(size);
        if (iM23637g == getWidth() && iM23636f == getHeight()) {
            return;
        }
        setPivotX(TransformOrigin.m18213f(this.mTransformOrigin) * iM23637g);
        setPivotY(TransformOrigin.m18214g(this.mTransformOrigin) * iM23636f);
        m21430w();
        layout(getLeft(), getTop(), getLeft() + iM23637g, getTop() + iM23636f);
        m21429v();
        this.matrixCache.m21311c();
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: g */
    public boolean mo20675g(long position) {
        float fM17462m = Offset.m17462m(position);
        float fM17463n = Offset.m17463n(position);
        if (this.clipToBounds) {
            return 0.0f <= fM17462m && fM17462m < ((float) getWidth()) && 0.0f <= fM17463n && fM17463n < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.outlineResolver.m21349f(position);
        }
        return true;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    @NotNull
    public final DrawChildContainer getContainer() {
        return this.container;
    }

    public long getLayerId() {
        return this.layerId;
    }

    @NotNull
    public final AndroidComposeView getOwnerView() {
        return this.ownerView;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return UniqueDrawingIdApi29.m21437a(this.ownerView);
        }
        return -1L;
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: h */
    public void mo20676h(ReusableGraphicsLayerScope scope) {
        Function0 function0;
        int iM18110x = scope.getMutatedFields() | this.mutatedFields;
        if ((iM18110x & 4096) != 0) {
            long jMo17922a1 = scope.getTransformOrigin();
            this.mTransformOrigin = jMo17922a1;
            setPivotX(TransformOrigin.m18213f(jMo17922a1) * getWidth());
            setPivotY(TransformOrigin.m18214g(this.mTransformOrigin) * getHeight());
        }
        if ((iM18110x & 1) != 0) {
            setScaleX(scope.getScaleX());
        }
        if ((iM18110x & 2) != 0) {
            setScaleY(scope.getScaleY());
        }
        if ((iM18110x & 4) != 0) {
            setAlpha(scope.getAlpha());
        }
        if ((iM18110x & 8) != 0) {
            setTranslationX(scope.getTranslationX());
        }
        if ((iM18110x & 16) != 0) {
            setTranslationY(scope.getTranslationY());
        }
        if ((iM18110x & 32) != 0) {
            setElevation(scope.getShadowElevation());
        }
        if ((iM18110x & 1024) != 0) {
            setRotation(scope.getRotationZ());
        }
        if ((iM18110x & 256) != 0) {
            setRotationX(scope.getRotationX());
        }
        if ((iM18110x & 512) != 0) {
            setRotationY(scope.getRotationY());
        }
        if ((iM18110x & C13781a.f101803n) != 0) {
            setCameraDistancePx(scope.getCameraDistance());
        }
        boolean z2 = false;
        boolean z3 = getManualClipPath() != null;
        boolean z4 = scope.getClip() && scope.getShape() != RectangleShapeKt.m18089a();
        if ((iM18110x & 24576) != 0) {
            this.clipToBounds = scope.getClip() && scope.getShape() == RectangleShapeKt.m18089a();
            m21429v();
            setClipToOutline(z4);
        }
        boolean zM21350h = this.outlineResolver.m21350h(scope.getOutline(), scope.getAlpha(), z4, scope.getShadowElevation(), scope.getSize());
        if (this.outlineResolver.getCacheIsDirty()) {
            m21430w();
        }
        boolean z5 = getManualClipPath() != null;
        if (z3 != z5 || (z5 && zM21350h)) {
            invalidate();
        }
        if (!this.drawnWithZ && getElevation() > 0.0f && (function0 = this.invalidateParentLayer) != null) {
            function0.invoke();
        }
        if ((iM18110x & 7963) != 0) {
            this.matrixCache.m21311c();
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            if ((iM18110x & 64) != 0) {
                ViewLayerVerificationHelper28.f29322a.m21438a(this, ColorKt.m17856j(scope.getAmbientShadowColor()));
            }
            if ((iM18110x & 128) != 0) {
                ViewLayerVerificationHelper28.f29322a.m21439b(this, ColorKt.m17856j(scope.getSpotShadowColor()));
            }
        }
        if (i3 >= 31 && (131072 & iM18110x) != 0) {
            ViewLayerVerificationHelper31.f29323a.m21440a(this, scope.getRenderEffect());
        }
        if ((iM18110x & 32768) != 0) {
            int iM18107q = scope.getCompositingStrategy();
            CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
            if (CompositingStrategy.m17879f(iM18107q, companion.m17885c())) {
                setLayerType(2, null);
            } else {
                if (CompositingStrategy.m17879f(iM18107q, companion.m17884b())) {
                    setLayerType(0, null);
                } else {
                    setLayerType(0, null);
                }
                this.mHasOverlappingRendering = z2;
            }
            z2 = true;
            this.mHasOverlappingRendering = z2;
        }
        this.mutatedFields = scope.getMutatedFields();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.mHasOverlappingRendering;
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: i */
    public void mo20677i(float[] matrix) {
        float[] fArrM21309a = this.matrixCache.m21309a(this);
        if (fArrM21309a != null) {
            androidx.compose.p005ui.graphics.Matrix.m18006n(matrix, fArrM21309a);
        }
    }

    @Override // android.view.View, androidx.compose.p005ui.node.OwnedLayer
    public void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.ownerView.invalidate();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: j */
    public void mo20678j(long position) {
        int iM23601h = IntOffset.m23601h(position);
        if (iM23601h != getLeft()) {
            offsetLeftAndRight(iM23601h - getLeft());
            this.matrixCache.m21311c();
        }
        int iM23602i = IntOffset.m23602i(position);
        if (iM23602i != getTop()) {
            offsetTopAndBottom(iM23602i - getTop());
            this.matrixCache.m21311c();
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: k */
    public void mo20679k() {
        if (!this.isInvalidated || f29304y) {
            return;
        }
        INSTANCE.m21435d(this);
        setInvalidated(false);
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
    }

    public final void setCameraDistancePx(float f3) {
        setCameraDistance(f3 * getResources().getDisplayMetrics().densityDpi);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsInvalidated() {
        return this.isInvalidated;
    }
}
