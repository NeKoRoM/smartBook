package com.json;

import com.json.mediationsdk.C13767e;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.a5 */
/* JADX INFO: loaded from: classes12.dex */
public class C12910a5 extends C13767e.a {
    public C12910a5(InterfaceC13687l4 interfaceC13687l4, URL url, JSONObject jSONObject, boolean z2, int i3, long j3, boolean z3, boolean z4, int i4) {
        super(interfaceC13687l4, url, jSONObject, z2, i3, j3, z3, z4, i4);
    }

    @Override // com.json.mediationsdk.C13767e.a
    /* JADX INFO: renamed from: a */
    protected void mo90678a(boolean z2, InterfaceC13687l4 interfaceC13687l4, long j3) {
        try {
            if (z2) {
                ((InterfaceC14092t4) interfaceC13687l4).mo96294a(this.f101670b, this.f101674f + 1, j3, this.f101678j, this.f101677i);
            } else {
                interfaceC13687l4.mo95044a(this.f101671c, this.f101672d, this.f101674f + 1, this.f101675g, j3);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            interfaceC13687l4.mo95044a(1009, e3.getMessage(), this.f101674f + 1, this.f101675g, j3);
        }
    }
}
