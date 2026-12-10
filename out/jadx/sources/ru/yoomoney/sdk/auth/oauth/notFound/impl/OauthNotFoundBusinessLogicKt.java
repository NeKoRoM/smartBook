package ru.yoomoney.sdk.auth.oauth.notFound.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse;
import ru.yoomoney.sdk.auth.oauth.notFound.OauthNotFound;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0000¨\u0006\u0007"}, m150671d2 = {"transformEnrollment", "Lru/yoomoney/sdk/auth/oauth/notFound/OauthNotFound$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentResponse;", "transformLogin", "Lru/yoomoney/sdk/auth/api/login/method/LoginResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OauthNotFoundBusinessLogicKt {
    @NotNull
    public static final OauthNotFound.Action transformEnrollment(@NotNull Result<EnrollmentResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return new OauthNotFound.Action.EnrollmentSuccess(((EnrollmentResponse) ((Result.Success) result).getValue()).getProcess());
        }
        if (result instanceof Result.Fail) {
            return new OauthNotFound.Action.EnrollmentFailure(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final OauthNotFound.Action transformLogin(@NotNull Result<? extends LoginResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            Object value = ((Result.Success) result).getValue();
            Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
            return new OauthNotFound.Action.LoginSuccess(((LoginSuccessResponse) value).getProcess());
        }
        if (result instanceof Result.Fail) {
            return new OauthNotFound.Action.LoginFailure(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }
}
