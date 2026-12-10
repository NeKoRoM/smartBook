package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdSize;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8330LA {
    public static byte[] A00;
    public static String[] A01 = {"NoYeCqw0NuwsBVSvR8aiyPnoj7", "APA6ODPEmALJh8xHCjcwQdd6vsoZzjc", "og2YXunKDp8EqsbnYhzdu6qR", "YLuKSEsrRIdzXIjkloLmDmBrtZDR6KFi", "8qSAHAaIpnwwIsCvL7AfoFTJYv1h46H2", "PXVMr", "05SrQOor", "5yYP5"};
    public static final Map<EnumC8244Jj, EnumC8246Jl> A02;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{104, 74, 69, Ascii.f52482FF, 95, Ascii.f52493VT, 72, 89, 78, 74, 95, 78, Ascii.f52493VT, 106, 79, 120, 66, 81, 78, Ascii.f52493VT, 94, 88, 66, 69, 76, Ascii.f52493VT, 95, 67, 66, 88, Ascii.f52493VT, 92, 66, 79, 95, 67, Ascii.f52493VT, 74, 69, 79, Ascii.f52493VT, 67, 78, 66, 76, 67, 95, 5, 50, 9, Ascii.f52482FF, 9, 8, Ascii.DLE, 9, 71, 38, 3, 52, Ascii.f52490SO, Ascii.f52484GS, 2, 71, 19, Ascii.f52488RS, Ascii.ETB, 2, 73};
    }

    static {
        A07();
        A02 = new HashMap();
        A02.put(EnumC8244Jj.A09, EnumC8246Jl.A0D);
        A02.put(EnumC8244Jj.A07, EnumC8246Jl.A0F);
        A02.put(EnumC8244Jj.A06, EnumC8246Jl.A0E);
    }

    public static AdSize A00(EnumC8244Jj enumC8244Jj) {
        return AdSize.fromWidthAndHeight(enumC8244Jj.A04(), enumC8244Jj.A03());
    }

    public static AdSize A01(EnumC8246Jl enumC8246Jl) {
        for (Map.Entry<EnumC8244Jj, EnumC8246Jl> entry : A02.entrySet()) {
            if (entry.getValue() == enumC8246Jl) {
                EnumC8244Jj key = entry.getKey();
                if (A01[3].charAt(31) == 'z') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[5] = "vUJqh";
                strArr[7] = "m1G2X";
                return A00(key);
            }
        }
        return AdSize.BANNER_320_50;
    }

    public static EnumC8244Jj A02(int i3) {
        switch (i3) {
            case 4:
                return EnumC8244Jj.A05;
            case 5:
                return EnumC8244Jj.A06;
            case 6:
                return EnumC8244Jj.A07;
            case 7:
                return EnumC8244Jj.A09;
            case 100:
                return EnumC8244Jj.A08;
            default:
                throw new IllegalArgumentException(A06(48, 20, 117));
        }
    }

    public static EnumC8244Jj A03(int i3, int i4) {
        if (EnumC8244Jj.A08.A03() == i4 && EnumC8244Jj.A08.A04() == i3) {
            return EnumC8244Jj.A08;
        }
        if (EnumC8244Jj.A05.A03() == i4) {
            int iA04 = EnumC8244Jj.A05.A04();
            String[] strArr = A01;
            if (strArr[5].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A01[3] = "mZi1y4qoTe3Eq90wST2K5ufjmqQARasa";
            if (iA04 == i3) {
                return EnumC8244Jj.A05;
            }
        }
        if (EnumC8244Jj.A06.A03() == i4 && EnumC8244Jj.A06.A04() == i3) {
            return EnumC8244Jj.A06;
        }
        if (EnumC8244Jj.A07.A03() == i4 && EnumC8244Jj.A07.A04() == i3) {
            return EnumC8244Jj.A07;
        }
        if (EnumC8244Jj.A09.A03() == i4) {
            EnumC8244Jj enumC8244Jj = EnumC8244Jj.A09;
            String[] strArr2 = A01;
            if (strArr2[6].length() == strArr2[0].length()) {
                throw new RuntimeException();
            }
            A01[3] = "Hv8n5Vk5MDnKIrkb6r8Yx0AFcMxyPOg2";
            if (enumC8244Jj.A04() == i3) {
                return EnumC8244Jj.A09;
            }
        }
        throw new IllegalArgumentException(A06(0, 48, 57));
    }

    public static EnumC8244Jj A04(AdSize adSize) {
        return A03(adSize.getWidth(), adSize.getHeight());
    }

    public static EnumC8246Jl A05(EnumC8244Jj enumC8244Jj) {
        EnumC8246Jl adTemplate = A02.get(enumC8244Jj);
        if (adTemplate == null) {
            return EnumC8246Jl.A0G;
        }
        return adTemplate;
    }
}
