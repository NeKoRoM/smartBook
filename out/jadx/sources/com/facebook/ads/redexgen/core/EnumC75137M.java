package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7M */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EnumC75137M {
    public static byte[] A00;
    public static String[] A01 = {"DEtwtGzSxOHfmsYE0nJutNtLbuPgZxnp", "HEN1zAi3Yn4iHVof3jMUFUQ", "m8f1TG9WFPBUvQLDx3K0MLj2Za0d4Euo", "A4PZagHoSRM8cM4mqm2KVFoT1GUYa0fw", "0QxzD8ZSXkCRRI3ROeoKuabFTd70p3Eq", "xILcHU0IM590zH2kPS2o7", "opJvnU19Lwme99brEfR2F", "9Gp2VR68AX"};
    public static final /* synthetic */ EnumC75137M[] A02;
    public static final EnumC75137M A03;
    public static final EnumC75137M A04;
    public static final EnumC75137M A05;
    public static final EnumC75137M A06;
    public static final EnumC75137M A07;
    public static final EnumC75137M A08;
    public static final EnumC75137M A09;
    public static final EnumC75137M A0A;
    public static final EnumC75137M A0B;
    public static final EnumC75137M A0C;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 123);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-37, -26, -26, -21, -8, -8, -11, -18, -22, -9, -66, -61, -68, -51, -63, -52, -46, -65, -55, -62, -17, -11, -8, -22, -3, Ascii.f52484GS, 34, 40, -29, -26, -27, -34, 45, 52, 43, 43, Ascii.CAN, Ascii.SUB, 17, Ascii.NAK, 17, Ascii.f52483FS, 17, Ascii.f52488RS, Ascii.f52480CR, -23, -22, -24, -33, -28, -35};
        if (A01[2].charAt(8) != 'F') {
            throw new RuntimeException();
        }
        A01[2] = "JRHKMDEWFLpt4s2hfuCsUWWHTwNaAfzC";
        A00 = bArr;
    }

    static {
        A01();
        A0A = new EnumC75137M(A00(32, 4, 100), 0);
        A08 = new EnumC75137M(A00(25, 3, 89), 1);
        A09 = new EnumC75137M(A00(28, 4, 28), 2);
        A07 = new EnumC75137M(A00(20, 5, 46), 3);
        A06 = new EnumC75137M(A00(14, 6, 2), 4);
        A04 = new EnumC75137M(A00(3, 7, 46), 5);
        A05 = new EnumC75137M(A00(10, 4, 0), 6);
        A0C = new EnumC75137M(A00(45, 6, 27), 7);
        A03 = new EnumC75137M(A00(0, 3, 31), 8);
        A0B = new EnumC75137M(A00(36, 9, 77), 9);
        A02 = A02();
    }

    public EnumC75137M(String str, int i3) {
        super(str, i3);
    }

    public static /* synthetic */ EnumC75137M[] A02() {
        EnumC75137M[] enumC75137MArr = new EnumC75137M[10];
        enumC75137MArr[0] = A0A;
        enumC75137MArr[1] = A08;
        enumC75137MArr[2] = A09;
        enumC75137MArr[3] = A07;
        enumC75137MArr[4] = A06;
        enumC75137MArr[5] = A04;
        enumC75137MArr[6] = A05;
        enumC75137MArr[7] = A0C;
        if (A01[1].length() == 27) {
            throw new RuntimeException();
        }
        A01[1] = "WetVKWfSjesX";
        enumC75137MArr[8] = A03;
        enumC75137MArr[9] = A0B;
        return enumC75137MArr;
    }

    public static EnumC75137M valueOf(String str) {
        return (EnumC75137M) Enum.valueOf(EnumC75137M.class, str);
    }

    public static EnumC75137M[] values() {
        return (EnumC75137M[]) A02.clone();
    }
}
