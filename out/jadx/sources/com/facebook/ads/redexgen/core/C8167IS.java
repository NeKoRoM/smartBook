package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8167IS {
    public static byte[] A02;
    public final int A00;
    public final List<byte[]> A01;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 112);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{44, 89, 89, 86, 89, 7, 87, 72, 89, 90, 80, 85, 78, 7, 47, 44, 61, 42, 7, 74, 86, 85, 77, 80, 78};
    }

    public C8167IS(List<byte[]> initializationData, int i3) {
        this.A01 = initializationData;
        this.A00 = i3;
    }

    public static C8167IS A00(C8145I4 c8145i4) throws C7670A0 {
        try {
            c8145i4.A0Z(21);
            int iA0E = c8145i4.A0E() & 3;
            int iA0E2 = c8145i4.A0E();
            int i3 = 0;
            int iA06 = c8145i4.A06();
            for (int i4 = 0; i4 < iA0E2; i4++) {
                c8145i4.A0Z(1);
                int csdStartPosition = c8145i4.A0I();
                for (int csdLength = 0; csdLength < csdStartPosition; csdLength++) {
                    int numberOfArrays = c8145i4.A0I();
                    int lengthSizeMinusOne = numberOfArrays + 4;
                    i3 += lengthSizeMinusOne;
                    c8145i4.A0Z(numberOfArrays);
                }
            }
            c8145i4.A0Y(iA06);
            byte[] bArr = new byte[i3];
            int bufferPosition = 0;
            for (int i5 = 0; i5 < iA0E2; i5++) {
                c8145i4.A0Z(1);
                int iA0I = c8145i4.A0I();
                for (int csdStartPosition2 = 0; csdStartPosition2 < iA0I; csdStartPosition2++) {
                    int csdLength2 = c8145i4.A0I();
                    byte[] bArr2 = AbstractC8141I0.A03;
                    int numberOfArrays2 = AbstractC8141I0.A03.length;
                    System.arraycopy(bArr2, 0, bArr, bufferPosition, numberOfArrays2);
                    int lengthSizeMinusOne2 = AbstractC8141I0.A03.length;
                    int bufferPosition2 = bufferPosition + lengthSizeMinusOne2;
                    byte[] bArr3 = c8145i4.A00;
                    int lengthSizeMinusOne3 = c8145i4.A06();
                    System.arraycopy(bArr3, lengthSizeMinusOne3, bArr, bufferPosition2, csdLength2);
                    bufferPosition = bufferPosition2 + csdLength2;
                    c8145i4.A0Z(csdLength2);
                }
            }
            int numberOfArrays3 = iA0E + 1;
            return new C8167IS(i3 == 0 ? null : Collections.singletonList(bArr), numberOfArrays3);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw new C7670A0(A01(0, 25, 119), e3);
        }
    }
}
