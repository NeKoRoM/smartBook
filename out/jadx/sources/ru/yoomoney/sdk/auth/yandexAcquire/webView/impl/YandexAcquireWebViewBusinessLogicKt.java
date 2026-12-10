package ru.yoomoney.sdk.auth.yandexAcquire.webView.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenSuccessResponse;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.yandexAcquire.webView.YandexAcquireWebView;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"transformAcquire", "Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetYandexTokenResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YandexAcquireWebViewBusinessLogicKt {
    @NotNull
    public static final YandexAcquireWebView.Action transformAcquire(@NotNull Result<? extends MigrationSetYandexTokenResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new YandexAcquireWebView.Action.AcquireFail(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        MigrationSetYandexTokenResponse migrationSetYandexTokenResponse = (MigrationSetYandexTokenResponse) ((Result.Success) result).getValue();
        if (migrationSetYandexTokenResponse instanceof MigrationSetYandexTokenSuccessResponse) {
            return new YandexAcquireWebView.Action.AcquireSuccess(((MigrationSetYandexTokenSuccessResponse) migrationSetYandexTokenResponse).getProcess());
        }
        if (migrationSetYandexTokenResponse instanceof MigrationSetYandexTokenErrorResponse) {
            return new YandexAcquireWebView.Action.AcquireFail(ProcessErrorExtensionsKt.toFailure(((MigrationSetYandexTokenErrorResponse) migrationSetYandexTokenResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
