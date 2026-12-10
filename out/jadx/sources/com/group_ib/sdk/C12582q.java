package com.group_ib.sdk;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.q */
/* JADX INFO: loaded from: classes9.dex */
public class C12582q {

    /* JADX INFO: renamed from: a */
    public final a f94385a;

    /* JADX INFO: renamed from: b */
    public final C12570n f94386b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f94387c;

    /* JADX INFO: renamed from: com.group_ib.sdk.q$a */
    /* JADX INFO: loaded from: classes8.dex */
    public enum a {
        navigation,
        swipe,
        accessibility_click,
        accessibility_long_click,
        accessibility_text_change,
        accessibility_window_state_changed
    }

    public C12582q(C12570n c12570n, JSONObject jSONObject) {
        this.f94385a = a.navigation;
        this.f94386b = c12570n;
        this.f94387c = jSONObject;
    }

    public C12582q(a aVar, C12570n c12570n) {
        this.f94385a = aVar;
        this.f94386b = c12570n;
        this.f94387c = new JSONObject();
    }

    /* JADX INFO: renamed from: b */
    public JSONObject mo89022b() {
        return new JSONObject().put("type", this.f94385a.name()).put("data", this.f94387c);
    }
}
