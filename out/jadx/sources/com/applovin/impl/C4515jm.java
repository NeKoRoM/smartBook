package com.applovin.impl;

import android.app.ActivityManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5021k;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.gms.security.ProviderInstaller;
import com.json.C12918ad;
import com.json.C13293am;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.jm */
/* JADX INFO: loaded from: classes.dex */
public class C4515jm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: k */
    private static final AtomicBoolean f55555k = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    private final int f55556h;

    /* JADX INFO: renamed from: i */
    private final Object f55557i;

    /* JADX INFO: renamed from: j */
    private b f55558j;

    /* JADX INFO: renamed from: com.applovin.impl.jm$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j, boolean z2) {
            super(c5052a, c5018j, z2);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            if (C5030n.m52216a()) {
                this.f60698c.m52230b(this.f60697b, "Unable to fetch basic SDK settings: server returned " + i3);
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            C4515jm.this.m49094a(jSONObject);
            this.f60696a.m51997D().m49515a("fetchBasicSettings", str, i3, CollectionUtils.hashMap("error_message", str2));
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            C4515jm.this.m49094a(jSONObject);
            this.f60696a.m51997D().m49514a("fetchBasicSettings", str, i3);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.jm$b */
    /* JADX INFO: loaded from: classes14.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo49101a(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: com.applovin.impl.jm$c */
    /* JADX INFO: loaded from: classes14.dex */
    private class c extends AbstractRunnableC5321yl {
        public c(C5018j c5018j) {
            super("TaskTimeoutFetchBasicSettings", c5018j, true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4515jm.this.f55558j != null) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52230b(this.f60697b, "Timing out fetch basic settings...");
                }
                C4515jm.this.m49094a(new JSONObject());
            }
        }
    }

    public C4515jm(int i3, C5018j c5018j, b bVar) {
        super("TaskFetchBasicSettings", c5018j, true);
        this.f55557i = new Object();
        this.f55556h = i3;
        this.f55558j = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49094a(JSONObject jSONObject) {
        b bVar;
        synchronized (this.f55557i) {
            bVar = this.f55558j;
            this.f55558j = null;
        }
        if (bVar != null) {
            bVar.mo49101a(jSONObject);
        }
    }

    /* JADX INFO: renamed from: f */
    private String m49095f() {
        return AbstractC4313e4.m47458a((String) this.f60696a.m52027a(C5097sj.f59031q0), "5.0/i", m54187b());
    }

    /* JADX INFO: renamed from: g */
    private String m49096g() {
        return AbstractC4313e4.m47458a((String) this.f60696a.m52027a(C5097sj.f59023p0), "5.0/i", m54187b());
    }

    /* JADX INFO: renamed from: e */
    protected JSONObject m49097e() {
        List<String> adUnitIds;
        JSONObject jSONObject = new JSONObject();
        try {
            C5018j c5018j = this.f60696a;
            C5097sj c5097sj = C5097sj.f59012n5;
            if (((Boolean) c5018j.m52027a(c5097sj)).booleanValue() || ((Boolean) this.f60696a.m52027a(c5097sj)).booleanValue()) {
                jSONObject.put("rid", UUID.randomUUID().toString());
            }
            jSONObject.put("sdk_version", AppLovinSdk.VERSION);
            JsonUtils.putStringIfValid(jSONObject, "ad_review_sdk_version", C5188v.m53074b());
            jSONObject.put("init_count", this.f55556h);
            jSONObject.put("server_installed_at", this.f60696a.m52027a(C5097sj.f59022p));
            jSONObject.put("legacy", this.f60696a.m52093x0().get());
            if (this.f60696a.m52086t0()) {
                jSONObject.put("first_install", true);
            }
            if (!this.f60696a.m52082r0()) {
                jSONObject.put("first_install_v2", true);
            }
            JsonUtils.putStringIfValid(jSONObject, "process_name", AbstractC5325yp.m54248b(m54183a()));
            JsonUtils.putBooleanIfValid(jSONObject, "is_main_process", AbstractC5325yp.m54277g(m54183a()));
            JsonUtils.putStringIfValid(jSONObject, "plugin_version", (String) this.f60696a.m52027a(C5097sj.f58797K3));
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider", this.f60696a.m52009N());
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider_v2", this.f60696a.m52094y());
            jSONObject.put("installed_mediation_adapters", AbstractC5351ze.m54461a(this.f60696a));
            Map mapM52139B = this.f60696a.m52092x().m52139B();
            jSONObject.put("package_name", mapM52139B.get("package_name"));
            jSONObject.put("app_version", mapM52139B.get("app_version"));
            jSONObject.put("debug", mapM52139B.get("debug"));
            jSONObject.put("tg", mapM52139B.get("tg"));
            jSONObject.put("target_sdk", mapM52139B.get("target_sdk"));
            if (this.f60696a.m52093x0().get()) {
                adUnitIds = this.f60696a.m52058f0().getInitializationAdUnitIds();
            } else {
                adUnitIds = this.f60696a.m52000G() != null ? this.f60696a.m52000G().getAdUnitIds() : null;
            }
            if (adUnitIds != null && adUnitIds.size() > 0) {
                List<String> listRemoveTrimmedEmptyStrings = CollectionUtils.removeTrimmedEmptyStrings(adUnitIds);
                jSONObject.put("ad_unit_ids", CollectionUtils.implode(listRemoveTrimmedEmptyStrings, listRemoveTrimmedEmptyStrings.size()));
            }
            jSONObject.put(AndroidTcfDataSource.TCF_TCSTRING_KEY, mapM52139B.get(AndroidTcfDataSource.TCF_TCSTRING_KEY));
            jSONObject.put("IABTCF_gdprApplies", mapM52139B.get("IABTCF_gdprApplies"));
            Object obj = mapM52139B.get("IABTCF_AddtlConsent");
            if (obj instanceof String) {
                JsonUtils.putStringIfValid(jSONObject, "IABTCF_AddtlConsent", (String) obj);
            }
            jSONObject.put("consent_flow_info", this.f60696a.m52087u().m48430c());
            Map mapM52144H = this.f60696a.m52092x().m52144H();
            jSONObject.put(C12918ad.f95385A, mapM52144H.get(C12918ad.f95385A));
            jSONObject.put(C12918ad.f95495y, mapM52144H.get(C12918ad.f95495y));
            jSONObject.put(CommonUrlParts.LOCALE, mapM52144H.get(CommonUrlParts.LOCALE));
            jSONObject.put("brand", mapM52144H.get("brand"));
            jSONObject.put("brand_name", mapM52144H.get("brand_name"));
            jSONObject.put("hardware", mapM52144H.get("hardware"));
            jSONObject.put("model", mapM52144H.get("model"));
            jSONObject.put("revision", mapM52144H.get("revision"));
            jSONObject.put("is_tablet", mapM52144H.get("is_tablet"));
            jSONObject.put("screen_size_in", mapM52144H.get("screen_size_in"));
            jSONObject.put("supported_abis", mapM52144H.get("supported_abis"));
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58874V3)).booleanValue()) {
                jSONObject.put("mtl", this.f60696a.m52055e0().getLastTrimMemoryLevel());
            }
            try {
                ActivityManager activityManager = (ActivityManager) C5018j.m51984m().getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                    jSONObject.put("fm", memoryInfo.availMem);
                    jSONObject.put("tm", memoryInfo.totalMem);
                    jSONObject.put("lmt", memoryInfo.threshold);
                    jSONObject.put("lm", memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            AbstractC4567l0.a aVarM52152f = this.f60696a.m52092x().m52152f();
            jSONObject.put("dnt", aVarM52152f.m49353c());
            jSONObject.put("dnt_code", aVarM52152f.m49352b().m49355b());
            Boolean boolM45770b = AbstractC4123a4.m45766c().m45770b(m54183a());
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58776H3)).booleanValue() && StringUtils.isValidString(aVarM52152f.m49347a()) && !Boolean.TRUE.equals(boolM45770b)) {
                jSONObject.put("idfa", aVarM52152f.m49347a());
            }
            C5021k.b bVarM52140C = this.f60696a.m52092x().m52140C();
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58724A3)).booleanValue() && bVarM52140C != null && !Boolean.TRUE.equals(boolM45770b)) {
                jSONObject.put("idfv", bVarM52140C.f58386a);
                jSONObject.put("idfv_scope", bVarM52140C.f58387b);
            }
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58748D3)).booleanValue()) {
                jSONObject.put("compass_random_token", this.f60696a.m52081r());
            }
            if (((Boolean) this.f60696a.m52027a(C5097sj.f58762F3)).booleanValue()) {
                jSONObject.put("applovin_random_token", this.f60696a.m52026Z());
            }
            if (this.f60696a.m52070k0().m53594c()) {
                jSONObject.put("test_mode", true);
            }
            List listM53593b = this.f60696a.m52070k0().m53593b();
            if (listM53593b != null && !listM53593b.isEmpty()) {
                jSONObject.put("test_mode_networks", listM53593b);
            }
            jSONObject.put("sdk_extra_parameters", new JSONObject(this.f60696a.m52058f0().getExtraParameters()));
            Map mapM52052c0 = this.f60696a.m52052c0();
            if (!CollectionUtils.isEmpty(mapM52052c0)) {
                jSONObject.put("segments", new JSONObject(mapM52052c0));
            }
            if (this.f55556h > 1) {
                ArrayService arrayServiceM52073n = this.f60696a.m52073n();
                if (arrayServiceM52073n.getIsDirectDownloadEnabled() != null) {
                    jSONObject.put("ah_dd_enabled", arrayServiceM52073n.getIsDirectDownloadEnabled());
                }
                jSONObject.put("ah_sdk_version_code", arrayServiceM52073n.getAppHubVersionCode());
                jSONObject.put("ah_random_user_token", StringUtils.emptyIfNull(arrayServiceM52073n.getRandomUserToken()));
                jSONObject.put("ah_sdk_package_name", StringUtils.emptyIfNull(arrayServiceM52073n.getAppHubPackageName()));
            }
        } catch (JSONException e3) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Failed to create JSON body", e3);
            }
            this.f60696a.m51997D().m49517a(this.f60697b, "createJSONBody", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: h */
    protected Map m49098h() {
        HashMap map = new HashMap();
        if (!((Boolean) this.f60696a.m52027a(C5097sj.f59020o5)).booleanValue() && !((Boolean) this.f60696a.m52027a(C5097sj.f59012n5)).booleanValue()) {
            map.put("rid", UUID.randomUUID().toString());
        }
        if (!((Boolean) this.f60696a.m52027a(C5097sj.f58910a5)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f60696a.m52043a0());
        }
        Boolean boolM45770b = AbstractC4123a4.m45764b().m45770b(m54183a());
        if (boolM45770b != null) {
            map.put("huc", boolM45770b.toString());
        }
        Boolean boolM45770b2 = AbstractC4123a4.m45766c().m45770b(m54183a());
        if (boolM45770b2 != null) {
            map.put("aru", boolM45770b2.toString());
        }
        Boolean boolM45770b3 = AbstractC4123a4.m45759a().m45770b(m54183a());
        if (boolM45770b3 != null) {
            map.put("dns", boolM45770b3.toString());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!AbstractC5340z3.m54357k() && f55555k.compareAndSet(false, true)) {
            try {
                ProviderInstaller.installIfNeeded(C5018j.m51984m());
            } catch (Throwable th) {
                if (C5030n.m52216a()) {
                    this.f60698c.m52228a(this.f60697b, "Cannot update security provider", th);
                }
            }
        }
        Map mapM49098h = m49098h();
        C5052a.a aVarMo52289b = C5052a.m52259a(this.f60696a).mo52290b(m49096g()).mo52284a(m49095f()).mo52291b(mapM49098h).mo52286a(m49097e()).mo52292b(((Boolean) this.f60696a.m52027a(C5097sj.f59108z5)).booleanValue()).mo52294c(C13293am.f99295b).mo52283a((Object) new JSONObject()).mo52281a(((Integer) this.f60696a.m52027a(C5097sj.f58938e3)).intValue()).mo52289b(((Integer) this.f60696a.m52027a(C5097sj.f58962h3)).intValue());
        C5018j c5018j = this.f60696a;
        C5097sj c5097sj = C5097sj.f58931d3;
        C5052a c5052aMo52288a = aVarMo52289b.mo52293c(((Integer) c5018j.m52027a(c5097sj)).intValue()).m52297e(((Boolean) this.f60696a.m52027a(C5097sj.f59034q3)).booleanValue()).mo52282a(AbstractC5207vi.a.m53191a(((Integer) this.f60696a.m52027a(C5097sj.f58948f5)).intValue())).m52298f(true).mo52288a();
        this.f60696a.m52066i0().m52700a(new c(this.f60696a), C5137tm.b.TIMEOUT, ((long) ((Integer) this.f60696a.m52027a(c5097sj)).intValue()) + 250);
        a aVar = new a(c5052aMo52288a, this.f60696a, m54190d());
        aVar.m47372c(C5097sj.f59023p0);
        aVar.m47371b(C5097sj.f59031q0);
        this.f60696a.m52066i0().m52697a(aVar);
    }
}
