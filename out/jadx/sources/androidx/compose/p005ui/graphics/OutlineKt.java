package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.CornerRadiusKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RoundRect;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aN\u0010\u0011\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aN\u0010\u0015\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u0013\u0010\u001e\u001a\u00020\u0018*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u001b*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Outline;", "outline", "", "a", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Outline;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Color;", "color", "", "alpha", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Outline;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/Brush;", "brush", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Outline;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Offset;", "h", "(Landroidx/compose/ui/geometry/Rect;)J", "Landroidx/compose/ui/geometry/Size;", "f", "Landroidx/compose/ui/geometry/RoundRect;", "i", "(Landroidx/compose/ui/geometry/RoundRect;)J", "g", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OutlineKt {
    /* JADX INFO: renamed from: a */
    public static final void m18019a(Path path, Outline outline) {
        if (outline instanceof Outline.Rectangle) {
            AbstractC1568q2.m18761c(path, ((Outline.Rectangle) outline).m18016b(), null, 2, null);
        } else if (outline instanceof Outline.Rounded) {
            AbstractC1568q2.m18762d(path, ((Outline.Rounded) outline).getRoundRect(), null, 2, null);
        } else {
            if (!(outline instanceof Outline.Generic)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC1568q2.m18760b(path, ((Outline.Generic) outline).getPath(), 0L, 2, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m18020b(DrawScope drawScope, Outline outline, Brush brush, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3) {
        Path path;
        if (outline instanceof Outline.Rectangle) {
            Rect rectM18016b = ((Outline.Rectangle) outline).m18016b();
            drawScope.mo18419m0(brush, m18026h(rectM18016b), m18024f(rectM18016b), f3, drawStyle, colorFilter, i3);
            return;
        }
        if (outline instanceof Outline.Rounded) {
            Outline.Rounded rounded = (Outline.Rounded) outline;
            path = rounded.getRoundRectPath();
            if (path == null) {
                RoundRect roundRect = rounded.getRoundRect();
                drawScope.mo18425z1(brush, m18027i(roundRect), m18025g(roundRect), CornerRadiusKt.m17435b(CornerRadius.m17428e(roundRect.getBottomLeftCornerRadius()), 0.0f, 2, null), f3, drawStyle, colorFilter, i3);
                return;
            }
        } else {
            if (!(outline instanceof Outline.Generic)) {
                throw new NoWhenBranchMatchedException();
            }
            path = ((Outline.Generic) outline).getPath();
        }
        drawScope.mo18416b0(path, brush, f3, drawStyle, colorFilter, i3);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m18021c(DrawScope drawScope, Outline outline, Brush brush, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
        float f4 = (i4 & 4) != 0 ? 1.0f : f3;
        if ((i4 & 8) != 0) {
            drawStyle = Fill.f26874a;
        }
        DrawStyle drawStyle2 = drawStyle;
        if ((i4 & 16) != 0) {
            colorFilter = null;
        }
        ColorFilter colorFilter2 = colorFilter;
        if ((i4 & 32) != 0) {
            i3 = DrawScope.INSTANCE.m18477a();
        }
        m18020b(drawScope, outline, brush, f4, drawStyle2, colorFilter2, i3);
    }

    /* JADX INFO: renamed from: d */
    public static final void m18022d(DrawScope drawScope, Outline outline, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3) {
        Path path;
        if (outline instanceof Outline.Rectangle) {
            Rect rectM18016b = ((Outline.Rectangle) outline).m18016b();
            drawScope.mo18422q1(j3, m18026h(rectM18016b), m18024f(rectM18016b), f3, drawStyle, colorFilter, i3);
            return;
        }
        if (outline instanceof Outline.Rounded) {
            Outline.Rounded rounded = (Outline.Rounded) outline;
            path = rounded.getRoundRectPath();
            if (path == null) {
                RoundRect roundRect = rounded.getRoundRect();
                drawScope.mo18417d1(j3, m18027i(roundRect), m18025g(roundRect), CornerRadiusKt.m17435b(CornerRadius.m17428e(roundRect.getBottomLeftCornerRadius()), 0.0f, 2, null), drawStyle, f3, colorFilter, i3);
                return;
            }
        } else {
            if (!(outline instanceof Outline.Generic)) {
                throw new NoWhenBranchMatchedException();
            }
            path = ((Outline.Generic) outline).getPath();
        }
        drawScope.mo18421o0(path, j3, f3, drawStyle, colorFilter, i3);
    }

    /* JADX INFO: renamed from: f */
    private static final long m18024f(Rect rect) {
        return SizeKt.m17544a(rect.m17503v(), rect.m17495n());
    }

    /* JADX INFO: renamed from: g */
    private static final long m18025g(RoundRect roundRect) {
        return SizeKt.m17544a(roundRect.m17521j(), roundRect.m17515d());
    }

    /* JADX INFO: renamed from: h */
    private static final long m18026h(Rect rect) {
        return OffsetKt.m17475a(rect.m17496o(), rect.m17499r());
    }

    /* JADX INFO: renamed from: i */
    private static final long m18027i(RoundRect roundRect) {
        return OffsetKt.m17475a(roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), roundRect.getTop());
    }
}
