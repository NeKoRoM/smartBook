package ru.yoomoney.sdk.auth.api.account.socialAccount.method;

import com.google.gson.annotations.SerializedName;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountEnterOauthCodeVkRequest;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountEnterOauthCodeRequest;", "code", "", "state", "redirectUrl", JsonStorageKeyNames.SESSION_ID_KEY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getRedirectUrl", "getSessionId", "getState", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class SocialAccountEnterOauthCodeVkRequest extends SocialAccountEnterOauthCodeRequest {

    @SerializedName("code")
    @NotNull
    private final String code;

    @SerializedName("redirectUrl")
    @NotNull
    private final String redirectUrl;

    @SerializedName(JsonStorageKeyNames.SESSION_ID_KEY)
    @NotNull
    private final String sessionId;

    @SerializedName("state")
    @NotNull
    private final String state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialAccountEnterOauthCodeVkRequest(@NotNull String code, @NotNull String state, @NotNull String redirectUrl, @NotNull String sessionId) {
        super(OauthServiceProvider.VK, null);
        Intrinsics.m151744j(code, "code");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(redirectUrl, "redirectUrl");
        Intrinsics.m151744j(sessionId, "sessionId");
        this.code = code;
        this.state = state;
        this.redirectUrl = redirectUrl;
        this.sessionId = sessionId;
    }

    public static /* synthetic */ SocialAccountEnterOauthCodeVkRequest copy$default(SocialAccountEnterOauthCodeVkRequest socialAccountEnterOauthCodeVkRequest, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = socialAccountEnterOauthCodeVkRequest.getCode();
        }
        if ((i3 & 2) != 0) {
            str2 = socialAccountEnterOauthCodeVkRequest.state;
        }
        if ((i3 & 4) != 0) {
            str3 = socialAccountEnterOauthCodeVkRequest.redirectUrl;
        }
        if ((i3 & 8) != 0) {
            str4 = socialAccountEnterOauthCodeVkRequest.sessionId;
        }
        return socialAccountEnterOauthCodeVkRequest.copy(str, str2, str3, str4);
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
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final SocialAccountEnterOauthCodeVkRequest copy(@NotNull String code, @NotNull String state, @NotNull String redirectUrl, @NotNull String sessionId) {
        Intrinsics.m151744j(code, "code");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(redirectUrl, "redirectUrl");
        Intrinsics.m151744j(sessionId, "sessionId");
        return new SocialAccountEnterOauthCodeVkRequest(code, state, redirectUrl, sessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialAccountEnterOauthCodeVkRequest)) {
            return false;
        }
        SocialAccountEnterOauthCodeVkRequest socialAccountEnterOauthCodeVkRequest = (SocialAccountEnterOauthCodeVkRequest) other;
        return Intrinsics.m151739e(getCode(), socialAccountEnterOauthCodeVkRequest.getCode()) && Intrinsics.m151739e(this.state, socialAccountEnterOauthCodeVkRequest.state) && Intrinsics.m151739e(this.redirectUrl, socialAccountEnterOauthCodeVkRequest.redirectUrl) && Intrinsics.m151739e(this.sessionId, socialAccountEnterOauthCodeVkRequest.sessionId);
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
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        return this.sessionId.hashCode() + C26109a.m166000a(this.redirectUrl, C26109a.m166000a(this.state, getCode().hashCode() * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return "SocialAccountEnterOauthCodeVkRequest(code=" + getCode() + ", state=" + this.state + ", redirectUrl=" + this.redirectUrl + ", sessionId=" + this.sessionId + ")";
    }
}
