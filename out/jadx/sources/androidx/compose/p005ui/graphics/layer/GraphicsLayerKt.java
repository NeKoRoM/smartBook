package androidx.compose.p005ui.graphics.layer;

import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.RoundRect;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "graphicsLayer", "", "a", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroidx/compose/ui/graphics/Outline;", "outline", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Landroidx/compose/ui/graphics/Outline;)V", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GraphicsLayerKt {
    /* JADX INFO: renamed from: a */
    public static final void m18643a(DrawScope drawScope, GraphicsLayer graphicsLayer) {
        graphicsLayer.m18579e(drawScope.getDrawContext().mo18442e(), drawScope.getDrawContext().getGraphicsLayer());
    }

    /* JADX INFO: renamed from: b */
    public static final void m18644b(GraphicsLayer graphicsLayer, Outline outline) {
        if (outline instanceof Outline.Rectangle) {
            Outline.Rectangle rectangle = (Outline.Rectangle) outline;
            graphicsLayer.m18564O(OffsetKt.m17475a(rectangle.m18016b().m17496o(), rectangle.m18016b().m17499r()), SizeKt.m17544a(rectangle.m18016b().m17503v(), rectangle.m18016b().m17495n()));
            return;
        }
        if (outline instanceof Outline.Generic) {
            graphicsLayer.m18562L(((Outline.Generic) outline).getPath());
            return;
        }
        if (outline instanceof Outline.Rounded) {
            Outline.Rounded rounded = (Outline.Rounded) outline;
            if (rounded.getRoundRectPath() != null) {
                graphicsLayer.m18562L(rounded.getRoundRectPath());
            } else {
                RoundRect roundRect = rounded.getRoundRect();
                graphicsLayer.m18569T(OffsetKt.m17475a(roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), roundRect.getTop()), SizeKt.m17544a(roundRect.m17521j(), roundRect.m17515d()), CornerRadius.m17428e(roundRect.getBottomLeftCornerRadius()));
            }
        }
    }
}
