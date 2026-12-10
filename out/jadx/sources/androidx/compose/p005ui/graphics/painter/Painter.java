package androidx.compose.p005ui.graphics.painter;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0014H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ2\u0010!\u001a\u00020\t*\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010)R%\u0010-\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0*¢\u0006\u0002\b+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u001a\u00100\u001a\u00020\u001f8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b.\u0010/\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00061"}, m150671d2 = {"Landroidx/compose/ui/graphics/painter/Painter;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Paint;", "j", "()Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "", "e", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "", "alpha", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(F)V", "Landroidx/compose/ui/unit/LayoutDirection;", "rtl", "f", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "a", "(F)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "layoutDirection", "c", "(Landroidx/compose/ui/unit/LayoutDirection;)Z", "Landroidx/compose/ui/geometry/Size;", "size", "g", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLandroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/Paint;", "layerPaint", "Z", "useLayer", "Landroidx/compose/ui/graphics/ColorFilter;", "F", "Landroidx/compose/ui/unit/LayoutDirection;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "drawLambda", "i", "()J", "intrinsicSize", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class Painter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Paint layerPaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean useLayer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ColorFilter colorFilter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function1 drawLambda = new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.graphics.painter.Painter$drawLambda$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m18755b(DrawScope drawScope) {
            this.f27097g.mo18747k(drawScope);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m18755b((DrawScope) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: d */
    private final void m18748d(float alpha) {
        if (this.alpha == alpha) {
            return;
        }
        if (!mo18744a(alpha)) {
            if (alpha == 1.0f) {
                Paint paint = this.layerPaint;
                if (paint != null) {
                    paint.mo17621c(alpha);
                }
                this.useLayer = false;
            } else {
                m18752j().mo17621c(alpha);
                this.useLayer = true;
            }
        }
        this.alpha = alpha;
    }

    /* JADX INFO: renamed from: e */
    private final void m18749e(ColorFilter colorFilter) {
        if (Intrinsics.m151739e(this.colorFilter, colorFilter)) {
            return;
        }
        if (!mo18745b(colorFilter)) {
            if (colorFilter == null) {
                Paint paint = this.layerPaint;
                if (paint != null) {
                    paint.mo17617I(null);
                }
                this.useLayer = false;
            } else {
                m18752j().mo17617I(colorFilter);
                this.useLayer = true;
            }
        }
        this.colorFilter = colorFilter;
    }

    /* JADX INFO: renamed from: f */
    private final void m18750f(LayoutDirection rtl) {
        if (this.layoutDirection != rtl) {
            m18753c(rtl);
            this.layoutDirection = rtl;
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m18751h(Painter painter, DrawScope drawScope, long j3, float f3, ColorFilter colorFilter, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: draw-x_KDEd0");
        }
        float f4 = (i3 & 2) != 0 ? 1.0f : f3;
        if ((i3 & 4) != 0) {
            colorFilter = null;
        }
        painter.m18754g(drawScope, j3, f4, colorFilter);
    }

    /* JADX INFO: renamed from: j */
    private final Paint m18752j() {
        Paint paint = this.layerPaint;
        if (paint != null) {
            return paint;
        }
        Paint paintM17633a = AndroidPaint_androidKt.m17633a();
        this.layerPaint = paintM17633a;
        return paintM17633a;
    }

    /* JADX INFO: renamed from: a */
    protected boolean mo18744a(float alpha) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    protected boolean mo18745b(ColorFilter colorFilter) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    protected boolean m18753c(LayoutDirection layoutDirection) {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m18754g(DrawScope drawScope, long j3, float f3, ColorFilter colorFilter) {
        m18748d(f3);
        m18749e(colorFilter);
        m18750f(drawScope.getLayoutDirection());
        float fM17537i = Size.m17537i(drawScope.mo18415b()) - Size.m17537i(j3);
        float fM17535g = Size.m17535g(drawScope.mo18415b()) - Size.m17535g(j3);
        drawScope.getDrawContext().mo18441d().mo18455g(0.0f, 0.0f, fM17537i, fM17535g);
        if (f3 > 0.0f) {
            try {
                if (Size.m17537i(j3) > 0.0f && Size.m17535g(j3) > 0.0f) {
                    if (this.useLayer) {
                        Rect rectM17511c = RectKt.m17511c(Offset.INSTANCE.m17474c(), SizeKt.m17544a(Size.m17537i(j3), Size.m17535g(j3)));
                        Canvas canvasMo18442e = drawScope.getDrawContext().mo18442e();
                        try {
                            canvasMo18442e.mo17560i(rectM17511c, m18752j());
                            mo18747k(drawScope);
                            canvasMo18442e.mo17567p();
                        } catch (Throwable th) {
                            canvasMo18442e.mo17567p();
                            throw th;
                        }
                    } else {
                        mo18747k(drawScope);
                    }
                }
            } catch (Throwable th2) {
                drawScope.getDrawContext().mo18441d().mo18455g(-0.0f, -0.0f, -fM17537i, -fM17535g);
                throw th2;
            }
        }
        drawScope.getDrawContext().mo18441d().mo18455g(-0.0f, -0.0f, -fM17537i, -fM17535g);
    }

    /* JADX INFO: renamed from: i */
    public abstract long mo18746i();

    /* JADX INFO: renamed from: k */
    protected abstract void mo18747k(DrawScope drawScope);
}
