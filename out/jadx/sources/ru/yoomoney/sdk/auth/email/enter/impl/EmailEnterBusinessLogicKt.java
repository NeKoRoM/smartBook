package ru.yoomoney.sdk.auth.email.enter.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailSuccessResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailSuccessResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailSuccessResponse;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.email.enter.EmailEnter;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000\u001a\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0000\u001a\u0016\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m150671d2 = {"DEFAULT_EMAIL_MIN_LENGTH", "", "changeEmailTransformSendEmail", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeSetEmailResponse;", "enrollmentTransformSendEmail", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetEmailResponse;", "migrationTransformSendEmail", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailEnterBusinessLogicKt {
    private static final int DEFAULT_EMAIL_MIN_LENGTH = 6;

    @NotNull
    public static final EmailEnter.Action changeEmailTransformSendEmail(@NotNull Result<? extends EmailChangeSetEmailResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new EmailEnter.Action.SendEmailFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        EmailChangeSetEmailResponse emailChangeSetEmailResponse = (EmailChangeSetEmailResponse) ((Result.Success) result).getValue();
        if (emailChangeSetEmailResponse instanceof EmailChangeSetEmailSuccessResponse) {
            return new EmailEnter.Action.SendEmailSuccess(((EmailChangeSetEmailSuccessResponse) emailChangeSetEmailResponse).getProcess());
        }
        if (emailChangeSetEmailResponse instanceof EmailChangeSetEmailErrorResponse) {
            return new EmailEnter.Action.SendEmailFailure(ProcessErrorExtensionsKt.toFailure(((EmailChangeSetEmailErrorResponse) emailChangeSetEmailResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final EmailEnter.Action enrollmentTransformSendEmail(@NotNull Result<? extends EnrollmentSetEmailResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new EmailEnter.Action.SendEmailFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        EnrollmentSetEmailResponse enrollmentSetEmailResponse = (EnrollmentSetEmailResponse) ((Result.Success) result).getValue();
        if (enrollmentSetEmailResponse instanceof EnrollmentSetEmailSuccessResponse) {
            return new EmailEnter.Action.SendEmailSuccess(((EnrollmentSetEmailSuccessResponse) enrollmentSetEmailResponse).getProcess());
        }
        if (enrollmentSetEmailResponse instanceof EnrollmentSetEmailErrorResponse) {
            return new EmailEnter.Action.SendEmailFailure(ProcessErrorExtensionsKt.toFailure(((EnrollmentSetEmailErrorResponse) enrollmentSetEmailResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final EmailEnter.Action migrationTransformSendEmail(@NotNull Result<? extends MigrationSetEmailResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new EmailEnter.Action.SendEmailFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        MigrationSetEmailResponse migrationSetEmailResponse = (MigrationSetEmailResponse) ((Result.Success) result).getValue();
        if (migrationSetEmailResponse instanceof MigrationSetEmailSuccessResponse) {
            return new EmailEnter.Action.SendEmailSuccess(((MigrationSetEmailSuccessResponse) migrationSetEmailResponse).getProcess());
        }
        if (migrationSetEmailResponse instanceof MigrationSetEmailErrorResponse) {
            return new EmailEnter.Action.SendEmailFailure(ProcessErrorExtensionsKt.toFailure(((MigrationSetEmailErrorResponse) migrationSetEmailResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
