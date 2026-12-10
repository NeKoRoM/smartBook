package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.json.C13293am;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.hm */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4442hm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    protected final C4420h0 f54979h;

    /* JADX INFO: renamed from: i */
    private final String f54980i;

    /* JADX INFO: renamed from: com.applovin.impl.hm$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j) {
            super(c5052a, c5018j);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            AbstractC4442hm.this.mo48579a(i3, str2);
            this.f60696a.m51997D().m49515a("fetchAd", str, i3, CollectionUtils.hashMap("error_message", str2));
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            if (i3 != 200) {
                AbstractC4442hm.this.mo48579a(i3, MaxAdapterError.NO_FILL.getErrorMessage());
                return;
            }
            JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.f54020m.m47080a());
            JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.f54020m.m47081b());
            HashMap map = new HashMap(5);
            CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
            CollectionUtils.putStringIfValid("code", String.valueOf(i3), map);
            CollectionUtils.putStringIfValid("ad_zone_id", AbstractC4442hm.this.f54979h.m48378e(), map);
            CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.f54020m.m47080a()), map);
            CollectionUtils.putStringIfValid("response_size", String.valueOf(this.f54020m.m47081b()), map);
            this.f60696a.m51997D().m49512a(C4540ka.f55767g, (Map) map);
            AbstractC4442hm.this.m48580b(jSONObject);
        }
    }

    public AbstractC4442hm(C4420h0 c4420h0, String str, C5018j c5018j) {
        super(str, c5018j);
        this.f54979h = c4420h0;
        this.f54980i = c5018j.m52045b();
    }

    /* JADX INFO: renamed from: a */
    private void m48576a(C4243ca c4243ca) {
        C4207ba c4207ba = C4207ba.f53304g;
        long jM46807b = c4243ca.m46807b(c4207ba);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jM46807b > TimeUnit.MINUTES.toMillis(((Integer) this.f60696a.m52027a(C5097sj.f59066u3)).intValue())) {
            c4243ca.m46809b(c4207ba, jCurrentTimeMillis);
            c4243ca.m46806a(C4207ba.f53305h);
            c4243ca.m46806a(C4207ba.f53306i);
        }
    }

    /* JADX INFO: renamed from: g */
    private Map m48577g() {
        HashMap map = new HashMap(3);
        map.put("AppLovin-Zone-Id", this.f54979h.m48378e());
        if (this.f54979h.m48379f() != null) {
            map.put("AppLovin-Ad-Size", this.f54979h.m48379f().getLabel());
        }
        if (this.f54979h.m48380g() != null) {
            map.put("AppLovin-Ad-Type", this.f54979h.m48380g().getLabel());
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    protected abstract AbstractRunnableC5321yl mo48578a(JSONObject jSONObject);

    /* JADX INFO: renamed from: a */
    protected void mo48579a(int i3, String str) {
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Unable to fetch " + this.f54979h + " ad: server returned " + i3);
        }
        if (i3 == -800) {
            this.f60696a.m51996C().m46810c(C4207ba.f53310m);
        }
        this.f60696a.m51997D().m49504a(C4540ka.f55768h, this.f54979h, new AppLovinError(i3, str));
    }

    /* JADX INFO: renamed from: b */
    protected void m48580b(JSONObject jSONObject) {
        AbstractC4313e4.m47470c(jSONObject, this.f60696a);
        AbstractC4313e4.m47468b(jSONObject, this.f60696a);
        AbstractC4313e4.m47460a(jSONObject, this.f60696a);
        C4420h0.m48368a(jSONObject);
        this.f60696a.m52066i0().m52697a(mo48578a(jSONObject));
    }

    /* JADX INFO: renamed from: e */
    protected abstract String mo48581e();

    /* JADX INFO: renamed from: f */
    protected abstract String mo48582f();

    /* JADX INFO: renamed from: h */
    protected Map mo48583h() {
        HashMap map = new HashMap(4);
        map.put("zone_id", this.f54979h.m48378e());
        if (this.f54979h.m48379f() != null) {
            map.put("size", this.f54979h.m48379f().getLabel());
        }
        if (this.f54979h.m48380g() != null) {
            map.put("require", this.f54979h.m48380g().getLabel());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC5207vi.a aVarM53191a;
        Map map;
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Fetching next ad of zone: " + this.f54979h);
        }
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58853S3)).booleanValue() && AbstractC5325yp.m54283j() && C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "User is connected to a VPN");
        }
        AbstractC5325yp.m54221a(this.f60696a, this.f60697b);
        JSONObject jSONObject = null;
        this.f60696a.m51997D().m49504a(C4540ka.f55766f, this.f54979h, (AppLovinError) null);
        C4243ca c4243caM51996C = this.f60696a.m51996C();
        c4243caM51996C.m46810c(C4207ba.f53301d);
        C4207ba c4207ba = C4207ba.f53304g;
        if (c4243caM51996C.m46807b(c4207ba) == 0) {
            c4243caM51996C.m46809b(c4207ba, System.currentTimeMillis());
        }
        try {
            JSONObject andResetCustomPostBody = this.f60696a.m52067j().getAndResetCustomPostBody();
            boolean zBooleanValue = ((Boolean) this.f60696a.m52027a(C5097sj.f58978j3)).booleanValue();
            String str = C13293am.f99295b;
            if (zBooleanValue) {
                AbstractC5207vi.a aVarM53191a2 = AbstractC5207vi.a.m53191a(((Integer) this.f60696a.m52027a(C5097sj.f58972i5)).intValue());
                JSONObject jSONObject2 = new JSONObject(this.f60696a.m52092x().m52148a(mo48583h(), false, true));
                map = new HashMap();
                if (!((Boolean) this.f60696a.m52027a(C5097sj.f59044r5)).booleanValue() && !((Boolean) this.f60696a.m52027a(C5097sj.f59012n5)).booleanValue()) {
                    map.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.f60696a.m52027a(C5097sj.f58910a5)).booleanValue()) {
                    map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f60696a.m52043a0());
                }
                JsonUtils.putAll(jSONObject2, andResetCustomPostBody);
                aVarM53191a = aVarM53191a2;
                jSONObject = jSONObject2;
            } else {
                aVarM53191a = AbstractC5207vi.a.m53191a(((Integer) this.f60696a.m52027a(C5097sj.f58980j5)).intValue());
                Map mapM54216a = AbstractC5325yp.m54216a(this.f60696a.m52092x().m52148a(mo48583h(), false, false));
                if (andResetCustomPostBody != null) {
                    jSONObject = andResetCustomPostBody;
                } else {
                    str = C13293am.f99294a;
                }
                map = mapM54216a;
            }
            if (AbstractC5325yp.m54276f(m54183a())) {
                map.putAll(this.f60696a.m52067j().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.f54980i)) {
                map.put("sts", this.f54980i);
            }
            m48576a(c4243caM51996C);
            C5052a.a aVarM52298f = C5052a.m52259a(this.f60696a).mo52290b(mo48582f()).mo52284a(mo48581e()).mo52291b(map).mo52294c(str).mo52285a(m48577g()).mo52283a((Object) new JSONObject()).mo52281a(((Integer) this.f60696a.m52027a(C5097sj.f58894Y2)).intValue()).m52295c(((Boolean) this.f60696a.m52027a(C5097sj.f58901Z2)).booleanValue()).m52296d(((Boolean) this.f60696a.m52027a(C5097sj.f58908a3)).booleanValue()).mo52293c(((Integer) this.f60696a.m52027a(C5097sj.f58887X2)).intValue()).mo52282a(aVarM53191a).m52298f(true);
            if (jSONObject != null) {
                aVarM52298f.mo52286a(jSONObject);
                aVarM52298f.mo52292b(((Boolean) this.f60696a.m52027a(C5097sj.f58734B5)).booleanValue());
            }
            a aVar = new a(aVarM52298f.mo52288a(), this.f60696a);
            aVar.m47372c(C5097sj.f59039r0);
            aVar.m47371b(C5097sj.f59047s0);
            this.f60696a.m52066i0().m52697a(aVar);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Unable to fetch ad for zone id: " + this.f54979h, th);
            }
            mo48579a(0, th.getMessage());
        }
    }
}
