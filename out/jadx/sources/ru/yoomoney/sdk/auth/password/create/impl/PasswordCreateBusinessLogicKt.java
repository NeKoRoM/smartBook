package ru.yoomoney.sdk.auth.password.create.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordSuccessResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPasswordSuccessResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordSuccessResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordSuccessResponse;
import ru.yoomoney.sdk.auth.password.create.PasswordCreate;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000\u001a\u0016\u0010\n\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0000\u001a\u0016\u0010\f\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0000\u001a\u0016\u0010\u000e\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m150671d2 = {"MAX_VALID_PASSWORD_LENGTH", "", "MIN_VALID_PASSWORD_LENGTH", "REGEX_VALID_SYMBOLS", "", "enrollmentTransformSetPassword", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPasswordResponse;", "migrationTransformSetPassword", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPasswordResponse;", "passwordChangeTransformSetPassword", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeSetPasswordResponse;", "passwordRecoveryTransformSetPassword", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoverySetPasswordResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordCreateBusinessLogicKt {
    private static final int MAX_VALID_PASSWORD_LENGTH = 30;
    private static final int MIN_VALID_PASSWORD_LENGTH = 8;

    @NotNull
    private static final String REGEX_VALID_SYMBOLS = "^[A-Za-z0-9`@#$%^&*()_=+!\\\\\\[\\]{}:;\"|,.]+$";

    @NotNull
    public static final PasswordCreate.Action enrollmentTransformSetPassword(@NotNull Result<? extends EnrollmentSetPasswordResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new PasswordCreate.Action.PasswordCreateFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        EnrollmentSetPasswordResponse enrollmentSetPasswordResponse = (EnrollmentSetPasswordResponse) ((Result.Success) result).getValue();
        if (enrollmentSetPasswordResponse instanceof EnrollmentSetPasswordSuccessResponse) {
            return new PasswordCreate.Action.SetPasswordSuccess(((EnrollmentSetPasswordSuccessResponse) enrollmentSetPasswordResponse).getProcess());
        }
        if (enrollmentSetPasswordResponse instanceof EnrollmentSetPasswordErrorResponse) {
            return new PasswordCreate.Action.SetPasswordFail(((EnrollmentSetPasswordErrorResponse) enrollmentSetPasswordResponse).getError());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PasswordCreate.Action migrationTransformSetPassword(@NotNull Result<? extends MigrationSetPasswordResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new PasswordCreate.Action.PasswordCreateFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        MigrationSetPasswordResponse migrationSetPasswordResponse = (MigrationSetPasswordResponse) ((Result.Success) result).getValue();
        if (migrationSetPasswordResponse instanceof MigrationSetPasswordSuccessResponse) {
            return new PasswordCreate.Action.SetPasswordSuccess(((MigrationSetPasswordSuccessResponse) migrationSetPasswordResponse).getProcess());
        }
        if (migrationSetPasswordResponse instanceof MigrationSetPasswordErrorResponse) {
            return new PasswordCreate.Action.SetPasswordFail(((MigrationSetPasswordErrorResponse) migrationSetPasswordResponse).getError());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PasswordCreate.Action passwordChangeTransformSetPassword(@NotNull Result<? extends PasswordChangeSetPasswordResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new PasswordCreate.Action.PasswordCreateFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        PasswordChangeSetPasswordResponse passwordChangeSetPasswordResponse = (PasswordChangeSetPasswordResponse) ((Result.Success) result).getValue();
        if (passwordChangeSetPasswordResponse instanceof PasswordChangeSetPasswordSuccessResponse) {
            return new PasswordCreate.Action.SetPasswordSuccess(((PasswordChangeSetPasswordSuccessResponse) passwordChangeSetPasswordResponse).getProcess());
        }
        if (passwordChangeSetPasswordResponse instanceof PasswordChangeSetPasswordErrorResponse) {
            return new PasswordCreate.Action.SetPasswordFail(((PasswordChangeSetPasswordErrorResponse) passwordChangeSetPasswordResponse).getError());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final PasswordCreate.Action passwordRecoveryTransformSetPassword(@NotNull Result<? extends PasswordRecoverySetPasswordResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new PasswordCreate.Action.PasswordCreateFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        PasswordRecoverySetPasswordResponse passwordRecoverySetPasswordResponse = (PasswordRecoverySetPasswordResponse) ((Result.Success) result).getValue();
        if (passwordRecoverySetPasswordResponse instanceof PasswordRecoverySetPasswordSuccessResponse) {
            return new PasswordCreate.Action.SetPasswordSuccess(((PasswordRecoverySetPasswordSuccessResponse) passwordRecoverySetPasswordResponse).getProcess());
        }
        if (passwordRecoverySetPasswordResponse instanceof PasswordRecoverySetPasswordErrorResponse) {
            return new PasswordCreate.Action.SetPasswordFail(((PasswordRecoverySetPasswordErrorResponse) passwordRecoverySetPasswordResponse).getError());
        }
        throw new NoWhenBranchMatchedException();
    }
}
