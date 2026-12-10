package ru.yoomoney.sdk.auth.api.account.passwordChange.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.model.ProcessError;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordForgotErrorResponse;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordForgotResponse;", "error", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "(Lru/yoomoney/sdk/auth/api/model/ProcessError;)V", "getError", "()Lru/yoomoney/sdk/auth/api/model/ProcessError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PasswordChangeEnterPasswordForgotErrorResponse extends PasswordChangeEnterPasswordForgotResponse {

    @SerializedName("error")
    @NotNull
    private final ProcessError error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordChangeEnterPasswordForgotErrorResponse(@NotNull ProcessError error) {
        super(null);
        Intrinsics.m151744j(error, "error");
        this.error = error;
    }

    public static /* synthetic */ PasswordChangeEnterPasswordForgotErrorResponse copy$default(PasswordChangeEnterPasswordForgotErrorResponse passwordChangeEnterPasswordForgotErrorResponse, ProcessError processError, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            processError = passwordChangeEnterPasswordForgotErrorResponse.error;
        }
        return passwordChangeEnterPasswordForgotErrorResponse.copy(processError);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProcessError getError() {
        return this.error;
    }

    @NotNull
    public final PasswordChangeEnterPasswordForgotErrorResponse copy(@NotNull ProcessError error) {
        Intrinsics.m151744j(error, "error");
        return new PasswordChangeEnterPasswordForgotErrorResponse(error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PasswordChangeEnterPasswordForgotErrorResponse) && Intrinsics.m151739e(this.error, ((PasswordChangeEnterPasswordForgotErrorResponse) other).error);
    }

    @NotNull
    public final ProcessError getError() {
        return this.error;
    }

    public int hashCode() {
        return this.error.hashCode();
    }

    @NotNull
    public String toString() {
        return "PasswordChangeEnterPasswordForgotErrorResponse(error=" + this.error + ")";
    }
}
