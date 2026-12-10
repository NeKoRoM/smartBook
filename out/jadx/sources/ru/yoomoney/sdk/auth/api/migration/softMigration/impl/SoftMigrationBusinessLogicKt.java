package ru.yoomoney.sdk.auth.api.migration.softMigration.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSuccessResponse;
import ru.yoomoney.sdk.auth.api.migration.softMigration.SoftMigration;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"transformSoftMigration", "Lru/yoomoney/sdk/auth/api/migration/softMigration/SoftMigration$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SoftMigrationBusinessLogicKt {
    @NotNull
    public static final SoftMigration.Action transformSoftMigration(@NotNull Result<? extends MigrationResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            Object value = ((Result.Success) result).getValue();
            Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.migration.method.MigrationSuccessResponse");
            return new SoftMigration.Action.SoftMigrationSuccess(((MigrationSuccessResponse) value).getProcess());
        }
        if (result instanceof Result.Fail) {
            return new SoftMigration.Action.SoftMigrationFailure(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }
}
