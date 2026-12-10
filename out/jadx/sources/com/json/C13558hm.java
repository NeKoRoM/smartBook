package com.json;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.IronSourceQaProperties;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.hm */
/* JADX INFO: loaded from: classes8.dex */
public class C13558hm {

    /* JADX INFO: renamed from: b */
    private final InterfaceC13358ce f100593b = C13439el.m94407N().mo94422f();

    /* JADX INFO: renamed from: a */
    C13431ed f100592a = new C13431ed();

    /* JADX INFO: renamed from: a */
    public void m95239a() {
        JSONObject jSONObject = new JSONObject(IronSourceQaProperties.getInstance().getParameters());
        if (jSONObject.length() > 0) {
            this.f100592a.m94391a("debug", jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95240a(Context context) {
        if (context instanceof Activity) {
            this.f100592a.m94389a(C12918ad.f95473n, Boolean.valueOf(this.f100593b.mo93917a((Activity) context)));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95241a(C13947qf.c cVar) {
        this.f100592a.m94389a(C12918ad.f95457g1, Integer.valueOf(cVar.ordinal()));
    }

    /* JADX INFO: renamed from: a */
    public void m95242a(List<String> list) {
        this.f100592a.m94389a(C12918ad.f95466j1, list);
    }

    /* JADX INFO: renamed from: a */
    public void m95243a(Map<String, JSONObject> map) {
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            this.f100592a.m94389a(entry.getKey(), (Object) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95244a(JSONObject jSONObject) {
        this.f100592a.m94391a(C12918ad.f95469l, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m95245a(boolean z2) {
        this.f100592a.m94389a(C12918ad.f95386A0, Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: b */
    public void m95246b() {
        String controllerConfig = SDKUtils.getControllerConfig();
        if (TextUtils.isEmpty(controllerConfig)) {
            return;
        }
        try {
            this.f100592a.m94389a(C12918ad.f95461i, new JSONObject(controllerConfig).opt(C14170v8.a.f104001p));
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m95247b(Context context) {
        this.f100592a.m94389a("gpi", Boolean.valueOf(C14148un.m98542d(context)));
    }

    /* JADX INFO: renamed from: c */
    public void m95248c() {
        this.f100592a.m94389a("uxt", Boolean.valueOf(IronSourceStorageUtils.isUxt()));
    }

    /* JADX INFO: renamed from: d */
    public void m95249d() {
        this.f100592a.m94389a(C12918ad.f95409M, "8.4.0");
    }

    /* JADX INFO: renamed from: e */
    public void m95250e() {
        HashMap map = new HashMap();
        map.put(C12918ad.f95493x, C14332zm.f104890f);
        map.put(C12918ad.f95491w, C14332zm.f104889e);
        this.f100592a.m94392a(map);
    }
}
