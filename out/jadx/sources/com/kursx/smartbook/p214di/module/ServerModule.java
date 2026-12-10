package com.kursx.smartbook.p214di.module;

import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import com.jakewharton.retrofit2.converter.kotlinx.serialization.KotlinSerializationConverterFactory;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Interceptors;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerImpl;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.google.GoogleWordApi;
import com.kursx.smartbook.server.p220ai.claude.ClaudeApi;
import com.kursx.smartbook.server.p220ai.gpt.ChatGptApi;
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterApi;
import com.kursx.smartbook.server.security.BKt;
import com.kursx.smartbook.server.text.deepl.DeeplApi;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.Module;
import dagger.hilt.InstallIn;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010)J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J/\u00100\u001a\u00020/2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010.\u001a\u00020+H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0011H\u0007¢\u0006\u0004\b2\u00103¨\u00064"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/ServerModule;", "", "<init>", "()V", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/server/api/TranslationApi;", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/server/api/TranslatorApiProvider;)Lcom/kursx/smartbook/server/api/TranslationApi;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/Interceptors;", "interceptors", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lokhttp3/OkHttpClient$Builder;", "okHttpClientBuilder", "Lcom/kursx/smartbook/server/api/Api;", "c", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Interceptors;Lcom/kursx/smartbook/prefs/Preferences;Lokhttp3/OkHttpClient$Builder;)Lcom/kursx/smartbook/server/api/Api;", "Lcom/kursx/smartbook/server/ServerImpl;", C14330zk.f104882a, "Lcom/kursx/smartbook/server/Server;", "o", "(Lcom/kursx/smartbook/server/ServerImpl;)Lcom/kursx/smartbook/server/Server;", "Lcom/kursx/smartbook/server/google/GoogleWordApi;", "i", "()Lcom/kursx/smartbook/server/google/GoogleWordApi;", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptApi;", "e", "()Lcom/kursx/smartbook/server/ai/gpt/ChatGptApi;", "Lcom/kursx/smartbook/server/ai/claude/ClaudeApi;", "f", "()Lcom/kursx/smartbook/server/ai/claude/ClaudeApi;", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterApi;", C13832nb.f102296q, "()Lcom/kursx/smartbook/server/ai/open/router/OpenRouterApi;", "Lcom/kursx/smartbook/server/text/deepl/DeeplApi;", "g", "()Lcom/kursx/smartbook/server/text/deepl/DeeplApi;", "h", "Lkotlinx/serialization/json/Json;", "j", "()Lkotlinx/serialization/json/Json;", "json", "Lcom/kursx/smartbook/auth/server/AuthApi;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Interceptors;Lokhttp3/OkHttpClient$Builder;Lkotlinx/serialization/json/Json;)Lcom/kursx/smartbook/auth/server/AuthApi;", "l", "()Lokhttp3/OkHttpClient$Builder;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class ServerModule {

    /* JADX INFO: renamed from: a */
    public static final ServerModule f108425a = new ServerModule();

    private ServerModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m101992k(JsonBuilder Json) {
        Intrinsics.m151744j(Json, "$this$Json");
        Json.m160385f(true);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m101993m(String str, SSLSession sSLSession) {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final Api m101994c(Context context, FirebaseRemoteConfig remoteConfig, Interceptors interceptors, Preferences prefs, OkHttpClient.Builder okHttpClientBuilder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(interceptors, "interceptors");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(okHttpClientBuilder, "okHttpClientBuilder");
        Retrofit.Builder builderM165534a = new Retrofit.Builder().m165536c(remoteConfig.getUrl()).m165535b(GsonConverterFactory.m165570a()).m165535b(ScalarsConverterFactory.m165586a()).m165534a(RxJava2CallAdapterFactory.m165569d());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Retrofit retrofitM165538e = builderM165534a.m165540g(okHttpClientBuilder.readTimeout(15L, timeUnit).connectTimeout(15L, timeUnit).writeTimeout(15L, timeUnit).addInterceptor(interceptors).build()).m165538e();
        Intrinsics.m151743i(retrofitM165538e, "build(...)");
        Object objM165526b = BKt.m106511a(retrofitM165538e, context, prefs).m165526b(Api.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (Api) objM165526b;
    }

    /* JADX INFO: renamed from: d */
    public final AuthApi m101995d(FirebaseRemoteConfig remoteConfig, Interceptors interceptors, OkHttpClient.Builder okHttpClientBuilder, Json json) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(interceptors, "interceptors");
        Intrinsics.m151744j(okHttpClientBuilder, "okHttpClientBuilder");
        Intrinsics.m151744j(json, "json");
        Object objM165526b = new Retrofit.Builder().m165536c(remoteConfig.getUrl()).m165535b(KotlinSerializationConverterFactory.m99265a(json, MediaType.INSTANCE.get(C13832nb.f102270L))).m165540g(okHttpClientBuilder.addInterceptor(interceptors).build()).m165538e().m165526b(AuthApi.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (AuthApi) objM165526b;
    }

    /* JADX INFO: renamed from: e */
    public final ChatGptApi m101996e() {
        Retrofit.Builder builderM165535b = new Retrofit.Builder().m165536c("https://api.openai.com").m165535b(GsonConverterFactory.m165570a());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Object objM165526b = builderM165535b.m165540g(builder.readTimeout(10L, timeUnit).connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).callTimeout(10L, timeUnit).build()).m165538e().m165526b(ChatGptApi.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (ChatGptApi) objM165526b;
    }

    /* JADX INFO: renamed from: f */
    public final ClaudeApi m101997f() {
        Retrofit.Builder builderM165535b = new Retrofit.Builder().m165536c("https://api.anthropic.com").m165535b(GsonConverterFactory.m165570a());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Object objM165526b = builderM165535b.m165540g(builder.readTimeout(5L, timeUnit).connectTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).build()).m165538e().m165526b(ClaudeApi.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (ClaudeApi) objM165526b;
    }

    /* JADX INFO: renamed from: g */
    public final DeeplApi m101998g() {
        Retrofit.Builder builderM165535b = new Retrofit.Builder().m165536c("https://api.deepl.com").m165535b(GsonConverterFactory.m165570a());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Object objM165526b = builderM165535b.m165540g(builder.readTimeout(5L, timeUnit).connectTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).build()).m165538e().m165526b(DeeplApi.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (DeeplApi) objM165526b;
    }

    /* JADX INFO: renamed from: h */
    public final DeeplApi m101999h() {
        Retrofit.Builder builderM165535b = new Retrofit.Builder().m165536c("https://api-free.deepl.com").m165535b(GsonConverterFactory.m165570a());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Object objM165526b = builderM165535b.m165540g(builder.readTimeout(5L, timeUnit).connectTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).build()).m165538e().m165526b(DeeplApi.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (DeeplApi) objM165526b;
    }

    /* JADX INFO: renamed from: i */
    public final GoogleWordApi m102000i() {
        Retrofit.Builder builderM165536c = new Retrofit.Builder().m165536c("https://translate.googleapis.com");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Object objM165526b = builderM165536c.m165540g(builder.readTimeout(5L, timeUnit).connectTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).build()).m165538e().m165526b(GoogleWordApi.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (GoogleWordApi) objM165526b;
    }

    /* JADX INFO: renamed from: j */
    public final Json m102001j() {
        return JsonKt.m160446b(null, new Function1() { // from class: com.kursx.smartbook.di.module.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServerModule.m101992k((JsonBuilder) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: l */
    public final OkHttpClient.Builder m102002l() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (Build.VERSION.SDK_INT > 24) {
            return builder;
        }
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.kursx.smartbook.di.module.ServerModule$provideOkHttpClientBuilder$trustAllCerts$1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] chain, String authType) {
                    Intrinsics.m151744j(chain, "chain");
                    Intrinsics.m151744j(authType, "authType");
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] chain, String authType) {
                    Intrinsics.m151744j(chain, "chain");
                    Intrinsics.m151744j(authType, "authType");
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            Intrinsics.m151743i(socketFactory, "getSocketFactory(...)");
            TrustManager trustManager = trustManagerArr[0];
            Intrinsics.m151742h(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            builder.sslSocketFactory(socketFactory, (X509TrustManager) trustManager);
            builder.hostnameVerifier(new HostnameVerifier() { // from class: com.kursx.smartbook.di.module.a
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return ServerModule.m101993m(str, sSLSession);
                }
            });
            return builder;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: n */
    public final OpenRouterApi m102003n() {
        Retrofit.Builder builderM165535b = new Retrofit.Builder().m165536c("https://openrouter.ai").m165535b(GsonConverterFactory.m165570a());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Object objM165526b = builderM165535b.m165540g(builder.readTimeout(5L, timeUnit).connectTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).build()).m165538e().m165526b(OpenRouterApi.class);
        Intrinsics.m151743i(objM165526b, "create(...)");
        return (OpenRouterApi) objM165526b;
    }

    /* JADX INFO: renamed from: o */
    public final Server m102004o(ServerImpl server) {
        Intrinsics.m151744j(server, "server");
        return server;
    }

    /* JADX INFO: renamed from: p */
    public final TranslationApi m102005p(TranslatorApiProvider translatorApiProvider) {
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        return TranslatorApiProvider.m106249j(translatorApiProvider, null, 1, null);
    }
}
