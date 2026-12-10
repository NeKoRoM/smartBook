package ru.yoomoney.sdk.auth.api.account.socialAccount.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountRequest;", "", "oauthService", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "applicationId", "", "clientId", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Ljava/lang/String;Ljava/lang/String;)V", "getApplicationId", "()Ljava/lang/String;", "getClientId", "getOauthService", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class SocialAccountRequest {

    @SerializedName("applicationId")
    @NotNull
    private final String applicationId;

    @SerializedName("clientId")
    @NotNull
    private final String clientId;

    @SerializedName("oauthService")
    @NotNull
    private final OauthServiceProvider oauthService;

    public SocialAccountRequest(@NotNull OauthServiceProvider oauthService, @NotNull String applicationId, @NotNull String clientId) {
        Intrinsics.m151744j(oauthService, "oauthService");
        Intrinsics.m151744j(applicationId, "applicationId");
        Intrinsics.m151744j(clientId, "clientId");
        this.oauthService = oauthService;
        this.applicationId = applicationId;
        this.clientId = clientId;
    }

    public static /* synthetic */ SocialAccountRequest copy$default(SocialAccountRequest socialAccountRequest, OauthServiceProvider oauthServiceProvider, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            oauthServiceProvider = socialAccountRequest.oauthService;
        }
        if ((i3 & 2) != 0) {
            str = socialAccountRequest.applicationId;
        }
        if ((i3 & 4) != 0) {
            str2 = socialAccountRequest.clientId;
        }
        return socialAccountRequest.copy(oauthServiceProvider, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final SocialAccountRequest copy(@NotNull OauthServiceProvider oauthService, @NotNull String applicationId, @NotNull String clientId) {
        Intrinsics.m151744j(oauthService, "oauthService");
        Intrinsics.m151744j(applicationId, "applicationId");
        Intrinsics.m151744j(clientId, "clientId");
        return new SocialAccountRequest(oauthService, applicationId, clientId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialAccountRequest)) {
            return false;
        }
        SocialAccountRequest socialAccountRequest = (SocialAccountRequest) other;
        return this.oauthService == socialAccountRequest.oauthService && Intrinsics.m151739e(this.applicationId, socialAccountRequest.applicationId) && Intrinsics.m151739e(this.clientId, socialAccountRequest.clientId);
    }

    @NotNull
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    public int hashCode() {
        return this.clientId.hashCode() + C26109a.m166000a(this.applicationId, this.oauthService.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "SocialAccountRequest(oauthService=" + this.oauthService + ", applicationId=" + this.applicationId + ", clientId=" + this.clientId + ")";
    }
}
