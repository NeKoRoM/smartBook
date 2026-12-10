package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8163IM {
    public static byte[] A05;
    public static String[] A06 = {"CKr41w14t1O2cryEh3ikvT7i7pEP9", "bEGBJQHGeZKUb4WdZIGxqLwvmRBgZ", "WJDScLHbi8oxsdfQony1oDJlSLfJGxpw", "pOlO7zhgFKlhBGXLhLjwOcF", "rLNLh63NT4PjFgFvGilm0aaXO1", "ZBDxHqybdlnYnJoT5A", "oQHJZTGiGZIE4PPH2KMpxcomJFI3fhl6", "Q2Q9yYe5Vhv4fwSqVMC8JpXgrnkYYd7U"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final List<byte[]> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C8163IM A00(C8145I4 c8145i4) throws C7670A0 {
        try {
            c8145i4.A0Z(4);
            int iA0E = (c8145i4.A0E() & 3) + 1;
            if (iA0E == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iA0E2 = c8145i4.A0E() & 31;
            for (int i3 = 0; i3 < iA0E2; i3++) {
                arrayList.add(A03(c8145i4));
            }
            int iA0E3 = c8145i4.A0E();
            for (int i4 = 0; i4 < iA0E3; i4++) {
                arrayList.add(A03(c8145i4));
            }
            int i5 = -1;
            int i6 = -1;
            float f3 = 1.0f;
            if (iA0E2 > 0) {
                C8140Hz c8140HzA06 = AbstractC8141I0.A06((byte[]) arrayList.get(0), iA0E, ((byte[]) arrayList.get(0)).length);
                i5 = c8140HzA06.A06;
                i6 = c8140HzA06.A02;
                f3 = c8140HzA06.A00;
                String[] strArr = A06;
                if (strArr[0].length() != strArr[1].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A06;
                strArr2[0] = "iF8GnQ9Q0rYocX5fL90VsceL3jxlg";
                strArr2[1] = "Hokd8PUOGTr7ZNbLj7TXmfqAgif2w";
            }
            return new C8163IM(arrayList, iA0E, i5, i6, f3);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw new C7670A0(A01(0, 24, 113), e3);
        }
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{36, 19, 19, Ascii.f52490SO, 19, 65, 17, 0, 19, Ascii.DC2, 8, Ascii.f52489SI, 6, 65, 32, 55, 34, 65, 2, Ascii.f52490SO, Ascii.f52489SI, 7, 8, 6};
    }

    static {
        A02();
    }

    public C8163IM(List<byte[]> initializationData, int i3, int i4, int i5, float f3) {
        this.A04 = initializationData;
        this.A02 = i3;
        this.A03 = i4;
        this.A01 = i5;
        this.A00 = f3;
    }

    public static byte[] A03(C8145I4 c8145i4) {
        int iA0I = c8145i4.A0I();
        int offset = c8145i4.A06();
        c8145i4.A0Z(iA0I);
        return AbstractC8124Hj.A08(c8145i4.A00, offset, iA0I);
    }
}
