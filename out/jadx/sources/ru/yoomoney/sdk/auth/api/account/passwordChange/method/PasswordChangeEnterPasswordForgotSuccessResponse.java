package ru.yoomoney.sdk.auth.api.account.passwordChange.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordProcess;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordForgotSuccessResponse;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordForgotResponse;", "process", "Lru/yoomoney/sdk/auth/api/account/model/ChangePasswordProcess;", "(Lru/yoomoney/sdk/auth/api/account/model/ChangePasswordProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/account/model/ChangePasswordProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PasswordChangeEnterPasswordForgotSuccessResponse extends PasswordChangeEnterPasswordForgotResponse {

    @SerializedName("process")
    @NotNull
    private final ChangePasswordProcess process;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordChangeEnterPasswordForgotSuccessResponse(@NotNull ChangePasswordProcess process) {
        super(null);
        Intrinsics.m151744j(process, "process");
        this.process = process;
    }

    public static /* synthetic */ PasswordChangeEnterPasswordForgotSuccessResponse copy$default(PasswordChangeEnterPasswordForgotSuccessResponse passwordChangeEnterPasswordForgotSuccessResponse, ChangePasswordProcess changePasswordProcess, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            changePasswordProcess = passwordChangeEnterPasswordForgotSuccessResponse.process;
        }
        return passwordChangeEnterPasswordForgotSuccessResponse.copy(changePasswordProcess);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChangePasswordProcess getProcess() {
        return this.process;
    }

    @NotNull
    public final PasswordChangeEnterPasswordForgotSuccessResponse copy(@NotNull ChangePasswordProcess process) {
        Intrinsics.m151744j(process, "process");
        return new PasswordChangeEnterPasswordForgotSuccessResponse(process);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PasswordChangeEnterPasswordForgotSuccessResponse) && Intrinsics.m151739e(this.process, ((PasswordChangeEnterPasswordForgotSuccessResponse) other).process);
    }

    @NotNull
    public final ChangePasswordProcess getProcess() {
        return this.process;
    }

    public int hashCode() {
        return this.process.hashCode();
    }

    @NotNull
    public String toString() {
        return "PasswordChangeEnterPasswordForgotSuccessResponse(process=" + this.process + ")";
    }
}
