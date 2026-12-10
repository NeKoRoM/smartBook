package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9207ZO implements InterfaceC75968n {
    public final /* synthetic */ String[] A00;

    public C9207ZO(String[] strArr) {
        this.A00 = strArr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75968n
    public final boolean A2w(String str) {
        for (String str2 : this.A00) {
            if (str2.equals(str)) {
                return false;
            }
        }
        return true;
    }
}
