package ru.yoomoney.sdk.auth.net;

import android.content.Context;
import android.util.Log;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.net.interceptor.AcceptLanguageInterceptor;
import ru.yoomoney.sdk.yoopinning.PinningHelper;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a\u0014\u0010\b\u001a\u00020\t*\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\tH\u0000\u001a\f\u0010\f\u001a\u00020\t*\u00020\tH\u0000¨\u0006\r"}, m150671d2 = {"createLoggingInterceptor", "Lokhttp3/Interceptor;", "getDefaultTrustManager", "Ljavax/net/ssl/X509TrustManager;", "isDebugMode", "", "context", "Landroid/content/Context;", "applySslSocketFactory", "Lokhttp3/OkHttpClient$Builder;", "buildWithDebugLogger", "Lokhttp3/OkHttpClient;", "withAcceptLanguage", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OkhttpBuilderExtensionsKt {
    @NotNull
    public static final OkHttpClient.Builder applySslSocketFactory(@NotNull OkHttpClient.Builder builder, @NotNull Context context) {
        Intrinsics.m151744j(builder, "<this>");
        Intrinsics.m151744j(context, "context");
        X509TrustManager defaultTrustManager = getDefaultTrustManager(false, context);
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new X509TrustManager[]{defaultTrustManager}, null);
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        Intrinsics.m151743i(socketFactory, "sslContext.socketFactory");
        return builder.sslSocketFactory(socketFactory, defaultTrustManager);
    }

    @NotNull
    public static final OkHttpClient buildWithDebugLogger(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.m151744j(builder, "<this>");
        return builder.build();
    }

    private static final Interceptor createLoggingInterceptor() {
        return new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: ru.yoomoney.sdk.auth.net.OkhttpBuilderExtensionsKt.createLoggingInterceptor.1
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public void log(@NotNull String message) {
                Intrinsics.m151744j(message, "message");
                Log.i("Money.Auth", message);
            }
        }).setLevel(HttpLoggingInterceptor.Level.BODY);
    }

    private static final X509TrustManager getDefaultTrustManager(boolean z2, Context context) {
        return z2 ? new X509TrustManager() { // from class: ru.yoomoney.sdk.auth.net.OkhttpBuilderExtensionsKt.getDefaultTrustManager.1
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(@Nullable X509Certificate[] chain, @Nullable String authType) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(@Nullable X509Certificate[] chain, @Nullable String authType) {
            }

            public final void checkServerTrusted(@NotNull X509Certificate[] chain, @NotNull String authType, @NotNull String host) {
                Intrinsics.m151744j(chain, "chain");
                Intrinsics.m151744j(authType, "authType");
                Intrinsics.m151744j(host, "host");
            }

            @Override // javax.net.ssl.X509TrustManager
            @NotNull
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        } : PinningHelper.INSTANCE.getInstance(context).getTrustManager();
    }

    @NotNull
    public static final OkHttpClient.Builder withAcceptLanguage(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.m151744j(builder, "<this>");
        builder.addInterceptor(new AcceptLanguageInterceptor());
        return builder;
    }
}
