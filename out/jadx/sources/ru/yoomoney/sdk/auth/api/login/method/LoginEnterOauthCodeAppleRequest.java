package ru.yoomoney.sdk.auth.api.login.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/method/LoginEnterOauthCodeAppleRequest;", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterOauthCodeRequest;", "code", "", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class LoginEnterOauthCodeAppleRequest extends LoginEnterOauthCodeRequest {

    @SerializedName("code")
    @NotNull
    private final String code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginEnterOauthCodeAppleRequest(@NotNull String code) {
        super(OauthServiceProvider.APPLE, null);
        Intrinsics.m151744j(code, "code");
        this.code = code;
    }

    public static /* synthetic */ LoginEnterOauthCodeAppleRequest copy$default(LoginEnterOauthCodeAppleRequest loginEnterOauthCodeAppleRequest, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = loginEnterOauthCodeAppleRequest.getCode();
        }
        return loginEnterOauthCodeAppleRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return getCode();
    }

    @NotNull
    public final LoginEnterOauthCodeAppleRequest copy(@NotNull String code) {
        Intrinsics.m151744j(code, "code");
        return new LoginEnterOauthCodeAppleRequest(code);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoginEnterOauthCodeAppleRequest) && Intrinsics.m151739e(getCode(), ((LoginEnterOauthCodeAppleRequest) other).getCode());
    }

    @Override // ru.yoomoney.sdk.auth.api.login.method.LoginEnterOauthCodeRequest
    @NotNull
    public String getCode() {
        return this.code;
    }

    public int hashCode() {
        return getCode().hashCode();
    }

    @NotNull
    public String toString() {
        return "LoginEnterOauthCodeAppleRequest(code=" + getCode() + ")";
    }
}
