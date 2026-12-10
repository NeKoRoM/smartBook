package com.facebook.ads.redexgen.core;

import android.os.Handler;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9356bq implements InterfaceC713514 {
    public static byte[] A07;
    public static String[] A08 = {"HqViDmZKE9gqowyTLi9oGTmraxBLxdfb", "ZDhLRf5Uu21mhR1h1Q7a0O5z7jEhSu9k", "2GbaqYyT8OuzZpNttfxCN9qv1cIIYzBc", "fbbf2hOViPWoQMO0MuifN9tE3LO9hSeI", "DwEg34XuIOHddfNq0Duo86gfWbmgRcX4", "GcZc2s8wIoPvhyGTdTaWZVIVIYLPtEuL", "AIVK7lVsrhvQj", "0MZsasdmKrVN6CPRKwrl3lR9QzLAtIP"};
    public final /* synthetic */ long A03;
    public final /* synthetic */ C8000Fh A04;
    public final /* synthetic */ C75788U A05;
    public final /* synthetic */ Runnable A06;
    public boolean A02 = false;
    public boolean A01 = false;
    public boolean A00 = false;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{-125, -112, -112, -115, -112, -59, -53, -65};
    }

    static {
        A01();
    }

    public C9356bq(C8000Fh c8000Fh, Runnable runnable, long j3, C75788U c75788u) {
        this.A04 = c8000Fh;
        this.A06 = runnable;
        this.A03 = j3;
        this.A05 = c75788u;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713514
    public final void ACn(C9396cU c9396cU) {
        if (!this.A00) {
            this.A00 = true;
            String[] strArr = A08;
            if (strArr[1].charAt(12) != strArr[5].charAt(12)) {
                throw new RuntimeException();
            }
            A08[0] = "A302cEzPVYQXumyZNbB7zeSxM9mEDz6J";
            this.A04.A05(this.A05.A03(EnumC75828Y.A02), null);
        }
        if (this.A04.A07 != null) {
            this.A04.A07.A0C();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713514
    public final void ACo(C9396cU c9396cU) {
        if (c9396cU != this.A04.A00) {
            return;
        }
        Handler handlerA0G = this.A04.A0G();
        Runnable runnable = this.A06;
        if (A08[7].length() != 31) {
            throw new RuntimeException();
        }
        A08[0] = "XfIEhebH8X778eyni9LsSDQR6QKL4f9o";
        handlerA0G.removeCallbacks(runnable);
        this.A04.A01 = c9396cU;
        this.A04.A07.A0F(c9396cU);
        if (!this.A02) {
            this.A02 = true;
            Map mapA01 = this.A04.A01(this.A03);
            if (A08[3].charAt(7) == 'h') {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "6CdPuG9VNNO8hZ7pQWbBuknU9qSrspmw";
            strArr[5] = "JYrF77GwPBrAhOPn8MtwFVV4pu279MHz";
            this.A04.A05(this.A05.A03(EnumC75828Y.A04), mapA01);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713514
    public final void ACp(C9396cU c9396cU) {
        if (!this.A01) {
            this.A01 = true;
            this.A04.A05(this.A05.A03(EnumC75828Y.A03), null);
        }
        this.A04.A0N();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC713514
    public final void ACr(C9396cU c9396cU, C8242Jg c8242Jg) {
        if (c9396cU != this.A04.A00) {
            return;
        }
        this.A04.A0G().removeCallbacks(this.A06);
        this.A04.A0P(c9396cU);
        if (!this.A02) {
            this.A02 = true;
            Map mapA01 = this.A04.A01(this.A03);
            mapA01.put(A00(0, 5, 14), String.valueOf(c8242Jg.A03().getErrorCode()));
            mapA01.put(A00(5, 3, 72), String.valueOf(c8242Jg.A04()));
            this.A04.A05(this.A05.A03(EnumC75828Y.A04), mapA01);
        }
        this.A04.ABs(c8242Jg);
    }
}
