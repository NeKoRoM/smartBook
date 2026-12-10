package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0e */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC71100e {
    A0D(A00(191, 5, 106)),
    A0B(A00(178, 5, 95)),
    A04(A00(InterfaceC13347c3.d.b.f99516g, 8, 91)),
    A0C(A00(183, 8, 25)),
    A08(A00(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 10, 89)),
    A0A(A00(169, 9, 102)),
    A09(A00(160, 9, 13)),
    A05(A00(117, 7, 40)),
    A06(A00(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 13, 36)),
    A07(A00(137, 13, 39)),
    A0E(A00(196, 22, 1));

    public static byte[] A01;
    public static String[] A02 = {"oCsQT6uSz7ndvPMuhNCnHwcy1cykmRIP", "dxQgW1fHfG7Li9QwjA", "TlDnXloLJlBDv", "qrnaS13DqrzNxoM4SqOtGSj6SkXXKDQP", "QLSlnpUZPESqj81ZgNRIADff9IPI", "BL2v8T5j9auQgeZuOiJA3Si6ird26Og", "iKYEyte3TNWgl6dOfYC56N4OH", "66RXzOK8gCySKfU5jrDKZ2dh9bBiLsuP"};
    public final String A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-55, -57, -40, -43, -37, -39, -53, -46, -42, -37, -44, -36, -31, -40, -41, Ascii.SUB, Ascii.f52492US, Ascii.CAN, 32, 37, Ascii.f52483FS, Ascii.ESC, 54, 32, 36, Ascii.CAN, Ascii.f52488RS, Ascii.f52483FS, -55, -50, -57, -49, -44, -53, -54, -27, -36, -49, -54, -53, -43, Ascii.f52481EM, 40, 33, 52, Ascii.f52484GS, 46, Ascii.ETB, 39, Ascii.f52488RS, Ascii.f52481EM, -8, 7, 0, 19, -3, 1, -11, -5, -7, 32, 47, 40, 59, 50, 37, 32, 33, 43, Ascii.CAN, Ascii.f52483FS, Ascii.DLE, Ascii.SYN, Ascii.DC4, -49, -53, -64, -40, -64, -63, -53, -60, -65, -78, -83, -82, -72, 32, 19, Ascii.f52490SO, Ascii.f52489SI, Ascii.f52481EM, 41, Ascii.SYN, Ascii.f52489SI, Ascii.f52493VT, Ascii.f52490SO, 19, Ascii.CAN, 17, 41, Ascii.SUB, Ascii.SYN, Ascii.f52493VT, 35, Ascii.f52493VT, Ascii.f52482FF, Ascii.SYN, Ascii.f52489SI, Ascii.ESC, Ascii.f52481EM, 42, 39, 45, 43, Ascii.f52484GS, 36, -24, -19, -26, -18, -13, -22, -23, -28, -23, -30, -22, -17, -26, -27, -32, -22, -18, -30, -24, -26, -25, -20, -27, -19, -14, -23, -24, -29, -6, -19, -24, -23, -13, Ascii.SUB, 41, 34, Ascii.NAK, Ascii.f52488RS, 47, Ascii.CAN, 40, Ascii.f52492US, Ascii.SUB, -50, -35, -42, -55, -45, -41, -53, -47, -49, 39, 54, 47, 34, 57, 44, 39, 40, 50, 37, 41, Ascii.f52484GS, 35, 33, -26, -30, -41, -17, -41, -40, -30, -37, 61, 48, 43, 44, 54, -44, -57, -62, -61, -51, -67, -54, -61, -65, -62, -57, -52, -59, -67, -50, -54, -65, -41, -65, -64, -54, -61};
    }

    static {
        A01();
    }

    EnumC71100e(String str) {
        this.A00 = str;
    }

    public final String A03() {
        return this.A00;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC71100e[] valuesCustom() throws CloneNotSupportedException {
        Object objClone = values().clone();
        String[] strArr = A02;
        if (strArr[7].charAt(31) != strArr[3].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[0] = "ymHT22Zq8hAPwyebTDebaq4ICrnV1cmD";
        strArr2[2] = "0dMwzo5EpOMJA";
        return (EnumC71100e[]) objClone;
    }
}
