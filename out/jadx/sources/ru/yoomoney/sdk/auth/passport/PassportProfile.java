package ru.yoomoney.sdk.auth.passport;

import android.net.Uri;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.sdk.controller.InterfaceC14040f;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountEnterOAuthCode;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile;", "", "()V", "Action", "AnalyticsLogger", "BusinessLogic", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PassportProfile {

    @NotNull
    public static final PassportProfile INSTANCE = new PassportProfile();

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:!\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001!$%&'()*+,-./0123456789:;<=>?@ABCD¨\u0006E"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "", "()V", "AccountFailed", "AccountSuccess", "AccountWithMessage", "BindSocialAccountError", "BindSocialAccountSuccess", "BindingSocialAccountFailed", "CancelBinding", "ChangeEmail", "ChangeEmailFailed", "ChangeName", "ChangePassword", "ChangePasswordFailed", "ChangePhone", "ChangePhoneFailed", "ChangeRegion", "ConfirmChangeEmail", "ConfirmChangePassword", "ConfirmChangePhone", "FinishWithCancel", "HandleBindSberIdResponse", "HandleBindVkIdResponse", "Init", "InitEmailProcess", "SetEmailSuccess", "SetPasswordSuccess", "SetPhoneSuccess", "StartBindingSocialAccount", "StartBindingSocialAccountSuccess", "StartEmailProcess", "StartUnbindSocialAccount", "UnbindSocialAccount", "UnbindSocialAccountFailed", "UnbindSocialAccountSuccess", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$AccountFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$AccountSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$AccountWithMessage;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$BindSocialAccountError;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$BindSocialAccountSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$BindingSocialAccountFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$CancelBinding;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeEmail;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeEmailFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeName;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePassword;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePasswordFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePhone;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePhoneFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeRegion;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ConfirmChangeEmail;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ConfirmChangePassword;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ConfirmChangePhone;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$FinishWithCancel;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$HandleBindSberIdResponse;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$HandleBindVkIdResponse;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$Init;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$InitEmailProcess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$SetEmailSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$SetPasswordSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$SetPhoneSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartBindingSocialAccount;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartBindingSocialAccountSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartEmailProcess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartUnbindSocialAccount;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$UnbindSocialAccount;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$UnbindSocialAccountFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$UnbindSocialAccountSuccess;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$AccountFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AccountFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccountFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ AccountFailed copy$default(AccountFailed accountFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = accountFailed.failure;
                }
                return accountFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final AccountFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new AccountFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AccountFailed) && Intrinsics.m151739e(this.failure, ((AccountFailed) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "AccountFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$AccountSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/ProcessType;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AccountSuccess extends Action {

            @NotNull
            private final UserAccount account;

            @Nullable
            private final ProcessType processType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccountSuccess(@NotNull UserAccount account, @Nullable ProcessType processType) {
                super(null);
                Intrinsics.m151744j(account, "account");
                this.account = account;
                this.processType = processType;
            }

            public /* synthetic */ AccountSuccess(UserAccount userAccount, ProcessType processType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(userAccount, (i3 & 2) != 0 ? null : processType);
            }

            public static /* synthetic */ AccountSuccess copy$default(AccountSuccess accountSuccess, UserAccount userAccount, ProcessType processType, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = accountSuccess.account;
                }
                if ((i3 & 2) != 0) {
                    processType = accountSuccess.processType;
                }
                return accountSuccess.copy(userAccount, processType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            public final AccountSuccess copy(@NotNull UserAccount account, @Nullable ProcessType processType) {
                Intrinsics.m151744j(account, "account");
                return new AccountSuccess(account, processType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AccountSuccess)) {
                    return false;
                }
                AccountSuccess accountSuccess = (AccountSuccess) other;
                return Intrinsics.m151739e(this.account, accountSuccess.account) && this.processType == accountSuccess.processType;
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @Nullable
            public final ProcessType getProcessType() {
                return this.processType;
            }

            public int hashCode() {
                int iHashCode = this.account.hashCode() * 31;
                ProcessType processType = this.processType;
                return iHashCode + (processType == null ? 0 : processType.hashCode());
            }

            @NotNull
            public String toString() {
                return "AccountSuccess(account=" + this.account + ", processType=" + this.processType + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$AccountWithMessage;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "successMessage", "", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Ljava/lang/String;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getSuccessMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AccountWithMessage extends Action {

            @NotNull
            private final UserAccount account;

            @NotNull
            private final String successMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccountWithMessage(@NotNull UserAccount account, @NotNull String successMessage) {
                super(null);
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(successMessage, "successMessage");
                this.account = account;
                this.successMessage = successMessage;
            }

            public static /* synthetic */ AccountWithMessage copy$default(AccountWithMessage accountWithMessage, UserAccount userAccount, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = accountWithMessage.account;
                }
                if ((i3 & 2) != 0) {
                    str = accountWithMessage.successMessage;
                }
                return accountWithMessage.copy(userAccount, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSuccessMessage() {
                return this.successMessage;
            }

            @NotNull
            public final AccountWithMessage copy(@NotNull UserAccount account, @NotNull String successMessage) {
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(successMessage, "successMessage");
                return new AccountWithMessage(account, successMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AccountWithMessage)) {
                    return false;
                }
                AccountWithMessage accountWithMessage = (AccountWithMessage) other;
                return Intrinsics.m151739e(this.account, accountWithMessage.account) && Intrinsics.m151739e(this.successMessage, accountWithMessage.successMessage);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final String getSuccessMessage() {
                return this.successMessage;
            }

            public int hashCode() {
                return this.successMessage.hashCode() + (this.account.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "AccountWithMessage(account=" + this.account + ", successMessage=" + this.successMessage + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$BindSocialAccountError;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class BindSocialAccountError extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BindSocialAccountError(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ BindSocialAccountError copy$default(BindSocialAccountError bindSocialAccountError, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = bindSocialAccountError.failure;
                }
                return bindSocialAccountError.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final BindSocialAccountError copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new BindSocialAccountError(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BindSocialAccountError) && Intrinsics.m151739e(this.failure, ((BindSocialAccountError) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "BindSocialAccountError(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$BindSocialAccountSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "bindedServiceProvider", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getBindedServiceProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class BindSocialAccountSuccess extends Action {

            @NotNull
            private final UserAccount account;

            @NotNull
            private final OauthServiceProvider bindedServiceProvider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BindSocialAccountSuccess(@NotNull UserAccount account, @NotNull OauthServiceProvider bindedServiceProvider) {
                super(null);
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(bindedServiceProvider, "bindedServiceProvider");
                this.account = account;
                this.bindedServiceProvider = bindedServiceProvider;
            }

            public static /* synthetic */ BindSocialAccountSuccess copy$default(BindSocialAccountSuccess bindSocialAccountSuccess, UserAccount userAccount, OauthServiceProvider oauthServiceProvider, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = bindSocialAccountSuccess.account;
                }
                if ((i3 & 2) != 0) {
                    oauthServiceProvider = bindSocialAccountSuccess.bindedServiceProvider;
                }
                return bindSocialAccountSuccess.copy(userAccount, oauthServiceProvider);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OauthServiceProvider getBindedServiceProvider() {
                return this.bindedServiceProvider;
            }

            @NotNull
            public final BindSocialAccountSuccess copy(@NotNull UserAccount account, @NotNull OauthServiceProvider bindedServiceProvider) {
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(bindedServiceProvider, "bindedServiceProvider");
                return new BindSocialAccountSuccess(account, bindedServiceProvider);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BindSocialAccountSuccess)) {
                    return false;
                }
                BindSocialAccountSuccess bindSocialAccountSuccess = (BindSocialAccountSuccess) other;
                return Intrinsics.m151739e(this.account, bindSocialAccountSuccess.account) && this.bindedServiceProvider == bindSocialAccountSuccess.bindedServiceProvider;
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final OauthServiceProvider getBindedServiceProvider() {
                return this.bindedServiceProvider;
            }

            public int hashCode() {
                return this.bindedServiceProvider.hashCode() + (this.account.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "BindSocialAccountSuccess(account=" + this.account + ", bindedServiceProvider=" + this.bindedServiceProvider + ")";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$BindingSocialAccountFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class BindingSocialAccountFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BindingSocialAccountFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ BindingSocialAccountFailed copy$default(BindingSocialAccountFailed bindingSocialAccountFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = bindingSocialAccountFailed.failure;
                }
                return bindingSocialAccountFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final BindingSocialAccountFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new BindingSocialAccountFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BindingSocialAccountFailed) && Intrinsics.m151739e(this.failure, ((BindingSocialAccountFailed) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "BindingSocialAccountFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$CancelBinding;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class CancelBinding extends Action {

            @NotNull
            public static final CancelBinding INSTANCE = new CancelBinding();

            private CancelBinding() {
                super(null);
            }

            public String toString() {
                return CancelBinding.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeEmail;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ChangeEmail extends Action {

            @NotNull
            public static final ChangeEmail INSTANCE = new ChangeEmail();

            private ChangeEmail() {
                super(null);
            }

            public String toString() {
                return ChangeEmail.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeEmailFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ChangeEmailFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChangeEmailFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ChangeEmailFailed copy$default(ChangeEmailFailed changeEmailFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = changeEmailFailed.failure;
                }
                return changeEmailFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ChangeEmailFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ChangeEmailFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChangeEmailFailed) && Intrinsics.m151739e(this.failure, ((ChangeEmailFailed) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChangeEmailFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeName;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ChangeName extends Action {

            @NotNull
            public static final ChangeName INSTANCE = new ChangeName();

            private ChangeName() {
                super(null);
            }

            public String toString() {
                return ChangeName.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePassword;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ChangePassword extends Action {

            @NotNull
            public static final ChangePassword INSTANCE = new ChangePassword();

            private ChangePassword() {
                super(null);
            }

            public String toString() {
                return ChangePassword.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePasswordFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ChangePasswordFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChangePasswordFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ChangePasswordFailed copy$default(ChangePasswordFailed changePasswordFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = changePasswordFailed.failure;
                }
                return changePasswordFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ChangePasswordFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ChangePasswordFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChangePasswordFailed) && Intrinsics.m151739e(this.failure, ((ChangePasswordFailed) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChangePasswordFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePhone;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ChangePhone extends Action {

            @NotNull
            public static final ChangePhone INSTANCE = new ChangePhone();

            private ChangePhone() {
                super(null);
            }

            public String toString() {
                return ChangePhone.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangePhoneFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ChangePhoneFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChangePhoneFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ChangePhoneFailed copy$default(ChangePhoneFailed changePhoneFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = changePhoneFailed.failure;
                }
                return changePhoneFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ChangePhoneFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ChangePhoneFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChangePhoneFailed) && Intrinsics.m151739e(this.failure, ((ChangePhoneFailed) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChangePhoneFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ChangeRegion;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ChangeRegion extends Action {

            @NotNull
            public static final ChangeRegion INSTANCE = new ChangeRegion();

            private ChangeRegion() {
                super(null);
            }

            public String toString() {
                return ChangeRegion.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ConfirmChangeEmail;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ConfirmChangeEmail extends Action {

            @NotNull
            public static final ConfirmChangeEmail INSTANCE = new ConfirmChangeEmail();

            private ConfirmChangeEmail() {
                super(null);
            }

            public String toString() {
                return ConfirmChangeEmail.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ConfirmChangePassword;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ConfirmChangePassword extends Action {

            @NotNull
            public static final ConfirmChangePassword INSTANCE = new ConfirmChangePassword();

            private ConfirmChangePassword() {
                super(null);
            }

            public String toString() {
                return ConfirmChangePassword.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$ConfirmChangePhone;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ConfirmChangePhone extends Action {

            @NotNull
            public static final ConfirmChangePhone INSTANCE = new ConfirmChangePhone();

            private ConfirmChangePhone() {
                super(null);
            }

            public String toString() {
                return ConfirmChangePhone.class.getSimpleName();
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$FinishWithCancel;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class FinishWithCancel extends Action {

            @NotNull
            public static final FinishWithCancel INSTANCE = new FinishWithCancel();

            private FinishWithCancel() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = FinishWithCancel.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$HandleBindSberIdResponse;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "uri", "Landroid/net/Uri;", "returnUrl", "", "(Landroid/net/Uri;Ljava/lang/String;)V", "getReturnUrl", "()Ljava/lang/String;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class HandleBindSberIdResponse extends Action {

            @Nullable
            private final String returnUrl;

            @NotNull
            private final Uri uri;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HandleBindSberIdResponse(@NotNull Uri uri, @Nullable String str) {
                super(null);
                Intrinsics.m151744j(uri, "uri");
                this.uri = uri;
                this.returnUrl = str;
            }

            public static /* synthetic */ HandleBindSberIdResponse copy$default(HandleBindSberIdResponse handleBindSberIdResponse, Uri uri, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    uri = handleBindSberIdResponse.uri;
                }
                if ((i3 & 2) != 0) {
                    str = handleBindSberIdResponse.returnUrl;
                }
                return handleBindSberIdResponse.copy(uri, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Uri getUri() {
                return this.uri;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getReturnUrl() {
                return this.returnUrl;
            }

            @NotNull
            public final HandleBindSberIdResponse copy(@NotNull Uri uri, @Nullable String returnUrl) {
                Intrinsics.m151744j(uri, "uri");
                return new HandleBindSberIdResponse(uri, returnUrl);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HandleBindSberIdResponse)) {
                    return false;
                }
                HandleBindSberIdResponse handleBindSberIdResponse = (HandleBindSberIdResponse) other;
                return Intrinsics.m151739e(this.uri, handleBindSberIdResponse.uri) && Intrinsics.m151739e(this.returnUrl, handleBindSberIdResponse.returnUrl);
            }

            @Nullable
            public final String getReturnUrl() {
                return this.returnUrl;
            }

            @NotNull
            public final Uri getUri() {
                return this.uri;
            }

            public int hashCode() {
                int iHashCode = this.uri.hashCode() * 31;
                String str = this.returnUrl;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "HandleBindSberIdResponse(uri=" + this.uri + ", returnUrl=" + this.returnUrl + ")";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$HandleBindVkIdResponse;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "token", "", CommonUrlParts.UUID, "redirectUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRedirectUrl", "()Ljava/lang/String;", "getToken", "getUuid", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class HandleBindVkIdResponse extends Action {

            @Nullable
            private final String redirectUrl;

            @Nullable
            private final String token;

            @Nullable
            private final String uuid;

            public HandleBindVkIdResponse(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                super(null);
                this.token = str;
                this.uuid = str2;
                this.redirectUrl = str3;
            }

            public static /* synthetic */ HandleBindVkIdResponse copy$default(HandleBindVkIdResponse handleBindVkIdResponse, String str, String str2, String str3, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = handleBindVkIdResponse.token;
                }
                if ((i3 & 2) != 0) {
                    str2 = handleBindVkIdResponse.uuid;
                }
                if ((i3 & 4) != 0) {
                    str3 = handleBindVkIdResponse.redirectUrl;
                }
                return handleBindVkIdResponse.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getToken() {
                return this.token;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUuid() {
                return this.uuid;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getRedirectUrl() {
                return this.redirectUrl;
            }

            @NotNull
            public final HandleBindVkIdResponse copy(@Nullable String token, @Nullable String uuid, @Nullable String redirectUrl) {
                return new HandleBindVkIdResponse(token, uuid, redirectUrl);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HandleBindVkIdResponse)) {
                    return false;
                }
                HandleBindVkIdResponse handleBindVkIdResponse = (HandleBindVkIdResponse) other;
                return Intrinsics.m151739e(this.token, handleBindVkIdResponse.token) && Intrinsics.m151739e(this.uuid, handleBindVkIdResponse.uuid) && Intrinsics.m151739e(this.redirectUrl, handleBindVkIdResponse.redirectUrl);
            }

            @Nullable
            public final String getRedirectUrl() {
                return this.redirectUrl;
            }

            @Nullable
            public final String getToken() {
                return this.token;
            }

            @Nullable
            public final String getUuid() {
                return this.uuid;
            }

            public int hashCode() {
                String str = this.token;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.uuid;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.redirectUrl;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "HandleBindVkIdResponse(token=" + this.token + ", uuid=" + this.uuid + ", redirectUrl=" + this.redirectUrl + ")";
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$Init;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "accountToken", "", "(Ljava/lang/String;)V", "getAccountToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Init extends Action {

            @NotNull
            private final String accountToken;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Init(@NotNull String accountToken) {
                super(null);
                Intrinsics.m151744j(accountToken, "accountToken");
                this.accountToken = accountToken;
            }

            public static /* synthetic */ Init copy$default(Init init, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = init.accountToken;
                }
                return init.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccountToken() {
                return this.accountToken;
            }

            @NotNull
            public final Init copy(@NotNull String accountToken) {
                Intrinsics.m151744j(accountToken, "accountToken");
                return new Init(accountToken);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Init) && Intrinsics.m151739e(this.accountToken, ((Init) other).accountToken);
            }

            @NotNull
            public final String getAccountToken() {
                return this.accountToken;
            }

            public int hashCode() {
                return this.accountToken.hashCode();
            }

            @NotNull
            public String toString() {
                return "Init(accountToken=" + this.accountToken + ")";
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$InitEmailProcess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "accountToken", "", "(Ljava/lang/String;)V", "getAccountToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class InitEmailProcess extends Action {

            @NotNull
            private final String accountToken;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitEmailProcess(@NotNull String accountToken) {
                super(null);
                Intrinsics.m151744j(accountToken, "accountToken");
                this.accountToken = accountToken;
            }

            public static /* synthetic */ InitEmailProcess copy$default(InitEmailProcess initEmailProcess, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = initEmailProcess.accountToken;
                }
                return initEmailProcess.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccountToken() {
                return this.accountToken;
            }

            @NotNull
            public final InitEmailProcess copy(@NotNull String accountToken) {
                Intrinsics.m151744j(accountToken, "accountToken");
                return new InitEmailProcess(accountToken);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InitEmailProcess) && Intrinsics.m151739e(this.accountToken, ((InitEmailProcess) other).accountToken);
            }

            @NotNull
            public final String getAccountToken() {
                return this.accountToken;
            }

            public int hashCode() {
                return this.accountToken.hashCode();
            }

            @NotNull
            public String toString() {
                return "InitEmailProcess(accountToken=" + this.accountToken + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$SetEmailSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class SetEmailSuccess extends Action {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SetEmailSuccess(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ SetEmailSuccess copy$default(SetEmailSuccess setEmailSuccess, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = setEmailSuccess.process;
                }
                return setEmailSuccess.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final SetEmailSuccess copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new SetEmailSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SetEmailSuccess) && Intrinsics.m151739e(this.process, ((SetEmailSuccess) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "SetEmailSuccess(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$SetPasswordSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class SetPasswordSuccess extends Action {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SetPasswordSuccess(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ SetPasswordSuccess copy$default(SetPasswordSuccess setPasswordSuccess, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = setPasswordSuccess.process;
                }
                return setPasswordSuccess.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final SetPasswordSuccess copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new SetPasswordSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SetPasswordSuccess) && Intrinsics.m151739e(this.process, ((SetPasswordSuccess) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "SetPasswordSuccess(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$SetPhoneSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class SetPhoneSuccess extends Action {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SetPhoneSuccess(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ SetPhoneSuccess copy$default(SetPhoneSuccess setPhoneSuccess, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = setPhoneSuccess.process;
                }
                return setPhoneSuccess.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final SetPhoneSuccess copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new SetPhoneSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SetPhoneSuccess) && Intrinsics.m151739e(this.process, ((SetPhoneSuccess) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "SetPhoneSuccess(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartBindingSocialAccount;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "serviceProvider", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getServiceProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class StartBindingSocialAccount extends Action {

            @NotNull
            private final OauthServiceProvider serviceProvider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StartBindingSocialAccount(@NotNull OauthServiceProvider serviceProvider) {
                super(null);
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                this.serviceProvider = serviceProvider;
            }

            public static /* synthetic */ StartBindingSocialAccount copy$default(StartBindingSocialAccount startBindingSocialAccount, OauthServiceProvider oauthServiceProvider, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    oauthServiceProvider = startBindingSocialAccount.serviceProvider;
                }
                return startBindingSocialAccount.copy(oauthServiceProvider);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            @NotNull
            public final StartBindingSocialAccount copy(@NotNull OauthServiceProvider serviceProvider) {
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                return new StartBindingSocialAccount(serviceProvider);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof StartBindingSocialAccount) && this.serviceProvider == ((StartBindingSocialAccount) other).serviceProvider;
            }

            @NotNull
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            public int hashCode() {
                return this.serviceProvider.hashCode();
            }

            @NotNull
            public String toString() {
                return "StartBindingSocialAccount(serviceProvider=" + this.serviceProvider + ")";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartBindingSocialAccountSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "process", "Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "(Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class StartBindingSocialAccountSuccess extends Action {

            @NotNull
            private final ConnectSocialAccountEnterOAuthCode process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StartBindingSocialAccountSuccess(@NotNull ConnectSocialAccountEnterOAuthCode process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ StartBindingSocialAccountSuccess copy$default(StartBindingSocialAccountSuccess startBindingSocialAccountSuccess, ConnectSocialAccountEnterOAuthCode connectSocialAccountEnterOAuthCode, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    connectSocialAccountEnterOAuthCode = startBindingSocialAccountSuccess.process;
                }
                return startBindingSocialAccountSuccess.copy(connectSocialAccountEnterOAuthCode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ConnectSocialAccountEnterOAuthCode getProcess() {
                return this.process;
            }

            @NotNull
            public final StartBindingSocialAccountSuccess copy(@NotNull ConnectSocialAccountEnterOAuthCode process) {
                Intrinsics.m151744j(process, "process");
                return new StartBindingSocialAccountSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof StartBindingSocialAccountSuccess) && Intrinsics.m151739e(this.process, ((StartBindingSocialAccountSuccess) other).process);
            }

            @NotNull
            public final ConnectSocialAccountEnterOAuthCode getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "StartBindingSocialAccountSuccess(process=" + this.process + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartEmailProcess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class StartEmailProcess extends Action {

            @NotNull
            private final UserAccount account;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StartEmailProcess(@NotNull UserAccount account) {
                super(null);
                Intrinsics.m151744j(account, "account");
                this.account = account;
            }

            public static /* synthetic */ StartEmailProcess copy$default(StartEmailProcess startEmailProcess, UserAccount userAccount, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = startEmailProcess.account;
                }
                return startEmailProcess.copy(userAccount);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final StartEmailProcess copy(@NotNull UserAccount account) {
                Intrinsics.m151744j(account, "account");
                return new StartEmailProcess(account);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof StartEmailProcess) && Intrinsics.m151739e(this.account, ((StartEmailProcess) other).account);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            public int hashCode() {
                return this.account.hashCode();
            }

            @NotNull
            public String toString() {
                return "StartEmailProcess(account=" + this.account + ")";
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$StartUnbindSocialAccount;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "serviceProvider", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getServiceProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class StartUnbindSocialAccount extends Action {

            @NotNull
            private final OauthServiceProvider serviceProvider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StartUnbindSocialAccount(@NotNull OauthServiceProvider serviceProvider) {
                super(null);
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                this.serviceProvider = serviceProvider;
            }

            public static /* synthetic */ StartUnbindSocialAccount copy$default(StartUnbindSocialAccount startUnbindSocialAccount, OauthServiceProvider oauthServiceProvider, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    oauthServiceProvider = startUnbindSocialAccount.serviceProvider;
                }
                return startUnbindSocialAccount.copy(oauthServiceProvider);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            @NotNull
            public final StartUnbindSocialAccount copy(@NotNull OauthServiceProvider serviceProvider) {
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                return new StartUnbindSocialAccount(serviceProvider);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof StartUnbindSocialAccount) && this.serviceProvider == ((StartUnbindSocialAccount) other).serviceProvider;
            }

            @NotNull
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            public int hashCode() {
                return this.serviceProvider.hashCode();
            }

            @NotNull
            public String toString() {
                return "StartUnbindSocialAccount(serviceProvider=" + this.serviceProvider + ")";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$UnbindSocialAccount;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "serviceProvider", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getServiceProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class UnbindSocialAccount extends Action {

            @NotNull
            private final OauthServiceProvider serviceProvider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnbindSocialAccount(@NotNull OauthServiceProvider serviceProvider) {
                super(null);
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                this.serviceProvider = serviceProvider;
            }

            public static /* synthetic */ UnbindSocialAccount copy$default(UnbindSocialAccount unbindSocialAccount, OauthServiceProvider oauthServiceProvider, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    oauthServiceProvider = unbindSocialAccount.serviceProvider;
                }
                return unbindSocialAccount.copy(oauthServiceProvider);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            @NotNull
            public final UnbindSocialAccount copy(@NotNull OauthServiceProvider serviceProvider) {
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                return new UnbindSocialAccount(serviceProvider);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnbindSocialAccount) && this.serviceProvider == ((UnbindSocialAccount) other).serviceProvider;
            }

            @NotNull
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            public int hashCode() {
                return this.serviceProvider.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnbindSocialAccount(serviceProvider=" + this.serviceProvider + ")";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$UnbindSocialAccountFailed;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class UnbindSocialAccountFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnbindSocialAccountFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ UnbindSocialAccountFailed copy$default(UnbindSocialAccountFailed unbindSocialAccountFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = unbindSocialAccountFailed.failure;
                }
                return unbindSocialAccountFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final UnbindSocialAccountFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new UnbindSocialAccountFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnbindSocialAccountFailed) && Intrinsics.m151739e(this.failure, ((UnbindSocialAccountFailed) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnbindSocialAccountFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Action$UnbindSocialAccountSuccess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "unbindedServiceProvider", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getUnbindedServiceProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class UnbindSocialAccountSuccess extends Action {

            @NotNull
            private final UserAccount account;

            @NotNull
            private final OauthServiceProvider unbindedServiceProvider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnbindSocialAccountSuccess(@NotNull UserAccount account, @NotNull OauthServiceProvider unbindedServiceProvider) {
                super(null);
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(unbindedServiceProvider, "unbindedServiceProvider");
                this.account = account;
                this.unbindedServiceProvider = unbindedServiceProvider;
            }

            public static /* synthetic */ UnbindSocialAccountSuccess copy$default(UnbindSocialAccountSuccess unbindSocialAccountSuccess, UserAccount userAccount, OauthServiceProvider oauthServiceProvider, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = unbindSocialAccountSuccess.account;
                }
                if ((i3 & 2) != 0) {
                    oauthServiceProvider = unbindSocialAccountSuccess.unbindedServiceProvider;
                }
                return unbindSocialAccountSuccess.copy(userAccount, oauthServiceProvider);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OauthServiceProvider getUnbindedServiceProvider() {
                return this.unbindedServiceProvider;
            }

            @NotNull
            public final UnbindSocialAccountSuccess copy(@NotNull UserAccount account, @NotNull OauthServiceProvider unbindedServiceProvider) {
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(unbindedServiceProvider, "unbindedServiceProvider");
                return new UnbindSocialAccountSuccess(account, unbindedServiceProvider);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UnbindSocialAccountSuccess)) {
                    return false;
                }
                UnbindSocialAccountSuccess unbindSocialAccountSuccess = (UnbindSocialAccountSuccess) other;
                return Intrinsics.m151739e(this.account, unbindSocialAccountSuccess.account) && this.unbindedServiceProvider == unbindSocialAccountSuccess.unbindedServiceProvider;
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final OauthServiceProvider getUnbindedServiceProvider() {
                return this.unbindedServiceProvider;
            }

            public int hashCode() {
                return this.unbindedServiceProvider.hashCode() + (this.account.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "UnbindSocialAccountSuccess(account=" + this.account + ", unbindedServiceProvider=" + this.unbindedServiceProvider + ")";
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$AnalyticsLogger;", "", "invoke", "", "state", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "action", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface AnalyticsLogger {
        void invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000e\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u000e\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "", "()V", "ChangeName", "FinishWithCancel", "OpenSocialAccountService", "ShowBindErrorDialog", "ShowBindSuccessDialog", "ShowChangeEmailConfirmDialog", "ShowChangeEmailSuccessDialog", "ShowChangePasswordConfirmDialog", "ShowChangePhoneConfirmDialog", "ShowChangePhoneSuccessDialog", "ShowFailure", "ShowNextStep", "ShowSuccessMessage", "ShowUnbindSocialAccountDialog", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ChangeName;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$FinishWithCancel;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$OpenSocialAccountService;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowBindErrorDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowBindSuccessDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangeEmailConfirmDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangeEmailSuccessDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangePasswordConfirmDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangePhoneConfirmDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangePhoneSuccessDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowFailure;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowNextStep;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowSuccessMessage;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowUnbindSocialAccountDialog;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ChangeName;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ChangeName extends Effect {

            @Nullable
            private final String name;

            public ChangeName(@Nullable String str) {
                super(null);
                this.name = str;
            }

            public static /* synthetic */ ChangeName copy$default(ChangeName changeName, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = changeName.name;
                }
                return changeName.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            @NotNull
            public final ChangeName copy(@Nullable String name) {
                return new ChangeName(name);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChangeName) && Intrinsics.m151739e(this.name, ((ChangeName) other).name);
            }

            @Nullable
            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                String str = this.name;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChangeName(name=" + this.name + ")";
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$FinishWithCancel;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class FinishWithCancel extends Effect {

            @Nullable
            private final Failure failure;

            /* JADX WARN: Multi-variable type inference failed */
            public FinishWithCancel() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public FinishWithCancel(@Nullable Failure failure) {
                super(null);
                this.failure = failure;
            }

            public /* synthetic */ FinishWithCancel(Failure failure, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? null : failure);
            }

            public static /* synthetic */ FinishWithCancel copy$default(FinishWithCancel finishWithCancel, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = finishWithCancel.failure;
                }
                return finishWithCancel.copy(failure);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final FinishWithCancel copy(@Nullable Failure failure) {
                return new FinishWithCancel(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FinishWithCancel) && Intrinsics.m151739e(this.failure, ((FinishWithCancel) other).failure);
            }

            @Nullable
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                Failure failure = this.failure;
                if (failure == null) {
                    return 0;
                }
                return failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "FinishWithCancel(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$OpenSocialAccountService;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "process", "Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "(Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class OpenSocialAccountService extends Effect {

            @NotNull
            private final ConnectSocialAccountEnterOAuthCode process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenSocialAccountService(@NotNull ConnectSocialAccountEnterOAuthCode process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ OpenSocialAccountService copy$default(OpenSocialAccountService openSocialAccountService, ConnectSocialAccountEnterOAuthCode connectSocialAccountEnterOAuthCode, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    connectSocialAccountEnterOAuthCode = openSocialAccountService.process;
                }
                return openSocialAccountService.copy(connectSocialAccountEnterOAuthCode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ConnectSocialAccountEnterOAuthCode getProcess() {
                return this.process;
            }

            @NotNull
            public final OpenSocialAccountService copy(@NotNull ConnectSocialAccountEnterOAuthCode process) {
                Intrinsics.m151744j(process, "process");
                return new OpenSocialAccountService(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenSocialAccountService) && Intrinsics.m151739e(this.process, ((OpenSocialAccountService) other).process);
            }

            @NotNull
            public final ConnectSocialAccountEnterOAuthCode getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenSocialAccountService(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowBindErrorDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowBindErrorDialog extends Effect {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowBindErrorDialog(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ShowBindErrorDialog copy$default(ShowBindErrorDialog showBindErrorDialog, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = showBindErrorDialog.failure;
                }
                return showBindErrorDialog.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ShowBindErrorDialog copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ShowBindErrorDialog(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowBindErrorDialog) && Intrinsics.m151739e(this.failure, ((ShowBindErrorDialog) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowBindErrorDialog(failure=" + this.failure + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowBindSuccessDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", IronSourceConstants.EVENTS_PROVIDER, "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowBindSuccessDialog extends Effect {

            @NotNull
            private final OauthServiceProvider provider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowBindSuccessDialog(@NotNull OauthServiceProvider provider) {
                super(null);
                Intrinsics.m151744j(provider, "provider");
                this.provider = provider;
            }

            public static /* synthetic */ ShowBindSuccessDialog copy$default(ShowBindSuccessDialog showBindSuccessDialog, OauthServiceProvider oauthServiceProvider, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    oauthServiceProvider = showBindSuccessDialog.provider;
                }
                return showBindSuccessDialog.copy(oauthServiceProvider);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OauthServiceProvider getProvider() {
                return this.provider;
            }

            @NotNull
            public final ShowBindSuccessDialog copy(@NotNull OauthServiceProvider provider) {
                Intrinsics.m151744j(provider, "provider");
                return new ShowBindSuccessDialog(provider);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowBindSuccessDialog) && this.provider == ((ShowBindSuccessDialog) other).provider;
            }

            @NotNull
            public final OauthServiceProvider getProvider() {
                return this.provider;
            }

            public int hashCode() {
                return this.provider.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowBindSuccessDialog(provider=" + this.provider + ")";
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangeEmailConfirmDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowChangeEmailConfirmDialog extends Effect {

            @NotNull
            public static final ShowChangeEmailConfirmDialog INSTANCE = new ShowChangeEmailConfirmDialog();

            private ShowChangeEmailConfirmDialog() {
                super(null);
            }

            public String toString() {
                return ShowChangeEmailConfirmDialog.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangeEmailSuccessDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "email", "", "userHadEmail", "", "marketingAccepted", "(Ljava/lang/String;ZZ)V", "getEmail", "()Ljava/lang/String;", "getMarketingAccepted", "()Z", "getUserHadEmail", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowChangeEmailSuccessDialog extends Effect {

            @Nullable
            private final String email;
            private final boolean marketingAccepted;
            private final boolean userHadEmail;

            public ShowChangeEmailSuccessDialog(@Nullable String str, boolean z2, boolean z3) {
                super(null);
                this.email = str;
                this.userHadEmail = z2;
                this.marketingAccepted = z3;
            }

            public static /* synthetic */ ShowChangeEmailSuccessDialog copy$default(ShowChangeEmailSuccessDialog showChangeEmailSuccessDialog, String str, boolean z2, boolean z3, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = showChangeEmailSuccessDialog.email;
                }
                if ((i3 & 2) != 0) {
                    z2 = showChangeEmailSuccessDialog.userHadEmail;
                }
                if ((i3 & 4) != 0) {
                    z3 = showChangeEmailSuccessDialog.marketingAccepted;
                }
                return showChangeEmailSuccessDialog.copy(str, z2, z3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getUserHadEmail() {
                return this.userHadEmail;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getMarketingAccepted() {
                return this.marketingAccepted;
            }

            @NotNull
            public final ShowChangeEmailSuccessDialog copy(@Nullable String email, boolean userHadEmail, boolean marketingAccepted) {
                return new ShowChangeEmailSuccessDialog(email, userHadEmail, marketingAccepted);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowChangeEmailSuccessDialog)) {
                    return false;
                }
                ShowChangeEmailSuccessDialog showChangeEmailSuccessDialog = (ShowChangeEmailSuccessDialog) other;
                return Intrinsics.m151739e(this.email, showChangeEmailSuccessDialog.email) && this.userHadEmail == showChangeEmailSuccessDialog.userHadEmail && this.marketingAccepted == showChangeEmailSuccessDialog.marketingAccepted;
            }

            @Nullable
            public final String getEmail() {
                return this.email;
            }

            public final boolean getMarketingAccepted() {
                return this.marketingAccepted;
            }

            public final boolean getUserHadEmail() {
                return this.userHadEmail;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [int] */
            /* JADX WARN: Type inference failed for: r0v6, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1, types: [int] */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [int] */
            /* JADX WARN: Type inference failed for: r2v2 */
            public int hashCode() {
                String str = this.email;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                boolean z2 = this.userHadEmail;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                int i3 = (iHashCode + r2) * 31;
                boolean z3 = this.marketingAccepted;
                return i3 + (z3 ? 1 : z3);
            }

            @NotNull
            public String toString() {
                return "ShowChangeEmailSuccessDialog(email=" + this.email + ", userHadEmail=" + this.userHadEmail + ", marketingAccepted=" + this.marketingAccepted + ")";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangePasswordConfirmDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowChangePasswordConfirmDialog extends Effect {

            @NotNull
            public static final ShowChangePasswordConfirmDialog INSTANCE = new ShowChangePasswordConfirmDialog();

            private ShowChangePasswordConfirmDialog() {
                super(null);
            }

            public String toString() {
                return ShowChangePasswordConfirmDialog.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangePhoneConfirmDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowChangePhoneConfirmDialog extends Effect {

            @NotNull
            public static final ShowChangePhoneConfirmDialog INSTANCE = new ShowChangePhoneConfirmDialog();

            private ShowChangePhoneConfirmDialog() {
                super(null);
            }

            public String toString() {
                return ShowChangePhoneConfirmDialog.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowChangePhoneSuccessDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "phone", "", "(Ljava/lang/String;)V", "getPhone", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowChangePhoneSuccessDialog extends Effect {

            @Nullable
            private final String phone;

            public ShowChangePhoneSuccessDialog(@Nullable String str) {
                super(null);
                this.phone = str;
            }

            public static /* synthetic */ ShowChangePhoneSuccessDialog copy$default(ShowChangePhoneSuccessDialog showChangePhoneSuccessDialog, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = showChangePhoneSuccessDialog.phone;
                }
                return showChangePhoneSuccessDialog.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPhone() {
                return this.phone;
            }

            @NotNull
            public final ShowChangePhoneSuccessDialog copy(@Nullable String phone) {
                return new ShowChangePhoneSuccessDialog(phone);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowChangePhoneSuccessDialog) && Intrinsics.m151739e(this.phone, ((ShowChangePhoneSuccessDialog) other).phone);
            }

            @Nullable
            public final String getPhone() {
                return this.phone;
            }

            public int hashCode() {
                String str = this.phone;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowChangePhoneSuccessDialog(phone=" + this.phone + ")";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowFailure;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowFailure extends Effect {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowFailure(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ShowFailure copy$default(ShowFailure showFailure, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = showFailure.failure;
                }
                return showFailure.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ShowFailure copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ShowFailure(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowFailure) && Intrinsics.m151739e(this.failure, ((ShowFailure) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowFailure(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowNextStep;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowNextStep extends Effect {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowNextStep(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ ShowNextStep copy$default(ShowNextStep showNextStep, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = showNextStep.process;
                }
                return showNextStep.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final ShowNextStep copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new ShowNextStep(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowNextStep) && Intrinsics.m151739e(this.process, ((ShowNextStep) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowNextStep(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowSuccessMessage;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", PglCryptUtils.KEY_MESSAGE, "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowSuccessMessage extends Effect {

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowSuccessMessage(@NotNull String message) {
                super(null);
                Intrinsics.m151744j(message, "message");
                this.message = message;
            }

            public static /* synthetic */ ShowSuccessMessage copy$default(ShowSuccessMessage showSuccessMessage, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = showSuccessMessage.message;
                }
                return showSuccessMessage.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final ShowSuccessMessage copy(@NotNull String message) {
                Intrinsics.m151744j(message, "message");
                return new ShowSuccessMessage(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowSuccessMessage) && Intrinsics.m151739e(this.message, ((ShowSuccessMessage) other).message);
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowSuccessMessage(message=" + this.message + ")";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect$ShowUnbindSocialAccountDialog;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Effect;", "serviceProvider", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;)V", "getServiceProvider", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowUnbindSocialAccountDialog extends Effect {

            @NotNull
            private final OauthServiceProvider serviceProvider;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowUnbindSocialAccountDialog(@NotNull OauthServiceProvider serviceProvider) {
                super(null);
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                this.serviceProvider = serviceProvider;
            }

            public static /* synthetic */ ShowUnbindSocialAccountDialog copy$default(ShowUnbindSocialAccountDialog showUnbindSocialAccountDialog, OauthServiceProvider oauthServiceProvider, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    oauthServiceProvider = showUnbindSocialAccountDialog.serviceProvider;
                }
                return showUnbindSocialAccountDialog.copy(oauthServiceProvider);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            @NotNull
            public final ShowUnbindSocialAccountDialog copy(@NotNull OauthServiceProvider serviceProvider) {
                Intrinsics.m151744j(serviceProvider, "serviceProvider");
                return new ShowUnbindSocialAccountDialog(serviceProvider);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowUnbindSocialAccountDialog) && this.serviceProvider == ((ShowUnbindSocialAccountDialog) other).serviceProvider;
            }

            @NotNull
            public final OauthServiceProvider getServiceProvider() {
                return this.serviceProvider;
            }

            public int hashCode() {
                return this.serviceProvider.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowUnbindSocialAccountDialog(serviceProvider=" + this.serviceProvider + ")";
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "", "()V", "BindingProcess", "Content", "Error", "Init", "Loading", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$BindingProcess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Content;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Error;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Init;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Loading;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$State$BindingProcess;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "process", "Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getProcess", "()Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountEnterOAuthCode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class BindingProcess extends State {

            @NotNull
            private final UserAccount account;

            @NotNull
            private final ConnectSocialAccountEnterOAuthCode process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BindingProcess(@NotNull UserAccount account, @NotNull ConnectSocialAccountEnterOAuthCode process) {
                super(null);
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(process, "process");
                this.account = account;
                this.process = process;
            }

            public static /* synthetic */ BindingProcess copy$default(BindingProcess bindingProcess, UserAccount userAccount, ConnectSocialAccountEnterOAuthCode connectSocialAccountEnterOAuthCode, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = bindingProcess.account;
                }
                if ((i3 & 2) != 0) {
                    connectSocialAccountEnterOAuthCode = bindingProcess.process;
                }
                return bindingProcess.copy(userAccount, connectSocialAccountEnterOAuthCode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ConnectSocialAccountEnterOAuthCode getProcess() {
                return this.process;
            }

            @NotNull
            public final BindingProcess copy(@NotNull UserAccount account, @NotNull ConnectSocialAccountEnterOAuthCode process) {
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(process, "process");
                return new BindingProcess(account, process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BindingProcess)) {
                    return false;
                }
                BindingProcess bindingProcess = (BindingProcess) other;
                return Intrinsics.m151739e(this.account, bindingProcess.account) && Intrinsics.m151739e(this.process, bindingProcess.process);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final ConnectSocialAccountEnterOAuthCode getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode() + (this.account.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "BindingProcess(account=" + this.account + ", process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Content;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Content extends State {

            @NotNull
            private final UserAccount account;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Content(@NotNull UserAccount account) {
                super(null);
                Intrinsics.m151744j(account, "account");
                this.account = account;
            }

            public static /* synthetic */ Content copy$default(Content content, UserAccount userAccount, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = content.account;
                }
                return content.copy(userAccount);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final Content copy(@NotNull UserAccount account) {
                Intrinsics.m151744j(account, "account");
                return new Content(account);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Content) && Intrinsics.m151739e(this.account, ((Content) other).account);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            public int hashCode() {
                return this.account.hashCode();
            }

            @NotNull
            public String toString() {
                return "Content(account=" + this.account + ")";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Error;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Error extends State {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ Error copy$default(Error error, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = error.failure;
                }
                return error.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final Error copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new Error(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m151739e(this.failure, ((Error) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Init;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "()V", "toString", "", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Init extends State {

            @NotNull
            public static final Init INSTANCE = new Init();

            private Init() {
                super(null);
            }

            public String toString() {
                return Init.class.getSimpleName();
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/PassportProfile$State$Loading;", "Lru/yoomoney/sdk/auth/passport/PassportProfile$State;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Loading extends State {

            @NotNull
            private final UserAccount account;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull UserAccount account) {
                super(null);
                Intrinsics.m151744j(account, "account");
                this.account = account;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, UserAccount userAccount, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = loading.account;
                }
                return loading.copy(userAccount);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final Loading copy(@NotNull UserAccount account) {
                Intrinsics.m151744j(account, "account");
                return new Loading(account);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.m151739e(this.account, ((Loading) other).account);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            public int hashCode() {
                return this.account.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(account=" + this.account + ")";
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private PassportProfile() {
    }
}
