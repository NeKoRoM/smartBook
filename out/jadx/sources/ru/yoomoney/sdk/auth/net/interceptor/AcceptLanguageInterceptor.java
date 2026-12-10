package ru.yoomoney.sdk.auth.net.interceptor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.net.HttpHeaders;
import ru.yoomoney.sdk.auth.net.utils.NetUtilsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/net/interceptor/AcceptLanguageInterceptor;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AcceptLanguageInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m151744j(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header(HttpHeaders.ACCEPT_LANGUAGE, NetUtilsKt.getAcceptLanguage()).build());
    }
}
