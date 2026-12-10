package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8976Vc implements InterfaceC8498Ns {
    public static byte[] A01;
    public final /* synthetic */ ViewOnClickListenerC7810CI A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-36, -38, -52, -39, -58, -55, -36, -51, -51, -52, -39, -52, -53, -58, -54, -45, -48, -54, -46, -58, -48, -56, -55, -58, -43, -56, -35, -48, -50, -56, -37, -48, -42, -43};
    }

    public C8976Vc(ViewOnClickListenerC7810CI viewOnClickListenerC7810CI) {
        this.A00 = viewOnClickListenerC7810CI;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ACw(String str) {
        this.A00.A0C.setProgress(100);
        ((C8972VY) this.A00).A05 = false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ACy(String str) {
        ((C8972VY) this.A00).A05 = true;
        this.A00.A0B.setUrl(str);
        if (this.A00.A00 > 1) {
            this.A00.A0H(A00(0, 34, 31));
        }
        ViewOnClickListenerC7810CI.A02(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADG(int i3) {
        if (((C8972VY) this.A00).A05) {
            this.A00.A0C.setProgress(i3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADJ(String str) {
        this.A00.A0B.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADL() {
        this.A00.A0A.ABR(14);
    }
}
