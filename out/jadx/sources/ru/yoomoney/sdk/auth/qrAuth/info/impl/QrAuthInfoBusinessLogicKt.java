package ru.yoomoney.sdk.auth.qrAuth.info.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.api.model.NetworkConnectionFailure;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;
import ru.yoomoney.sdk.auth.api.signIn.model.SigninQrCheckResponse;
import ru.yoomoney.sdk.auth.qrAuth.info.QrAuthInfoContract;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0000¨\u0006\u0007"}, m150671d2 = {"transformAccept", "Lru/yoomoney/sdk/auth/qrAuth/info/QrAuthInfoContract$Action;", "result", "Lru/yoomoney/sdk/auth/api/Result;", "", "transformLoadInfo", "Lru/yoomoney/sdk/auth/api/signIn/model/SigninQrCheckResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthInfoBusinessLogicKt {
    @NotNull
    public static final QrAuthInfoContract.Action transformAccept(@NotNull Result<Unit> result) {
        Intrinsics.m151744j(result, "result");
        if (result instanceof Result.Success) {
            return QrAuthInfoContract.Action.AcceptSuccess.INSTANCE;
        }
        if (!(result instanceof Result.Fail)) {
            throw new NoWhenBranchMatchedException();
        }
        Failure value = ((Result.Fail) result).getValue();
        QrAuthInfoContract.Action acceptError = ((value instanceof NetworkConnectionFailure) || (value instanceof TechnicalFailure)) ? new QrAuthInfoContract.Action.AcceptError(value) : new QrAuthInfoContract.Action.AcceptFailure(value);
        return acceptError;
    }

    @NotNull
    public static final QrAuthInfoContract.Action transformLoadInfo(@NotNull Result<SigninQrCheckResponse> result) {
        Intrinsics.m151744j(result, "result");
        if (!(result instanceof Result.Success)) {
            if (!(result instanceof Result.Fail)) {
                throw new NoWhenBranchMatchedException();
            }
            Failure value = ((Result.Fail) result).getValue();
            QrAuthInfoContract.Action loadInfoError = ((value instanceof NetworkConnectionFailure) || (value instanceof TechnicalFailure)) ? new QrAuthInfoContract.Action.LoadInfoError(value) : new QrAuthInfoContract.Action.LoadInfoFailure(value);
            return loadInfoError;
        }
        StringBuilder sb = new StringBuilder();
        SigninQrCheckResponse signinQrCheckResponse = (SigninQrCheckResponse) ((Result.Success) result).getValue();
        String geolocation = signinQrCheckResponse.getGeolocation();
        if (geolocation != null) {
            sb.append(geolocation);
            sb.append(',');
            sb.append(' ');
        }
        sb.append(signinQrCheckResponse.getIpAddress());
        String application = signinQrCheckResponse.getApplication();
        if (application != null) {
            sb.append(',');
            sb.append(' ');
            sb.append(application);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "sbuilder.toString()");
        return new QrAuthInfoContract.Action.LoadInfoSuccess(string);
    }
}
