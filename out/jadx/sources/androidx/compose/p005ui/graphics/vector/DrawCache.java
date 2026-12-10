package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.CanvasKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.ImageBitmapConfig;
import androidx.compose.p005ui.graphics.ImageBitmapKt;
import androidx.compose.p005ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007JI\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0002\b\u0011ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010#\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u001c\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/DrawCache;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "a", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "config", "Landroidx/compose/ui/unit/IntSize;", "size", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IJLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Lkotlin/jvm/functions/Function1;)V", "target", "", "alpha", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "c", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FLandroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/graphics/ImageBitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/graphics/ImageBitmap;", "setMCachedImage", "(Landroidx/compose/ui/graphics/ImageBitmap;)V", "getMCachedImage$annotations", "mCachedImage", "Landroidx/compose/ui/graphics/Canvas;", "Landroidx/compose/ui/graphics/Canvas;", "cachedCanvas", "Landroidx/compose/ui/unit/Density;", "scopeDensity", "Landroidx/compose/ui/unit/LayoutDirection;", "e", "J", "f", "I", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "g", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "cacheScope", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DrawCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private ImageBitmap mCachedImage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Canvas cachedCanvas;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Density scopeDensity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long size = IntSize.INSTANCE.m23641a();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int config = ImageBitmapConfig.INSTANCE.m17954b();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CanvasDrawScope cacheScope = new CanvasDrawScope();

    /* JADX INFO: renamed from: a */
    private final void m18782a(DrawScope drawScope) {
        DrawScope.CC.m18473o(drawScope, Color.INSTANCE.m17837a(), 0L, 0L, 0.0f, null, null, BlendMode.INSTANCE.m17757a(), 62, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m18783b(int config, long size, Density density, LayoutDirection layoutDirection, Function1 block) {
        this.scopeDensity = density;
        this.layoutDirection = layoutDirection;
        ImageBitmap imageBitmapM17959b = this.mCachedImage;
        Canvas canvasM17802a = this.cachedCanvas;
        if (imageBitmapM17959b == null || canvasM17802a == null || IntSize.m23637g(size) > imageBitmapM17959b.getWidth() || IntSize.m23636f(size) > imageBitmapM17959b.getHeight() || !ImageBitmapConfig.m17949i(this.config, config)) {
            imageBitmapM17959b = ImageBitmapKt.m17959b(IntSize.m23637g(size), IntSize.m23636f(size), config, false, null, 24, null);
            canvasM17802a = CanvasKt.m17802a(imageBitmapM17959b);
            this.mCachedImage = imageBitmapM17959b;
            this.cachedCanvas = canvasM17802a;
            this.config = config;
        }
        this.size = size;
        CanvasDrawScope canvasDrawScope = this.cacheScope;
        long jM23646e = IntSizeKt.m23646e(size);
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope.getDrawParams();
        Density density2 = drawParams.getDensity();
        LayoutDirection layoutDirection2 = drawParams.getLayoutDirection();
        Canvas canvas = drawParams.getCanvas();
        long size2 = drawParams.getSize();
        CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.getDrawParams();
        drawParams2.m18435j(density);
        drawParams2.m18436k(layoutDirection);
        drawParams2.m18434i(canvasM17802a);
        drawParams2.m18437l(jM23646e);
        canvasM17802a.mo17556e();
        m18782a(canvasDrawScope);
        block.invoke(canvasDrawScope);
        canvasM17802a.mo17567p();
        CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope.getDrawParams();
        drawParams3.m18435j(density2);
        drawParams3.m18436k(layoutDirection2);
        drawParams3.m18434i(canvas);
        drawParams3.m18437l(size2);
        imageBitmapM17959b.mo17599a();
    }

    /* JADX INFO: renamed from: c */
    public final void m18784c(DrawScope target, float alpha, ColorFilter colorFilter) {
        ImageBitmap imageBitmap = this.mCachedImage;
        if (!(imageBitmap != null)) {
            InlineClassHelperKt.m19569b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        DrawScope.CC.m18465g(target, imageBitmap, 0L, this.size, 0L, 0L, alpha, null, colorFilter, 0, 0, 858, null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ImageBitmap getMCachedImage() {
        return this.mCachedImage;
    }
}
