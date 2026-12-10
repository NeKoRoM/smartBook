package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9209ZQ implements InterfaceC75337l {
    public static C9209ZQ A07;
    public static byte[] A08;
    public InterfaceC71020W A00;
    public InterfaceC74826j A01;
    public InterfaceC75327k A02;
    public InterfaceC754880 A03;
    public C75908h A04;
    public InterfaceC8220JJ A05;
    public InterfaceC8257Jw A06;

    static {
        A07();
    }

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A08 = new byte[]{Ascii.f52493VT, Ascii.f52493VT, 17, 61, 58, Ascii.f52490SO, 59, 10, Ascii.f52480CR, Ascii.f52492US, 45, 45, 35, 41, 40, -38, Ascii.f52488RS, Ascii.ESC, 46, Ascii.ESC, -38, 35, 40, 35, 46, 35, Ascii.ESC, 38, 35, 52, Ascii.f52492US, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52489SI, Ascii.SUB, Ascii.f52481EM, Ascii.f52483FS, Ascii.f52488RS, -3, Ascii.f52489SI, Ascii.f52484GS, Ascii.f52484GS, 19, Ascii.f52481EM, Ascii.CAN, -18, Ascii.f52493VT, Ascii.f52488RS, Ascii.f52493VT, -13, Ascii.CAN, 19, Ascii.f52488RS, 19, Ascii.f52493VT, Ascii.SYN, 19, 36, Ascii.f52489SI, Ascii.f52490SO};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C9236Zr c9236Zr) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c9236Zr);
        this.A06 = A05(c9236Zr, this.A03, A03(c9236Zr));
        A09(c9236Zr, A00(c9236Zr, this.A06));
        A0A(c9236Zr, this.A06);
        A0B(c9236Zr, this.A06);
        if (this.A06 != null) {
            this.A06.A68();
        }
    }

    public static InterfaceC744769 A00(C9236Zr c9236Zr, InterfaceC8257Jw interfaceC8257Jw) {
        if (!C8187Im.A1h(c9236Zr) || interfaceC8257Jw == null) {
            return null;
        }
        return AbstractC74486A.A00().A00(interfaceC8257Jw);
    }

    public static InterfaceC754880 A01(C9236Zr c9236Zr) {
        return AbstractC754981.A00().A00(c9236Zr, new C9216ZX());
    }

    public static synchronized C9209ZQ A02() {
        if (A07 == null) {
            A07 = new C9209ZQ();
        }
        return A07;
    }

    public static InterfaceC8744Rq A03(C9236Zr c9236Zr) {
        if (!C8187Im.A1d(c9236Zr)) {
            return null;
        }
        return C8762S8.A01(c9236Zr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized InterfaceC8257Jw A8U() {
        return this.A06;
    }

    public static InterfaceC8257Jw A05(C9236Zr c9236Zr, InterfaceC754880 interfaceC754880, InterfaceC8744Rq interfaceC8744Rq) {
        if (!C8187Im.A2Z(c9236Zr) || interfaceC8744Rq == null || ProcessUtils.isRemoteRenderingProcess()) {
            return null;
        }
        return AbstractC8785SV.A00().A00(c9236Zr, interfaceC754880, interfaceC8744Rq, AbstractC8275KE.A04(c9236Zr), new C9210ZR(new C8267K6(c9236Zr, A06(0, 0, 9), null, EnumC8246Jl.A08, 0, new C8251Jq(), AbstractC8367Ll.A01(C8187Im.A0L(c9236Zr)), null, null, new C9347bh()), c9236Zr), C8783ST.A00().A00());
    }

    public static void A08() {
        AbstractC8255Ju.A05(A06(32, 28, 52), A06(8, 24, 68), A06(0, 8, 99));
    }

    public static void A09(C9236Zr c9236Zr, InterfaceC744769 interfaceC744769) {
        if (!C8187Im.A1h(c9236Zr) || interfaceC744769 == null) {
            return;
        }
        AbstractC744567.A00().A00(interfaceC744769, c9236Zr);
    }

    public static void A0A(C9236Zr c9236Zr, InterfaceC8257Jw interfaceC8257Jw) {
        if (!C8187Im.A0j(c9236Zr) || interfaceC8257Jw == null) {
            return;
        }
        new C74676U(c9236Zr, interfaceC8257Jw, new C74686V(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C9236Zr c9236Zr, InterfaceC8257Jw interfaceC8257Jw) {
        if (interfaceC8257Jw == null) {
            return;
        }
        AbstractC8191Iq.A00(c9236Zr, interfaceC8257Jw);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final InterfaceC8208J7 A6H(C9236Zr c9236Zr) {
        return C9031WV.A01(c9236Zr);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC75327k A6Y(C75317j c75317j) {
        if (this.A02 == null) {
            this.A02 = new C9211ZS(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC74826j A6j() {
        if (this.A01 == null) {
            this.A01 = new C9238Zt();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC754880 A77(C75317j c75317j) {
        if (this.A03 == null) {
            this.A03 = A01(c75317j.A01());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC75618D A79(C75317j c75317j) {
        return new C9225Zg(c75317j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC75347m A7J(C75317j c75317j) {
        return new C7939Eg(this, c75317j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC71020W A7V(C75317j c75317j) {
        if (!C8187Im.A0z(c75317j)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = AbstractC71030X.A00().A00(new C9214ZV(c75317j));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC75367o A8E(C75317j c75317j) {
        return new C9212ZT(c75317j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final C9236Zr A8F(Context context) {
        C9236Zr sdkContext = AbstractC75307i.A00();
        if (sdkContext == null) {
            C9236Zr sdkContext2 = new C9236Zr(context, this);
            AbstractC75307i.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized InterfaceC8220JJ A8G(C9236Zr c9236Zr) {
        if (this.A05 == null) {
            this.A05 = new C9039Wd(c9236Zr);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75337l
    public final synchronized C75908h A8M() {
        if (this.A04 == null) {
            this.A04 = new C75908h();
            A08();
        }
        return this.A04;
    }
}
