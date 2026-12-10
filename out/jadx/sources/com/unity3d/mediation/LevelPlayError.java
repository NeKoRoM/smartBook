package com.unity3d.mediation;

import com.json.SdkError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.unity3d.mediation.LevelPlayInitError, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, m150671d2 = {"Lcom/unity3d/mediation/LevelPlayInitError;", "", "", "toString", "", "a", "I", "getErrorCode", "()I", "errorCode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;", "errorMessage", "<init>", "(ILjava/lang/String;)V", "Lcom/ironsource/dq;", "sdkError", "(Lcom/ironsource/dq;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class LevelPlayError {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int errorCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String errorMessage;

    public LevelPlayError(int i3, @NotNull String errorMessage) {
        Intrinsics.m151744j(errorMessage, "errorMessage");
        this.errorCode = i3;
        this.errorMessage = errorMessage;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayError(@NotNull SdkError sdkError) {
        this(sdkError.m94323c(), sdkError.m94324d());
        Intrinsics.m151744j(sdkError, "sdkError");
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public String toString() {
        return "LevelPlayError(errorCode=" + this.errorCode + ", errorMessage='" + this.errorMessage + "')";
    }
}
