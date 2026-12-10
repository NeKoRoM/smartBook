package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9321bH implements InterfaceC72272Y {
    public final SharedPreferences A00;

    public C9321bH(SharedPreferences sharedPreferences) {
        this.A00 = sharedPreferences;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72272Y
    public final C9322bI A5o() {
        return new C9322bI(this.A00.edit());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72272Y
    public final long A7i(String str, long j3) {
        return this.A00.getLong(str, j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72272Y
    public final String A8T(String str, String str2) {
        return this.A00.getString(str, str2);
    }
}
