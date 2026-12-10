package com.bytedance.sdk.component.p138wN.p139Sg;

import com.bytedance.sdk.component.p138wN.InterfaceC6220wN;
import com.bytedance.sdk.component.p138wN.pDU;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.Sg.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6193tN implements InterfaceC6220wN {
    private pDU AlY;

    /* JADX INFO: renamed from: Sg */
    private boolean f64808Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f64809tN;

    public C6193tN(String str, boolean z2, boolean z3, pDU pdu) {
        this.YFl = str;
        this.f64808Sg = z2;
        this.f64809tN = z3;
        this.AlY = pdu;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6220wN
    /* JADX INFO: renamed from: Sg */
    public boolean mo57725Sg() {
        return this.f64808Sg;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6220wN
    public String YFl() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6220wN
    /* JADX INFO: renamed from: tN */
    public boolean mo57726tN() {
        return this.f64809tN;
    }
}
