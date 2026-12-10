package ru.yoomoney.sdk.kassa.payments.http;

import android.content.Context;
import android.os.Build;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import ru.yoomoney.sdk.kassa.payments.extensions.C27264e;
import ru.yoomoney.sdk.kassa.payments.utils.C27871f;
import ru.yoomoney.sdk.yoopinning.PinningHelper;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.i */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C27279i {

    /* JADX INFO: renamed from: a */
    public static final a f192613a = new a();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.http.i$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public final void checkClientTrusted(X509Certificate[] chain, String authType) {
            Intrinsics.m151744j(chain, "chain");
            Intrinsics.m151744j(authType, "authType");
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkServerTrusted(X509Certificate[] chain, String authType) {
            Intrinsics.m151744j(chain, "chain");
            Intrinsics.m151744j(authType, "authType");
        }

        @Override // javax.net.ssl.X509TrustManager
        public final X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* JADX INFO: renamed from: a */
    public static final OkHttpClient.Builder m167015a(Context context, boolean z2, boolean z3) throws NoSuchAlgorithmException, KeyManagementException {
        HttpLoggingInterceptor httpLoggingInterceptor;
        HttpLoggingInterceptor.Level level;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderM167016b = m167016b(builder.readTimeout(30L, timeUnit).connectTimeout(30L, timeUnit).connectionPool(new ConnectionPool(4, 10L, TimeUnit.MINUTES)).followSslRedirects(false).followRedirects(false), context, z3);
        Intrinsics.m151744j(builderM167016b, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        String str = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder("YooKassa.SDK.Client.Android/6.9.4 Android/");
        sb.append(str);
        sb.append(' ');
        sb.append(C27264e.m167001d(context) ? "tablet" : "smartphone");
        OkHttpClient.Builder builderAddInterceptor = builderM167016b.addInterceptor(new C27280j(sb.toString()));
        Intrinsics.m151744j(builderAddInterceptor, "<this>");
        Intrinsics.m151744j(context, "context");
        if (C27871f.m167198a(context) && z2) {
            httpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, null);
            level = HttpLoggingInterceptor.Level.HEADERS;
        } else {
            httpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, null);
            level = HttpLoggingInterceptor.Level.NONE;
        }
        return builderAddInterceptor.addInterceptor(httpLoggingInterceptor.setLevel(level));
    }

    /* JADX INFO: renamed from: b */
    public static final OkHttpClient.Builder m167016b(OkHttpClient.Builder builder, Context context, boolean z2) throws NoSuchAlgorithmException, KeyManagementException {
        Intrinsics.m151744j(builder, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        X509TrustManager trustManager = z2 ? f192613a : PinningHelper.INSTANCE.getInstance(context).getTrustManager();
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        sSLContext.init(null, new X509TrustManager[]{trustManager}, new SecureRandom());
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        Intrinsics.m151743i(socketFactory, "getSSLSocketFactoryAndInit(trustManager)");
        builder.sslSocketFactory(socketFactory, trustManager);
        if (z2) {
            builder.hostnameVerifier(new HostnameVerifier() { // from class: ru.yoomoney.sdk.kassa.payments.http.k
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return C27279i.m167017c(str, sSLSession);
                }
            });
        }
        return builder;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m167017c(String str, SSLSession sSLSession) {
        return true;
    }
}
