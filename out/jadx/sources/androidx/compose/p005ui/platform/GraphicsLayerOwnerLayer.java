package androidx.compose.p005ui.platform;

import android.os.Build;
import androidx.compose.p005ui.geometry.MutableRect;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AbstractC1562p0;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.CompositingStrategy;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.graphics.Matrix;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.p005ui.layout.GraphicLayerInfo;
import androidx.compose.p005ui.node.OwnedLayer;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DensityKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u0018H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0016ø\u0001\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020(H\u0016ø\u0001\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+H\u0016ø\u0001\u0001¢\u0006\u0004\b-\u0010*J!\u0010.\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u0010\u0016J\u000f\u00101\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u0010\u0016J\u000f\u00102\u001a\u00020\u000fH\u0016¢\u0006\u0004\b2\u0010\u0016J\"\u00105\u001a\u00020#2\u0006\u00103\u001a\u00020#2\u0006\u00104\u001a\u00020%H\u0016ø\u0001\u0001¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u0002072\u0006\u00104\u001a\u00020%H\u0016¢\u0006\u0004\b9\u0010:JW\u0010;\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\b;\u0010<J\u001a\u0010>\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u0018H\u0016ø\u0001\u0001¢\u0006\u0004\b>\u0010?J\u001a\u0010@\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u0018H\u0016ø\u0001\u0001¢\u0006\u0004\b@\u0010?R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010AR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010BR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010CRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010DR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010ER\u001c\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010FR\u0016\u0010H\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010GR\u001a\u0010J\u001a\u00020\u00188\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010IR\u001e\u0010K\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b0\u0010IR$\u0010P\u001a\u00020%2\u0006\u0010L\u001a\u00020%8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bM\u0010G\"\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010RR\u0016\u0010V\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010UR\u0014\u0010 \u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0016\u0010[\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010ZR\u001c\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010FR\u0018\u0010`\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010GR%\u0010o\u001a\u0013\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020\u000f0j¢\u0006\u0002\bl8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010n\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006p"}, m150671d2 = {"Landroidx/compose/ui/platform/GraphicsLayerOwnerLayer;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "graphicsLayer", "Landroidx/compose/ui/graphics/GraphicsContext;", "context", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", CampaignEx.JSON_KEY_AD_Q, "()V", "s", "Landroidx/compose/ui/graphics/Matrix;", "o", "()[F", C13832nb.f102296q, "r", "m", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "scope", "h", "(Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;)V", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "", "g", "(J)Z", "Landroidx/compose/ui/unit/IntOffset;", "j", "(J)V", "Landroidx/compose/ui/unit/IntSize;", "size", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", CampaignEx.JSON_KEY_AD_K, "invalidate", "destroy", "point", "inverse", "e", "(JZ)J", "Landroidx/compose/ui/geometry/MutableRect;", "rect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/geometry/MutableRect;Z)V", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "matrix", "c", "([F)V", "i", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "Landroidx/compose/ui/graphics/GraphicsContext;", "Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "J", "Z", "isDestroyed", "[F", "matrixCache", "inverseMatrixCache", "value", "l", TtmlNode.TAG_P, "(Z)V", "isDirty", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "", "I", "mutatedFields", "Landroidx/compose/ui/graphics/TransformOrigin;", "transformOrigin", "Landroidx/compose/ui/graphics/Outline;", "Landroidx/compose/ui/graphics/Outline;", "outline", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Path;", "tmpPath", "Landroidx/compose/ui/graphics/Paint;", "t", "Landroidx/compose/ui/graphics/Paint;", "softwareLayerPaint", "u", "drawnWithEnabledZ", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "v", "Lkotlin/jvm/functions/Function1;", "recordLambda", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GraphicsLayerOwnerLayer implements OwnedLayer, GraphicLayerInfo {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private GraphicsLayer graphicsLayer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final GraphicsContext context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function2 drawBlock;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Function0 invalidateParentLayer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isDestroyed;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float[] inverseMatrixCache;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Outline outline;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Path tmpPath;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Paint softwareLayerPaint;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean drawnWithEnabledZ;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long size = IntSizeKt.m23642a(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final float[] matrixCache = Matrix.m17995c(null, 1, null);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Density density = DensityKt.m23547b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final CanvasDrawScope scope = new CanvasDrawScope();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private long transformOrigin = TransformOrigin.INSTANCE.m18218a();

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Function1 recordLambda = new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.platform.GraphicsLayerOwnerLayer$recordLambda$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m21290b(DrawScope drawScope) {
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = this.f29144g;
            Canvas canvasMo18442e = drawScope.getDrawContext().mo18442e();
            Function2 function2 = graphicsLayerOwnerLayer.drawBlock;
            if (function2 != null) {
                function2.invoke(canvasMo18442e, drawScope.getDrawContext().getGraphicsLayer());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21290b((DrawScope) obj);
            return Unit.f175455a;
        }
    };

    public GraphicsLayerOwnerLayer(GraphicsLayer graphicsLayer, GraphicsContext graphicsContext, AndroidComposeView androidComposeView, Function2 function2, Function0 function0) {
        this.graphicsLayer = graphicsLayer;
        this.context = graphicsContext;
        this.ownerView = androidComposeView;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
    }

    /* JADX INFO: renamed from: m */
    private final void m21283m(Canvas canvas) {
        if (this.graphicsLayer.m18583i()) {
            Outline outlineM18586l = this.graphicsLayer.m18586l();
            if (outlineM18586l instanceof Outline.Rectangle) {
                AbstractC1562p0.m18741e(canvas, ((Outline.Rectangle) outlineM18586l).m18016b(), 0, 2, null);
                return;
            }
            if (!(outlineM18586l instanceof Outline.Rounded)) {
                if (outlineM18586l instanceof Outline.Generic) {
                    AbstractC1562p0.m18739c(canvas, ((Outline.Generic) outlineM18586l).getPath(), 0, 2, null);
                    return;
                }
                return;
            }
            Path pathM17686a = this.tmpPath;
            if (pathM17686a == null) {
                pathM17686a = AndroidPath_androidKt.m17686a();
                this.tmpPath = pathM17686a;
            }
            pathM17686a.reset();
            AbstractC1568q2.m18762d(pathM17686a, ((Outline.Rounded) outlineM18586l).getRoundRect(), null, 2, null);
            AbstractC1562p0.m18739c(canvas, pathM17686a, 0, 2, null);
        }
    }

    /* JADX INFO: renamed from: n */
    private final float[] m21284n() {
        float[] fArrM21285o = m21285o();
        float[] fArrM17995c = this.inverseMatrixCache;
        if (fArrM17995c == null) {
            fArrM17995c = Matrix.m17995c(null, 1, null);
            this.inverseMatrixCache = fArrM17995c;
        }
        if (InvertMatrixKt.m21307a(fArrM21285o, fArrM17995c)) {
            return fArrM17995c;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private final float[] m21285o() {
        m21288r();
        return this.matrixCache;
    }

    /* JADX INFO: renamed from: p */
    private final void m21286p(boolean z2) {
        if (z2 != this.isDirty) {
            this.isDirty = z2;
            this.ownerView.m20880C0(this, z2);
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m21287q() {
        if (Build.VERSION.SDK_INT >= 26) {
            WrapperRenderNodeLayerHelperMethods.f29393a.m21475a(this.ownerView);
        } else {
            this.ownerView.invalidate();
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m21288r() {
        GraphicsLayer graphicsLayer = this.graphicsLayer;
        long jM17545b = OffsetKt.m17478d(graphicsLayer.getPivotOffset()) ? SizeKt.m17545b(IntSizeKt.m23646e(this.size)) : graphicsLayer.getPivotOffset();
        Matrix.m18000h(this.matrixCache);
        float[] fArr = this.matrixCache;
        float[] fArrM17995c = Matrix.m17995c(null, 1, null);
        Matrix.m18009q(fArrM17995c, -Offset.m17462m(jM17545b), -Offset.m17463n(jM17545b), 0.0f, 4, null);
        Matrix.m18006n(fArr, fArrM17995c);
        float[] fArr2 = this.matrixCache;
        float[] fArrM17995c2 = Matrix.m17995c(null, 1, null);
        Matrix.m18009q(fArrM17995c2, graphicsLayer.m18596v(), graphicsLayer.m18597w(), 0.0f, 4, null);
        Matrix.m18001i(fArrM17995c2, graphicsLayer.m18588n());
        Matrix.m18002j(fArrM17995c2, graphicsLayer.m18589o());
        Matrix.m18003k(fArrM17995c2, graphicsLayer.m18590p());
        Matrix.m18005m(fArrM17995c2, graphicsLayer.m18591q(), graphicsLayer.m18592r(), 0.0f, 4, null);
        Matrix.m18006n(fArr2, fArrM17995c2);
        float[] fArr3 = this.matrixCache;
        float[] fArrM17995c3 = Matrix.m17995c(null, 1, null);
        Matrix.m18009q(fArrM17995c3, Offset.m17462m(jM17545b), Offset.m17463n(jM17545b), 0.0f, 4, null);
        Matrix.m18006n(fArr3, fArrM17995c3);
    }

    /* JADX INFO: renamed from: s */
    private final void m21289s() {
        Function0 function0;
        Outline outline = this.outline;
        if (outline == null) {
            return;
        }
        GraphicsLayerKt.m18644b(this.graphicsLayer, outline);
        if (!(outline instanceof Outline.Generic) || Build.VERSION.SDK_INT >= 33 || (function0 = this.invalidateParentLayer) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: a */
    public void mo20669a(Function2 drawBlock, Function0 invalidateParentLayer) {
        GraphicsContext graphicsContext = this.context;
        if (graphicsContext == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.graphicsLayer.getIsReleased()) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.graphicsLayer = graphicsContext.mo17168a();
        this.isDestroyed = false;
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
        this.transformOrigin = TransformOrigin.INSTANCE.m18218a();
        this.drawnWithEnabledZ = false;
        this.size = IntSizeKt.m23642a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: b */
    public void mo20670b(Canvas canvas, GraphicsLayer parentLayer) {
        android.graphics.Canvas canvasM17580d = AndroidCanvas_androidKt.m17580d(canvas);
        if (canvasM17580d.isHardwareAccelerated()) {
            mo20679k();
            this.drawnWithEnabledZ = this.graphicsLayer.m18593s() > 0.0f;
            DrawContext drawContext = this.scope.getDrawContext();
            drawContext.mo18446i(canvas);
            drawContext.mo18445h(parentLayer);
            GraphicsLayerKt.m18643a(this.scope, this.graphicsLayer);
            return;
        }
        float fM23601h = IntOffset.m23601h(this.graphicsLayer.getTopLeft());
        float fM23602i = IntOffset.m23602i(this.graphicsLayer.getTopLeft());
        float fM23637g = fM23601h + IntSize.m23637g(this.size);
        float fM23636f = fM23602i + IntSize.m23636f(this.size);
        if (this.graphicsLayer.m18581g() < 1.0f) {
            Paint paintM17633a = this.softwareLayerPaint;
            if (paintM17633a == null) {
                paintM17633a = AndroidPaint_androidKt.m17633a();
                this.softwareLayerPaint = paintM17633a;
            }
            paintM17633a.mo17621c(this.graphicsLayer.m18581g());
            canvasM17580d.saveLayer(fM23601h, fM23602i, fM23637g, fM23636f, paintM17633a.getInternalPaint());
        } else {
            canvas.mo17556e();
        }
        canvas.mo17554b(fM23601h, fM23602i);
        canvas.mo17571t(m21285o());
        if (this.graphicsLayer.m18583i()) {
            m21283m(canvas);
        }
        Function2 function2 = this.drawBlock;
        if (function2 != null) {
            function2.invoke(canvas, null);
        }
        canvas.mo17567p();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: c */
    public void mo20671c(float[] matrix) {
        Matrix.m18006n(matrix, m21285o());
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: d */
    public void mo20672d(MutableRect rect, boolean inverse) {
        if (!inverse) {
            Matrix.m17999g(m21285o(), rect);
            return;
        }
        float[] fArrM21284n = m21284n();
        if (fArrM21284n == null) {
            rect.m17444g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            Matrix.m17999g(fArrM21284n, rect);
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    public void destroy() {
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        m21286p(false);
        GraphicsContext graphicsContext = this.context;
        if (graphicsContext != null) {
            graphicsContext.mo17169b(this.graphicsLayer);
            this.ownerView.m20881M0(this);
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: e */
    public long mo20673e(long point, boolean inverse) {
        if (!inverse) {
            return Matrix.m17998f(m21285o(), point);
        }
        float[] fArrM21284n = m21284n();
        return fArrM21284n != null ? Matrix.m17998f(fArrM21284n, point) : Offset.INSTANCE.m17472a();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: f */
    public void mo20674f(long size) {
        if (IntSize.m23635e(size, this.size)) {
            return;
        }
        this.size = size;
        invalidate();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: g */
    public boolean mo20675g(long position) {
        float fM17462m = Offset.m17462m(position);
        float fM17463n = Offset.m17463n(position);
        if (this.graphicsLayer.m18583i()) {
            return ShapeContainingUtilKt.m21400c(this.graphicsLayer.m18586l(), fM17462m, fM17463n, null, null, 24, null);
        }
        return true;
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: h */
    public void mo20676h(ReusableGraphicsLayerScope scope) {
        boolean z2;
        int iM18540b;
        Function0 function0;
        int mutatedFields = scope.getMutatedFields() | this.mutatedFields;
        this.layoutDirection = scope.getLayoutDirection();
        this.density = scope.getGraphicsDensity();
        int i3 = mutatedFields & 4096;
        if (i3 != 0) {
            this.transformOrigin = scope.getTransformOrigin();
        }
        if ((mutatedFields & 1) != 0) {
            this.graphicsLayer.m18570U(scope.getScaleX());
        }
        if ((mutatedFields & 2) != 0) {
            this.graphicsLayer.m18571V(scope.getScaleY());
        }
        if ((mutatedFields & 4) != 0) {
            this.graphicsLayer.m18557G(scope.getAlpha());
        }
        if ((mutatedFields & 8) != 0) {
            this.graphicsLayer.m18575a0(scope.getTranslationX());
        }
        if ((mutatedFields & 16) != 0) {
            this.graphicsLayer.m18576b0(scope.getTranslationY());
        }
        if ((mutatedFields & 32) != 0) {
            this.graphicsLayer.m18572W(scope.getShadowElevation());
            if (scope.getShadowElevation() > 0.0f && !this.drawnWithEnabledZ && (function0 = this.invalidateParentLayer) != null) {
                function0.invoke();
            }
        }
        if ((mutatedFields & 64) != 0) {
            this.graphicsLayer.m18558H(scope.getAmbientShadowColor());
        }
        if ((mutatedFields & 128) != 0) {
            this.graphicsLayer.m18573Y(scope.getSpotShadowColor());
        }
        if ((mutatedFields & 1024) != 0) {
            this.graphicsLayer.m18568S(scope.getRotationZ());
        }
        if ((mutatedFields & 256) != 0) {
            this.graphicsLayer.m18566Q(scope.getRotationX());
        }
        if ((mutatedFields & 512) != 0) {
            this.graphicsLayer.m18567R(scope.getRotationY());
        }
        if ((mutatedFields & C13781a.f101803n) != 0) {
            this.graphicsLayer.m18559I(scope.getCameraDistance());
        }
        if (i3 != 0) {
            if (TransformOrigin.m18212e(this.transformOrigin, TransformOrigin.INSTANCE.m18218a())) {
                this.graphicsLayer.m18563M(Offset.INSTANCE.m17473b());
            } else {
                this.graphicsLayer.m18563M(OffsetKt.m17475a(TransformOrigin.m18213f(this.transformOrigin) * IntSize.m23637g(this.size), TransformOrigin.m18214g(this.transformOrigin) * IntSize.m23636f(this.size)));
            }
        }
        if ((mutatedFields & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            this.graphicsLayer.m18560J(scope.getClip());
        }
        if ((131072 & mutatedFields) != 0) {
            this.graphicsLayer.m18565P(scope.getRenderEffect());
        }
        if ((32768 & mutatedFields) != 0) {
            GraphicsLayer graphicsLayer = this.graphicsLayer;
            int compositingStrategy = scope.getCompositingStrategy();
            CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
            if (CompositingStrategy.m17879f(compositingStrategy, companion.m17883a())) {
                iM18540b = androidx.compose.p005ui.graphics.layer.CompositingStrategy.INSTANCE.m18539a();
            } else if (CompositingStrategy.m17879f(compositingStrategy, companion.m17885c())) {
                iM18540b = androidx.compose.p005ui.graphics.layer.CompositingStrategy.INSTANCE.m18541c();
            } else {
                if (!CompositingStrategy.m17879f(compositingStrategy, companion.m17884b())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iM18540b = androidx.compose.p005ui.graphics.layer.CompositingStrategy.INSTANCE.m18540b();
            }
            graphicsLayer.m18561K(iM18540b);
        }
        if (Intrinsics.m151739e(this.outline, scope.getOutline())) {
            z2 = false;
        } else {
            this.outline = scope.getOutline();
            m21289s();
            z2 = true;
        }
        this.mutatedFields = scope.getMutatedFields();
        if (mutatedFields != 0 || z2) {
            m21287q();
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: i */
    public void mo20677i(float[] matrix) {
        float[] fArrM21284n = m21284n();
        if (fArrM21284n != null) {
            Matrix.m18006n(matrix, fArrM21284n);
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    public void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        m21286p(true);
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: j */
    public void mo20678j(long position) {
        this.graphicsLayer.m18574Z(position);
        m21287q();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: k */
    public void mo20679k() {
        if (this.isDirty) {
            if (!TransformOrigin.m18212e(this.transformOrigin, TransformOrigin.INSTANCE.m18218a()) && !IntSize.m23635e(this.graphicsLayer.getSize(), this.size)) {
                this.graphicsLayer.m18563M(OffsetKt.m17475a(TransformOrigin.m18213f(this.transformOrigin) * IntSize.m23637g(this.size), TransformOrigin.m18214g(this.transformOrigin) * IntSize.m23636f(this.size)));
            }
            this.graphicsLayer.m18555B(this.density, this.layoutDirection, this.size, this.recordLambda);
            m21286p(false);
        }
    }
}
