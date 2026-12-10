package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8950VB implements InterfaceC8659QT {
    public static byte[] A01;
    public final /* synthetic */ C8949VA A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ascii.f52481EM, Ascii.ETB, 9, Ascii.SYN, 7, Ascii.DLE, Ascii.f52480CR, 7, Ascii.f52489SI};
    }

    public C8950VB(C8949VA c8949va) {
        this.A00 = c8949va;
    }

    public /* synthetic */ C8950VB(C8949VA c8949va, C8956VH c8956vh) {
        this(c8949va);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8659QT
    public final void ABe() {
        this.A00.A0U(true, A00(0, 9, 106));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8659QT
    public final void ACA() {
        if (!this.A00.A0Z) {
            if (!TextUtils.isEmpty(this.A00.A0I.A1U())) {
                this.A00.A0M.AA6(this.A00.A0I.A1U(), new C8514O8().A03(this.A00.A07.getViewabilityChecker()).A02(this.A00.A07.getTouchDataRecorder()).A05());
                C8303Kh.A00(this.A00.A0L).A0E(this.A00.A0R.A83(), this.A00.A0I.A1U());
                C71601T.A07(this.A00.A0I.A1Q(), this.A00.A0L);
                AbstractC72152M.A02(this.A00.A0I.A0a(), AbstractC8360Le.A00(this.A00.A0I.A0c()));
                this.A00.A0L.A0E().A36();
            }
            this.A00.A0Q.A4P(this.A00.A0R.A7Z());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8659QT
    public final void ACV() {
        this.A00.A0Q.A4P(this.A00.A0R.A7M());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8659QT
    public final void AEC() {
        this.A00.A0Q.ABR(15);
    }
}
