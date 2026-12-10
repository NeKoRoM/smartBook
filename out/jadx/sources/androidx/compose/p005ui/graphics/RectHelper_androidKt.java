package androidx.compose.p005ui.graphics;

import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.p005ui.unit.IntRect;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/geometry/Rect;", "Landroid/graphics/Rect;", "a", "(Landroidx/compose/ui/geometry/Rect;)Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "c", "(Landroidx/compose/ui/geometry/Rect;)Landroid/graphics/RectF;", "e", "(Landroid/graphics/Rect;)Landroidx/compose/ui/geometry/Rect;", "f", "(Landroid/graphics/RectF;)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/IntRect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/unit/IntRect;)Landroid/graphics/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/IntRect;", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RectHelper_androidKt {
    /* JADX INFO: renamed from: a */
    public static final Rect m18083a(androidx.compose.p005ui.geometry.Rect rect) {
        return new Rect((int) rect.m17496o(), (int) rect.m17499r(), (int) rect.m17497p(), (int) rect.m17490i());
    }

    /* JADX INFO: renamed from: b */
    public static final Rect m18084b(IntRect intRect) {
        return new Rect(intRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), intRect.getTop(), intRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String(), intRect.getBottom());
    }

    /* JADX INFO: renamed from: c */
    public static final RectF m18085c(androidx.compose.p005ui.geometry.Rect rect) {
        return new RectF(rect.m17496o(), rect.m17499r(), rect.m17497p(), rect.m17490i());
    }

    /* JADX INFO: renamed from: d */
    public static final IntRect m18086d(Rect rect) {
        return new IntRect(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: e */
    public static final androidx.compose.p005ui.geometry.Rect m18087e(Rect rect) {
        return new androidx.compose.p005ui.geometry.Rect(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: f */
    public static final androidx.compose.p005ui.geometry.Rect m18088f(RectF rectF) {
        return new androidx.compose.p005ui.geometry.Rect(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
