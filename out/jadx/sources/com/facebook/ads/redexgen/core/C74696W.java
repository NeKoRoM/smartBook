package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6W */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74696W {
    public static byte[] A03;
    public static final AtomicBoolean A04;
    public C9236Zr A00;
    public String A01;
    public final C8359Ld A02 = new C8359Ld(300000000000L, new C9244Zz(this));

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{-56, -43, -56, -45, -42, -50, -86, -95, -80, -77, -85, -82, -89, -69, -80, -75, -84, -95, -64, -78, -64, -64, -74, -68, -69, -52, -63, -74, -70, -78};
    }

    static {
        A04();
        A04 = new AtomicBoolean(false);
    }

    public static InterfaceC75968n A00(C9236Zr c9236Zr) {
        return C8187Im.A15(c9236Zr) ? C75978o.A01(A01(0, 6, 55), A01(18, 12, 29), A01(6, 12, 12)) : C75978o.A00();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        C9236Zr c9236Zr;
        synchronized (this) {
            c9236Zr = this.A00;
        }
        if (c9236Zr == null) {
            return;
        }
        String strA04 = C75998q.A00().A01(c9236Zr, true).A04(A00(c9236Zr));
        synchronized (this) {
            this.A01 = strA04;
        }
    }

    public static void A03() {
        A04.set(true);
    }

    public final synchronized String A06(C9236Zr c9236Zr) {
        this.A00 = c9236Zr;
        this.A00.A07().AAl();
        this.A00.A03().ABQ(c9236Zr);
        if (this.A00.A06().AGj() || ((A04.get() && C8187Im.A1r(this.A00)) || this.A01 == null)) {
            A02();
            this.A02.A04().A03();
            A04.set(false);
        }
        this.A02.A06();
        return this.A01;
    }

    public final void A07() {
        this.A02.A05();
    }
}
