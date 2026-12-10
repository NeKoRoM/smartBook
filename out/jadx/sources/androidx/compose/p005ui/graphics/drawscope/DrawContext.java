package androidx.compose.p005ui.graphics.drawscope;

import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\u00020\u00028&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawContext;", "", "Landroidx/compose/ui/geometry/Size;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "f", "(J)V", "size", "Landroidx/compose/ui/graphics/Canvas;", "<anonymous parameter 0>", "e", "()Landroidx/compose/ui/graphics/Canvas;", "i", "(Landroidx/compose/ui/graphics/Canvas;)V", "canvas", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "transform", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "a", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutDirection", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "c", "(Landroidx/compose/ui/unit/Density;)V", "density", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "g", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "h", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "graphicsLayer", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface DrawContext {
    /* JADX INFO: renamed from: a */
    void mo18438a(LayoutDirection layoutDirection);

    /* JADX INFO: renamed from: b */
    long mo18439b();

    /* JADX INFO: renamed from: c */
    void mo18440c(Density density);

    /* JADX INFO: renamed from: d */
    DrawTransform mo18441d();

    /* JADX INFO: renamed from: e */
    Canvas mo18442e();

    /* JADX INFO: renamed from: f */
    void mo18443f(long j3);

    /* JADX INFO: renamed from: g */
    GraphicsLayer mo18444g();

    Density getDensity();

    LayoutDirection getLayoutDirection();

    /* JADX INFO: renamed from: h */
    void mo18445h(GraphicsLayer graphicsLayer);

    /* JADX INFO: renamed from: i */
    void mo18446i(Canvas canvas);
}
