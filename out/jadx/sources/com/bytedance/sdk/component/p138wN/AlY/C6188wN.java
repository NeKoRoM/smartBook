package com.bytedance.sdk.component.p138wN.AlY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p138wN.InterfaceC6219vc;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import com.bytedance.sdk.component.p138wN.p140tN.C6217vc;
import com.bytedance.sdk.component.p138wN.p140tN.p141Sg.YFl;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.AlY.wN */
/* JADX INFO: loaded from: classes9.dex */
public class C6188wN extends YFl {

    /* JADX INFO: renamed from: Sg */
    private InterfaceC6219vc f64804Sg;
    private byte[] YFl;

    public C6188wN(byte[] bArr, InterfaceC6219vc interfaceC6219vc) {
        this.YFl = bArr;
        this.f64804Sg = interfaceC6219vc;
    }

    private void YFl(int i3, String str, Throwable th, C6214tN c6214tN) {
        if (this.f64804Sg == null) {
            c6214tN.YFl(new C6184eT());
        } else {
            c6214tN.YFl(new qsH(i3, str, th));
        }
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "decode";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        C6217vc c6217vcM57780qO = c6214tN.m57780qO();
        YFl YFl = c6217vcM57780qO.YFl(c6214tN);
        try {
            c6214tN.m57775Ne();
            Bitmap bitmapYFl = YFl.YFl(this.YFl);
            if (bitmapYFl == null) {
                YFl(1002, "decode failed bitmap null", null, c6214tN);
                return;
            }
            c6214tN.YFl(new C6182GA(bitmapYFl, this.f64804Sg, false));
            c6217vcM57780qO.YFl(c6214tN.aIu()).YFl(c6214tN.mo57716wN(), bitmapYFl);
        } catch (Throwable th) {
            YFl(1002, "decode failed:" + th.getMessage(), th, c6214tN);
        }
    }
}
