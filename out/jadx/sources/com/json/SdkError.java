package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.dq, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0003B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0013\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\b\u001a\u00020\u0004HÖ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/dq;", "", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "errorCode", "errorMessage", "toString", "hashCode", "other", "", "equals", "I", "c", "()I", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "<init>", "(ILjava/lang/String;)V", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class SdkError {

    /* JADX INFO: renamed from: d */
    public static final int f99930d = 2070;

    /* JADX INFO: renamed from: e */
    public static final int f99931e = 2080;

    /* JADX INFO: renamed from: f */
    public static final int f99932f = 2090;

    /* JADX INFO: renamed from: g */
    public static final int f99933g = 2100;

    /* JADX INFO: renamed from: h */
    public static final int f99934h = 2110;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int errorCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String errorMessage;

    public SdkError(int i3, @NotNull String errorMessage) {
        Intrinsics.m151744j(errorMessage, "errorMessage");
        this.errorCode = i3;
        this.errorMessage = errorMessage;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SdkError(@NotNull IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        int errorCode = error.getErrorCode();
        String errorMessage = error.getErrorMessage();
        Intrinsics.m151743i(errorMessage, "error.errorMessage");
        this(errorCode, errorMessage);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ SdkError m94319a(SdkError sdkError, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = sdkError.errorCode;
        }
        if ((i4 & 2) != 0) {
            str = sdkError.errorMessage;
        }
        return sdkError.m94321a(i3, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final SdkError m94321a(int errorCode, @NotNull String errorMessage) {
        Intrinsics.m151744j(errorMessage, "errorMessage");
        return new SdkError(errorCode, errorMessage);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: c */
    public final int m94323c() {
        return this.errorCode;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m94324d() {
        return this.errorMessage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdkError)) {
            return false;
        }
        SdkError sdkError = (SdkError) other;
        return this.errorCode == sdkError.errorCode && Intrinsics.m151739e(this.errorMessage, sdkError.errorMessage);
    }

    public int hashCode() {
        return (this.errorCode * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "SdkError(errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ')';
    }
}
