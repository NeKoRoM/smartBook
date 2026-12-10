package com.kursx.smartbook.server.api;

import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Interceptors;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\n \u0010*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\r\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u001a0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00162\b\b\u0002\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00162\b\b\u0002\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00162\b\b\u0002\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b \u0010\u001eJ\u001f\u0010#\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b(\u0010'J\u0015\u0010)\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b)\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R0\u00105\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001402j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0014`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00104R0\u00106\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001402j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0014`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00104R0\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001402j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0014`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00104R3\u00108\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001602j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0016`38\u0006¢\u0006\f\n\u0004\b\u001d\u00104\u001a\u0004\b/\u00107R0\u0010:\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001602j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0016`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00104R(\u0010=\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00160\u00160;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010<¨\u0006>"}, m150671d2 = {"Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/Backends;", "backends", "Lcom/kursx/smartbook/server/Interceptors;", "interceptors", "Ljavax/inject/Provider;", "Lokhttp3/OkHttpClient$Builder;", "okHttpClientBuilder", "<init>", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Backends;Lcom/kursx/smartbook/server/Interceptors;Ljavax/inject/Provider;)V", "", "baseUrl", "Lretrofit2/Retrofit$Builder;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;", C14170v8.i.f104218D, "", "readTimeout", "Lcom/kursx/smartbook/server/api/TranslationApi;", "c", "(Ljava/lang/String;J)Lcom/kursx/smartbook/server/api/TranslationApi;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "a", "()Ljava/util/Collection;", "i", "(Ljava/lang/String;)Lcom/kursx/smartbook/server/api/TranslationApi;", "m", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/entities/Translator;", "translator", C13832nb.f102296q, "(Lcom/kursx/smartbook/entities/Translator;Ljava/lang/String;)Lcom/kursx/smartbook/server/api/TranslationApi;", "", "f", "(Ljava/lang/String;)V", "g", "h", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/kursx/smartbook/server/Backends;", "Lcom/kursx/smartbook/server/Interceptors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljavax/inject/Provider;", "e", "J", "timeout", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "connectTimeout", "writeTimeout", "()Ljava/util/LinkedHashMap;", "apis", "j", "longWaitingApis", "", "Ljava/util/Map;", "offlineApis", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslatorApiProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Backends backends;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Interceptors interceptors;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider okHttpClientBuilder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long timeout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LinkedHashMap connectTimeout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final LinkedHashMap writeTimeout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LinkedHashMap readTimeout;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LinkedHashMap apis;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LinkedHashMap longWaitingApis;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Map offlineApis;

    public TranslatorApiProvider(FirebaseRemoteConfig remoteConfig, Backends backends, Interceptors interceptors, Provider okHttpClientBuilder) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(backends, "backends");
        Intrinsics.m151744j(interceptors, "interceptors");
        Intrinsics.m151744j(okHttpClientBuilder, "okHttpClientBuilder");
        this.remoteConfig = remoteConfig;
        this.backends = backends;
        this.interceptors = interceptors;
        this.okHttpClientBuilder = okHttpClientBuilder;
        this.timeout = remoteConfig.mo101052b("timeout");
        List listM106040f = backends.m106040f();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM106040f, 10)), 16));
        for (Object obj : listM106040f) {
            linkedHashMap.put(obj, Long.valueOf(this.timeout));
        }
        this.connectTimeout = linkedHashMap;
        List listM106040f2 = this.backends.m106040f();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM106040f2, 10)), 16));
        for (Object obj2 : listM106040f2) {
            linkedHashMap2.put(obj2, Long.valueOf(this.timeout));
        }
        this.writeTimeout = linkedHashMap2;
        List listM106040f3 = this.backends.m106040f();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM106040f3, 10)), 16));
        for (Object obj3 : listM106040f3) {
            linkedHashMap3.put(obj3, Long.valueOf(this.timeout));
        }
        this.readTimeout = linkedHashMap3;
        List listM106040f4 = this.backends.m106040f();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM106040f4, 10)), 16));
        for (Object obj4 : listM106040f4) {
            linkedHashMap4.put(obj4, m106248d(this, (String) obj4, 0L, 2, null));
        }
        this.apis = linkedHashMap4;
        List listM106040f5 = this.backends.m106040f();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM106040f5, 10)), 16));
        for (Object obj5 : listM106040f5) {
            linkedHashMap5.put(obj5, m106247c((String) obj5, 30L));
        }
        this.longWaitingApis = linkedHashMap5;
        List listM106040f6 = this.backends.m106040f();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM106040f6, 10)), 16));
        for (Object obj6 : listM106040f6) {
            Retrofit.Builder builderM165534a = new Retrofit.Builder().m165536c((String) obj6).m165535b(GsonConverterFactory.m165570a()).m165535b(ScalarsConverterFactory.m165586a()).m165534a(RxJava2CallAdapterFactory.m165569d());
            OkHttpClient.Builder builder = (OkHttpClient.Builder) this.okHttpClientBuilder.get();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            linkedHashMap6.put(obj6, (TranslationApi) builderM165534a.m165540g(builder.readTimeout(2L, timeUnit).connectTimeout(2L, timeUnit).writeTimeout(2L, timeUnit).addInterceptor(this.interceptors).build()).m165538e().m165526b(TranslationApi.class));
        }
        this.offlineApis = linkedHashMap6;
    }

    /* JADX INFO: renamed from: b */
    private final Retrofit.Builder m106246b(String baseUrl) {
        return new Retrofit.Builder().m165535b(GsonConverterFactory.m165570a()).m165534a(RxJava2CallAdapterFactory.m165569d()).m165536c(baseUrl);
    }

    /* JADX INFO: renamed from: c */
    private final TranslationApi m106247c(String domain, long readTimeout) {
        Retrofit.Builder builderM106246b = m106246b(domain);
        OkHttpClient.Builder builder = (OkHttpClient.Builder) this.okHttpClientBuilder.get();
        Long l2 = (Long) this.connectTimeout.get(domain);
        long jLongValue = l2 != null ? l2.longValue() : this.timeout;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderConnectTimeout = builder.connectTimeout(jLongValue, timeUnit);
        Long l3 = (Long) this.writeTimeout.get(domain);
        return (TranslationApi) builderM106246b.m165540g(builderConnectTimeout.writeTimeout(l3 != null ? l3.longValue() : this.timeout, timeUnit).readTimeout(readTimeout, timeUnit).addInterceptor(this.interceptors).build()).m165538e().m165526b(TranslationApi.class);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ TranslationApi m106248d(TranslatorApiProvider translatorApiProvider, String str, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            Long l2 = (Long) translatorApiProvider.readTimeout.get(str);
            j3 = l2 != null ? l2.longValue() : translatorApiProvider.timeout;
        }
        return translatorApiProvider.m106247c(str, j3);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ TranslationApi m106249j(TranslatorApiProvider translatorApiProvider, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = translatorApiProvider.backends.m106045n();
        }
        return translatorApiProvider.m106256i(str);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ TranslationApi m106250l(TranslatorApiProvider translatorApiProvider, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = translatorApiProvider.backends.m106045n();
        }
        return translatorApiProvider.m106257k(str);
    }

    /* JADX INFO: renamed from: a */
    public final Collection m106251a() {
        Collection collectionValues = this.apis.values();
        Intrinsics.m151743i(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LinkedHashMap getApis() {
        return this.apis;
    }

    /* JADX INFO: renamed from: f */
    public final void m106253f(String domain) {
        Intrinsics.m151744j(domain, "domain");
        LinkedHashMap linkedHashMap = this.connectTimeout;
        linkedHashMap.put(domain, Long.valueOf(((Number) MapsKt.m151207l(linkedHashMap, domain)).longValue() + 1));
        this.apis.put(domain, m106248d(this, domain, 0L, 2, null));
    }

    /* JADX INFO: renamed from: g */
    public final void m106254g(String domain) {
        Intrinsics.m151744j(domain, "domain");
        LinkedHashMap linkedHashMap = this.readTimeout;
        linkedHashMap.put(domain, Long.valueOf(((Number) MapsKt.m151207l(linkedHashMap, domain)).longValue() + 1));
        this.apis.put(domain, m106248d(this, domain, 0L, 2, null));
    }

    /* JADX INFO: renamed from: h */
    public final void m106255h(String domain) {
        Intrinsics.m151744j(domain, "domain");
        LinkedHashMap linkedHashMap = this.writeTimeout;
        linkedHashMap.put(domain, Long.valueOf(((Number) MapsKt.m151207l(linkedHashMap, domain)).longValue() + 1));
        this.apis.put(domain, m106248d(this, domain, 0L, 2, null));
    }

    /* JADX INFO: renamed from: i */
    public final TranslationApi m106256i(String domain) {
        Intrinsics.m151744j(domain, "domain");
        TranslationApi translationApi = (TranslationApi) this.apis.get(domain);
        return translationApi == null ? (TranslationApi) CollectionsKt.m151108V0(m106251a(), Random.INSTANCE) : translationApi;
    }

    /* JADX INFO: renamed from: k */
    public final TranslationApi m106257k(String domain) {
        Intrinsics.m151744j(domain, "domain");
        TranslationApi translationApi = (TranslationApi) this.longWaitingApis.get(domain);
        return translationApi == null ? (TranslationApi) CollectionsKt.m151108V0(m106251a(), Random.INSTANCE) : translationApi;
    }

    /* JADX INFO: renamed from: m */
    public final TranslationApi m106258m(String domain) {
        Intrinsics.m151744j(domain, "domain");
        TranslationApi translationApi = (TranslationApi) this.offlineApis.get(domain);
        return translationApi == null ? (TranslationApi) CollectionsKt.m151108V0(m106251a(), Random.INSTANCE) : translationApi;
    }

    /* JADX INFO: renamed from: n */
    public final TranslationApi m106259n(Translator translator, String domain) {
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(domain, "domain");
        if (ArraysKt.m150978h0(new TextTranslator[]{TextTranslator.Text}, translator)) {
            TranslationApi translationApi = (TranslationApi) this.longWaitingApis.get(domain);
            if (translationApi != null) {
                return translationApi;
            }
            Collection collectionValues = this.longWaitingApis.values();
            Intrinsics.m151743i(collectionValues, "<get-values>(...)");
            Object objV0 = CollectionsKt.m151108V0(collectionValues, Random.INSTANCE);
            Intrinsics.m151743i(objV0, "random(...)");
            return (TranslationApi) objV0;
        }
        Translator.Companion companion = Translator.INSTANCE;
        if (!CollectionsKt.m151126j0(SetsKt.m151249l(companion.m102629c(), companion.m102630d()), translator)) {
            return m106256i(domain);
        }
        if (Intrinsics.m151739e(domain, "https://ru.smart-book.net")) {
            return m106259n(translator, this.remoteConfig.mo101051a("backend_url"));
        }
        TranslationApi translationApi2 = (TranslationApi) this.longWaitingApis.get(domain);
        if (translationApi2 != null) {
            return translationApi2;
        }
        Collection collectionValues2 = this.longWaitingApis.values();
        Intrinsics.m151743i(collectionValues2, "<get-values>(...)");
        Object objV1 = CollectionsKt.m151108V0(collectionValues2, Random.INSTANCE);
        Intrinsics.m151743i(objV1, "random(...)");
        return (TranslationApi) objV1;
    }
}
