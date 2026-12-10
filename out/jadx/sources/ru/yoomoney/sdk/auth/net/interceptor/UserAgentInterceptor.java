package ru.yoomoney.sdk.auth.net.interceptor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.net.HttpHeaders;
import ru.yoomoney.sdk.auth.net.UserAgent;
import ru.yoomoney.sdk.auth.net.XApplicationUserAgent;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/net/interceptor/UserAgentInterceptor;", "Lokhttp3/Interceptor;", "userAgent", "Lru/yoomoney/sdk/auth/net/UserAgent;", "xApplicationUserAgent", "Lru/yoomoney/sdk/auth/net/XApplicationUserAgent;", "(Lru/yoomoney/sdk/auth/net/UserAgent;Lru/yoomoney/sdk/auth/net/XApplicationUserAgent;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UserAgentInterceptor implements Interceptor {

    @NotNull
    private final UserAgent userAgent;

    @Nullable
    private final XApplicationUserAgent xApplicationUserAgent;

    public UserAgentInterceptor(@NotNull UserAgent userAgent, @Nullable XApplicationUserAgent xApplicationUserAgent) {
        Intrinsics.m151744j(userAgent, "userAgent");
        this.userAgent = userAgent;
        this.xApplicationUserAgent = xApplicationUserAgent;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m151744j(chain, "chain");
        Request.Builder builderHeader = chain.request().newBuilder().header("User-Agent", this.userAgent.getName());
        XApplicationUserAgent xApplicationUserAgent = this.xApplicationUserAgent;
        if (xApplicationUserAgent != null) {
            builderHeader.header(HttpHeaders.X_APPLICATION_USER_AGENT, xApplicationUserAgent.getName());
        }
        return chain.proceed(builderHeader.build());
    }
}
