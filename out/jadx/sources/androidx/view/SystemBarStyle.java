package androidx.view;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u00072\u00020\u0001:\u0001\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\t\u001a\u0004\b\b\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m150671d2 = {"Landroidx/activity/SystemBarStyle;", "", "", "isDark", "", "c", "(Z)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "I", "lightScrim", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "darkScrim", "nightMode", "Companion", "activity_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SystemBarStyle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int lightScrim;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int darkScrim;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int nightMode;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDarkScrim() {
        return this.darkScrim;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getNightMode() {
        return this.nightMode;
    }

    /* JADX INFO: renamed from: c */
    public final int m341c(boolean isDark) {
        return isDark ? this.darkScrim : this.lightScrim;
    }

    /* JADX INFO: renamed from: d */
    public final int m342d(boolean isDark) {
        if (this.nightMode == 0) {
            return 0;
        }
        return isDark ? this.darkScrim : this.lightScrim;
    }
}
