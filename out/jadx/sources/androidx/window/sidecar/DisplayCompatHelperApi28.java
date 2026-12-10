package androidx.window.sidecar;

import android.view.DisplayCutout;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, m150671d2 = {"Landroidx/window/layout/DisplayCompatHelperApi28;", "", "<init>", "()V", "Landroid/view/DisplayCutout;", "displayCutout", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/DisplayCutout;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "a", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class DisplayCompatHelperApi28 {

    /* JADX INFO: renamed from: a */
    public static final DisplayCompatHelperApi28 f48535a = new DisplayCompatHelperApi28();

    private DisplayCompatHelperApi28() {
    }

    /* JADX INFO: renamed from: a */
    public final int m41689a(DisplayCutout displayCutout) {
        Intrinsics.m151744j(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetBottom();
    }

    /* JADX INFO: renamed from: b */
    public final int m41690b(DisplayCutout displayCutout) {
        Intrinsics.m151744j(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetLeft();
    }

    /* JADX INFO: renamed from: c */
    public final int m41691c(DisplayCutout displayCutout) {
        Intrinsics.m151744j(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetRight();
    }

    /* JADX INFO: renamed from: d */
    public final int m41692d(DisplayCutout displayCutout) {
        Intrinsics.m151744j(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetTop();
    }
}
