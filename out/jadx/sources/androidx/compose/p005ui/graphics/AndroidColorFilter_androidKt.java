package androidx.compose.p005ui.graphics;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a&\u0010\t\u001a\u00060\u0001j\u0002`\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0001j\u0002`\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011*\f\b\u0000\u0010\u0012\"\u00020\u00012\u00020\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/ui/graphics/ColorFilter;", "Landroid/graphics/ColorFilter;", "c", "(Landroidx/compose/ui/graphics/ColorFilter;)Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "Landroidx/compose/ui/graphics/NativeColorFilter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JI)Landroid/graphics/ColorFilter;", "filter", "Landroidx/compose/ui/graphics/ColorMatrix;", "a", "(Landroid/graphics/ColorFilter;)[F", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "NativeColorFilter", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidColorFilter_androidKt {
    /* JADX INFO: renamed from: a */
    public static final float[] m17581a(ColorFilter colorFilter) {
        if ((colorFilter instanceof ColorMatrixColorFilter) && m17584d()) {
            return ColorMatrixFilterHelper.f26512a.m17863a((ColorMatrixColorFilter) colorFilter);
        }
        throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
    }

    /* JADX INFO: renamed from: b */
    public static final ColorFilter m17582b(long j3, int i3) {
        return Build.VERSION.SDK_INT >= 29 ? BlendModeColorFilterHelper.f26471a.m17784a(j3, i3) : new PorterDuffColorFilter(ColorKt.m17856j(j3), AndroidBlendMode_androidKt.m17549c(i3));
    }

    /* JADX INFO: renamed from: c */
    public static final ColorFilter m17583c(ColorFilter colorFilter) {
        return colorFilter.getNativeColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m17584d() {
        return 26 <= Build.VERSION.SDK_INT;
    }
}
