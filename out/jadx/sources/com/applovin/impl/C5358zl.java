package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5021k;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5052a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C12918ad;
import com.json.C13293am;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.zl */
/* JADX INFO: loaded from: classes.dex */
class C5358zl extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: com.applovin.impl.zl$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a extends AbstractC4295dn {
        a(C5052a c5052a, C5018j c5018j) {
            super(c5052a, c5018j);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47088a(String str, int i3, String str2, JSONObject jSONObject) {
            AbstractC4313e4.m47459a(i3, this.f60696a);
        }

        @Override // com.applovin.impl.AbstractC4295dn, com.applovin.impl.C4276d4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo47089a(String str, JSONObject jSONObject, int i3) {
            C5358zl.this.m54509a(jSONObject);
        }
    }

    C5358zl(C5018j c5018j) {
        super("TaskApiSubmitData", c5018j);
    }

    /* JADX INFO: renamed from: a */
    private void m54508a(Map map, JSONObject jSONObject) {
        a aVar = new a(C5052a.m52259a(this.f60696a).mo52290b(AbstractC4313e4.m47467b("2.0/device", this.f60696a)).mo52284a(AbstractC4313e4.m47457a("2.0/device", this.f60696a)).mo52291b(map).mo52286a(jSONObject).mo52294c(C13293am.f99295b).mo52292b(((Boolean) this.f60696a.m52027a(C5097sj.f58726A5)).booleanValue()).mo52283a((Object) new JSONObject()).mo52281a(((Integer) this.f60696a.m52027a(C5097sj.f58915b3)).intValue()).mo52282a(AbstractC5207vi.a.m53191a(((Integer) this.f60696a.m52027a(C5097sj.f58996l5)).intValue())).mo52288a(), this.f60696a);
        aVar.m47372c(C5097sj.f59055t0);
        aVar.m47371b(C5097sj.f59063u0);
        this.f60696a.m52066i0().m52697a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m54509a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        this.f60696a.m52061g0().m52658a(C5097sj.f58950g, JsonUtils.getString(jSONObject2, "device_id", ""));
        this.f60696a.m52061g0().m52658a(C5097sj.f58982k, JsonUtils.getString(jSONObject2, "device_token", ""));
        AbstractC4313e4.m47460a(jSONObject2, this.f60696a);
        this.f60696a.m51996C().m46808b();
    }

    /* JADX INFO: renamed from: b */
    private void m54510b(JSONObject jSONObject) {
        if (((Boolean) this.f60696a.m52027a(C5097sj.f58733B4)).booleanValue()) {
            JsonUtils.putJSONObjectIfValid(jSONObject, "stats", this.f60696a.m51996C().m46811c());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m54511c(JSONObject jSONObject) {
        C5021k c5021kM52092x = this.f60696a.m52092x();
        Map mapM52154m = c5021kM52092x.m52154m();
        AbstractC5325yp.m54231a(C12918ad.f95385A, "type", mapM52154m);
        AbstractC5325yp.m54231a("api_level", "sdk_version", mapM52154m);
        JsonUtils.putObject(jSONObject, "device_info", new JSONObject(mapM52154m));
        Map mapM52139B = c5021kM52092x.m52139B();
        AbstractC5325yp.m54231a("sdk_version", "applovin_sdk_version", mapM52139B);
        AbstractC5325yp.m54231a("ia", "installed_at", mapM52139B);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(mapM52139B));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C5030n.m52216a()) {
            this.f60698c.m52231d(this.f60697b, "Submitting user data...");
        }
        Map mapM47469c = AbstractC4313e4.m47469c(this.f60696a);
        JSONObject jSONObject = new JSONObject();
        m54511c(jSONObject);
        m54510b(jSONObject);
        if (((Boolean) this.f60696a.m52027a(C5097sj.f59060t5)).booleanValue() || ((Boolean) this.f60696a.m52027a(C5097sj.f59012n5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapM47469c);
            mapM47469c = null;
        }
        m54508a(mapM47469c, jSONObject);
    }
}
