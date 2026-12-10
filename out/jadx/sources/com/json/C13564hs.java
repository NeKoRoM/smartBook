package com.json;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.hs */
/* JADX INFO: loaded from: classes13.dex */
public class C13564hs {

    /* JADX INFO: renamed from: a */
    private final JSONObject f100597a;

    public C13564hs(JSONObject jSONObject) {
        this.f100597a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public boolean m95266a() {
        return this.f100597a.optBoolean("uxt", false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m95267b() {
        return this.f100597a.optBoolean(C14170v8.a.f103999n, false);
    }

    /* JADX INFO: renamed from: c */
    public boolean m95268c() {
        return this.f100597a.optBoolean(C14170v8.a.f104000o, false);
    }

    /* JADX INFO: renamed from: d */
    public boolean m95269d() {
        return this.f100597a.optBoolean(C14170v8.a.f103996k, false);
    }

    /* JADX INFO: renamed from: e */
    public boolean m95270e() {
        return this.f100597a.optBoolean(C14170v8.a.f103998m, false);
    }
}
