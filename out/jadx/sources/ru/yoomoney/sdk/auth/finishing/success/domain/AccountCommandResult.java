package ru.yoomoney.sdk.auth.finishing.success.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/domain/AccountCommandResult;", "", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "bindSocialAccountResult", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "userAccountResult", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "(Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;Lru/yoomoney/sdk/auth/api/Result;)V", "getAccessToken", "()Ljava/lang/String;", "getBindSocialAccountResult", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "getUserAccountResult", "()Lru/yoomoney/sdk/auth/api/Result;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class AccountCommandResult {

    @NotNull
    private final String accessToken;

    @Nullable
    private final BindSocialAccountResult bindSocialAccountResult;

    @NotNull
    private final ProcessType processType;

    @NotNull
    private final Result<UserAccount> userAccountResult;

    public AccountCommandResult(@NotNull ProcessType processType, @NotNull String accessToken, @Nullable BindSocialAccountResult bindSocialAccountResult, @NotNull Result<UserAccount> userAccountResult) {
        Intrinsics.m151744j(processType, "processType");
        Intrinsics.m151744j(accessToken, "accessToken");
        Intrinsics.m151744j(userAccountResult, "userAccountResult");
        this.processType = processType;
        this.accessToken = accessToken;
        this.bindSocialAccountResult = bindSocialAccountResult;
        this.userAccountResult = userAccountResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccountCommandResult copy$default(AccountCommandResult accountCommandResult, ProcessType processType, String str, BindSocialAccountResult bindSocialAccountResult, Result result, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            processType = accountCommandResult.processType;
        }
        if ((i3 & 2) != 0) {
            str = accountCommandResult.accessToken;
        }
        if ((i3 & 4) != 0) {
            bindSocialAccountResult = accountCommandResult.bindSocialAccountResult;
        }
        if ((i3 & 8) != 0) {
            result = accountCommandResult.userAccountResult;
        }
        return accountCommandResult.copy(processType, str, bindSocialAccountResult, result);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProcessType getProcessType() {
        return this.processType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BindSocialAccountResult getBindSocialAccountResult() {
        return this.bindSocialAccountResult;
    }

    @NotNull
    public final Result<UserAccount> component4() {
        return this.userAccountResult;
    }

    @NotNull
    public final AccountCommandResult copy(@NotNull ProcessType processType, @NotNull String accessToken, @Nullable BindSocialAccountResult bindSocialAccountResult, @NotNull Result<UserAccount> userAccountResult) {
        Intrinsics.m151744j(processType, "processType");
        Intrinsics.m151744j(accessToken, "accessToken");
        Intrinsics.m151744j(userAccountResult, "userAccountResult");
        return new AccountCommandResult(processType, accessToken, bindSocialAccountResult, userAccountResult);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountCommandResult)) {
            return false;
        }
        AccountCommandResult accountCommandResult = (AccountCommandResult) other;
        return this.processType == accountCommandResult.processType && Intrinsics.m151739e(this.accessToken, accountCommandResult.accessToken) && Intrinsics.m151739e(this.bindSocialAccountResult, accountCommandResult.bindSocialAccountResult) && Intrinsics.m151739e(this.userAccountResult, accountCommandResult.userAccountResult);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final BindSocialAccountResult getBindSocialAccountResult() {
        return this.bindSocialAccountResult;
    }

    @NotNull
    public final ProcessType getProcessType() {
        return this.processType;
    }

    @NotNull
    public final Result<UserAccount> getUserAccountResult() {
        return this.userAccountResult;
    }

    public int hashCode() {
        int iM166000a = C26109a.m166000a(this.accessToken, this.processType.hashCode() * 31, 31);
        BindSocialAccountResult bindSocialAccountResult = this.bindSocialAccountResult;
        return this.userAccountResult.hashCode() + ((iM166000a + (bindSocialAccountResult == null ? 0 : bindSocialAccountResult.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        return "AccountCommandResult(processType=" + this.processType + ", accessToken=" + this.accessToken + ", bindSocialAccountResult=" + this.bindSocialAccountResult + ", userAccountResult=" + this.userAccountResult + ")";
    }
}
