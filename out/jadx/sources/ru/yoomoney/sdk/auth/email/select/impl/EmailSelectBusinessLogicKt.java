package ru.yoomoney.sdk.auth.email.select.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailSuccessResponse;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.email.select.EmailSelect;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"migrationTransformSendEmail", "Lru/yoomoney/sdk/auth/email/select/EmailSelect$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailSelectBusinessLogicKt {
    @NotNull
    public static final EmailSelect.Action migrationTransformSendEmail(@NotNull Result<? extends MigrationSetEmailResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new EmailSelect.Action.SendEmailFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        MigrationSetEmailResponse migrationSetEmailResponse = (MigrationSetEmailResponse) ((Result.Success) result).getValue();
        if (migrationSetEmailResponse instanceof MigrationSetEmailSuccessResponse) {
            return new EmailSelect.Action.SendEmailSuccess(((MigrationSetEmailSuccessResponse) migrationSetEmailResponse).getProcess());
        }
        if (migrationSetEmailResponse instanceof MigrationSetEmailErrorResponse) {
            return new EmailSelect.Action.SendEmailFailure(ProcessErrorExtensionsKt.toFailure(((MigrationSetEmailErrorResponse) migrationSetEmailResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
