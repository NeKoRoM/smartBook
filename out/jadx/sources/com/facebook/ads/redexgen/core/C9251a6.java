package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9251a6 {
    public static byte[] A02;
    public static String[] A03 = {"lJVeP2IR7ua2", "jEDUnDrnc1QBGJRRXgI1zLNGeQAVlRB5", "4J1evWwVBwsv6j2jE3cxdE8l4EvJqUWx", "hbOpPbm2Lvz8WBi4M4lcAmyYP20RrxkZ", "42MJRsHMkke9vUn", "N1ePHibZvm11p1YoQp9n3cvTSohhnC86", "pzMHmXStxFGPpObuVYX1kVlrzXN", "JuJmyZjKd3poC4Sz8wRazc2gW2"};
    public static final String A04;
    public final InterfaceC744769 A00;
    public final C74786f A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{81, 115, 100, 109, 110, 96, 101, 104, 111, 102, 33, 36, 101, 33, 96, 114, 114, 100, 117, 114, 60, Ascii.f52488RS, 9, 0, 3, Ascii.f52480CR, 8, 5, 2, Ascii.f52493VT, 76, 5, 1, Ascii.f52480CR, Ascii.f52493VT, 9, 86, 76, 73, Ascii.f52492US, 118, 84, 67, 74, 73, 71, 66, 79, 72, 65, 6, 75, 71, 84, 77, 83, 86, Ascii.f52483FS, 6, 3, 85, 86, 116, 99, 106, 105, 103, 98, 111, 104, 97, 38, 112, 111, 98, 99, 105, 60, 38, 35, 117, 50, 101, 48, 48, 96, 97, 98, 98, 123, 52, 110, 101, 100, 123, 103, 103, 51, 111, 123, 55, 100, 55, 101, 123, 100, 55, 100, 55, 51, 100, 50, 52, 53, 53, 51, 98, 55, 53, 34, 33, 34, 51, 36, 47, 106, 113, 116, 113, 112, 104, 113};
    }

    static {
        A02();
        A04 = C9251a6.class.getSimpleName();
    }

    public C9251a6(InterfaceC744769 interfaceC744769, C9236Zr c9236Zr) {
        this.A00 = interfaceC744769;
        this.A00.A3l(new C9253a8(this));
        this.A01 = new C74786f(c9236Zr);
        A01();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (BuildConfigApi.isDebug()) {
            Locale locale = Locale.US;
            InterfaceC744769 interfaceC744769 = this.A00;
            if (A03[2].charAt(7) != 'V') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[7] = "B9WAOcp3zNbG4sQr12bKZPkRro";
            strArr[6] = "6ENVq9NVFWRAnG6rhAVuoXedHs5";
            String.format(locale, A00(0, 20, 44), Integer.valueOf(interfaceC744769.A6Q().size()));
        }
        for (InterfaceC74506C interfaceC74506C : this.A00.A6Q()) {
            switch (C744668.A00[interfaceC74506C.A8b().ordinal()]) {
                case 1:
                    A04(interfaceC74506C.getUrl());
                    break;
                case 2:
                    A06(interfaceC74506C.getUrl());
                    break;
                case 3:
                    A05(interfaceC74506C.getUrl());
                    break;
            }
        }
        this.A01.A0W(new C9252a7(this), new C74716Y(A00(81, 36, 123), A00(125, 7, 50)));
    }

    private void A04(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(20, 20, 65), str);
        }
        C74766d c74766d = new C74766d(str, -1, -1, A00(81, 36, 123), A00(125, 7, 50));
        c74766d.A01 = A00(117, 8, 106);
        this.A01.A0b(c74766d);
    }

    private void A05(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(40, 21, 11), str);
        }
        C74746b c74746b = new C74746b(str, A00(81, 36, 123), A00(125, 7, 50));
        c74746b.A04 = true;
        c74746b.A02 = A00(117, 8, 106);
        this.A01.A0X(c74746b);
    }

    private void A06(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(61, 20, 43), str);
        }
        C74746b c74746b = new C74746b(str, A00(81, 36, 123), A00(125, 7, 50));
        c74746b.A04 = false;
        c74746b.A02 = A00(117, 8, 106);
        this.A01.A0a(c74746b);
    }
}
