package sberid.sdk.auth.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import sberid.sdk.auth.R;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m150671d2 = {"Lsberid/sdk/auth/model/VersionSDKMessage;", "", "", "logMessageRes", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "()I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public enum VersionSDKMessage {
    ERROR(R.string.f194421h),
    WARNING(R.string.f194423j),
    INFO(R.string.f194422i),
    CURRENT(0);


    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int logMessageRes;

    VersionSDKMessage(int i3) {
        this.logMessageRes = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getLogMessageRes() {
        return this.logMessageRes;
    }
}
