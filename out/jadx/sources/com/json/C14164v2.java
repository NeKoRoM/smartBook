package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.v2 */
/* JADX INFO: loaded from: classes8.dex */
public class C14164v2 {

    /* JADX INFO: renamed from: a */
    private NetworkSettings f103952a;

    /* JADX INFO: renamed from: b */
    private JSONObject f103953b;

    /* JADX INFO: renamed from: c */
    private IronSource.AD_UNIT f103954c;

    /* JADX INFO: renamed from: d */
    private boolean f103955d;

    /* JADX INFO: renamed from: e */
    private boolean f103956e;

    /* JADX INFO: renamed from: f */
    private int f103957f;

    /* JADX INFO: renamed from: g */
    private int f103958g;

    public C14164v2(NetworkSettings networkSettings, JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        this.f103952a = networkSettings;
        this.f103953b = jSONObject;
        int iOptInt = jSONObject.optInt("instanceType");
        this.f103957f = iOptInt;
        this.f103955d = iOptInt == 2;
        this.f103956e = jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        this.f103958g = jSONObject.optInt("maxAdsPerSession", 99);
        this.f103954c = ad_unit;
    }

    /* JADX INFO: renamed from: a */
    public String m98602a() {
        return this.f103952a.getAdSourceNameForEvents();
    }

    /* JADX INFO: renamed from: b */
    public IronSource.AD_UNIT m98603b() {
        return this.f103954c;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m98604c() {
        return this.f103953b;
    }

    /* JADX INFO: renamed from: d */
    public int m98605d() {
        return this.f103957f;
    }

    /* JADX INFO: renamed from: e */
    public int m98606e() {
        return this.f103958g;
    }

    /* JADX INFO: renamed from: f */
    public String m98607f() {
        return this.f103952a.getProviderName();
    }

    /* JADX INFO: renamed from: g */
    public String m98608g() {
        return this.f103952a.getProviderTypeForReflection();
    }

    /* JADX INFO: renamed from: h */
    public NetworkSettings m98609h() {
        return this.f103952a;
    }

    /* JADX INFO: renamed from: i */
    public String m98610i() {
        return this.f103952a.getSubProviderId();
    }

    /* JADX INFO: renamed from: j */
    public boolean m98611j() {
        return this.f103955d;
    }

    /* JADX INFO: renamed from: k */
    public boolean m98612k() {
        return this.f103956e;
    }
}
