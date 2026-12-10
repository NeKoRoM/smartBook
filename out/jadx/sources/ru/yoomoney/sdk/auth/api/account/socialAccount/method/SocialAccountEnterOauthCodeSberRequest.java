package ru.yoomoney.sdk.auth.api.account.socialAccount.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountEnterOauthCodeSberRequest;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountEnterOauthCodeRequest;", "code", "", "state", "redirectUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getRedirectUrl", "getState", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class SocialAccountEnterOauthCodeSberRequest extends SocialAccountEnterOauthCodeRequest {

    @SerializedName("code")
    @NotNull
    private final String code;

    @SerializedName("redirectUrl")
    @NotNull
    private final String redirectUrl;

    @SerializedName("state")
    @NotNull
    private final String state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialAccountEnterOauthCodeSberRequest(@NotNull String code, @NotNull String state, @NotNull String redirectUrl) {
        super(OauthServiceProvider.SBER, null);
        Intrinsics.m151744j(code, "code");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(redirectUrl, "redirectUrl");
        this.code = code;
        this.state = state;
        this.redirectUrl = redirectUrl;
    }

    public static /* synthetic */ SocialAccountEnterOauthCodeSberRequest copy$default(SocialAccountEnterOauthCodeSberRequest socialAccountEnterOauthCodeSberRequest, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = socialAccountEnterOauthCodeSberRequest.getCode();
        }
        if ((i3 & 2) != 0) {
            str2 = socialAccountEnterOauthCodeSberRequest.state;
        }
        if ((i3 & 4) != 0) {
            str3 = socialAccountEnterOauthCodeSberRequest.redirectUrl;
        }
        return socialAccountEnterOauthCodeSberRequest.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return getCode();
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    @NotNull
    public final SocialAccountEnterOauthCodeSberRequest copy(@NotNull String code, @NotNull String state, @NotNull String redirectUrl) {
        Intrinsics.m151744j(code, "code");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(redirectUrl, "redirectUrl");
        return new SocialAccountEnterOauthCodeSberRequest(code, state, redirectUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialAccountEnterOauthCodeSberRequest)) {
            return false;
        }
        SocialAccountEnterOauthCodeSberRequest socialAccountEnterOauthCodeSberRequest = (SocialAccountEnterOauthCodeSberRequest) other;
        return Intrinsics.m151739e(getCode(), socialAccountEnterOauthCodeSberRequest.getCode()) && Intrinsics.m151739e(this.state, socialAccountEnterOauthCodeSberRequest.state) && Intrinsics.m151739e(this.redirectUrl, socialAccountEnterOauthCodeSberRequest.redirectUrl);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.method.SocialAccountEnterOauthCodeRequest
    @NotNull
    public String getCode() {
        return this.code;
    }

    @NotNull
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        return this.redirectUrl.hashCode() + C26109a.m166000a(this.state, getCode().hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "SocialAccountEnterOauthCodeSberRequest(code=" + getCode() + ", state=" + this.state + ", redirectUrl=" + this.redirectUrl + ")";
    }
}
