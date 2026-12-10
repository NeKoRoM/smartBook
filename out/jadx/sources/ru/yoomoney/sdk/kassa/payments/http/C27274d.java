package ru.yoomoney.sdk.kassa.payments.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Credentials;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.d */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C27274d implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f192610a;

    public C27274d(String str) {
        this.f192610a = str;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Intrinsics.m151744j(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header("Merchant-Client-Authorization", Credentials.basic$default(this.f192610a, "", null, 4, null)).build());
    }
}
