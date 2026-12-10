package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8908UV implements InterfaceC8498Ns {
    public static byte[] A01;
    public final /* synthetic */ C8903UQ A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{73, 71, 57, 70, 51, 66, 53, 74, 61, 59, 53, 72, 61, 67, 66, 51, 61, 53, 54};
    }

    public C8908UV(C8903UQ c8903uq) {
        this.A00 = c8903uq;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ACw(String str) {
        this.A00.A0U = false;
        this.A00.A0I.setProgress(100);
        AbstractC8385M3.A0N(this.A00.A0I, 8);
        if (this.A00.A0G.A1B() && this.A00.A0J != null) {
            String strA0f = this.A00.A0G.A0f();
            if (!TextUtils.isEmpty(strA0f)) {
                this.A00.A0J.loadUrl(strA0f);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ACy(String str) {
        this.A00.A0U = true;
        AbstractC8385M3.A0N(this.A00.A0I, 0);
        this.A00.A0H.setUrl(str);
        if (!this.A00.A0T && this.A00.A01 > 1) {
            this.A00.A0T = true;
            this.A00.A0f(A00(0, 19, 108));
        }
        C8903UQ.A03(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADG(int i3) {
        if (this.A00.A0U) {
            this.A00.A0I.setProgress(i3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADJ(String str) {
        this.A00.A0H.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADL() {
        this.A00.A0L.A0A().ABR(14);
    }
}
