package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.InterfaceC6219vc;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import com.bytedance.sdk.component.p138wN.p140tN.p143tN.YFl;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.AlY.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C6183Sg implements NjR {

    /* JADX INFO: renamed from: Sg */
    private InterfaceC6219vc f64797Sg;
    private byte[] YFl;

    public C6183Sg(byte[] bArr, InterfaceC6219vc interfaceC6219vc) {
        this.YFl = bArr;
        this.f64797Sg = interfaceC6219vc;
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "image_type";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        NjR c6184eT;
        int iYoT = c6214tN.YoT();
        c6214tN.YFl(this.YFl.length);
        if (iYoT != 2) {
            if (iYoT != 3) {
                boolean zM57793Sg = YFl.m57793Sg(this.YFl);
                c6184eT = (!zM57793Sg && YFl.YFl(this.YFl)) ? new C6188wN(this.YFl, this.f64797Sg) : new C6182GA(this.YFl, this.f64797Sg, zM57793Sg);
            } else {
                byte[] bArr = this.YFl;
                c6184eT = new C6182GA(bArr, this.f64797Sg, YFl.m57793Sg(bArr));
            }
        } else if (YFl.YFl(this.YFl)) {
            c6184eT = new C6188wN(this.YFl, this.f64797Sg);
        } else {
            c6184eT = this.f64797Sg == null ? new C6184eT() : new qsH(1001, "not image format", null);
        }
        c6214tN.YFl(c6184eT);
    }
}
