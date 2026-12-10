package com.facebook.ads.redexgen.core;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1u */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71871u {
    public final long A00;
    public final C75818X A01;
    public final String A02;
    public final JSONObject A03;

    public C71871u(JSONObject jSONObject, C75818X c75818x, String str, long j3) {
        this.A03 = jSONObject;
        this.A01 = c75818x;
        this.A02 = str;
        this.A00 = j3;
    }

    public final long A00() {
        return this.A00;
    }

    public final C75818X A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }

    public final JSONObject A03() {
        return this.A03;
    }
}
