package androidx.compose.p005ui.geometry;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a8\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a@\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001c\u001a\u00020\u000e*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0015\u0010 \u001a\u00020\u001d*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "radiusX", "radiusY", "Landroidx/compose/ui/geometry/RoundRect;", "a", "(FFFFFF)Landroidx/compose/ui/geometry/RoundRect;", "Landroidx/compose/ui/geometry/CornerRadius;", "cornerRadius", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFFJ)Landroidx/compose/ui/geometry/RoundRect;", "Landroidx/compose/ui/geometry/Rect;", "rect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/geometry/Rect;FF)Landroidx/compose/ui/geometry/RoundRect;", "e", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/RoundRect;", "topLeft", "topRight", "bottomRight", "bottomLeft", "c", "(Landroidx/compose/ui/geometry/Rect;JJJJ)Landroidx/compose/ui/geometry/RoundRect;", "f", "(Landroidx/compose/ui/geometry/RoundRect;)Landroidx/compose/ui/geometry/Rect;", "boundingRect", "", "g", "(Landroidx/compose/ui/geometry/RoundRect;)Z", "isSimple", "ui-geometry_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RoundRectKt {
    /* JADX INFO: renamed from: a */
    public static final RoundRect m17522a(float f3, float f4, float f5, float f6, float f7, float f8) {
        long jM17434a = CornerRadiusKt.m17434a(f7, f8);
        return new RoundRect(f3, f4, f5, f6, jM17434a, jM17434a, jM17434a, jM17434a, null);
    }

    /* JADX INFO: renamed from: b */
    public static final RoundRect m17523b(Rect rect, float f3, float f4) {
        return m17522a(rect.m17496o(), rect.m17499r(), rect.m17497p(), rect.m17490i(), f3, f4);
    }

    /* JADX INFO: renamed from: c */
    public static final RoundRect m17524c(Rect rect, long j3, long j4, long j5, long j6) {
        return new RoundRect(rect.m17496o(), rect.m17499r(), rect.m17497p(), rect.m17490i(), j3, j4, j5, j6, null);
    }

    /* JADX INFO: renamed from: d */
    public static final RoundRect m17525d(float f3, float f4, float f5, float f6, long j3) {
        return m17522a(f3, f4, f5, f6, CornerRadius.m17428e(j3), CornerRadius.m17429f(j3));
    }

    /* JADX INFO: renamed from: e */
    public static final RoundRect m17526e(Rect rect, long j3) {
        return m17523b(rect, CornerRadius.m17428e(j3), CornerRadius.m17429f(j3));
    }

    /* JADX INFO: renamed from: f */
    public static final Rect m17527f(RoundRect roundRect) {
        return new Rect(roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), roundRect.getTop(), roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String(), roundRect.getBottom());
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m17528g(RoundRect roundRect) {
        return CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == CornerRadius.m17429f(roundRect.getTopLeftCornerRadius()) && CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == CornerRadius.m17428e(roundRect.getTopRightCornerRadius()) && CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == CornerRadius.m17429f(roundRect.getTopRightCornerRadius()) && CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == CornerRadius.m17428e(roundRect.getBottomRightCornerRadius()) && CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == CornerRadius.m17429f(roundRect.getBottomRightCornerRadius()) && CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == CornerRadius.m17428e(roundRect.getBottomLeftCornerRadius()) && CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) == CornerRadius.m17429f(roundRect.getBottomLeftCornerRadius());
    }
}
