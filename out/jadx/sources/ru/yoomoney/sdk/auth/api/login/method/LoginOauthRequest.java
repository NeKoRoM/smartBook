package ru.yoomoney.sdk.auth.api.login.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Origin;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/method/LoginOauthRequest;", "Lru/yoomoney/sdk/auth/api/login/method/LoginRequest;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "oauthService", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "applicationId", "", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Ljava/lang/String;)V", "getApplicationId", "()Ljava/lang/String;", "getOauthService", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "getOrigin", "()Lru/yoomoney/sdk/auth/api/Origin;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class LoginOauthRequest extends LoginRequest {

    @SerializedName("applicationId")
    @NotNull
    private final String applicationId;

    @SerializedName("oauthService")
    @NotNull
    private final OauthServiceProvider oauthService;

    @SerializedName("origin")
    @NotNull
    private final Origin origin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginOauthRequest(@NotNull Origin origin, @NotNull OauthServiceProvider oauthService, @NotNull String applicationId) {
        super(LoginRequest.Type.OAUTH, null);
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(oauthService, "oauthService");
        Intrinsics.m151744j(applicationId, "applicationId");
        this.origin = origin;
        this.oauthService = oauthService;
        this.applicationId = applicationId;
    }

    public static /* synthetic */ LoginOauthRequest copy$default(LoginOauthRequest loginOauthRequest, Origin origin, OauthServiceProvider oauthServiceProvider, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            origin = loginOauthRequest.origin;
        }
        if ((i3 & 2) != 0) {
            oauthServiceProvider = loginOauthRequest.oauthService;
        }
        if ((i3 & 4) != 0) {
            str = loginOauthRequest.applicationId;
        }
        return loginOauthRequest.copy(origin, oauthServiceProvider, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Origin getOrigin() {
        return this.origin;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    public final LoginOauthRequest copy(@NotNull Origin origin, @NotNull OauthServiceProvider oauthService, @NotNull String applicationId) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(oauthService, "oauthService");
        Intrinsics.m151744j(applicationId, "applicationId");
        return new LoginOauthRequest(origin, oauthService, applicationId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginOauthRequest)) {
            return false;
        }
        LoginOauthRequest loginOauthRequest = (LoginOauthRequest) other;
        return this.origin == loginOauthRequest.origin && this.oauthService == loginOauthRequest.oauthService && Intrinsics.m151739e(this.applicationId, loginOauthRequest.applicationId);
    }

    @NotNull
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    @NotNull
    public final Origin getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        return this.applicationId.hashCode() + ((this.oauthService.hashCode() + (this.origin.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "LoginOauthRequest(origin=" + this.origin + ", oauthService=" + this.oauthService + ", applicationId=" + this.applicationId + ")";
    }
}
