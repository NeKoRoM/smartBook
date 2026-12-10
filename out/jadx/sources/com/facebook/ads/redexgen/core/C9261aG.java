package com.facebook.ads.redexgen.core;

import com.facebook.ads.NativeAd;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9261aG implements InterfaceC74706X {
    public static String[] A02 = {"XqTxzibSN1zAjaiM9LtVSqsxSG", "xqN5bEwB0Nihon7KSuA", "FVkOY26I4teb9ftOLmk9A45ZS3TS2DIY", "wzTDEcMKt7VvW9W8eKeIWksTnJ0tE", "iGRCr9OHUARnshCNCmKS3XNzEIA09VDm", "MJLgHxMJm3Fw", "S", "m77T1m6dtAhGTcgbhkAg"};
    public final List<C9396cU> A00;
    public final /* synthetic */ C9260aF A01;

    public C9261aG(C9260aF c9260aF, List<C9396cU> list) {
        this.A01 = c9260aF;
        this.A00 = list;
    }

    private void A00() {
        this.A01.A00.A05(true);
        this.A01.A00.A02();
        this.A01.A00.A03(0);
        Iterator<C9396cU> it = this.A00.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A02[4].charAt(3) == 'E') {
                throw new RuntimeException();
            }
            A02[0] = "GKxyFdZ7ADxfGJ";
            if (zHasNext) {
                C9007W7 c9007w7 = new C9007W7(this.A01.A01, it.next(), null, C9007W7.A0K(), this.A01.A00.A01());
                if (c9007w7.A0y() != null && c9007w7.A0y().A0F() != null) {
                    ((AbstractC9355bp) c9007w7.A0y().A0F()).A00(c9007w7);
                }
                this.A01.A00.A04(new NativeAd(this.A01.A01, c9007w7));
            } else {
                AbstractC8285KP.A00(new C9262aH(this));
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABT() {
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABc() {
        A00();
    }
}
