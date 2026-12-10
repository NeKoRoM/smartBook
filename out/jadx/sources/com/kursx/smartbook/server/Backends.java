package com.kursx.smartbook.server;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jakewharton.retrofit2.converter.kotlinx.serialization.KotlinSerializationConverterFactory;
import com.json.C13371cr;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.api.KursXApi;
import com.kursx.smartbook.server.api.PingApi;
import com.kursx.smartbook.server.response.ClicksResponse;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes10.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001>B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u0010J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0 ¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010.R&\u00103\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u00107\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u000104040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R#\u0010<\u001a\n \u000e*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b5\u0010;R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0 8F¢\u0006\u0006\u001a\u0004\b1\u0010\"¨\u0006?"}, m150671d2 = {"Lcom/kursx/smartbook/server/Backends;", "", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Ljavax/inject/Provider;", "Lokhttp3/OkHttpClient$Builder;", "okHttpClientBuilder", "<init>", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/RegionManagerImpl;Ljavax/inject/Provider;)V", "", "kotlin.jvm.PlatformType", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/String;", "tag", "", "e", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/Response;", C13371cr.f99728n, "", "m", "(Lokhttp3/Response;)V", C14170v8.i.f104218D, "l", "(Ljava/lang/String;)V", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13832nb.f102296q, "", "o", "()Ljava/util/List;", "", "i", "(Ljava/lang/String;)Ljava/lang/Long;", "a", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljavax/inject/Provider;", "J", "timeout", "", "f", "Ljava/util/Map;", "pings", "Lcom/kursx/smartbook/server/api/PingApi;", "g", "Ljava/util/List;", "pingApis", "Lcom/kursx/smartbook/server/api/KursXApi;", "h", "Lkotlin/Lazy;", "()Lcom/kursx/smartbook/server/api/KursXApi;", "kursxApi", "domains", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Backends {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider okHttpClientBuilder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long timeout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Map pings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List pingApis;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy kursxApi;

    public Backends(FirebaseRemoteConfig remoteConfig, Preferences prefs, RegionManagerImpl regionManager, Provider okHttpClientBuilder) {
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(okHttpClientBuilder, "okHttpClientBuilder");
        this.remoteConfig = remoteConfig;
        this.prefs = prefs;
        this.regionManager = regionManager;
        this.okHttpClientBuilder = okHttpClientBuilder;
        this.timeout = ((long) remoteConfig.mo101052b("timeout")) * 1000;
        Object objM87083n = new Gson().m87083n(prefs.m104947h(SBKey.PING.f112640c, JsonUtils.EMPTY_JSON), new TypeToken<HashMap<String, List<? extends Long>>>() { // from class: com.kursx.smartbook.server.Backends$pings$1
        }.m87432d());
        Intrinsics.m151743i(objM87083n, "fromJson(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) objM87083n).entrySet()) {
            if (m106040f().contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.pings = MapsKt.m151205F(linkedHashMap);
        List listM106040f = m106040f();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM106040f, 10));
        Iterator it = listM106040f.iterator();
        while (it.hasNext()) {
            Retrofit.Builder builderM165536c = new Retrofit.Builder().m165536c((String) it.next());
            OkHttpClient.Builder builder = (OkHttpClient.Builder) this.okHttpClientBuilder.get();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            arrayList.add((PingApi) builderM165536c.m165540g(builder.readTimeout(60L, timeUnit).connectTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build()).m165538e().m165526b(PingApi.class));
        }
        this.pingApis = arrayList;
        this.kursxApi = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.server.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Backends.m106037h();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private final KursXApi m106036g() {
        return (KursXApi) this.kursxApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final KursXApi m106037h() {
        Retrofit.Builder builder = new Retrofit.Builder();
        Json.Companion companion = Json.INSTANCE;
        MediaType mediaType = MediaType.get(C13832nb.f102270L);
        Intrinsics.m151743i(mediaType, "get(...)");
        return (KursXApi) builder.m165535b(KotlinSerializationConverterFactory.m99265a(companion, mediaType)).m165536c("https://kursx.net").m165538e().m165526b(KursXApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final String m106038k() {
        Gson gson = new Gson();
        Set<Map.Entry> setEntrySet = this.pings.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(TuplesKt.m150704a(entry.getKey(), new ArrayList((Collection) entry.getValue())));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return gson.m87090v(MapsKt.m151208m((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m106039e(String str, Continuation continuation) {
        Backends$clicks$1 backends$clicks$1;
        if (continuation instanceof Backends$clicks$1) {
            backends$clicks$1 = (Backends$clicks$1) continuation;
            int i3 = backends$clicks$1.f114463n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                backends$clicks$1.f114463n = i3 - Integer.MIN_VALUE;
            } else {
                backends$clicks$1 = new Backends$clicks$1(this, continuation);
            }
        } else {
            backends$clicks$1 = new Backends$clicks$1(this, continuation);
        }
        Object objM106218a = backends$clicks$1.f114461l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = backends$clicks$1.f114463n;
        if (i4 == 0) {
            ResultKt.m150695b(objM106218a);
            KursXApi kursXApiM106036g = m106036g();
            backends$clicks$1.f114463n = 1;
            objM106218a = kursXApiM106036g.m106218a(str, backends$clicks$1);
            if (objM106218a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM106218a);
        }
        return Boxing.m151437e(((ClicksResponse) objM106218a).getClicks());
    }

    /* JADX INFO: renamed from: f */
    public final List m106040f() {
        List listM108298h = this.remoteConfig.m108298h();
        return this.regionManager.m108431m() ? CollectionsKt.m151103Q0(listM108298h, "https://ru.smart-book.net") : listM108298h;
    }

    /* JADX INFO: renamed from: i */
    public final Long m106041i(String domain) {
        Intrinsics.m151744j(domain, "domain");
        try {
            List list = (List) this.pings.get(domain);
            if (list != null) {
                return Long.valueOf((long) CollectionsKt.m151122h0(new ArrayList(list)));
            }
            return null;
        } catch (NullPointerException e3) {
            String strM106038k = m106038k();
            Intrinsics.m151743i(strM106038k, "pingsJson(...)");
            LoggerKt.m108355b(e3, strM106038k);
            Map map = this.pings;
            map.put(domain, com.kursx.smartbook.shared.extensions.ExtensionsKt.m108742n(CollectionsKt.m151142r0((Iterable) MapsKt.m151207l(map, domain))));
            Preferences preferences = this.prefs;
            SBKey.PING ping = SBKey.PING.f112640c;
            String strM106038k2 = m106038k();
            Intrinsics.m151743i(strM106038k2, "pingsJson(...)");
            preferences.m104931C(ping, strM106038k2);
            return null;
        } catch (ConcurrentModificationException e4) {
            LoggerKt.m108356c(e4, null, 2, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final Object m106042j(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new Backends$ping$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: l */
    public final void m106043l(String domain) {
        Intrinsics.m151744j(domain, "domain");
        List list = (List) this.pings.get(domain);
        if (list == null) {
            return;
        }
        this.pings.put(domain, CollectionsKt.m151107U0(list, Long.valueOf(this.timeout)));
        if (list.size() > 30) {
            this.pings.put(domain, new ArrayList(list.subList(list.size() - 30, list.size())));
        }
        Iterable iterable = (Iterable) MapsKt.m151207l(this.pings, domain);
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() != this.timeout) {
                    return;
                }
            }
        }
        this.pings.put(domain, new ArrayList());
    }

    /* JADX INFO: renamed from: m */
    public final void m106044m(Response response) {
        Intrinsics.m151744j(response, "response");
        HttpUrl httpUrlUrl = response.request().url();
        String str = httpUrlUrl.scheme() + "://" + httpUrlUrl.host();
        long jSentRequestAtMillis = response.sentRequestAtMillis();
        long jReceivedResponseAtMillis = response.receivedResponseAtMillis();
        if (!this.pings.containsKey(str)) {
            this.pings.put(str, new ArrayList());
        }
        List list = (List) MapsKt.m151207l(this.pings, str);
        this.pings.put(str, CollectionsKt.m151107U0(list, Long.valueOf(jReceivedResponseAtMillis - jSentRequestAtMillis)));
        if (list.size() > 30) {
            this.pings.put(str, new ArrayList(list.subList(list.size() - 30, list.size())));
        }
    }

    /* JADX INFO: renamed from: n */
    public final String m106045n() {
        Preferences preferences = this.prefs;
        SBKey.TRANSLATION_DOMAIN translation_domain = SBKey.TRANSLATION_DOMAIN.f112730c;
        String strM104958u = preferences.m104958u(translation_domain);
        Object obj = null;
        if (strM104958u != null) {
            if (!m106040f().contains(strM104958u)) {
                this.prefs.m104937I(translation_domain);
                this.pings.remove(strM104958u);
                Preferences preferences2 = this.prefs;
                SBKey.PING ping = SBKey.PING.f112640c;
                String strM106038k = m106038k();
                Intrinsics.m151743i(strM106038k, "pingsJson(...)");
                preferences2.m104931C(ping, strM106038k);
                strM104958u = null;
            }
            if (strM104958u != null) {
                return strM104958u;
            }
        }
        Set setEntrySet = this.pings.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            if (m106040f().contains(((Map.Entry) obj2).getKey())) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) next;
                try {
                    CollectionsKt.m151122h0(new ArrayList(CollectionsKt.m151142r0((Iterable) entry.getValue())));
                } catch (NullPointerException e3) {
                    String strM106038k2 = m106038k();
                    Intrinsics.m151743i(strM106038k2, "pingsJson(...)");
                    LoggerKt.m108355b(e3, strM106038k2);
                    this.pings.put(entry.getKey(), com.kursx.smartbook.shared.extensions.ExtensionsKt.m108742n(CollectionsKt.m151142r0((Iterable) MapsKt.m151207l(this.pings, entry.getKey()))));
                    Preferences preferences3 = this.prefs;
                    SBKey.PING ping2 = SBKey.PING.f112640c;
                    String strM106038k3 = m106038k();
                    Intrinsics.m151743i(strM106038k3, "pingsJson(...)");
                    preferences3.m104931C(ping2, strM106038k3);
                } catch (ConcurrentModificationException e4) {
                    LoggerKt.m108356c(e4, null, 2, null);
                }
                do {
                    Object next2 = it.next();
                    Map.Entry entry2 = (Map.Entry) next2;
                    try {
                        CollectionsKt.m151122h0(new ArrayList(CollectionsKt.m151142r0((Iterable) entry2.getValue())));
                    } catch (NullPointerException e5) {
                        String strM106038k4 = m106038k();
                        Intrinsics.m151743i(strM106038k4, "pingsJson(...)");
                        LoggerKt.m108355b(e5, strM106038k4);
                        this.pings.put(entry2.getKey(), com.kursx.smartbook.shared.extensions.ExtensionsKt.m108742n(CollectionsKt.m151142r0((Iterable) MapsKt.m151207l(this.pings, entry2.getKey()))));
                        Preferences preferences4 = this.prefs;
                        SBKey.PING ping3 = SBKey.PING.f112640c;
                        String strM106038k5 = m106038k();
                        Intrinsics.m151743i(strM106038k5, "pingsJson(...)");
                        preferences4.m104931C(ping3, strM106038k5);
                    } catch (ConcurrentModificationException e6) {
                        LoggerKt.m108356c(e6, null, 2, null);
                    }
                    if (Double.compare(Double.MAX_VALUE, Double.MAX_VALUE) > 0) {
                        next = next2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        }
        Map.Entry entry3 = (Map.Entry) obj;
        return entry3 != null ? (String) entry3.getKey() : this.remoteConfig.getUrl();
    }

    /* JADX INFO: renamed from: o */
    public final List m106046o() {
        String strM106045n = m106045n();
        List listE = CollectionsKt.m151033e(strM106045n);
        Set setEntrySet = this.pings.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj;
            if (!Intrinsics.m151739e(entry.getKey(), strM106045n) && !((Collection) entry.getValue()).isEmpty()) {
                arrayList.add(obj);
            }
        }
        List listD1 = CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: com.kursx.smartbook.server.Backends$translationDomains$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ComparisonsKt.m151394d(Double.valueOf(CollectionsKt.m151122h0(new ArrayList((Collection) ((Map.Entry) obj2).getValue()))), Double.valueOf(CollectionsKt.m151122h0(new ArrayList((Collection) ((Map.Entry) obj3).getValue()))));
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listD1, 10));
        Iterator it = listD1.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Map.Entry) it.next()).getKey());
        }
        return CollectionsKt.m151106T0(listE, arrayList2);
    }
}
