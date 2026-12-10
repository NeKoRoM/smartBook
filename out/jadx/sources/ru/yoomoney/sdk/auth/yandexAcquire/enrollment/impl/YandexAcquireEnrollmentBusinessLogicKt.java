package ru.yoomoney.sdk.auth.yandexAcquire.enrollment.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcess;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcessFailure;
import ru.yoomoney.sdk.auth.api.model.ProcessErrorExtensionsKt;
import ru.yoomoney.sdk.auth.yandexAcquire.enrollment.YandexAcquireEnrollment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m150671d2 = {"transformEnrollment", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/YandexAcquireEnrollment$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YandexAcquireEnrollmentBusinessLogicKt {
    @NotNull
    public static final YandexAcquireEnrollment.Action transformEnrollment(@NotNull Result<EnrollmentResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            EnrollmentProcess process = ((EnrollmentResponse) ((Result.Success) result).getValue()).getProcess();
            return process instanceof EnrollmentProcessFailure ? new YandexAcquireEnrollment.Action.Fail(ProcessErrorExtensionsKt.toFailure(((EnrollmentProcessFailure) process).getError())) : new YandexAcquireEnrollment.Action.EnrollmentSuccess(process);
        }
        if (result instanceof Result.Fail) {
            return new YandexAcquireEnrollment.Action.Fail(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }
}
