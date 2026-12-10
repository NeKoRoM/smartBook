package com.facebook.ads.redexgen.core;

import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cn */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9415cn implements InterfaceC71160k {
    public final /* synthetic */ C9237Zs A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C9415cn(JSONObject jSONObject, C9237Zs c9237Zs, String str) {
        this.A02 = jSONObject;
        this.A00 = c9237Zs;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final String A6r() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final Collection<String> A7B() {
        return AbstractC71170l.A03(this.A00, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final EnumC71150j A7c() {
        return AbstractC71170l.A00(this.A02);
    }
}
