package ru.yoomoney.sdk.kassa.payments.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Credentials;
import okhttp3.Interceptor;
import okhttp3.Response;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.c */
/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class C27273c implements Interceptor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f192609a;

    public C27273c(String str) {
        this.f192609a = str;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Intrinsics.m151744j(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header(HttpHeaders.AUTHORIZATION, Credentials.basic$default(this.f192609a, "", null, 4, null)).build());
    }
}
