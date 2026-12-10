package androidx.compose.p005ui.platform;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.geometry.MutableRect;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.CanvasHolder;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.Paint;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0002\\]BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00128\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u0013J!\u0010&\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u0013J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u0013J\"\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020\u001cH\u0016¢\u0006\u0004\b0\u00101JW\u00102\u001a\u00020\f28\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u00020\f2\u0006\u00105\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001a\u00108\u001a\u00020\f2\u0006\u00105\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u00109\u001a\u0004\b:\u0010;RJ\u0010\r\u001a6\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010<R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010=R$\u0010B\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b!\u0010?\"\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010DR\u0016\u0010F\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010?R\u0016\u0010G\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010?R\u0018\u0010J\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020L0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010PR\u001c\u0010T\u001a\u00020R8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b@\u0010SR\u0014\u0010V\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006^"}, m150671d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", C13832nb.f102296q, "()V", "l", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "scope", "h", "(Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;)V", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "", "g", "(J)Z", "Landroidx/compose/ui/unit/IntSize;", "size", "f", "(J)V", "Landroidx/compose/ui/unit/IntOffset;", "j", "invalidate", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", CampaignEx.JSON_KEY_AD_K, "destroy", "point", "inverse", "e", "(JZ)J", "Landroidx/compose/ui/geometry/MutableRect;", "rect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/geometry/MutableRect;Z)V", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/Matrix;", "matrix", "c", "([F)V", "i", "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "value", "Z", "m", "(Z)V", "isDirty", "Landroidx/compose/ui/platform/OutlineResolver;", "Landroidx/compose/ui/platform/OutlineResolver;", "outlineResolver", "isDestroyed", "drawnWithZ", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Paint;", "softwareLayerPaint", "Landroidx/compose/ui/platform/LayerMatrixCache;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "Landroidx/compose/ui/platform/LayerMatrixCache;", "matrixCache", "Landroidx/compose/ui/graphics/CanvasHolder;", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/TransformOrigin;", "J", "transformOrigin", "Landroidx/compose/ui/platform/DeviceRenderNode;", "renderNode", "", "o", "I", "mutatedFields", TtmlNode.TAG_P, "Companion", "UniqueDrawingIdApi29", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RequiresApi
@SourceDebugExtension
public final class RenderNodeLayer implements OwnedLayer, GraphicLayerInfo {

    /* JADX INFO: renamed from: q */
    public static final int f29236q = 8;

    /* JADX INFO: renamed from: r */
    private static final Function2 f29237r = new Function2<DeviceRenderNode, Matrix, Unit>() { // from class: androidx.compose.ui.platform.RenderNodeLayer$Companion$getMatrix$1
        /* JADX INFO: renamed from: b */
        public final void m21368b(DeviceRenderNode deviceRenderNode, Matrix matrix) {
            deviceRenderNode.mo21241v(matrix);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m21368b((DeviceRenderNode) obj, (Matrix) obj2);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function2 drawBlock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Function0 invalidateParentLayer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isDestroyed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean drawnWithZ;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Paint softwareLayerPaint;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DeviceRenderNode renderNode;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final OutlineResolver outlineResolver = new OutlineResolver();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LayerMatrixCache matrixCache = new LayerMatrixCache(f29237r);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final CanvasHolder canvasHolder = new CanvasHolder();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long transformOrigin = TransformOrigin.INSTANCE.m18218a();

    @RequiresApi
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer$UniqueDrawingIdApi29;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Landroid/view/View;)J", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class UniqueDrawingIdApi29 {

        /* JADX INFO: renamed from: a */
        public static final UniqueDrawingIdApi29 f29252a = new UniqueDrawingIdApi29();

        private UniqueDrawingIdApi29() {
        }

        @JvmStatic
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static final long m21369a(@NotNull View view) {
            return view.getUniqueDrawingId();
        }
    }

    public RenderNodeLayer(AndroidComposeView androidComposeView, Function2 function2, Function0 function0) {
        this.ownerView = androidComposeView;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        DeviceRenderNode renderNodeApi29 = Build.VERSION.SDK_INT >= 29 ? new RenderNodeApi29(androidComposeView) : new RenderNodeApi23(androidComposeView);
        renderNodeApi29.mo21240u(true);
        renderNodeApi29.mo21236q(false);
        this.renderNode = renderNodeApi29;
    }

    /* JADX INFO: renamed from: l */
    private final void m21365l(Canvas canvas) {
        if (this.renderNode.mo21239t() || this.renderNode.getClipToBounds()) {
            this.outlineResolver.m21344a(canvas);
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m21366m(boolean z2) {
        if (z2 != this.isDirty) {
            this.isDirty = z2;
            this.ownerView.m20880C0(this, z2);
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m21367n() {
        if (Build.VERSION.SDK_INT >= 26) {
            WrapperRenderNodeLayerHelperMethods.f29393a.m21475a(this.ownerView);
        } else {
            this.ownerView.invalidate();
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: a */
    public void mo20669a(Function2 drawBlock, Function0 invalidateParentLayer) {
        m21366m(false);
        this.isDestroyed = false;
        this.drawnWithZ = false;
        this.transformOrigin = TransformOrigin.INSTANCE.m18218a();
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: b */
    public void mo20670b(Canvas canvas, GraphicsLayer parentLayer) {
        android.graphics.Canvas canvasM17580d = AndroidCanvas_androidKt.m17580d(canvas);
        if (canvasM17580d.isHardwareAccelerated()) {
            mo20679k();
            boolean z2 = this.renderNode.mo21219H() > 0.0f;
            this.drawnWithZ = z2;
            if (z2) {
                canvas.mo17568q();
            }
            this.renderNode.mo21221b(canvasM17580d);
            if (this.drawnWithZ) {
                canvas.mo17561j();
                return;
            }
            return;
        }
        float left = this.renderNode.getLeft();
        float fMo21215D = this.renderNode.getTop();
        float right = this.renderNode.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String();
        float fMo21243x = this.renderNode.getBottom();
        if (this.renderNode.mo21220a() < 1.0f) {
            Paint paintM17633a = this.softwareLayerPaint;
            if (paintM17633a == null) {
                paintM17633a = AndroidPaint_androidKt.m17633a();
                this.softwareLayerPaint = paintM17633a;
            }
            paintM17633a.mo17621c(this.renderNode.mo21220a());
            canvasM17580d.saveLayer(left, fMo21215D, right, fMo21243x, paintM17633a.getInternalPaint());
        } else {
            canvas.mo17556e();
        }
        canvas.mo17554b(left, fMo21215D);
        canvas.mo17571t(this.matrixCache.m21310b(this.renderNode));
        m21365l(canvas);
        Function2 function2 = this.drawBlock;
        if (function2 != null) {
            function2.invoke(canvas, null);
        }
        canvas.mo17567p();
        m21366m(false);
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: c */
    public void mo20671c(float[] matrix) {
        androidx.compose.p005ui.graphics.Matrix.m18006n(matrix, this.matrixCache.m21310b(this.renderNode));
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: d */
    public void mo20672d(MutableRect rect, boolean inverse) {
        if (!inverse) {
            androidx.compose.p005ui.graphics.Matrix.m17999g(this.matrixCache.m21310b(this.renderNode), rect);
            return;
        }
        float[] fArrM21309a = this.matrixCache.m21309a(this.renderNode);
        if (fArrM21309a == null) {
            rect.m17444g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            androidx.compose.p005ui.graphics.Matrix.m17999g(fArrM21309a, rect);
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    public void destroy() {
        if (this.renderNode.mo21232m()) {
            this.renderNode.mo21235p();
        }
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        m21366m(false);
        this.ownerView.m20883O0();
        this.ownerView.m20881M0(this);
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: e */
    public long mo20673e(long point, boolean inverse) {
        if (!inverse) {
            return androidx.compose.p005ui.graphics.Matrix.m17998f(this.matrixCache.m21310b(this.renderNode), point);
        }
        float[] fArrM21309a = this.matrixCache.m21309a(this.renderNode);
        return fArrM21309a != null ? androidx.compose.p005ui.graphics.Matrix.m17998f(fArrM21309a, point) : Offset.INSTANCE.m17472a();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: f */
    public void mo20674f(long size) {
        int iM23637g = IntSize.m23637g(size);
        int iM23636f = IntSize.m23636f(size);
        this.renderNode.mo21244y(TransformOrigin.m18213f(this.transformOrigin) * iM23637g);
        this.renderNode.mo21245z(TransformOrigin.m18214g(this.transformOrigin) * iM23636f);
        DeviceRenderNode deviceRenderNode = this.renderNode;
        if (deviceRenderNode.mo21213B(deviceRenderNode.getLeft(), this.renderNode.getTop(), this.renderNode.getLeft() + iM23637g, this.renderNode.getTop() + iM23636f)) {
            this.renderNode.mo21233n(this.outlineResolver.m21345b());
            invalidate();
            this.matrixCache.m21311c();
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: g */
    public boolean mo20675g(long position) {
        float fM17462m = Offset.m17462m(position);
        float fM17463n = Offset.m17463n(position);
        if (this.renderNode.getClipToBounds()) {
            return 0.0f <= fM17462m && fM17462m < ((float) this.renderNode.getWidth()) && 0.0f <= fM17463n && fM17463n < ((float) this.renderNode.getHeight());
        }
        if (this.renderNode.mo21239t()) {
            return this.outlineResolver.m21349f(position);
        }
        return true;
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: h */
    public void mo20676h(ReusableGraphicsLayerScope scope) {
        Function0 function0;
        int mutatedFields = scope.getMutatedFields() | this.mutatedFields;
        int i3 = mutatedFields & 4096;
        if (i3 != 0) {
            this.transformOrigin = scope.getTransformOrigin();
        }
        boolean z2 = false;
        boolean z3 = this.renderNode.mo21239t() && !this.outlineResolver.m21348e();
        if ((mutatedFields & 1) != 0) {
            this.renderNode.mo21228i(scope.getScaleX());
        }
        if ((mutatedFields & 2) != 0) {
            this.renderNode.mo21230k(scope.getScaleY());
        }
        if ((mutatedFields & 4) != 0) {
            this.renderNode.mo21222c(scope.getAlpha());
        }
        if ((mutatedFields & 8) != 0) {
            this.renderNode.mo21231l(scope.getTranslationX());
        }
        if ((mutatedFields & 16) != 0) {
            this.renderNode.mo21223d(scope.getTranslationY());
        }
        if ((mutatedFields & 32) != 0) {
            this.renderNode.mo21237r(scope.getShadowElevation());
        }
        if ((mutatedFields & 64) != 0) {
            this.renderNode.mo21216E(ColorKt.m17856j(scope.getAmbientShadowColor()));
        }
        if ((mutatedFields & 128) != 0) {
            this.renderNode.mo21218G(ColorKt.m17856j(scope.getSpotShadowColor()));
        }
        if ((mutatedFields & 1024) != 0) {
            this.renderNode.mo21227h(scope.getRotationZ());
        }
        if ((mutatedFields & 256) != 0) {
            this.renderNode.mo21225f(scope.getRotationX());
        }
        if ((mutatedFields & 512) != 0) {
            this.renderNode.mo21226g(scope.getRotationY());
        }
        if ((mutatedFields & C13781a.f101803n) != 0) {
            this.renderNode.mo21224e(scope.getCameraDistance());
        }
        if (i3 != 0) {
            this.renderNode.mo21244y(TransformOrigin.m18213f(this.transformOrigin) * this.renderNode.getWidth());
            this.renderNode.mo21245z(TransformOrigin.m18214g(this.transformOrigin) * this.renderNode.getHeight());
        }
        boolean z4 = scope.getClip() && scope.getShape() != RectangleShapeKt.m18089a();
        if ((mutatedFields & 24576) != 0) {
            this.renderNode.mo21212A(z4);
            this.renderNode.mo21236q(scope.getClip() && scope.getShape() == RectangleShapeKt.m18089a());
        }
        if ((131072 & mutatedFields) != 0) {
            this.renderNode.mo21229j(scope.getRenderEffect());
        }
        if ((32768 & mutatedFields) != 0) {
            this.renderNode.mo21234o(scope.getCompositingStrategy());
        }
        boolean zM21350h = this.outlineResolver.m21350h(scope.getOutline(), scope.getAlpha(), z4, scope.getShadowElevation(), scope.getSize());
        if (this.outlineResolver.getCacheIsDirty()) {
            this.renderNode.mo21233n(this.outlineResolver.m21345b());
        }
        if (z4 && !this.outlineResolver.m21348e()) {
            z2 = true;
        }
        if (z3 != z2 || (z2 && zM21350h)) {
            invalidate();
        } else {
            m21367n();
        }
        if (!this.drawnWithZ && this.renderNode.mo21219H() > 0.0f && (function0 = this.invalidateParentLayer) != null) {
            function0.invoke();
        }
        if ((mutatedFields & 7963) != 0) {
            this.matrixCache.m21311c();
        }
        this.mutatedFields = scope.getMutatedFields();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: i */
    public void mo20677i(float[] matrix) {
        float[] fArrM21309a = this.matrixCache.m21309a(this.renderNode);
        if (fArrM21309a != null) {
            androidx.compose.p005ui.graphics.Matrix.m18006n(matrix, fArrM21309a);
        }
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    public void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        m21366m(true);
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: j */
    public void mo20678j(long position) {
        int left = this.renderNode.getLeft();
        int iMo21215D = this.renderNode.getTop();
        int iM23601h = IntOffset.m23601h(position);
        int iM23602i = IntOffset.m23602i(position);
        if (left == iM23601h && iMo21215D == iM23602i) {
            return;
        }
        if (left != iM23601h) {
            this.renderNode.mo21242w(iM23601h - left);
        }
        if (iMo21215D != iM23602i) {
            this.renderNode.mo21238s(iM23602i - iMo21215D);
        }
        m21367n();
        this.matrixCache.m21311c();
    }

    @Override // androidx.compose.p005ui.node.OwnedLayer
    /* JADX INFO: renamed from: k */
    public void mo20679k() {
        if (this.isDirty || !this.renderNode.mo21232m()) {
            Path pathM21347d = (!this.renderNode.mo21239t() || this.outlineResolver.m21348e()) ? null : this.outlineResolver.m21347d();
            final Function2 function2 = this.drawBlock;
            if (function2 != null) {
                this.renderNode.mo21217F(this.canvasHolder, pathM21347d, new Function1<Canvas, Unit>() { // from class: androidx.compose.ui.platform.RenderNodeLayer$updateDisplayList$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m21370b(Canvas canvas) {
                        function2.invoke(canvas, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m21370b((Canvas) obj);
                        return Unit.f175455a;
                    }
                });
            }
            m21366m(false);
        }
    }
}
