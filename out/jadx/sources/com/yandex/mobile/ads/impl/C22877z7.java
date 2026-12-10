package com.yandex.mobile.ads.impl;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C22877z7 {

    /* JADX INFO: renamed from: a */
    private final x91 f161831a;

    /* JADX INFO: renamed from: b */
    private final x91 f161832b;

    /* JADX INFO: renamed from: c */
    private final boolean f161833c;

    /* JADX INFO: renamed from: d */
    private final EnumC22143ns f161834d;

    /* JADX INFO: renamed from: e */
    private final lg0 f161835e;

    private C22877z7() {
        EnumC22143ns enumC22143ns = EnumC22143ns.f155996c;
        lg0 lg0Var = lg0.f155117c;
        x91 x91Var = x91.f160808c;
        this.f161834d = enumC22143ns;
        this.f161835e = lg0Var;
        this.f161831a = x91Var;
        this.f161832b = x91Var;
        this.f161833c = false;
    }

    /* JADX INFO: renamed from: a */
    public static C22877z7 m143515a() {
        return new C22877z7();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m143516b() {
        return x91.f160808c == this.f161831a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m143517c() {
        return x91.f160808c == this.f161832b;
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m143518d() {
        JSONObject jSONObject = new JSONObject();
        dg2.m135463a(jSONObject, "impressionOwner", this.f161831a);
        dg2.m135463a(jSONObject, "mediaEventsOwner", this.f161832b);
        dg2.m135463a(jSONObject, "creativeType", this.f161834d);
        dg2.m135463a(jSONObject, "impressionType", this.f161835e);
        dg2.m135463a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.f161833c));
        return jSONObject;
    }
}
