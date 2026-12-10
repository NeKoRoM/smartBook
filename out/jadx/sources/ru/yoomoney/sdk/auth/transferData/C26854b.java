package ru.yoomoney.sdk.auth.transferData;

import android.util.Log;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketVerifyResponse;
import ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.b */
/* JADX INFO: loaded from: classes.dex */
public final class C26854b extends Lambda implements Function1<SessionTicketVerifyResponse, Result<? extends String>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f189568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f189569b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26854b(String str, String str2) {
        super(1);
        this.f189568a = str;
        this.f189569b = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SessionTicketVerifyResponse verifyResponse = (SessionTicketVerifyResponse) obj;
        Intrinsics.m151744j(verifyResponse, "verifyResponse");
        try {
            return new Result.Success(CipherChaCha20Poly1305Kt.encryptCryptogram(this.f189568a, this.f189569b, verifyResponse.getSecret()));
        } catch (Throwable th) {
            Log.e("", "Could not prepare data", th);
            return new Result.Fail(new TechnicalFailure(null, 1, null));
        }
    }
}
