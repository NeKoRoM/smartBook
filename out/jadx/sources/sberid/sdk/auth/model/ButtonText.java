package sberid.sdk.auth.model;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import sberid.sdk.auth.R;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m150671d2 = {"Lsberid/sdk/auth/model/ButtonText;", "", "", "textType", "resID", "<init>", "(Ljava/lang/String;III)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public enum ButtonText {
    LOGIN(0, R.string.f194418e),
    LOGIN_SHORT(1, R.string.f194419f),
    CONTINUE(2, R.string.f194415b),
    FILL(3, R.string.f194416c);


    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int textType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int resID;

    ButtonText(int i3, int i4) {
        this.textType = i3;
        this.resID = i4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getResID() {
        return this.resID;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getTextType() {
        return this.textType;
    }
}
