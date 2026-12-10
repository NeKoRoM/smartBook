package sberid.sdk.auth.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m150671d2 = {"Lsberid/sdk/auth/model/ButtonType;", "", "", "buttonType", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "()I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public enum ButtonType {
    DEFAULT_TYPE(0),
    WHITE_TYPE(1);


    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int buttonType;

    ButtonType(int i3) {
        this.buttonType = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getButtonType() {
        return this.buttonType;
    }
}
