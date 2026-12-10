package ru.yoomoney.sdk.auth.api.passwordRecovery.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcess;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoverySuccessResponse;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryResponse;", "process", "Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;", YooMoneyAuth.KEY_TMX_SESSION_ID, "", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;Ljava/lang/String;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;", "getTmxSessionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PasswordRecoverySuccessResponse extends PasswordRecoveryResponse {

    @SerializedName("process")
    @NotNull
    private final PasswordRecoveryProcess process;

    @SerializedName(YooMoneyAuth.KEY_TMX_SESSION_ID)
    @Nullable
    private final String tmxSessionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoverySuccessResponse(@NotNull PasswordRecoveryProcess process, @Nullable String str) {
        super(null);
        Intrinsics.m151744j(process, "process");
        this.process = process;
        this.tmxSessionId = str;
    }

    public static /* synthetic */ PasswordRecoverySuccessResponse copy$default(PasswordRecoverySuccessResponse passwordRecoverySuccessResponse, PasswordRecoveryProcess passwordRecoveryProcess, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            passwordRecoveryProcess = passwordRecoverySuccessResponse.process;
        }
        if ((i3 & 2) != 0) {
            str = passwordRecoverySuccessResponse.tmxSessionId;
        }
        return passwordRecoverySuccessResponse.copy(passwordRecoveryProcess, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PasswordRecoveryProcess getProcess() {
        return this.process;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    @NotNull
    public final PasswordRecoverySuccessResponse copy(@NotNull PasswordRecoveryProcess process, @Nullable String tmxSessionId) {
        Intrinsics.m151744j(process, "process");
        return new PasswordRecoverySuccessResponse(process, tmxSessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordRecoverySuccessResponse)) {
            return false;
        }
        PasswordRecoverySuccessResponse passwordRecoverySuccessResponse = (PasswordRecoverySuccessResponse) other;
        return Intrinsics.m151739e(this.process, passwordRecoverySuccessResponse.process) && Intrinsics.m151739e(this.tmxSessionId, passwordRecoverySuccessResponse.tmxSessionId);
    }

    @NotNull
    public final PasswordRecoveryProcess getProcess() {
        return this.process;
    }

    @Nullable
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    public int hashCode() {
        int iHashCode = this.process.hashCode() * 31;
        String str = this.tmxSessionId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PasswordRecoverySuccessResponse(process=" + this.process + ", tmxSessionId=" + this.tmxSessionId + ")";
    }
}
