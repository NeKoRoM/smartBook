package ru.yoomoney.sdk.auth.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.account.model.ChangeEmailProcess;
import ru.yoomoney.sdk.auth.api.account.model.ChangePasswordProcess;
import ru.yoomoney.sdk.auth.api.account.model.ChangePhoneProcess;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcess;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcess;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcess;
import ru.yoomoney.sdk.auth.api.passwordRecovery.model.PasswordRecoveryProcess;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m150671d2 = {"toProcessType", "Lru/yoomoney/sdk/auth/api/ProcessType;", "Lru/yoomoney/sdk/auth/api/Process;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ProcessKt {
    @NotNull
    public static final ProcessType toProcessType(@NotNull Process process) {
        Intrinsics.m151744j(process, "<this>");
        if (process instanceof EnrollmentProcess) {
            return ProcessType.ENROLLMENT;
        }
        if (process instanceof MigrationProcess) {
            return ProcessType.MIGRATION;
        }
        if (process instanceof LoginProcess) {
            return ProcessType.LOGIN;
        }
        if (process instanceof ChangeEmailProcess) {
            return ProcessType.CHANGE_EMAIL;
        }
        if (process instanceof ChangePhoneProcess) {
            return ProcessType.CHANGE_PHONE;
        }
        if (process instanceof ChangePasswordProcess) {
            return ProcessType.CHANGE_PASSWORD;
        }
        if (process instanceof PasswordRecoveryProcess) {
            return ProcessType.PASSWORD_RECOVERY;
        }
        throw new IllegalArgumentException("no type for process " + process);
    }
}
