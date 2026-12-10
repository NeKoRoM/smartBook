package ru.yoomoney.sdk.kassa.payments.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import ru.yoomoney.sdk.auth.net.HttpHeaders;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.f */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class C27276f implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C27728i f192612a;

    public C27276f(C27728i c27728i) {
        this.f192612a = c27728i;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String strConcat;
        Intrinsics.m151744j(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        String strMo167149c = this.f192612a.mo167149c();
        if (strMo167149c != null) {
            Intrinsics.m151744j(strMo167149c, "<this>");
            strConcat = "Bearer ".concat(strMo167149c);
            if (strConcat == null) {
                strConcat = "";
            }
        } else {
            strConcat = "";
        }
        return chain.proceed(builderNewBuilder.header(HttpHeaders.AUTHORIZATION, strConcat).build());
    }
}
