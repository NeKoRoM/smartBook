package androidx.core.app;

import android.content.res.Configuration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Landroidx/core/app/PictureInPictureModeChangedInfo;", "", "", "isInPictureInPictureMode", "<init>", "(Z)V", "Landroid/content/res/Configuration;", "newConfig", "(ZLandroid/content/res/Configuration;)V", "a", "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/res/Configuration;", "newConfiguration", "core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PictureInPictureModeChangedInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isInPictureInPictureMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Configuration newConfiguration;

    public PictureInPictureModeChangedInfo(boolean z2) {
        this.isInPictureInPictureMode = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PictureInPictureModeChangedInfo(boolean z2, Configuration newConfig) {
        this(z2);
        Intrinsics.m151744j(newConfig, "newConfig");
        this.newConfiguration = newConfig;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsInPictureInPictureMode() {
        return this.isInPictureInPictureMode;
    }
}
