package ru.yoomoney.sdk.kassa.payments.http;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C27280j implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final String f192614a;

    public C27280j(String userAgent) {
        Intrinsics.m151744j(userAgent, "userAgent");
        this.f192614a = userAgent;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Intrinsics.m151744j(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header("User-Agent", this.f192614a).build());
    }
}
