package ru.yoomoney.sdk.auth.api.enrollment.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006!"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcessSuccess;", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "id", "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "addToBackStack", "", YooMoneyAuth.KEY_ACCESS_TOKEN, "bindSocialAccountResult", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;ZLjava/lang/String;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;)V", "getAccessToken", "()Ljava/lang/String;", "getAddToBackStack", "()Z", "getBindSocialAccountResult", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class EnrollmentProcessSuccess extends EnrollmentProcess {

    @SerializedName(YooMoneyAuth.KEY_ACCESS_TOKEN)
    @NotNull
    private final String accessToken;

    @SerializedName("addToBackStack")
    private final boolean addToBackStack;

    @SerializedName("bindSocialAccountResult")
    @Nullable
    private final BindSocialAccountResult bindSocialAccountResult;

    @SerializedName("expireAt")
    @NotNull
    private final OffsetDateTime expireAt;

    @SerializedName("id")
    @NotNull
    private final String id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnrollmentProcessSuccess(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean z2, @NotNull String accessToken, @Nullable BindSocialAccountResult bindSocialAccountResult) {
        super(null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(accessToken, "accessToken");
        this.id = id;
        this.expireAt = expireAt;
        this.addToBackStack = z2;
        this.accessToken = accessToken;
        this.bindSocialAccountResult = bindSocialAccountResult;
    }

    public static /* synthetic */ EnrollmentProcessSuccess copy$default(EnrollmentProcessSuccess enrollmentProcessSuccess, String str, OffsetDateTime offsetDateTime, boolean z2, String str2, BindSocialAccountResult bindSocialAccountResult, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = enrollmentProcessSuccess.getId();
        }
        if ((i3 & 2) != 0) {
            offsetDateTime = enrollmentProcessSuccess.getExpireAt();
        }
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if ((i3 & 4) != 0) {
            z2 = enrollmentProcessSuccess.getAddToBackStack();
        }
        boolean z3 = z2;
        if ((i3 & 8) != 0) {
            str2 = enrollmentProcessSuccess.accessToken;
        }
        String str3 = str2;
        if ((i3 & 16) != 0) {
            bindSocialAccountResult = enrollmentProcessSuccess.bindSocialAccountResult;
        }
        return enrollmentProcessSuccess.copy(str, offsetDateTime2, z3, str3, bindSocialAccountResult);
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
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BindSocialAccountResult getBindSocialAccountResult() {
        return this.bindSocialAccountResult;
    }

    @NotNull
    public final EnrollmentProcessSuccess copy(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean addToBackStack, @NotNull String accessToken, @Nullable BindSocialAccountResult bindSocialAccountResult) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(accessToken, "accessToken");
        return new EnrollmentProcessSuccess(id, expireAt, addToBackStack, accessToken, bindSocialAccountResult);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrollmentProcessSuccess)) {
            return false;
        }
        EnrollmentProcessSuccess enrollmentProcessSuccess = (EnrollmentProcessSuccess) other;
        return Intrinsics.m151739e(getId(), enrollmentProcessSuccess.getId()) && Intrinsics.m151739e(getExpireAt(), enrollmentProcessSuccess.getExpireAt()) && getAddToBackStack() == enrollmentProcessSuccess.getAddToBackStack() && Intrinsics.m151739e(this.accessToken, enrollmentProcessSuccess.accessToken) && Intrinsics.m151739e(this.bindSocialAccountResult, enrollmentProcessSuccess.bindSocialAccountResult);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    public boolean getAddToBackStack() {
        return this.addToBackStack;
    }

    @Nullable
    public final BindSocialAccountResult getBindSocialAccountResult() {
        return this.bindSocialAccountResult;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public int hashCode() {
        int iHashCode = (getExpireAt().hashCode() + (getId().hashCode() * 31)) * 31;
        boolean addToBackStack = getAddToBackStack();
        ?? r2 = addToBackStack;
        if (addToBackStack) {
            r2 = 1;
        }
        int iM166000a = C26109a.m166000a(this.accessToken, (iHashCode + r2) * 31, 31);
        BindSocialAccountResult bindSocialAccountResult = this.bindSocialAccountResult;
        return iM166000a + (bindSocialAccountResult == null ? 0 : bindSocialAccountResult.hashCode());
    }

    @NotNull
    public String toString() {
        return "EnrollmentProcessSuccess(id=" + getId() + ", expireAt=" + getExpireAt() + ", addToBackStack=" + getAddToBackStack() + ", accessToken=" + this.accessToken + ", bindSocialAccountResult=" + this.bindSocialAccountResult + ")";
    }
}
