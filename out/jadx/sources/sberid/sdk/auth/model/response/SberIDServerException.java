package sberid.sdk.auth.model.response;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, m150671d2 = {"Lsberid/sdk/auth/model/response/SberIDServerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "httpCode", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "getHttpCode", "()Ljava/lang/Integer;", "c", "Ljava/lang/String;", "getMessage", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class SberIDServerException extends Exception {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Integer httpCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String message;

    /* JADX WARN: Multi-variable type inference failed */
    public SberIDServerException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public SberIDServerException(Integer num, String str) {
        this.httpCode = num;
        this.message = str;
    }

    public /* synthetic */ SberIDServerException(Integer num, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? null : str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SberIDServerException)) {
            return false;
        }
        SberIDServerException sberIDServerException = (SberIDServerException) other;
        return Intrinsics.m151739e(this.httpCode, sberIDServerException.httpCode) && Intrinsics.m151739e(getMessage(), sberIDServerException.getMessage());
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        Integer num = this.httpCode;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        String message = getMessage();
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "SberIDServerException(httpCode=" + this.httpCode + ", message=" + getMessage() + ")";
    }
}
