package ru.yoomoney.sdk.auth.router.auth;

import androidx.annotation.IdRes;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcess;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessAcquireAuthorization;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessFailure;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSetEmail;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSetPassword;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSetPhone;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSuccess;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSuggestAccount;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcess;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessAcquireAuthorization;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessChooseAccount;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessEnterIdentifier;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessEnterPassword;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessFailure;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessSuccess;
import ru.yoomoney.sdk.auth.api.migration.model.EmailInputSuggestions;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcess;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessAcquireAuthorization;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessFailure;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetEmail;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetPassword;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetPhone;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSetYandexToken;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSuccess;
import ru.yoomoney.sdk.auth.api.migration.model.PhoneInputSuggestions;
import ru.yoomoney.sdk.auth.api.model.ErrorInvalidOauthSecret;
import ru.yoomoney.sdk.auth.api.model.ErrorOauthAccountNotConnected;
import ru.yoomoney.sdk.auth.api.model.NotNeedMigration;
import ru.yoomoney.sdk.auth.api.model.NotRegistered;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.Suggestion;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcess;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessChooseAccount;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessConfirmEmail;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessConfirmPhone;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessEnterPhone;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessFailure;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessSetPassword;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcessSuccess;
import ru.yoomoney.sdk.auth.router.Router;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0003J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000eH\u0017J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0017¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/auth/router/auth/AuthRouterImpl;", "Lru/yoomoney/sdk/auth/router/Router;", "()V", "handleLoginProcessFailure", "", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcessFailure;", "handleMigrationProcessFailure", "Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcessFailure;", "handleMigrationProcessSetEmail", "Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcessSetEmail;", "handleMigrationProcessSetPhone", "Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcessSetPhone;", "next", "Lru/yoomoney/sdk/auth/api/Process;", "nextEnrollment", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "nextLogin", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "nextMigration", "Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;", "nextPasswordRecovery", "Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;", "reset", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthRouterImpl extends Router {
    @IdRes
    private final int handleLoginProcessFailure(LoginProcessFailure process) {
        ProcessError error = process.getError();
        if (error instanceof ErrorOauthAccountNotConnected) {
            return C26106R.id.oauthNotFoundFragment;
        }
        return error instanceof ErrorInvalidOauthSecret ? C26106R.id.oauthFailureFragment : C26106R.id.authFinishingFailureFragment;
    }

    private final int nextEnrollment(EnrollmentProcess process) {
        if (process instanceof EnrollmentProcessSetPhone) {
            return C26106R.id.phoneEnterFragment;
        }
        if (process instanceof EnrollmentProcessConfirmPhone) {
            return C26106R.id.phoneConfirmFragment;
        }
        if (process instanceof EnrollmentProcessSetPassword) {
            return C26106R.id.passwordCreateFragment;
        }
        if (process instanceof EnrollmentProcessSetEmail) {
            return C26106R.id.emailEnterFragment;
        }
        if (process instanceof EnrollmentProcessConfirmEmail) {
            return C26106R.id.emailConfirmFragment;
        }
        if (process instanceof EnrollmentProcessSuggestAccount) {
            return C26106R.id.selectAccountFragment;
        }
        if ((process instanceof EnrollmentProcessAcquireAuthorization) || (process instanceof EnrollmentProcessSuccess)) {
            return C26106R.id.authFinishingSuccessFragment;
        }
        if (process instanceof EnrollmentProcessFailure) {
            return C26106R.id.authFinishingFailureFragment;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int nextLogin(LoginProcess process) {
        if (process instanceof LoginProcessEnterIdentifier) {
            return C26106R.id.loginEnterFragment;
        }
        if (process instanceof LoginProcessConfirmPhone) {
            return C26106R.id.phoneConfirmFragment;
        }
        if (process instanceof LoginProcessConfirmEmail) {
            return C26106R.id.emailConfirmFragment;
        }
        if (process instanceof LoginProcessChooseAccount) {
            return C26106R.id.selectAccountFragment;
        }
        if (process instanceof LoginProcessEnterPassword) {
            return C26106R.id.passwordEnterFragment;
        }
        if ((process instanceof LoginProcessAcquireAuthorization) || (process instanceof LoginProcessSuccess)) {
            return C26106R.id.authFinishingSuccessFragment;
        }
        return process instanceof LoginProcessFailure ? handleLoginProcessFailure((LoginProcessFailure) process) : C26106R.id.authFinishingFailureFragment;
    }

    private final int nextMigration(MigrationProcess process) {
        if (process instanceof MigrationProcessSetPhone) {
            return handleMigrationProcessSetPhone((MigrationProcessSetPhone) process);
        }
        if (process instanceof MigrationProcessConfirmPhone) {
            return C26106R.id.phoneConfirmFragment;
        }
        if (process instanceof MigrationProcessSetPassword) {
            return C26106R.id.passwordCreateFragment;
        }
        if (process instanceof MigrationProcessSetEmail) {
            return handleMigrationProcessSetEmail((MigrationProcessSetEmail) process);
        }
        if (process instanceof MigrationProcessConfirmEmail) {
            return C26106R.id.emailConfirmFragment;
        }
        if (process instanceof MigrationProcessSetYandexToken) {
            return C26106R.id.yandexAcquireWebViewFragment;
        }
        if ((process instanceof MigrationProcessAcquireAuthorization) || (process instanceof MigrationProcessSuccess)) {
            return C26106R.id.authFinishingSuccessFragment;
        }
        if (process instanceof MigrationProcessFailure) {
            return handleMigrationProcessFailure((MigrationProcessFailure) process);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int nextPasswordRecovery(PasswordRecoveryProcess process) {
        if (process instanceof PasswordRecoveryProcessEnterPhone) {
            return C26106R.id.phoneEnterFragment;
        }
        if (process instanceof PasswordRecoveryProcessChooseAccount) {
            return C26106R.id.selectAccountFragment;
        }
        if (process instanceof PasswordRecoveryProcessConfirmPhone) {
            return C26106R.id.phoneConfirmFragment;
        }
        if (process instanceof PasswordRecoveryProcessConfirmEmail) {
            return C26106R.id.emailConfirmFragment;
        }
        if (process instanceof PasswordRecoveryProcessSetPassword) {
            return C26106R.id.passwordCreateFragment;
        }
        if (process instanceof PasswordRecoveryProcessFailure) {
            return C26106R.id.authFinishingFailureFragment;
        }
        if (process instanceof PasswordRecoveryProcessSuccess) {
            return C26106R.id.loginEnterFragment;
        }
        throw new NoWhenBranchMatchedException();
    }

    @IdRes
    public final int handleMigrationProcessFailure(@NotNull MigrationProcessFailure process) {
        Intrinsics.m151744j(process, "process");
        ProcessError error = process.getError();
        if (Intrinsics.m151739e(error, NotNeedMigration.INSTANCE)) {
            return C26106R.id.yandexAcquireLoginFragment;
        }
        return Intrinsics.m151739e(error, NotRegistered.INSTANCE) ? C26106R.id.yandexAcquireEnrollmentFragment : C26106R.id.authFinishingFailureFragment;
    }

    @IdRes
    public final int handleMigrationProcessSetEmail(@NotNull MigrationProcessSetEmail process) {
        List<Suggestion> items;
        Intrinsics.m151744j(process, "process");
        EmailInputSuggestions suggestion = process.getInputType().getSuggestion();
        return (suggestion == null || (items = suggestion.getItems()) == null) ? false : items.isEmpty() ^ true ? C26106R.id.emailSelectFragment : C26106R.id.emailEnterFragment;
    }

    @IdRes
    public final int handleMigrationProcessSetPhone(@NotNull MigrationProcessSetPhone process) {
        List<Suggestion> items;
        Intrinsics.m151744j(process, "process");
        PhoneInputSuggestions suggestion = process.getInputType().getSuggestion();
        return (suggestion == null || (items = suggestion.getItems()) == null) ? false : items.isEmpty() ^ true ? C26106R.id.phoneSelectFragment : C26106R.id.phoneEnterFragment;
    }

    @Override // ru.yoomoney.sdk.auth.router.Router
    @IdRes
    public int next(@NotNull Process process) {
        int iNextPasswordRecovery;
        Intrinsics.m151744j(process, "process");
        if (process instanceof EnrollmentProcess) {
            iNextPasswordRecovery = nextEnrollment((EnrollmentProcess) process);
        } else if (process instanceof LoginProcess) {
            iNextPasswordRecovery = nextLogin((LoginProcess) process);
        } else if (process instanceof MigrationProcess) {
            iNextPasswordRecovery = nextMigration((MigrationProcess) process);
        } else {
            if (!(process instanceof PasswordRecoveryProcess)) {
                throw new IllegalArgumentException("unknown process: " + process);
            }
            iNextPasswordRecovery = nextPasswordRecovery((PasswordRecoveryProcess) process);
        }
        setCurrentFragmentId$auth_release(iNextPasswordRecovery);
        if (process.getAddToBackStack()) {
            getBackStack$auth_release().push(Integer.valueOf(iNextPasswordRecovery));
        }
        return iNextPasswordRecovery;
    }

    @Override // ru.yoomoney.sdk.auth.router.Router
    @IdRes
    public int reset() {
        getBackStack$auth_release().clear();
        return C26106R.id.authLoadingFragment;
    }
}
