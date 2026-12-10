package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.AlY;
import com.bytedance.sdk.component.p138wN.InterfaceC6191Sg;
import com.bytedance.sdk.component.p138wN.InterfaceC6219vc;
import com.bytedance.sdk.component.p138wN.p139Sg.C6193tN;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import com.bytedance.sdk.component.p138wN.p140tN.C6217vc;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.AlY.eT */
/* JADX INFO: loaded from: classes12.dex */
public class C6184eT extends YFl {
    private void YFl(int i3, String str, Throwable th, C6214tN c6214tN) {
        c6214tN.YFl(new qsH(i3, str, th));
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "net_request";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(final C6214tN c6214tN) {
        final C6217vc c6217vcM57780qO = c6214tN.m57780qO();
        AlY AlY = c6217vcM57780qO.AlY();
        c6214tN.YFl(false);
        try {
            InterfaceC6219vc interfaceC6219vcYFl = AlY.YFl(new C6193tN(c6214tN.YFl(), c6214tN.m57774GA(), c6214tN.pDU(), c6214tN.m57775Ne()));
            int iMo57721Sg = interfaceC6219vcYFl.mo57721Sg();
            c6214tN.YFl(interfaceC6219vcYFl.YFl());
            if (interfaceC6219vcYFl.mo57721Sg() != 200) {
                c6217vcM57780qO.qsH();
                String.valueOf(interfaceC6219vcYFl);
                Object objMo57722tN = interfaceC6219vcYFl.mo57722tN();
                YFl(iMo57721Sg, interfaceC6219vcYFl.AlY(), objMo57722tN instanceof Throwable ? (Throwable) objMo57722tN : null, c6214tN);
                return;
            }
            final byte[] bArr = (byte[]) interfaceC6219vcYFl.mo57722tN();
            c6214tN.YFl(new C6183Sg(bArr, interfaceC6219vcYFl));
            final String strM57779nc = c6214tN.m57779nc();
            final InterfaceC6191Sg interfaceC6191SgAIu = c6214tN.aIu();
            if (interfaceC6191SgAIu.mo57718tN()) {
                c6217vcM57780qO.m57798Sg(c6214tN.aIu()).YFl(strM57779nc, bArr);
            }
            c6217vcM57780qO.m57802vc().submit(new Runnable() { // from class: com.bytedance.sdk.component.wN.AlY.eT.1
                @Override // java.lang.Runnable
                public void run() {
                    if (interfaceC6191SgAIu.AlY()) {
                        c6217vcM57780qO.m57800tN(c6214tN.aIu()).YFl(strM57779nc, bArr);
                    }
                }
            });
        } catch (Throwable th) {
            YFl(1004, "net request failed!", th, c6214tN);
        }
    }
}
