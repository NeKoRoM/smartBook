package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.json.C12918ad;
import com.json.C13293am;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.mm */
/* JADX INFO: loaded from: classes.dex */
public class C4727mm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final C4276d4.e f56802h;

    /* JADX INFO: renamed from: com.applovin.impl.mm$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j, boolean z2) {
            super(c5052a, c5018j, z2);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            C4727mm.this.f56802h.mo47088a(str, i3, str2, jSONObject);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            C4727mm.this.f56802h.mo47089a(str, jSONObject, i3);
        }
    }

    public C4727mm(C4276d4.e eVar, C5018j c5018j) {
        super("TaskFetchMediationDebuggerInfo", c5018j, true);
        this.f56802h = eVar;
    }

    /* JADX INFO: renamed from: e */
    private JSONObject m50154e() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, "installed_mediation_adapters", AbstractC5351ze.m54461a(this.f60696a));
        AbstractC4567l0.a aVarM52152f = this.f60696a.m52092x().m52152f();
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", aVarM52152f.m49352b().m49355b());
        JsonUtils.putStringIfValid(jSONObject, "idfa", aVarM52152f.m49347a());
        return jSONObject;
    }

    /* JADX INFO: renamed from: f */
    protected Map m50155f() {
        HashMap map = new HashMap();
        map.put("sdk_version", AppLovinSdk.VERSION);
        if (!((Boolean) this.f60696a.m52027a(C5097sj.f58910a5)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f60696a.m52043a0());
        }
        Map mapM52139B = this.f60696a.m52092x().m52139B();
        map.put("package_name", String.valueOf(mapM52139B.get("package_name")));
        map.put("app_version", String.valueOf(mapM52139B.get("app_version")));
        Map mapM52144H = this.f60696a.m52092x().m52144H();
        map.put(C12918ad.f95385A, String.valueOf(mapM52144H.get(C12918ad.f95385A)));
        map.put(C12918ad.f95495y, String.valueOf(mapM52144H.get(C12918ad.f95495y)));
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map mapM50155f = m50155f();
        JSONObject jSONObjectM50154e = m50154e();
        if (((Boolean) this.f60696a.m52027a(C5097sj.f59036q5)).booleanValue() || ((Boolean) this.f60696a.m52027a(C5097sj.f59012n5)).booleanValue()) {
            JsonUtils.putAll(jSONObjectM50154e, (Map<String, ?>) mapM50155f);
            mapM50155f = null;
        }
        a aVar = new a(C5052a.m52259a(this.f60696a).mo52294c(C13293am.f99295b).mo52290b(AbstractC4830pe.m50680i(this.f60696a)).mo52284a(AbstractC4830pe.m50679h(this.f60696a)).mo52291b(mapM50155f).mo52286a(jSONObjectM50154e).mo52283a((Object) new JSONObject()).mo52293c(((Long) this.f60696a.m52027a(AbstractC5166ue.f59581J6)).intValue()).mo52282a(AbstractC5207vi.a.m53191a(((Integer) this.f60696a.m52027a(C5097sj.f58964h5)).intValue())).mo52288a(), this.f60696a, m54190d());
        aVar.m47372c(AbstractC5166ue.f59573F6);
        aVar.m47371b(AbstractC5166ue.f59575G6);
        this.f60696a.m52066i0().m52697a(aVar);
    }
}
