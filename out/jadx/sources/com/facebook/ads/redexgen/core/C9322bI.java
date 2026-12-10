package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9322bI implements InterfaceC72262X {
    public final SharedPreferences.Editor A00;

    public C9322bI(SharedPreferences.Editor editor) {
        this.A00 = editor;
    }

    public final C9322bI A00(String str, long j3) {
        this.A00.putLong(str, j3);
        return this;
    }

    public final C9322bI A01(String str, String str2) {
        this.A00.putString(str, str2);
        return this;
    }

    public final void A02() {
        this.A00.apply();
    }
}
