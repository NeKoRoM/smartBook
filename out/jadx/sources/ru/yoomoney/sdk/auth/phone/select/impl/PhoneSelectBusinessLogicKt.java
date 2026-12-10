package ru.yoomoney.sdk.auth.phone.select.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneSuccessResponse;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.phone.select.PhoneSelect;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"transformSetPhone", "Lru/yoomoney/sdk/auth/phone/select/PhoneSelect$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPhoneResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneSelectBusinessLogicKt {
    @NotNull
    public static final PhoneSelect.Action transformSetPhone(@NotNull Result<? extends MigrationSetPhoneResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new PhoneSelect.Action.ShowFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        MigrationSetPhoneResponse migrationSetPhoneResponse = (MigrationSetPhoneResponse) ((Result.Success) result).getValue();
        if (migrationSetPhoneResponse instanceof MigrationSetPhoneSuccessResponse) {
            return new PhoneSelect.Action.SetPhoneSuccess(((MigrationSetPhoneSuccessResponse) migrationSetPhoneResponse).getProcess());
        }
        if (migrationSetPhoneResponse instanceof MigrationSetPhoneErrorResponse) {
            return new PhoneSelect.Action.ShowFailure(ProcessErrorExtensionsKt.toFailure(((MigrationSetPhoneErrorResponse) migrationSetPhoneResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
