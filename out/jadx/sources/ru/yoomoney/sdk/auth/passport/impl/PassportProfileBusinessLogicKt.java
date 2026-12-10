package ru.yoomoney.sdk.auth.passport.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountEnterOAuthCode;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountFailure;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountProcess;
import ru.yoomoney.sdk.auth.api.account.model.ConnectSocialAccountSuccess;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.ConnectSocialAccountErrorResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.ConnectSocialAccountResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.ConnectSocialAccountSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.EnterOauthCodeErrorResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.EnterOauthCodeResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.EnterOauthCodeSuccessResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.SberOauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.VkOauthCodeParameters;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;
import ru.yoomoney.sdk.auth.passport.PassportProfile;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\"\u0010\u0006\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0004\u0012\u00020\t0\u0007H\u0000\u001a\u0018\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0002\u001a\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0002\u001a\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\tH\u0002\u001a\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\tH\u0002\u001a\u0016\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003H\u0000\u001a\u0016\u0010\u0013\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H\u0000\u001a\u0016\u0010\u0015\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003H\u0000\u001a\"\u0010\u0017\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u0004\u0012\u00020\t0\u0007H\u0000\u001a\"\u0010\u0018\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\t0\u0007H\u0000\u001a\f\u0010\u0019\u001a\u00020\u001a*\u00020\u001bH\u0002¨\u0006\u001c"}, m150671d2 = {"accountTransform", "Lru/yoomoney/sdk/auth/passport/PassportProfile$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "emailAccountTransform", "enterOAuthCodeSocialAccountTransform", "Lkotlin/Pair;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/EnterOauthCodeResponse;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "handleConnectSocialAccountProcessFromEnterOAuthCodeSocialAccountTransform", "Lru/yoomoney/sdk/auth/api/account/model/ConnectSocialAccountProcess;", "serviceProvider", "handleConnectSocialAccountProcessFromStartBindingSocialAccountTransform", "handleConnectSocialAccountResponseFromStartBindingSocialAccountTransform", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/ConnectSocialAccountResponse;", "handleEnterOauthCodeResponseFromEnterOAuthCodeSocialAccountTransform", "setEmailTransform", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailSuccessResponse;", "setPasswordTransform", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordSuccessResponse;", "setPhoneTransform", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneSuccessResponse;", "startBindingSocialAccountTransform", "unbindSocialAccountTransform", "getState", "", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthCodeParameters;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PassportProfileBusinessLogicKt {
    @NotNull
    public static final PassportProfile.Action accountTransform(@NotNull Result<UserAccount> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new PassportProfile.Action.AccountSuccess((UserAccount) ((Result.Success) result).getValue(), null, 2, null);
        }
        if (result instanceof Result.Fail) {
            return new PassportProfile.Action.AccountFailed(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PassportProfile.Action emailAccountTransform(@NotNull Result<UserAccount> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new PassportProfile.Action.StartEmailProcess((UserAccount) ((Result.Success) result).getValue());
        }
        if (result instanceof Result.Fail) {
            return new PassportProfile.Action.AccountFailed(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PassportProfile.Action enterOAuthCodeSocialAccountTransform(@NotNull Pair<? extends Result<? extends EnterOauthCodeResponse>, ? extends OauthServiceProvider> result) {
        Intrinsics.m151744j(result, "result");
        Result result2 = (Result) result.m150681e();
        if (result2 instanceof Result.Success) {
            return m166076xb7a14977((EnterOauthCodeResponse) ((Result.Success) result2).getValue(), (OauthServiceProvider) result.m150682f());
        }
        if (result2 instanceof Result.Fail) {
            return new PassportProfile.Action.BindingSocialAccountFailed(((Result.Fail) result2).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getState(OauthCodeParameters oauthCodeParameters) {
        if (oauthCodeParameters instanceof SberOauthCodeParameters) {
            return ((SberOauthCodeParameters) oauthCodeParameters).getState();
        }
        return oauthCodeParameters instanceof VkOauthCodeParameters ? ((VkOauthCodeParameters) oauthCodeParameters).getState() : "";
    }

    /* JADX INFO: renamed from: handleConnectSocialAccountProcessFromEnterOAuthCodeSocialAccountTransform */
    private static final PassportProfile.Action m166073x2ba890b3(ConnectSocialAccountProcess connectSocialAccountProcess, OauthServiceProvider oauthServiceProvider) {
        if (connectSocialAccountProcess instanceof ConnectSocialAccountSuccess) {
            return new PassportProfile.Action.BindSocialAccountSuccess(((ConnectSocialAccountSuccess) connectSocialAccountProcess).getAccount(), oauthServiceProvider);
        }
        return connectSocialAccountProcess instanceof ConnectSocialAccountFailure ? new PassportProfile.Action.BindSocialAccountError(ProcessErrorExtensionsKt.toSocialAccountFailure(((ConnectSocialAccountFailure) connectSocialAccountProcess).getError(), oauthServiceProvider)) : new PassportProfile.Action.BindingSocialAccountFailed(new TechnicalFailure(null, 1, null));
    }

    /* JADX INFO: renamed from: handleConnectSocialAccountProcessFromStartBindingSocialAccountTransform */
    private static final PassportProfile.Action m166074x459642aa(ConnectSocialAccountProcess connectSocialAccountProcess, OauthServiceProvider oauthServiceProvider) {
        if (connectSocialAccountProcess instanceof ConnectSocialAccountEnterOAuthCode) {
            return new PassportProfile.Action.StartBindingSocialAccountSuccess((ConnectSocialAccountEnterOAuthCode) connectSocialAccountProcess);
        }
        return connectSocialAccountProcess instanceof ConnectSocialAccountFailure ? new PassportProfile.Action.BindSocialAccountError(ProcessErrorExtensionsKt.toSocialAccountFailure(((ConnectSocialAccountFailure) connectSocialAccountProcess).getError(), oauthServiceProvider)) : new PassportProfile.Action.BindingSocialAccountFailed(new TechnicalFailure(null, 1, null));
    }

    /* JADX INFO: renamed from: handleConnectSocialAccountResponseFromStartBindingSocialAccountTransform */
    private static final PassportProfile.Action m166075xd0bf4f8(ConnectSocialAccountResponse connectSocialAccountResponse, OauthServiceProvider oauthServiceProvider) {
        if (connectSocialAccountResponse instanceof ConnectSocialAccountSuccessResponse) {
            return m166074x459642aa(((ConnectSocialAccountSuccessResponse) connectSocialAccountResponse).getProcess(), oauthServiceProvider);
        }
        if (connectSocialAccountResponse instanceof ConnectSocialAccountErrorResponse) {
            return new PassportProfile.Action.BindSocialAccountError(ProcessErrorExtensionsKt.toFailure(((ConnectSocialAccountErrorResponse) connectSocialAccountResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: handleEnterOauthCodeResponseFromEnterOAuthCodeSocialAccountTransform */
    private static final PassportProfile.Action m166076xb7a14977(EnterOauthCodeResponse enterOauthCodeResponse, OauthServiceProvider oauthServiceProvider) {
        if (enterOauthCodeResponse instanceof EnterOauthCodeSuccessResponse) {
            return m166073x2ba890b3(((EnterOauthCodeSuccessResponse) enterOauthCodeResponse).getProcess(), oauthServiceProvider);
        }
        if (enterOauthCodeResponse instanceof EnterOauthCodeErrorResponse) {
            return new PassportProfile.Action.BindSocialAccountError(ProcessErrorExtensionsKt.toFailure(((EnterOauthCodeErrorResponse) enterOauthCodeResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PassportProfile.Action setEmailTransform(@NotNull Result<EmailSuccessResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new PassportProfile.Action.SetEmailSuccess(((EmailSuccessResponse) ((Result.Success) result).getValue()).getProcess());
        }
        if (result instanceof Result.Fail) {
            return new PassportProfile.Action.ChangeEmailFailed(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PassportProfile.Action setPasswordTransform(@NotNull Result<PasswordSuccessResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new PassportProfile.Action.SetPasswordSuccess(((PasswordSuccessResponse) ((Result.Success) result).getValue()).getProcess());
        }
        if (result instanceof Result.Fail) {
            return new PassportProfile.Action.ChangePasswordFailed(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PassportProfile.Action setPhoneTransform(@NotNull Result<PhoneSuccessResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new PassportProfile.Action.SetPhoneSuccess(((PhoneSuccessResponse) ((Result.Success) result).getValue()).getProcess());
        }
        if (result instanceof Result.Fail) {
            return new PassportProfile.Action.ChangePhoneFailed(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PassportProfile.Action startBindingSocialAccountTransform(@NotNull Pair<? extends Result<? extends ConnectSocialAccountResponse>, ? extends OauthServiceProvider> result) {
        Intrinsics.m151744j(result, "result");
        Result result2 = (Result) result.m150681e();
        if (result2 instanceof Result.Success) {
            return m166075xd0bf4f8((ConnectSocialAccountResponse) ((Result.Success) result2).getValue(), (OauthServiceProvider) result.m150682f());
        }
        if (result2 instanceof Result.Fail) {
            return new PassportProfile.Action.BindingSocialAccountFailed(((Result.Fail) result2).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PassportProfile.Action unbindSocialAccountTransform(@NotNull Pair<? extends Result<UserAccount>, ? extends OauthServiceProvider> result) {
        Intrinsics.m151744j(result, "result");
        Result result2 = (Result) result.m150681e();
        if (result2 instanceof Result.Success) {
            return new PassportProfile.Action.UnbindSocialAccountSuccess((UserAccount) ((Result.Success) result2).getValue(), (OauthServiceProvider) result.m150682f());
        }
        if (result2 instanceof Result.Fail) {
            return new PassportProfile.Action.UnbindSocialAccountFailed(((Result.Fail) result2).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }
}
