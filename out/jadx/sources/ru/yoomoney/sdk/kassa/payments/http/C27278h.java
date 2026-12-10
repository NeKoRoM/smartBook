package ru.yoomoney.sdk.kassa.payments.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.h */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C27278h implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Intrinsics.m151744j(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header("X-Forwarded-For", "127.0.0.1").build());
    }
}
