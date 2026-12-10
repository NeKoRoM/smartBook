package ru.yoomoney.sdk.auth.api.login.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.LoginEnter;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierErrorResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierSuccessResponse;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"transformEnterIdentifier", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterIdentifierResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginEnterBusinessLogicKt {
    @NotNull
    public static final LoginEnter.Action transformEnterIdentifier(@NotNull Result<? extends LoginEnterIdentifierResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Fail) {
                return new LoginEnter.Action.LoginEnterFailure(((Result.Fail) result).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
        LoginEnterIdentifierResponse loginEnterIdentifierResponse = (LoginEnterIdentifierResponse) ((Result.Success) result).getValue();
        if (loginEnterIdentifierResponse instanceof LoginEnterIdentifierSuccessResponse) {
            return new LoginEnter.Action.EnterIdentifierSuccess(((LoginEnterIdentifierSuccessResponse) loginEnterIdentifierResponse).getProcess());
        }
        if (loginEnterIdentifierResponse instanceof LoginEnterIdentifierErrorResponse) {
            return new LoginEnter.Action.LoginEnterFailure(ProcessErrorExtensionsKt.toFailure(((LoginEnterIdentifierErrorResponse) loginEnterIdentifierResponse).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
