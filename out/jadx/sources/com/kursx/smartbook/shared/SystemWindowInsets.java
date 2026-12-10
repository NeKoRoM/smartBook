package com.kursx.smartbook.shared;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/SystemWindowInsets;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "()I", "c", "(I)V", "systemWindowInsetBottom", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "systemWindowInsetTop", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SystemWindowInsets {

    /* JADX INFO: renamed from: a */
    public static final SystemWindowInsets f117999a = new SystemWindowInsets();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static int systemWindowInsetBottom = -1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static int systemWindowInsetTop = -1;

    private SystemWindowInsets() {
    }

    /* JADX INFO: renamed from: a */
    public final int m108514a() {
        return systemWindowInsetBottom;
    }

    /* JADX INFO: renamed from: b */
    public final int m108515b() {
        return systemWindowInsetTop;
    }

    /* JADX INFO: renamed from: c */
    public final void m108516c(int i3) {
        systemWindowInsetBottom = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m108517d(int i3) {
        systemWindowInsetTop = i3;
    }
}
