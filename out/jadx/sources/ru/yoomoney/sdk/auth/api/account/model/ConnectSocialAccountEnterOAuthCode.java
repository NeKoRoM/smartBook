package ru.yoomoney.sdk.auth.api.account.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountProcess;", "id", "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "addToBackStack", "", "oauthService", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "oauthCodeParameters", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthCodeParameters;", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;ZLru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthCodeParameters;)V", "getAddToBackStack", "()Z", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getId", "()Ljava/lang/String;", "getOauthCodeParameters", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthCodeParameters;", "getOauthService", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ConnectSocialAccountEnterOAuthCode extends ConnectSocialAccountProcess {

    @SerializedName("addToBackStack")
    private final boolean addToBackStack;

    @SerializedName("expireAt")
    @NotNull
    private final OffsetDateTime expireAt;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("oauthCodeParameters")
    @NotNull
    private final OauthCodeParameters oauthCodeParameters;

    @SerializedName("oauthService")
    @NotNull
    private final OauthServiceProvider oauthService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectSocialAccountEnterOAuthCode(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean z2, @NotNull OauthServiceProvider oauthService, @NotNull OauthCodeParameters oauthCodeParameters) {
        super(null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(oauthService, "oauthService");
        Intrinsics.m151744j(oauthCodeParameters, "oauthCodeParameters");
        this.id = id;
        this.expireAt = expireAt;
        this.addToBackStack = z2;
        this.oauthService = oauthService;
        this.oauthCodeParameters = oauthCodeParameters;
    }

    public static /* synthetic */ ConnectSocialAccountEnterOAuthCode copy$default(ConnectSocialAccountEnterOAuthCode connectSocialAccountEnterOAuthCode, String str, OffsetDateTime offsetDateTime, boolean z2, OauthServiceProvider oauthServiceProvider, OauthCodeParameters oauthCodeParameters, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = connectSocialAccountEnterOAuthCode.getId();
        }
        if ((i3 & 2) != 0) {
            offsetDateTime = connectSocialAccountEnterOAuthCode.getExpireAt();
        }
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if ((i3 & 4) != 0) {
            z2 = connectSocialAccountEnterOAuthCode.getAddToBackStack();
        }
        boolean z3 = z2;
        if ((i3 & 8) != 0) {
            oauthServiceProvider = connectSocialAccountEnterOAuthCode.oauthService;
        }
        OauthServiceProvider oauthServiceProvider2 = oauthServiceProvider;
        if ((i3 & 16) != 0) {
            oauthCodeParameters = connectSocialAccountEnterOAuthCode.oauthCodeParameters;
        }
        return connectSocialAccountEnterOAuthCode.copy(str, offsetDateTime2, z3, oauthServiceProvider2, oauthCodeParameters);
    }

    @NotNull
    public final String component1() {
        return getId();
    }

    @NotNull
    public final OffsetDateTime component2() {
        return getExpireAt();
    }

    public final boolean component3() {
        return getAddToBackStack();
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OauthCodeParameters getOauthCodeParameters() {
        return this.oauthCodeParameters;
    }

    @NotNull
    public final ConnectSocialAccountEnterOAuthCode copy(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean addToBackStack, @NotNull OauthServiceProvider oauthService, @NotNull OauthCodeParameters oauthCodeParameters) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(oauthService, "oauthService");
        Intrinsics.m151744j(oauthCodeParameters, "oauthCodeParameters");
        return new ConnectSocialAccountEnterOAuthCode(id, expireAt, addToBackStack, oauthService, oauthCodeParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectSocialAccountEnterOAuthCode)) {
            return false;
        }
        ConnectSocialAccountEnterOAuthCode connectSocialAccountEnterOAuthCode = (ConnectSocialAccountEnterOAuthCode) other;
        return Intrinsics.m151739e(getId(), connectSocialAccountEnterOAuthCode.getId()) && Intrinsics.m151739e(getExpireAt(), connectSocialAccountEnterOAuthCode.getExpireAt()) && getAddToBackStack() == connectSocialAccountEnterOAuthCode.getAddToBackStack() && this.oauthService == connectSocialAccountEnterOAuthCode.oauthService && Intrinsics.m151739e(this.oauthCodeParameters, connectSocialAccountEnterOAuthCode.oauthCodeParameters);
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    public boolean getAddToBackStack() {
        return this.addToBackStack;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public OffsetDateTime getExpireAt() {
        return this.expireAt;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final OauthCodeParameters getOauthCodeParameters() {
        return this.oauthCodeParameters;
    }

    @NotNull
    public final OauthServiceProvider getOauthService() {
        return this.oauthService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int iHashCode = (getExpireAt().hashCode() + (getId().hashCode() * 31)) * 31;
        boolean addToBackStack = getAddToBackStack();
        ?? r2 = addToBackStack;
        if (addToBackStack) {
            r2 = 1;
        }
        return this.oauthCodeParameters.hashCode() + ((this.oauthService.hashCode() + ((iHashCode + r2) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "ConnectSocialAccountEnterOAuthCode(id=" + getId() + ", expireAt=" + getExpireAt() + ", addToBackStack=" + getAddToBackStack() + ", oauthService=" + this.oauthService + ", oauthCodeParameters=" + this.oauthCodeParameters + ")";
    }
}
