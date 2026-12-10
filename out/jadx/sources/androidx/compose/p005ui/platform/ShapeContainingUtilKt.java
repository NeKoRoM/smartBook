package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RoundRect;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathOperation;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\b*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a:\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m150671d2 = {"Landroidx/compose/ui/graphics/Outline;", "outline", "", "x", "y", "Landroidx/compose/ui/graphics/Path;", "tmpTouchPointPath", "tmpOpPath", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/Outline;FFLandroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;)Z", "Landroidx/compose/ui/geometry/Rect;", "rect", "e", "(Landroidx/compose/ui/geometry/Rect;FF)Z", "Landroidx/compose/ui/graphics/Outline$Rounded;", "touchPointPath", "opPath", "f", "(Landroidx/compose/ui/graphics/Outline$Rounded;FFLandroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;)Z", "Landroidx/compose/ui/geometry/RoundRect;", "a", "(Landroidx/compose/ui/geometry/RoundRect;)Z", "Landroidx/compose/ui/geometry/CornerRadius;", "cornerRadius", "centerX", "centerY", "g", "(FFJFF)Z", "path", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/Path;FFLandroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ShapeContainingUtilKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m21398a(RoundRect roundRect) {
        return CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) + CornerRadius.m17428e(roundRect.getTopRightCornerRadius()) <= roundRect.m17521j() && CornerRadius.m17428e(roundRect.getBottomLeftCornerRadius()) + CornerRadius.m17428e(roundRect.getBottomRightCornerRadius()) <= roundRect.m17521j() && CornerRadius.m17429f(roundRect.getTopLeftCornerRadius()) + CornerRadius.m17429f(roundRect.getBottomLeftCornerRadius()) <= roundRect.m17515d() && CornerRadius.m17429f(roundRect.getTopRightCornerRadius()) + CornerRadius.m17429f(roundRect.getBottomRightCornerRadius()) <= roundRect.m17515d();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21399b(Outline outline, float f3, float f4, Path path, Path path2) {
        if (outline instanceof Outline.Rectangle) {
            return m21402e(((Outline.Rectangle) outline).m18016b(), f3, f4);
        }
        if (outline instanceof Outline.Rounded) {
            return m21403f((Outline.Rounded) outline, f3, f4, path, path2);
        }
        if (outline instanceof Outline.Generic) {
            return m21401d(((Outline.Generic) outline).getPath(), f3, f4, path, path2);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m21400c(Outline outline, float f3, float f4, Path path, Path path2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            path = null;
        }
        if ((i3 & 16) != 0) {
            path2 = null;
        }
        return m21399b(outline, f3, f4, path, path2);
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m21401d(Path path, float f3, float f4, Path path2, Path path3) {
        Rect rect = new Rect(f3 - 0.005f, f4 - 0.005f, f3 + 0.005f, f4 + 0.005f);
        if (path2 == null) {
            path2 = AndroidPath_androidKt.m17686a();
        }
        AbstractC1568q2.m18761c(path2, rect, null, 2, null);
        if (path3 == null) {
            path3 = AndroidPath_androidKt.m17686a();
        }
        path3.mo17670o(path, path2, PathOperation.INSTANCE.m18063b());
        boolean zIsEmpty = path3.isEmpty();
        path3.reset();
        path2.reset();
        return !zIsEmpty;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m21402e(Rect rect, float f3, float f4) {
        return rect.m17496o() <= f3 && f3 < rect.m17497p() && rect.m17499r() <= f4 && f4 < rect.m17490i();
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m21403f(Outline.Rounded rounded, float f3, float f4, Path path, Path path2) {
        RoundRect roundRect = rounded.getRoundRect();
        if (f3 < roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String() || f3 >= roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() || f4 < roundRect.getTop() || f4 >= roundRect.getBottom()) {
            return false;
        }
        if (!m21398a(roundRect)) {
            Path pathM17686a = path2 == null ? AndroidPath_androidKt.m17686a() : path2;
            AbstractC1568q2.m18762d(pathM17686a, roundRect, null, 2, null);
            return m21401d(pathM17686a, f3, f4, path, path2);
        }
        float fM17428e = CornerRadius.m17428e(roundRect.getTopLeftCornerRadius()) + roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String();
        float fM17429f = CornerRadius.m17429f(roundRect.getTopLeftCornerRadius()) + roundRect.getTop();
        float f5 = roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() - CornerRadius.m17428e(roundRect.getTopRightCornerRadius());
        float fM17429f2 = CornerRadius.m17429f(roundRect.getTopRightCornerRadius()) + roundRect.getTop();
        float f6 = roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() - CornerRadius.m17428e(roundRect.getBottomRightCornerRadius());
        float bottom = roundRect.getBottom() - CornerRadius.m17429f(roundRect.getBottomRightCornerRadius());
        float bottom2 = roundRect.getBottom() - CornerRadius.m17429f(roundRect.getBottomLeftCornerRadius());
        float fM17428e2 = CornerRadius.m17428e(roundRect.getBottomLeftCornerRadius()) + roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String();
        if (f3 < fM17428e && f4 < fM17429f) {
            return m21404g(f3, f4, roundRect.getTopLeftCornerRadius(), fM17428e, fM17429f);
        }
        if (f3 < fM17428e2 && f4 > bottom2) {
            return m21404g(f3, f4, roundRect.getBottomLeftCornerRadius(), fM17428e2, bottom2);
        }
        if (f3 > f5 && f4 < fM17429f2) {
            return m21404g(f3, f4, roundRect.getTopRightCornerRadius(), f5, fM17429f2);
        }
        if (f3 <= f6 || f4 <= bottom) {
            return true;
        }
        return m21404g(f3, f4, roundRect.getBottomRightCornerRadius(), f6, bottom);
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m21404g(float f3, float f4, long j3, float f5, float f6) {
        float f7 = f3 - f5;
        float f8 = f4 - f6;
        float fM17428e = CornerRadius.m17428e(j3);
        float fM17429f = CornerRadius.m17429f(j3);
        return ((f7 * f7) / (fM17428e * fM17428e)) + ((f8 * f8) / (fM17429f * fM17429f)) <= 1.0f;
    }
}
