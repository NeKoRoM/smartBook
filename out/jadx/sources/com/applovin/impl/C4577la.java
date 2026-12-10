package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C12918ad;
import com.json.C13293am;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.la */
/* JADX INFO: loaded from: classes7.dex */
public class C4577la {

    /* JADX INFO: renamed from: g */
    private static final int f56052g = (int) TimeUnit.SECONDS.toMillis(30);

    /* JADX INFO: renamed from: a */
    private JSONObject f56053a;

    /* JADX INFO: renamed from: b */
    private final ExecutorService f56054b;

    /* JADX INFO: renamed from: c */
    private final Map f56055c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: d */
    private final Set f56056d = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: e */
    protected final C5018j f56057e;

    /* JADX INFO: renamed from: f */
    protected final C5030n f56058f;

    /* JADX INFO: renamed from: com.applovin.impl.la$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5018j f56059a;

        /* JADX INFO: renamed from: com.applovin.impl.la$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes8.dex */
        class C28236a implements Thread.UncaughtExceptionHandler {
            C28236a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                a.this.f56059a.m52003I();
                if (C5030n.m52216a()) {
                    a.this.f56059a.m52003I().m52228a("HealthEventsReporter", "Caught unhandled exception", th);
                }
            }
        }

        a(C5018j c5018j) {
            this.f56059a = c5018j;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:health_events_reporter");
            thread.setDaemon(true);
            thread.setPriority(((Integer) this.f56059a.m52027a(C5097sj.f58863U)).intValue());
            thread.setUncaughtExceptionHandler(new C28236a());
            return thread;
        }
    }

    public C4577la(C5018j c5018j) {
        this.f56057e = c5018j;
        this.f56058f = c5018j.m52003I();
        this.f56054b = Executors.newFixedThreadPool(1, new a(c5018j));
    }

    /* JADX INFO: renamed from: a */
    private AppLovinAdSize m49478a(C4420h0 c4420h0, AbstractC4963b abstractC4963b) {
        AppLovinAdSize appLovinAdSizeM48379f = c4420h0 != null ? c4420h0.m48379f() : null;
        if (appLovinAdSizeM48379f != null) {
            return appLovinAdSizeM48379f;
        }
        if (abstractC4963b != null) {
            return abstractC4963b.getSize();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private URL m49479a(C4540ka c4540ka, Object obj, Map map) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder("https://ms.applovin.com/1.0/sdk/error");
        sb.append("?");
        Iterator it = m49495b(c4540ka, obj, map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strEncode = URLEncoder.encode((String) entry.getKey(), C16907C.UTF8_NAME);
            String strEncode2 = URLEncoder.encode((String) entry.getValue(), C16907C.UTF8_NAME);
            sb.append(strEncode);
            sb.append(C14170v8.i.f104242b);
            sb.append(strEncode2);
            if (it.hasNext()) {
                sb.append(C14170v8.i.f104244c);
            }
        }
        return new URL(sb.toString());
    }

    /* JADX INFO: renamed from: a */
    private List m49480a(String str) {
        List<Integer> integerList = JsonUtils.getIntegerList(this.f56053a, StringUtils.getHost(str), null);
        return integerList == null ? JsonUtils.getIntegerList(this.f56053a, "default", null) : integerList;
    }

    /* JADX INFO: renamed from: a */
    public static Map m49481a(AbstractC4360fe abstractC4360fe) {
        Map mapM49482a = m49482a((C4793oe) abstractC4360fe);
        CollectionUtils.putStringIfValid("bcode", abstractC4360fe.m47967B(), mapM49482a);
        CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_CREATIVE_ID, abstractC4360fe.getCreativeId(), mapM49482a);
        CollectionUtils.putStringIfValid("ad_unit_id", abstractC4360fe.getAdUnitId(), mapM49482a);
        CollectionUtils.putStringIfValid("ad_format", abstractC4360fe.getFormat().getLabel(), mapM49482a);
        return mapM49482a;
    }

    /* JADX INFO: renamed from: a */
    public static Map m49482a(C4793oe c4793oe) {
        HashMap map = new HashMap(3);
        CollectionUtils.putStringIfValid("network_name", c4793oe.m50515c(), map);
        String strM50511b = c4793oe.m50511b();
        CollectionUtils.putStringIfValid("adapter_class", c4793oe.m50511b(), map);
        CollectionUtils.putStringIfValid("adapter_version", AbstractC5351ze.m54457a(strM50511b).getAdapterVersion(), map);
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map m49483a(AbstractC4963b abstractC4963b) {
        return m49484a(abstractC4963b, false, (C5018j) null);
    }

    /* JADX INFO: renamed from: a */
    public static Map m49484a(AbstractC4963b abstractC4963b, boolean z2, C5018j c5018j) {
        HashMap map = new HashMap();
        if (abstractC4963b != null) {
            CollectionUtils.putStringIfValid("ad_domain", abstractC4963b.getAdDomain(), map);
            CollectionUtils.putStringIfValid("ad_id", String.valueOf(abstractC4963b.getAdIdNumber()), map);
            MaxAdFormat maxAdFormatM48377d = abstractC4963b.getAdZone().m48377d();
            CollectionUtils.putStringIfValid("ad_format", maxAdFormatM48377d != null ? maxAdFormatM48377d.getLabel() : null, map);
            CollectionUtils.putStringIfValid("ad_zone_id", abstractC4963b.getAdZone().m48378e(), map);
            CollectionUtils.putStringIfValid("clcode", abstractC4963b.getClCode(), map);
            CollectionUtils.putStringIfValid("dsp_id", abstractC4963b.getDspId(), map);
            CollectionUtils.putStringIfValid("dsp_name", abstractC4963b.getDspName(), map);
            CollectionUtils.putStringIfValid("ad_size", abstractC4963b.getSize().getLabel(), map);
            CollectionUtils.putBooleanIfValid("is_persisted_ad", Boolean.valueOf(abstractC4963b.mo46252G0()), map);
            if (z2) {
                if (((Boolean) c5018j.m52027a(C5097sj.f58814N)).booleanValue()) {
                    List listM51767i = abstractC4963b.m51767i();
                    HashMap map2 = new HashMap();
                    Iterator it = listM51767i.iterator();
                    while (it.hasNext()) {
                        String path = ((Uri) it.next()).getPath();
                        map2.put(path, Formatter.formatFileSize(C5018j.m51984m(), new File(path).length()));
                    }
                    map.put("path", map2.toString());
                }
                if ((abstractC4963b instanceof C4961a) && ((Boolean) c5018j.m52027a(C5097sj.f58821O)).booleanValue()) {
                    map.put("details", ((C4961a) abstractC4963b).m51620l1());
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map m49485a(MaxError maxError) {
        HashMap map = new HashMap(4);
        CollectionUtils.putStringIfValid("error_message", maxError.getMessage(), map);
        CollectionUtils.putStringIfValid("error_code", String.valueOf(maxError.getCode()), map);
        CollectionUtils.putStringIfValid("mediated_network_error_message", maxError.getMediatedNetworkErrorMessage(), map);
        CollectionUtils.putStringIfValid("mediated_network_error_code", String.valueOf(maxError.getMediatedNetworkErrorCode()), map);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m49486a(C4540ka c4540ka, double d3, Object obj, List list) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "ts_ms", System.currentTimeMillis());
        if (c4540ka == C4540ka.f55748P || c4540ka == C4540ka.f55764d0 || c4540ka == C4540ka.f55760b0) {
            if (((Boolean) this.f56057e.m52027a(C5097sj.f59027p4)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "wvvc", String.valueOf(AbstractC5105sr.m52534d()));
                JsonUtils.putStringIfValid(jSONObject, "wvv", AbstractC5105sr.m52533c());
                JsonUtils.putStringIfValid(jSONObject, "wvpn", AbstractC5105sr.m52530b());
            }
            JsonUtils.putStringIfValid(jSONObject, "oglv", this.f56057e.m52092x().m52142E());
        }
        JSONObject jSONObject2 = new JSONObject();
        Map mapM52144H = this.f56057e.m52092x().m52144H();
        JsonUtils.putObject(jSONObject2, C12918ad.f95385A, mapM52144H.get(C12918ad.f95385A));
        JsonUtils.putObject(jSONObject2, C12918ad.f95495y, mapM52144H.get(C12918ad.f95495y));
        JsonUtils.putObject(jSONObject2, "brand", mapM52144H.get("brand"));
        JsonUtils.putObject(jSONObject2, "model", mapM52144H.get("model"));
        JsonUtils.putObject(jSONObject2, "revision", mapM52144H.get("revision"));
        JsonUtils.putObject(jSONObject2, "country_code", mapM52144H.get("country_code"));
        JsonUtils.putObject(jSONObject2, "cc", this.f56057e.m52083s().getCountryCode());
        JsonUtils.putObject(jSONObject2, "applovin_random_token", this.f56057e.m52026Z());
        JsonUtils.putObject(jSONObject2, "ad_review_sdk_version", StringUtils.emptyIfNull(C5188v.m53074b()));
        Map mapM52139B = this.f56057e.m52092x().m52139B();
        JsonUtils.putObject(jSONObject2, "sdk_version", mapM52139B.get("sdk_version"));
        JsonUtils.putObject(jSONObject2, "plugin_version", this.f56057e.m52027a(C5097sj.f58797K3));
        JsonUtils.putObject(jSONObject2, "app_version", mapM52139B.get("app_version"));
        JsonUtils.putObject(jSONObject2, "package_name", mapM52139B.get("package_name"));
        JsonUtils.putObject(jSONObject2, "first_install", Boolean.toString(Boolean.TRUE.equals((Boolean) mapM52139B.get("first_install_v2"))));
        JsonUtils.putObject(jSONObject2, C12918ad.f95483s, this.f56057e.m52027a(C5097sj.f59070v));
        JsonUtils.putObject(jSONObject2, "mediation_provider", this.f56057e.m52009N());
        JsonUtils.putObject(jSONObject, "shared_fields", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putDouble(jSONObject3, "ts_ms", System.currentTimeMillis());
            JsonUtils.putString(jSONObject3, "type", c4540ka.m49240b());
            JsonUtils.putDouble(jSONObject3, "weight", d3);
            JsonUtils.putString(jSONObject3, AppLovinEventTypes.USER_COMPLETED_LEVEL, "DEBUG");
            m49491a(obj, map);
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) map);
            jSONArray.put(jSONObject3);
        }
        JsonUtils.putObject(jSONObject, "events", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private void m49487a(C4540ka c4540ka, C4420h0 c4420h0, AbstractC4963b abstractC4963b, AppLovinError appLovinError) {
        if (((Boolean) this.f56057e.m52027a(C5097sj.f58800L)).booleanValue() && this.f56057e.m52095y0()) {
            return;
        }
        HashMap map = new HashMap();
        if (abstractC4963b != null) {
            map.putAll(m49483a(abstractC4963b));
        }
        if (c4420h0 != null) {
            CollectionUtils.putStringIfValid("ad_zone_id", c4420h0.m48378e(), map);
            MaxAdFormat maxAdFormatM48377d = c4420h0.m48377d();
            if (maxAdFormatM48377d != null) {
                CollectionUtils.putStringIfValid("ad_format", maxAdFormatM48377d.getLabel(), map);
            }
        }
        AppLovinAdSize appLovinAdSizeM49478a = m49478a(c4420h0, abstractC4963b);
        if (appLovinAdSizeM49478a != null) {
            CollectionUtils.putStringIfValid("ad_size", appLovinAdSizeM49478a.getLabel(), map);
        }
        if (appLovinError != null) {
            CollectionUtils.putStringIfValid("error_message", appLovinError.getMessage(), map);
            CollectionUtils.putStringIfValid("error_code", String.valueOf(appLovinError.getCode()), map);
        }
        m49512a(c4540ka, (Map) map);
    }

    /* JADX INFO: renamed from: a */
    private void m49488a(C4540ka c4540ka, MaxAdFormat maxAdFormat, String str, AbstractC4360fe abstractC4360fe, MaxError maxError) {
        HashMap map = new HashMap();
        if (abstractC4360fe != null) {
            map.putAll(m49481a(abstractC4360fe));
        } else {
            CollectionUtils.putStringIfValid("ad_unit_id", str, map);
            CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map);
        }
        if (maxError != null) {
            CollectionUtils.putStringIfValid("error_message", maxError.getMessage(), map);
            CollectionUtils.putStringIfValid("error_code", String.valueOf(maxError.getCode()), map);
            CollectionUtils.putStringIfValid("mediated_network_error_message", maxError.getMediatedNetworkErrorMessage(), map);
            CollectionUtils.putStringIfValid("mediated_network_error_code", String.valueOf(maxError.getMediatedNetworkErrorCode()), map);
        }
        m49512a(c4540ka, (Map) map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m49496b(C4540ka c4540ka, Object obj, List list) {
        if (AppLovinSdkUtils.isEmulator()) {
            return;
        }
        if (C5030n.m52216a()) {
            this.f56058f.m52227a("HealthEventsReporter", "Reporting " + c4540ka.m49240b() + " with extra parameters collection " + list);
        }
        m49499c(c4540ka, obj, list);
        m49500d(c4540ka, obj, list);
    }

    /* JADX INFO: renamed from: a */
    private void m49491a(Object obj, Map map) {
        if (map == null) {
            return;
        }
        if (obj == null) {
            obj = this.f56057e.m51995B().m52199a();
        }
        if (obj instanceof AbstractC4963b) {
            map.put("fs_ad_network", "AppLovin");
            map.put("fs_ad_creative_id", Long.toString(((AbstractC4963b) obj).getAdIdNumber()));
        } else if (!(obj instanceof AbstractC4360fe)) {
            map.put("fs_ad_network", "None");
            map.put("fs_ad_creative_id", "None");
        } else {
            AbstractC4360fe abstractC4360fe = (AbstractC4360fe) obj;
            map.put("fs_ad_network", abstractC4360fe.getNetworkName());
            map.put("fs_ad_creative_id", abstractC4360fe.getCreativeId());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49493a(Map map) {
        String packageName;
        PackageInfo packageInfo;
        try {
            PackageManager packageManager = C5018j.m51984m().getPackageManager();
            packageName = C5018j.m51984m().getPackageName();
            try {
                packageInfo = packageManager.getPackageInfo(packageName, 0);
            } catch (Throwable unused) {
                packageInfo = null;
            }
        } catch (Throwable unused2) {
            packageName = "";
        }
        map.put("package_name", packageName);
        map.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        map.put("app_version_code", String.valueOf(packageInfo != null ? packageInfo.versionCode : 0));
    }

    /* JADX INFO: renamed from: a */
    private boolean m49494a(C4540ka c4540ka, long j3) {
        Long l2 = (Long) this.f56055c.get(c4540ka);
        return System.currentTimeMillis() - (l2 != null ? l2.longValue() : -1L) < j3;
    }

    /* JADX INFO: renamed from: b */
    private Map m49495b(C4540ka c4540ka, Object obj, Map map) {
        HashMap map2 = new HashMap();
        map2.put("type", c4540ka.m49240b());
        if (c4540ka == C4540ka.f55748P || c4540ka == C4540ka.f55764d0 || c4540ka == C4540ka.f55760b0) {
            if (((Boolean) this.f56057e.m52027a(C5097sj.f59027p4)).booleanValue()) {
                CollectionUtils.putStringIfValid("wvvc", String.valueOf(AbstractC5105sr.m52534d()), map2);
                CollectionUtils.putStringIfValid("wvv", AbstractC5105sr.m52533c(), map2);
                CollectionUtils.putStringIfValid("wvpn", AbstractC5105sr.m52530b(), map2);
            }
            CollectionUtils.putStringIfValid("oglv", this.f56057e.m52092x().m52142E(), map2);
        }
        Map mapM52144H = this.f56057e.m52092x().m52144H();
        map2.put(C12918ad.f95385A, String.valueOf(mapM52144H.get(C12918ad.f95385A)));
        map2.put("country_code", String.valueOf(mapM52144H.get("country_code")));
        map2.put("cc", this.f56057e.m52083s().getCountryCode());
        map2.put("applovin_random_token", this.f56057e.m52026Z());
        map2.put("compass_random_token", this.f56057e.m52081r());
        map2.put("model", Build.MODEL);
        map2.put("brand", Build.MANUFACTURER);
        map2.put("brand_name", Build.BRAND);
        map2.put("hardware", Build.HARDWARE);
        map2.put("revision", Build.DEVICE);
        map2.put(C12918ad.f95495y, Build.VERSION.RELEASE);
        map2.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        map2.put("sdk_version", String.valueOf(AppLovinSdk.VERSION));
        CollectionUtils.putStringIfValid("ad_review_sdk_version", C5188v.m53074b(), map2);
        map2.put(C12918ad.f95483s, (String) this.f56057e.m52027a(C5097sj.f59070v));
        m49493a(map2);
        m49491a(obj, map2);
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m49492a(String str, C4540ka c4540ka, Object obj, JSONObject jSONObject) {
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(str);
            byte[] bytes = jSONObject.toString().getBytes(C16907C.UTF8_NAME);
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            try {
                int i3 = f56052g;
                httpURLConnection2.setConnectTimeout(i3);
                httpURLConnection2.setReadTimeout(i3);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                httpURLConnection2.setDefaultUseCaches(false);
                httpURLConnection2.setAllowUserInteraction(false);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                httpURLConnection2.setRequestMethod(C13293am.f99295b);
                httpURLConnection2.setRequestProperty("AppLovin-Event-Type", c4540ka.m49240b());
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                outputStream.write(bytes);
                outputStream.close();
                int responseCode = httpURLConnection2.getResponseCode();
                if (C5030n.m52216a()) {
                    this.f56058f.m52227a("HealthEventsReporter", c4540ka.m49240b() + " reported with code " + responseCode);
                }
                this.f56055c.put(c4540ka, Long.valueOf(System.currentTimeMillis()));
                AbstractC5325yp.m54232a(httpURLConnection2, this.f56057e);
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    if (C5030n.m52216a()) {
                        this.f56058f.m52232d("HealthEventsReporter", "Failed to report " + c4540ka.m49240b(), th);
                    }
                } finally {
                    AbstractC5325yp.m54232a(httpURLConnection, this.f56057e);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m49499c(C4540ka c4540ka, Object obj, List list) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        if (c4540ka.m49239a() == C4540ka.b.AD || c4540ka.m49239a() == C4540ka.b.USER_SESSION || !AbstractC5325yp.m54233a(((Integer) this.f56057e.m52027a(C5097sj.f58744D)).intValue())) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            try {
                httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(m49479a(c4540ka, obj, map).openConnection()));
                try {
                    int i3 = f56052g;
                    httpURLConnection.setConnectTimeout(i3);
                    httpURLConnection.setReadTimeout(i3);
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setAllowUserInteraction(false);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.setRequestMethod(C13293am.f99295b);
                    httpURLConnection.setRequestProperty("AppLovin-Event-Type", c4540ka.m49240b());
                    int responseCode = httpURLConnection.getResponseCode();
                    if (C5030n.m52216a()) {
                        this.f56058f.m52227a("HealthEventsReporter", c4540ka.m49240b() + " reported with code " + responseCode + " and extra parameters " + map);
                    }
                    this.f56055c.put(c4540ka, Long.valueOf(System.currentTimeMillis()));
                    AbstractC5325yp.m54232a(httpURLConnection, this.f56057e);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (C5030n.m52216a()) {
                            this.f56058f.m52232d("HealthEventsReporter", "Failed to report " + c4540ka.m49240b() + " with extra parameters " + map, th);
                        }
                        AbstractC5325yp.m54232a(httpURLConnection, this.f56057e);
                    } catch (Throwable th3) {
                        AbstractC5325yp.m54232a(httpURLConnection, this.f56057e);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                httpURLConnection = null;
                th = th4;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m49500d(final C4540ka c4540ka, final Object obj, List list) {
        final String str = (String) this.f56057e.m52027a(C5097sj.f58751E);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        double dM49238a = c4540ka.m49238a(this.f56057e);
        if (AbstractC5325yp.m54233a(dM49238a)) {
            if (((Boolean) this.f56057e.m52027a(C5097sj.f58793K)).booleanValue()) {
                m49492a(str, c4540ka, obj, m49486a(c4540ka, dM49238a, obj, list));
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final JSONObject jSONObjectM49486a = m49486a(c4540ka, dM49238a, obj, Collections.singletonList((Map) it.next()));
                this.f56054b.execute(new Runnable() { // from class: com.applovin.impl.kz
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55918b.m49492a(str, c4540ka, obj, jSONObjectM49486a);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m49501a() {
        this.f56053a = JsonUtils.deserialize((String) this.f56057e.m52027a(C5097sj.f58807M));
    }

    /* JADX INFO: renamed from: a */
    public void m49502a(C4540ka c4540ka, AbstractC4360fe abstractC4360fe) {
        m49488a(c4540ka, abstractC4360fe.getFormat(), abstractC4360fe.getAdUnitId(), abstractC4360fe, (MaxError) null);
    }

    /* JADX INFO: renamed from: a */
    public void m49503a(C4540ka c4540ka, AbstractC4360fe abstractC4360fe, MaxError maxError) {
        m49488a(c4540ka, abstractC4360fe.getFormat(), abstractC4360fe.getAdUnitId(), abstractC4360fe, maxError);
    }

    /* JADX INFO: renamed from: a */
    public void m49504a(C4540ka c4540ka, C4420h0 c4420h0, AppLovinError appLovinError) {
        m49487a(c4540ka, c4420h0, (AbstractC4963b) null, appLovinError);
    }

    /* JADX INFO: renamed from: a */
    public void m49505a(C4540ka c4540ka, AbstractC4963b abstractC4963b) {
        m49487a(c4540ka, abstractC4963b != null ? abstractC4963b.getAdZone() : null, abstractC4963b, (AppLovinError) null);
    }

    /* JADX INFO: renamed from: a */
    public void m49506a(C4540ka c4540ka, MaxAdFormat maxAdFormat, String str, MaxError maxError) {
        m49488a(c4540ka, maxAdFormat, str, (AbstractC4360fe) null, maxError);
    }

    /* JADX INFO: renamed from: a */
    public void m49507a(final C4540ka c4540ka, final Object obj, final List list, long j3) {
        if (m49494a(c4540ka, j3)) {
            return;
        }
        try {
            if (AbstractC5325yp.m54279h()) {
                this.f56054b.execute(new Runnable() { // from class: com.applovin.impl.jz
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55605b.m49496b(c4540ka, obj, list);
                    }
                });
            } else {
                m49496b(c4540ka, obj, list);
            }
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f56058f.m52232d("HealthEventsReporter", "Failed to report " + c4540ka.m49240b() + " with extra parameters collection " + list, th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m49508a(C4540ka c4540ka, Object obj, Map map, long j3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        m49507a(c4540ka, obj, arrayList, j3);
    }

    /* JADX INFO: renamed from: a */
    public void m49509a(C4540ka c4540ka, String str) {
        m49510a(c4540ka, str, (Map) new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public void m49510a(C4540ka c4540ka, String str, Map map) {
        map.put("source", str);
        m49512a(c4540ka, map);
    }

    /* JADX INFO: renamed from: a */
    public void m49511a(C4540ka c4540ka, String str, Map map, String str2) {
        if (!StringUtils.isValidString(str2) || this.f56056d.add(str2)) {
            map.put("source", str);
            m49510a(c4540ka, str, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m49512a(C4540ka c4540ka, Map map) {
        m49508a(c4540ka, (Object) null, map, 0L);
    }

    /* JADX INFO: renamed from: a */
    public void m49513a(C4540ka c4540ka, Map map, long j3) {
        m49508a(c4540ka, (Object) null, map, j3);
    }

    /* JADX INFO: renamed from: a */
    public void m49514a(String str, String str2, int i3) {
        m49515a(str, str2, i3, new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public void m49515a(String str, String str2, int i3, HashMap map) {
        List listM49480a = m49480a(str2);
        boolean z2 = listM49480a != null;
        if (z2 && listM49480a.contains(Integer.valueOf(i3))) {
            return;
        }
        if (z2 || i3 >= 400) {
            map.put("source", str);
            map.put("url", StringUtils.emptyIfNull(str2));
            map.put("code", String.valueOf(i3));
            m49512a(C4540ka.f55757Y, (Map) map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m49516a(String str, String str2, AbstractC4963b abstractC4963b) {
        HashMap map = new HashMap();
        map.put("source", str);
        map.put("error_message", str2);
        if (abstractC4963b != null) {
            map.putAll(m49484a(abstractC4963b, true, this.f56057e));
            boolean zMo46254K0 = abstractC4963b.mo46254K0();
            map.put("is_video_stream", String.valueOf(zMo46254K0));
            if (zMo46254K0 && (abstractC4963b instanceof C4961a)) {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, ((C4961a) abstractC4963b).m51623o1(), map);
            } else {
                CollectionUtils.putStringIfValid(CampaignEx.JSON_KEY_VIDEO_URL, abstractC4963b.mo46256Q(), map);
            }
        }
        m49512a(C4540ka.f55755W, (Map) map);
    }

    /* JADX INFO: renamed from: a */
    public void m49517a(String str, String str2, Throwable th) {
        m49518a(str, str2, th, new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public void m49518a(String str, String str2, Throwable th, Map map) {
        m49520a(str + io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER + str2, th, map);
    }

    /* JADX INFO: renamed from: a */
    public void m49519a(String str, Throwable th) {
        m49520a(str, th, new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public void m49520a(String str, Throwable th, Map map) {
        map.put("source", str);
        map.put("top_main_method", th.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        for (Throwable th2 : th.getSuppressed()) {
            HashMap map2 = new HashMap();
            CollectionUtils.putStringIfValid("source", str, map2);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), map2);
            CollectionUtils.putStringIfValid("suppressed_throwable", th2.toString(), map2);
            arrayList.add(map2);
        }
        m49507a(C4540ka.f55750R, (Object) null, arrayList, 0L);
    }
}
