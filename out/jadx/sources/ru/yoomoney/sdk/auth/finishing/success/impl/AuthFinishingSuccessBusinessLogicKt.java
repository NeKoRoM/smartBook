package ru.yoomoney.sdk.auth.finishing.success.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.ProcessKt;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentAcquireAuthorizationErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentAcquireAuthorizationSuccessResponse;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcess;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessSuccess;
import ru.yoomoney.sdk.auth.api.login.method.LoginAcquireAuthorizationErrorResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginAcquireAuthorizationSuccessResponse;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcess;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessSuccess;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationAcquireAuthorizationErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationAcquireAuthorizationSuccessResponse;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcess;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcessSuccess;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess;
import ru.yoomoney.sdk.auth.finishing.success.domain.AccountCommandResult;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u0004\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a\u0016\u0010\b\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0000\u001a\u0016\u0010\n\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0000¨\u0006\f"}, m150671d2 = {"accountTransform", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "commandResult", "Lru/yoomoney/sdk/auth/finishing/success/domain/AccountCommandResult;", "enrollmentTransformAcquireAuthorization", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentAcquireAuthorizationResponse;", "loginTransformAcquireAuthorization", "Lru/yoomoney/sdk/auth/api/login/method/LoginAcquireAuthorizationResponse;", "migrationTransformAcquireAuthorization", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationAcquireAuthorizationResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthFinishingSuccessBusinessLogicKt {
    @NotNull
    public static final AuthFinishingSuccess.Action accountTransform(@NotNull AccountCommandResult commandResult) {
        Intrinsics.m151744j(commandResult, "commandResult");
        Result<UserAccount> userAccountResult = commandResult.getUserAccountResult();
        if (userAccountResult instanceof Result.Success) {
            return new AuthFinishingSuccess.Action.SuccessAccount(commandResult.getProcessType(), commandResult.getAccessToken(), (UserAccount) ((Result.Success) commandResult.getUserAccountResult()).getValue(), commandResult.getBindSocialAccountResult());
        }
        if (userAccountResult instanceof Result.Fail) {
            return new AuthFinishingSuccess.Action.FailAccount(commandResult.getProcessType(), commandResult.getAccessToken(), ((Result.Fail) commandResult.getUserAccountResult()).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final AuthFinishingSuccess.Action enrollmentTransformAcquireAuthorization(@NotNull Result<? extends EnrollmentAcquireAuthorizationResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new AuthFinishingSuccess.Action.FailAcquire(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        EnrollmentAcquireAuthorizationResponse enrollmentAcquireAuthorizationResponse = (EnrollmentAcquireAuthorizationResponse) ((Result.Success) result).getValue();
        if (!(enrollmentAcquireAuthorizationResponse instanceof EnrollmentAcquireAuthorizationSuccessResponse)) {
            if (enrollmentAcquireAuthorizationResponse instanceof EnrollmentAcquireAuthorizationErrorResponse) {
                return new AuthFinishingSuccess.Action.FailAcquire(ProcessErrorExtensionsKt.toFailure(((EnrollmentAcquireAuthorizationErrorResponse) enrollmentAcquireAuthorizationResponse).getError()));
            }
            throw new NoWhenBranchMatchedException();
        }
        EnrollmentProcess process = ((EnrollmentAcquireAuthorizationSuccessResponse) enrollmentAcquireAuthorizationResponse).getProcess();
        if (!(process instanceof EnrollmentProcessSuccess)) {
            return new AuthFinishingSuccess.Action.NextStep(process);
        }
        ProcessType processType = ProcessKt.toProcessType(process);
        EnrollmentProcessSuccess enrollmentProcessSuccess = (EnrollmentProcessSuccess) process;
        return new AuthFinishingSuccess.Action.LoadAccount(processType, enrollmentProcessSuccess.getAccessToken(), enrollmentProcessSuccess.getBindSocialAccountResult());
    }

    @NotNull
    public static final AuthFinishingSuccess.Action loginTransformAcquireAuthorization(@NotNull Result<? extends LoginAcquireAuthorizationResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new AuthFinishingSuccess.Action.FailAcquire(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        LoginAcquireAuthorizationResponse loginAcquireAuthorizationResponse = (LoginAcquireAuthorizationResponse) ((Result.Success) result).getValue();
        if (!(loginAcquireAuthorizationResponse instanceof LoginAcquireAuthorizationSuccessResponse)) {
            if (loginAcquireAuthorizationResponse instanceof LoginAcquireAuthorizationErrorResponse) {
                return new AuthFinishingSuccess.Action.FailAcquire(ProcessErrorExtensionsKt.toFailure(((LoginAcquireAuthorizationErrorResponse) loginAcquireAuthorizationResponse).getError()));
            }
            throw new NoWhenBranchMatchedException();
        }
        LoginProcess process = ((LoginAcquireAuthorizationSuccessResponse) loginAcquireAuthorizationResponse).getProcess();
        if (!(process instanceof LoginProcessSuccess)) {
            return new AuthFinishingSuccess.Action.NextStep(process);
        }
        ProcessType processType = ProcessKt.toProcessType(process);
        LoginProcessSuccess loginProcessSuccess = (LoginProcessSuccess) process;
        return new AuthFinishingSuccess.Action.LoadAccount(processType, loginProcessSuccess.getAccessToken(), loginProcessSuccess.getBindSocialAccountResult());
    }

    @NotNull
    public static final AuthFinishingSuccess.Action migrationTransformAcquireAuthorization(@NotNull Result<? extends MigrationAcquireAuthorizationResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new AuthFinishingSuccess.Action.FailAcquire(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        MigrationAcquireAuthorizationResponse migrationAcquireAuthorizationResponse = (MigrationAcquireAuthorizationResponse) ((Result.Success) result).getValue();
        if (!(migrationAcquireAuthorizationResponse instanceof MigrationAcquireAuthorizationSuccessResponse)) {
            if (migrationAcquireAuthorizationResponse instanceof MigrationAcquireAuthorizationErrorResponse) {
                return new AuthFinishingSuccess.Action.FailAcquire(ProcessErrorExtensionsKt.toFailure(((MigrationAcquireAuthorizationErrorResponse) migrationAcquireAuthorizationResponse).getError()));
            }
            throw new NoWhenBranchMatchedException();
        }
        MigrationProcess process = ((MigrationAcquireAuthorizationSuccessResponse) migrationAcquireAuthorizationResponse).getProcess();
        if (!(process instanceof MigrationProcessSuccess)) {
            return new AuthFinishingSuccess.Action.NextStep(process);
        }
        ProcessType processType = ProcessKt.toProcessType(process);
        MigrationProcessSuccess migrationProcessSuccess = (MigrationProcessSuccess) process;
        return new AuthFinishingSuccess.Action.LoadAccount(processType, migrationProcessSuccess.getAccessToken(), migrationProcessSuccess.getBindSocialAccountResult());
    }
}
