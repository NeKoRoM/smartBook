package ru.yoomoney.sdk.auth.net.utils;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.net.OkhttpBuilderExtensionsKt;
import ru.yoomoney.sdk.auth.net.UserAgent;
import ru.yoomoney.sdk.auth.net.XApplicationUserAgent;
import ru.yoomoney.sdk.auth.net.interceptor.UserAgentInterceptor;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m150671d2 = {"DEFAULT_TIMEOUT", "", "KEEP_ALIVE_DURATION", "MAX_IDLE_CONNECTIONS", "", "createHttpClient", "Lokhttp3/OkHttpClient;", "context", "Landroid/content/Context;", QrAuthDeclineWorkerKt.KEY_APPLICATION_USER_AGENT, "", "isDebugMode", "", "isTablet", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpClientUtilsKt {
    private static final long DEFAULT_TIMEOUT = 30;
    private static final long KEEP_ALIVE_DURATION = 10;
    private static final int MAX_IDLE_CONNECTIONS = 4;

    @NotNull
    public static final OkHttpClient createHttpClient(@NotNull Context context, @Nullable String str, boolean z2) {
        Intrinsics.m151744j(context, "context");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderApplySslSocketFactory = OkhttpBuilderExtensionsKt.applySslSocketFactory(OkhttpBuilderExtensionsKt.withAcceptLanguage(builder.readTimeout(DEFAULT_TIMEOUT, timeUnit).connectTimeout(DEFAULT_TIMEOUT, timeUnit).connectionPool(new ConnectionPool(4, KEEP_ALIVE_DURATION, TimeUnit.MINUTES)).followSslRedirects(false).followRedirects(false).addInterceptor(new UserAgentInterceptor(new UserAgent(isTablet(context), null, null, 6, null), str != null ? new XApplicationUserAgent(str) : null))), context);
        if (z2) {
            builderApplySslSocketFactory.hostnameVerifier(new HostnameVerifier() { // from class: ru.yoomoney.sdk.auth.net.utils.a
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str2, SSLSession sSLSession) {
                    return HttpClientUtilsKt.m168792createHttpClient$lambda1(str2, sSLSession);
                }
            });
        }
        return OkhttpBuilderExtensionsKt.buildWithDebugLogger(builderApplySslSocketFactory);
    }

    public static /* synthetic */ OkHttpClient createHttpClient$default(Context context, String str, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        return createHttpClient(context, str, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createHttpClient$lambda-1, reason: not valid java name */
    public static final boolean m168792createHttpClient$lambda1(String str, SSLSession sSLSession) {
        return true;
    }

    public static final boolean isTablet(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return context.getResources().getBoolean(C26106R.bool.is_tablet);
    }
}
