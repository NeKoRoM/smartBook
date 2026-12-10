package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.C5060o;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.json.C13293am;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.lm */
/* JADX INFO: loaded from: classes.dex */
public class C4589lm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final String f56116h;

    /* JADX INFO: renamed from: i */
    private final MaxAdFormat f56117i;

    /* JADX INFO: renamed from: j */
    private final Map f56118j;

    /* JADX INFO: renamed from: k */
    private final Map f56119k;

    /* JADX INFO: renamed from: l */
    private final Map f56120l;

    /* JADX INFO: renamed from: m */
    private final JSONArray f56121m;

    /* JADX INFO: renamed from: n */
    private final Context f56122n;

    /* JADX INFO: renamed from: o */
    private final AbstractC4640a.a f56123o;

    /* JADX INFO: renamed from: com.applovin.impl.lm$a */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j) {
            super(c5052a, c5018j);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            C4589lm.this.m49583a(str, i3, str2);
            this.f60696a.m51997D().m49515a("fetchMediatedAd", str, i3, CollectionUtils.hashMap("error_message", str2));
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            if (i3 != 200) {
                C4589lm.this.m49583a(str, i3, (String) null);
                return;
            }
            JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.f54020m.m47080a());
            JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.f54020m.m47081b());
            HashMap map = new HashMap(6);
            CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
            CollectionUtils.putStringIfValid("code", String.valueOf(i3), map);
            CollectionUtils.putStringIfValid("ad_unit_id", C4589lm.this.f56116h, map);
            CollectionUtils.putStringIfValid("ad_format", C4589lm.this.f56117i.getLabel(), map);
            CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.f54020m.m47080a()), map);
            CollectionUtils.putStringIfValid("response_size", String.valueOf(this.f54020m.m47081b()), map);
            this.f60696a.m51997D().m49512a(C4540ka.f55735C, (Map) map);
            C4589lm.this.m49586b(jSONObject);
        }
    }

    public C4589lm(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, JSONArray jSONArray, Context context, C5018j c5018j, AbstractC4640a.a aVar) {
        super("TaskFetchMediatedAd", c5018j, str);
        this.f56116h = str;
        this.f56117i = maxAdFormat;
        this.f56118j = map;
        this.f56119k = map2;
        this.f56120l = map3;
        this.f56121m = jSONArray;
        this.f56122n = context;
        this.f56123o = aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m49580a(C4243ca c4243ca) {
        C4207ba c4207ba = C4207ba.f53304g;
        long jM46807b = c4243ca.m46807b(c4207ba);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jM46807b > TimeUnit.MINUTES.toMillis(((Integer) this.f60696a.m52027a(C5097sj.f59066u3)).intValue())) {
            c4243ca.m46809b(c4207ba, jCurrentTimeMillis);
            c4243ca.m46806a(C4207ba.f53305h);
            c4243ca.m46806a(C4207ba.f53306i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49583a(String str, int i3, String str2) {
        MaxErrorImpl maxErrorImpl;
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Unable to fetch ad for ad unit " + this.f56116h + ": server returned " + i3);
        }
        if (i3 == -800) {
            this.f60696a.m51996C().m46810c(C4207ba.f53317t);
        }
        if (i3 == -1009) {
            maxErrorImpl = new MaxErrorImpl(-1009, str2);
        } else if (i3 == -1001) {
            maxErrorImpl = new MaxErrorImpl(-1001, str2);
        } else {
            maxErrorImpl = StringUtils.isValidString(str2) ? new MaxErrorImpl(-1000, str2) : new MaxErrorImpl(-1);
        }
        HashMap map = new HashMap(5);
        CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
        CollectionUtils.putStringIfValid("code", String.valueOf(i3), map);
        CollectionUtils.putStringIfValid("error_message", str2, map);
        CollectionUtils.putStringIfValid("ad_unit_id", this.f56116h, map);
        CollectionUtils.putStringIfValid("ad_format", this.f56117i.getLabel(), map);
        this.f60696a.m51997D().m49512a(C4540ka.f55736D, (Map) map);
        AbstractC4358fc.m47845a(this.f56123o, this.f56116h, maxErrorImpl);
    }

    /* JADX INFO: renamed from: a */
    private void m49584a(JSONObject jSONObject) {
        AbstractRunnableC5321yl c5248wm = this.f60696a.m52041a(AbstractC5166ue.f59566A7, this.f56117i) ? new C5248wm(this.f56116h, this.f56117i, this.f56118j, jSONObject, this.f56122n, this.f60696a, this.f56123o) : new C5285xm(this.f56116h, this.f56117i, this.f56118j, jSONObject, this.f56122n, this.f60696a, this.f56123o);
        long j3 = JsonUtils.getLong(jSONObject, "process_waterfall_delay_ms", -1L);
        if (j3 > 0) {
            this.f60696a.m52066i0().m52701a(c5248wm, C5137tm.b.MEDIATION, j3, true);
        } else {
            this.f60696a.m52066i0().m52697a(c5248wm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m49586b(JSONObject jSONObject) {
        try {
            AbstractC4313e4.m47470c(jSONObject, this.f60696a);
            AbstractC4313e4.m47468b(jSONObject, this.f60696a);
            AbstractC4313e4.m47460a(jSONObject, this.f60696a);
            AbstractC4830pe.m50677f(jSONObject, this.f60696a);
            AbstractC4830pe.m50675d(jSONObject, this.f60696a);
            AbstractC4830pe.m50676e(jSONObject, this.f60696a);
            AbstractC4830pe.m50678g(jSONObject, this.f60696a);
            C5152u0.m52760b(this.f60696a);
            MaxAdFormat fromString = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "ad_format", null));
            if (this.f56117i == fromString) {
                m49584a(jSONObject);
                return;
            }
            String label = fromString != null ? fromString.getLabel() : "UNKNOWN";
            String str = "Incorrect format (" + label + ") loaded for (" + this.f56117i.getLabel() + ") ad. Please verify if the ad unit ID (" + this.f56116h + ") is assigned to the correct ad format.";
            if (AbstractC5325yp.m54236a(this.f56117i, fromString)) {
                C5030n.m52225j(this.f60697b, str);
                m49584a(jSONObject);
                return;
            }
            AbstractC4822p6.m50636a(str, new Object[0]);
            C5030n.m52223h(this.f60697b, str);
            this.f56123o.onAdLoadFailed(this.f56116h, new MaxAdapterError(MaxAdapterError.INVALID_CONFIGURATION, 0, str));
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("ad_unit_id", this.f56116h);
            CollectionUtils.putStringIfValid("name", this.f56117i.getLabel(), mapHashMap);
            CollectionUtils.putStringIfValid("details", label, mapHashMap);
            this.f60696a.m51997D().m49510a(C4540ka.f55754V, "incompatible_ad_format", (Map) mapHashMap);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Unable to process mediated ad response for ad unit " + this.f56116h, th);
            }
            throw new RuntimeException("Unable to process ad: " + th);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m49587c(JSONObject jSONObject) {
        JSONObject andResetCustomPostBodyData = this.f60696a.m52011P().getAndResetCustomPostBodyData();
        if (andResetCustomPostBodyData == null || !AbstractC5325yp.m54276f(C5018j.m51984m())) {
            return;
        }
        JsonUtils.putAll(jSONObject, andResetCustomPostBodyData);
    }

    /* JADX INFO: renamed from: d */
    private void m49588d(JSONObject jSONObject) {
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58741C4)).booleanValue()) {
            C5277xe c5277xeM52012Q = this.f60696a.m52012Q();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            C5203ve c5203ve = C5203ve.f59835c;
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) c5277xeM52012Q.m53840a(c5203ve, C5240we.a.AD_UNIT_ID));
            JsonUtils.putJSONObject(jSONObject2, "arpau", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            JsonUtils.putAll(jSONObject4, (Map<String, ?>) c5277xeM52012Q.m53840a(c5203ve, C5240we.a.AD_FORMAT));
            JsonUtils.putJSONObject(jSONObject2, "arpaf", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            JsonUtils.putAll(jSONObject5, (Map<String, ?>) c5277xeM52012Q.m53840a(C5203ve.f59836d, C5240we.a.AD));
            JsonUtils.putJSONObject(jSONObject2, "ttdasipa_ms", jSONObject5);
            JsonUtils.putJSONObject(jSONObject, "mediation_stats", jSONObject2);
        }
    }

    /* JADX INFO: renamed from: e */
    private String m49589e() {
        return AbstractC4830pe.m50673a(this.f60696a);
    }

    /* JADX INFO: renamed from: e */
    private void m49590e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_unit_id", this.f56116h);
        jSONObject2.put("ad_format", this.f56117i.getLabel());
        Map map = CollectionUtils.map(this.f56119k);
        C5060o c5060oM52016S = this.f60696a.m52016S();
        CollectionUtils.putStringIfValid("previous_request_id", c5060oM52016S.m52392b(this.f56116h), map);
        CollectionUtils.putStringIfValid("previous_loaded_request_id", c5060oM52016S.m52389a(this.f56116h), map);
        C5060o.a aVarM52394c = c5060oM52016S.m52394c(this.f56116h);
        if (aVarM52394c != null) {
            if (Boolean.parseBoolean(this.f60696a.m52058f0().getExtraParameters().get("esc"))) {
                map.put("previous_winning_network", "APPLOVIN_NETWORK");
                map.put("previous_winning_network_name", "AppLovin");
            } else {
                map.put("previous_winning_network", aVarM52394c.m52398a());
                map.put("previous_winning_network_name", aVarM52394c.m52401c());
                CollectionUtils.putStringIfValid("second_previous_winning_network", aVarM52394c.m52402d(), map);
                CollectionUtils.putStringIfValid("second_previous_winning_network_name", aVarM52394c.m52403e(), map);
            }
        }
        jSONObject2.put("extra_parameters", CollectionUtils.toJson(map));
        jSONObject.put("ad_info", jSONObject2);
    }

    /* JADX INFO: renamed from: f */
    private String m49591f() {
        return AbstractC4830pe.m50674b(this.f60696a);
    }

    /* JADX INFO: renamed from: f */
    private void m49592f(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("disabled", new JSONArray(this.f60696a.m52006L().m49995a()));
            jSONObject2.put("installed", AbstractC5351ze.m54461a(this.f60696a));
            jSONObject2.put("initialized", this.f60696a.m52005K().m49987b());
            jSONObject2.put("initialized_classnames", new JSONArray((Collection) this.f60696a.m52005K().m49983a()));
            jSONObject2.put("loaded_classnames", new JSONArray(this.f60696a.m52006L().m49998c()));
            jSONObject2.put("failed_classnames", new JSONArray(this.f60696a.m52006L().m49997b()));
            jSONObject.put("adapters_info", jSONObject2);
        } catch (Exception e3) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Failed to populate adapter classNames", e3);
            }
            throw new RuntimeException("Failed to populate classNames: " + e3);
        }
    }

    /* JADX INFO: renamed from: g */
    private JSONObject m49593g() throws JSONException {
        Map mapM52148a = this.f60696a.m52092x().m52148a(null, false, true);
        mapM52148a.putAll(this.f56120l);
        JSONObject jSONObject = new JSONObject(mapM52148a);
        m49590e(jSONObject);
        m49596h(jSONObject);
        m49592f(jSONObject);
        m49587c(jSONObject);
        m49594g(jSONObject);
        m49588d(jSONObject);
        return jSONObject;
    }

    /* JADX INFO: renamed from: g */
    private void m49594g(JSONObject jSONObject) {
        JsonUtils.putObject(jSONObject, "sdk_extra_parameters", new JSONObject(this.f60696a.m52058f0().getExtraParameters()));
    }

    /* JADX INFO: renamed from: h */
    private Map m49595h() {
        HashMap map = new HashMap(2);
        map.put("AppLovin-Ad-Unit-Id", this.f56116h);
        map.put("AppLovin-Ad-Format", this.f56117i.getLabel());
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Attempt", this.f56119k.get("retry_attempt"), map);
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Delay-Sec", this.f56119k.get("retry_delay_sec"), map);
        return map;
    }

    /* JADX INFO: renamed from: h */
    private void m49596h(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = this.f56121m;
        if (jSONArray != null) {
            jSONObject.put("signal_data", jSONArray);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Fetching next ad for " + this.f56117i.getLabel() + " ad unit " + this.f56116h);
        }
        AbstractC4790ob.m50439a();
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58853S3)).booleanValue() && AbstractC5325yp.m54283j() && C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "User is connected to a VPN");
        }
        this.f60696a.m51997D().m49506a(C4540ka.f55734B, this.f56117i, this.f56116h, (MaxError) null);
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58741C4)).booleanValue()) {
            C5277xe c5277xeM52012Q = this.f60696a.m52012Q();
            C5203ve c5203ve = C5203ve.f59835c;
            c5277xeM52012Q.m53841a(c5203ve, C5240we.m53489a(this.f56116h));
            c5277xeM52012Q.m53841a(c5203ve, C5240we.m53488a(this.f56117i));
        }
        AbstractC5325yp.m54221a(this.f60696a, this.f60697b);
        C4243ca c4243caM51996C = this.f60696a.m51996C();
        c4243caM51996C.m46810c(C4207ba.f53316s);
        C4207ba c4207ba = C4207ba.f53304g;
        if (c4243caM51996C.m46807b(c4207ba) == 0) {
            c4243caM51996C.m46809b(c4207ba, System.currentTimeMillis());
        }
        try {
            JSONObject jSONObjectM49593g = m49593g();
            HashMap map = new HashMap();
            if (!((Boolean) this.f60696a.m52027a(C5097sj.f59028p5)).booleanValue() && !((Boolean) this.f60696a.m52027a(C5097sj.f59012n5)).booleanValue()) {
                map.put("rid", UUID.randomUUID().toString());
            }
            if (!((Boolean) this.f60696a.m52027a(C5097sj.f58910a5)).booleanValue()) {
                map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f60696a.m52043a0());
            }
            if (this.f60696a.m52070k0().m53594c()) {
                map.put("test_mode", "1");
            }
            List listM53593b = this.f60696a.m52070k0().m53593b();
            String str = this.f60696a.m52058f0().getExtraParameters().get("fan");
            if (listM53593b != null && !listM53593b.isEmpty()) {
                String strM53070a = AbstractC5187uz.m53070a(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA, listM53593b);
                map.put("filter_ad_network", strM53070a);
                if (!this.f60696a.m52070k0().m53594c()) {
                    map.put("fhkZsVqYC7", "1");
                }
                if (this.f60696a.m52070k0().m53595d()) {
                    map.put("force_ad_network", strM53070a);
                }
            } else if (StringUtils.isValidString(str)) {
                map.put("filter_ad_network", str);
            }
            m49580a(c4243caM51996C);
            a aVar = new a(C5052a.m52259a(this.f60696a).mo52294c(C13293am.f99295b).mo52285a(m49595h()).mo52290b(m49591f()).mo52284a(m49589e()).mo52291b(map).mo52286a(jSONObjectM49593g).mo52292b(((Boolean) this.f60696a.m52027a(AbstractC5166ue.f59590N7)).booleanValue()).mo52283a((Object) new JSONObject()).mo52293c(((Long) this.f60696a.m52027a(AbstractC5166ue.f59579I6)).intValue()).mo52281a(((Integer) this.f60696a.m52027a(C5097sj.f58894Y2)).intValue()).mo52289b(((Long) this.f60696a.m52027a(AbstractC5166ue.f59577H6)).intValue()).mo52282a(AbstractC5207vi.a.m53191a(((Integer) this.f60696a.m52027a(C5097sj.f58956g5)).intValue())).m52298f(true).mo52288a(), this.f60696a);
            aVar.m47372c(AbstractC5166ue.f59573F6);
            aVar.m47371b(AbstractC5166ue.f59575G6);
            this.f60696a.m52066i0().m52697a(aVar);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Unable to fetch ad for Ad Unit ID: " + this.f56116h, th);
            }
            m49583a("", 0, th.getMessage());
        }
    }
}
