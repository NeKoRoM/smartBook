package androidx.compose.p005ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AndroidCanvas;
import androidx.compose.p005ui.graphics.CanvasHolder;
import androidx.compose.p005ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawContextKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b%\b\u0000\u0018\u0000 G2\u00020\u0001:\u0001HB#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ@\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J7\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020$H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010\u001cR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102R\"\u00107\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b(\u0010\u001e\"\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R*\u0010?\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u00104\u001a\u0004\b=\u0010\u001e\"\u0004\b>\u00106R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR'\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010F¨\u0006I"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/ViewLayer;", "Landroid/view/View;", "ownerView", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "canvasDrawScope", "<init>", "(Landroid/view/View;Landroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "Landroid/graphics/Outline;", "outline", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Outline;)Z", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "drawBlock", "c", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", "invalidate", "()V", "hasOverlappingRendering", "()Z", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "changed", "", "l", "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", "forceLayout", "Landroid/view/View;", "getOwnerView", "()Landroid/view/View;", "Landroidx/compose/ui/graphics/CanvasHolder;", "getCanvasHolder", "()Landroidx/compose/ui/graphics/CanvasHolder;", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "f", "Z", "setInvalidated", "(Z)V", "isInvalidated", "g", "Landroid/graphics/Outline;", "layerOutline", "value", "h", "getCanUseCompositingLayer$ui_graphics_release", "setCanUseCompositingLayer$ui_graphics_release", "canUseCompositingLayer", "i", "Landroidx/compose/ui/unit/Density;", "j", "Landroidx/compose/ui/unit/LayoutDirection;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "m", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ViewLayer extends View {

    /* JADX INFO: renamed from: n */
    private static final ViewOutlineProvider f27059n = new ViewOutlineProvider() { // from class: androidx.compose.ui.graphics.layer.ViewLayer$Companion$LayerOutlineProvider$1
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (!(view instanceof ViewLayer) || (outline2 = ((ViewLayer) view).layerOutline) == null) {
                return;
            }
            outline.set(outline2);
        }
    };

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final View ownerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CanvasHolder canvasHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CanvasDrawScope canvasDrawScope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Outline layerOutline;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean canUseCompositingLayer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Density density;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private LayoutDirection layoutDirection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Function1 drawBlock;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private GraphicsLayer parentLayer;

    public ViewLayer(View view, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope) {
        super(view.getContext());
        this.ownerView = view;
        this.canvasHolder = canvasHolder;
        this.canvasDrawScope = canvasDrawScope;
        setOutlineProvider(f27059n);
        this.canUseCompositingLayer = true;
        this.density = DrawContextKt.m18458a();
        this.layoutDirection = LayoutDirection.Ltr;
        this.drawBlock = GraphicsLayerImpl.INSTANCE.m18641a();
        setWillNotDraw(false);
        setClipBounds(null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsInvalidated() {
        return this.isInvalidated;
    }

    /* JADX INFO: renamed from: c */
    public final void m18688c(Density density, LayoutDirection layoutDirection, GraphicsLayer parentLayer, Function1 drawBlock) {
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = drawBlock;
        this.parentLayer = parentLayer;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18689d(Outline outline) {
        this.layerOutline = outline;
        return OutlineUtils.f27046a.m18672a(this);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        CanvasHolder canvasHolder = this.canvasHolder;
        Canvas canvasM17575y = canvasHolder.getAndroidCanvas().getInternalCanvas();
        canvasHolder.getAndroidCanvas().m17576z(canvas);
        AndroidCanvas androidCanvasM17801a = canvasHolder.getAndroidCanvas();
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        Density density = this.density;
        LayoutDirection layoutDirection = this.layoutDirection;
        long jM17544a = SizeKt.m17544a(getWidth(), getHeight());
        GraphicsLayer graphicsLayer = this.parentLayer;
        Function1 function1 = this.drawBlock;
        Density density2 = canvasDrawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = canvasDrawScope.getDrawContext().getLayoutDirection();
        androidx.compose.p005ui.graphics.Canvas canvasMo18442e = canvasDrawScope.getDrawContext().mo18442e();
        long jMo18439b = canvasDrawScope.getDrawContext().mo18439b();
        GraphicsLayer graphicsLayerMo18444g = canvasDrawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContextMo18410C0 = canvasDrawScope.getDrawContext();
        drawContextMo18410C0.mo18440c(density);
        drawContextMo18410C0.mo18438a(layoutDirection);
        drawContextMo18410C0.mo18446i(androidCanvasM17801a);
        drawContextMo18410C0.mo18443f(jM17544a);
        drawContextMo18410C0.mo18445h(graphicsLayer);
        androidCanvasM17801a.mo17556e();
        try {
            function1.invoke(canvasDrawScope);
            androidCanvasM17801a.mo17567p();
            DrawContext drawContextMo18410C1 = canvasDrawScope.getDrawContext();
            drawContextMo18410C1.mo18440c(density2);
            drawContextMo18410C1.mo18438a(layoutDirection2);
            drawContextMo18410C1.mo18446i(canvasMo18442e);
            drawContextMo18410C1.mo18443f(jMo18439b);
            drawContextMo18410C1.mo18445h(graphicsLayerMo18444g);
            canvasHolder.getAndroidCanvas().m17576z(canvasM17575y);
            this.isInvalidated = false;
        } catch (Throwable th) {
            androidCanvasM17801a.mo17567p();
            DrawContext drawContextMo18410C2 = canvasDrawScope.getDrawContext();
            drawContextMo18410C2.mo18440c(density2);
            drawContextMo18410C2.mo18438a(layoutDirection2);
            drawContextMo18410C2.mo18446i(canvasMo18442e);
            drawContextMo18410C2.mo18443f(jMo18439b);
            drawContextMo18410C2.mo18445h(graphicsLayerMo18444g);
            throw th;
        }
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    /* JADX INFO: renamed from: getCanUseCompositingLayer$ui_graphics_release, reason: from getter */
    public final boolean getCanUseCompositingLayer() {
        return this.canUseCompositingLayer;
    }

    @NotNull
    public final CanvasHolder getCanvasHolder() {
        return this.canvasHolder;
    }

    @NotNull
    public final View getOwnerView() {
        return this.ownerView;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.canUseCompositingLayer;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        this.isInvalidated = true;
        super.invalidate();
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z2) {
        if (this.canUseCompositingLayer != z2) {
            this.canUseCompositingLayer = z2;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z2) {
        this.isInvalidated = z2;
    }
}
