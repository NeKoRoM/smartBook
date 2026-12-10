package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9107Xm implements InterfaceC7891Dd {
    public static byte[] A00;
    public static String[] A01 = {"wk8oh2v4CuoEz91Q8ddyD4vW4OkPIqhz", "TrnvrzX", "avvRCVNMMCxdLH2GcUGi3f", "9N2kSsE3lVRujQ8aZphxKZ15", "6oAq20NcGdPAdIGxLKdGW0uH0QkLBftR", "pUHCrP55Ymm0t5Q", "CGpYVsyVcgyLsLvhkYxzWTdg", "6TV83KfgcjdGc5chuG3yAE2DLzpv0l0a"};

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{60, 9, 9, Ascii.CAN, Ascii.DLE, Ascii.f52480CR, 9, Ascii.CAN, Ascii.f52481EM, 93, 9, Ascii.DC2, 93, Ascii.f52488RS, Ascii.f52489SI, Ascii.CAN, Ascii.f52483FS, 9, Ascii.CAN, 93, Ascii.f52481EM, Ascii.CAN, Ascii.f52488RS, Ascii.DC2, Ascii.f52481EM, Ascii.CAN, Ascii.f52489SI, 93, Ascii.ESC, Ascii.DC2, Ascii.f52489SI, 93, 8, 19, Ascii.f52490SO, 8, Ascii.f52480CR, Ascii.f52480CR, Ascii.DC2, Ascii.f52489SI, 9, Ascii.CAN, Ascii.f52481EM, 93, Ascii.ESC, Ascii.DC2, Ascii.f52489SI, Ascii.DLE, Ascii.f52483FS, 9, Ascii.CAN, 9, 9, Ascii.NAK, Ascii.DLE, Ascii.SUB, Ascii.CAN, Ascii.f52480CR, Ascii.DLE, Ascii.SYN, Ascii.ETB, 86, Ascii.DLE, Ascii.f52484GS, 74, Ascii.DC4, 5, 5, Ascii.f52481EM, Ascii.f52483FS, Ascii.SYN, Ascii.DC4, 1, Ascii.f52483FS, Ascii.SUB, Ascii.ESC, 90, Ascii.f52480CR, 88, Ascii.DLE, Ascii.CAN, 6, Ascii.DC2, Ascii.f52490SO, Ascii.f52492US, Ascii.f52492US, 3, 6, Ascii.f52482FF, Ascii.f52490SO, Ascii.ESC, 6, 0, 1, 64, Ascii.ETB, 66, Ascii.f52483FS, Ascii.f52482FF, Ascii.ESC, 10, 92, 90};
    }

    static {
        A01();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7891Dd
    public final InterfaceC7889Db A4u(Format format) {
        byte b3;
        String str = format.A0O;
        switch (str.hashCode()) {
            case -1248341703:
                if (str.equals(A00(50, 15, 44))) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                        return new C9104Xi();
                    case 1:
                        return new C9106Xk();
                    case 2:
                        return new C9103Xf();
                    default:
                        throw new IllegalArgumentException(A00(0, 50, 40));
                }
            case 1154383568:
                String[] strArr = A01;
                if (strArr[3].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[3] = "8oGlDfhTgiX4kZXrmDxnswR6";
                strArr2[6] = "sPUpEdfrXW7HqAznk87fzPk6";
                if (str.equals(A00(65, 18, 32))) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                        return new C9104Xi();
                    case 1:
                        return new C9106Xk();
                    case 2:
                        return new C9103Xf();
                    default:
                        throw new IllegalArgumentException(A00(0, 50, 40));
                }
            case 1652648887:
                if (str.equals(A00(83, 20, 58))) {
                    b3 = 2;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                        return new C9104Xi();
                    case 1:
                        return new C9106Xk();
                    case 2:
                        return new C9103Xf();
                    default:
                        throw new IllegalArgumentException(A00(0, 50, 40));
                }
            default:
                b3 = -1;
                switch (b3) {
                    case 0:
                        return new C9104Xi();
                    case 1:
                        return new C9106Xk();
                    case 2:
                        return new C9103Xf();
                    default:
                        throw new IllegalArgumentException(A00(0, 50, 40));
                }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7891Dd
    public final boolean AH7(Format format) {
        String str = format.A0O;
        String mimeType = A00(50, 15, 44);
        if (!mimeType.equals(str)) {
            String mimeType2 = A00(65, 18, 32);
            if (!mimeType2.equals(str)) {
                String mimeType3 = A00(83, 20, 58);
                boolean zEquals = mimeType3.equals(str);
                String mimeType4 = A01[5];
                if (mimeType4.length() == 16) {
                    throw new RuntimeException();
                }
                A01[5] = "g8nn2mhnPz";
                if (!zEquals) {
                    return false;
                }
            }
        }
        return true;
    }
}
