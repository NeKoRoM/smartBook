package ru.yoomoney.sdk.kassa.payments.http;

import com.json.C13832nb;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.g */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C27277g implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Intrinsics.m151744j(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header("Content-Type", C13832nb.f102270L).build());
    }
}
