package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9140YJ extends AbstractC7847Ct {
    public static byte[] A01;
    public static String[] A02 = {"9zUE1kBCLrpctXUh4di4teUCMMnlOwHm", "hxL5RrPmAhc7c6Sqok7geqGtoBQuG54z", "7qxsi95CwX1d32mD6PhTx1jG463xSlTg", "ROqSYZWleG9mDiFvnXHBa66Bw", "byItOkkTBkpZWV9t1cXQ", "rK61A2vaMRzsIHVSYP2n5X", "FfCvZ6O62JH3XUMkSbfnO7", "CFRLGqs9mpPSc58Q2JPSfTLdlWu7MMes"};
    public static final int A03;
    public static final byte[] A04;
    public boolean A00;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-26, 7, Ascii.f52482FF, 10, -16, 4, -13, -8, -2, -66, -2, -1, 4, 2};
    }

    static {
        A02();
        A03 = AbstractC8161IK.A08(A01(0, 4, 83));
        A04 = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
    }

    private long A00(byte[] bArr) {
        int i3;
        int i4;
        int frames = bArr[0] & 255;
        int toc = frames & 3;
        switch (toc) {
            case 0:
                i3 = 1;
                break;
            case 1:
            case 2:
                i3 = 2;
                break;
            default:
                int toc2 = bArr[1];
                i3 = toc2 & 63;
                break;
        }
        int config = frames >> 3;
        int frames2 = config & 3;
        if (config >= 16) {
            i4 = 2500 << frames2;
        } else if (config >= 12) {
            int length = frames2 & 1;
            String[] strArr = A02;
            String str = strArr[6];
            String str2 = strArr[5];
            int frames3 = str.length();
            int toc3 = str2.length();
            if (frames3 != toc3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[6] = "3r7DJYLfzRYqaRlcvCuDWA";
            strArr2[5] = "1ZUf0xo6oEwAlYAqSthqXk";
            i4 = 10000 << length;
        } else if (frames2 == 3) {
            i4 = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        } else {
            i4 = 10000 << frames2;
        }
        return ((long) i3) * ((long) i4);
    }

    private void A03(List<byte[]> initializationData, int i3) {
        initializationData.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((((long) i3) * C16907C.NANOS_PER_SECOND) / 48000).array());
    }

    public static boolean A04(C8145I4 c8145i4) {
        if (c8145i4.A04() < A04.length) {
            return false;
        }
        byte[] bArr = new byte[A04.length];
        byte[] header = A04;
        c8145i4.A0c(bArr, 0, header.length);
        byte[] header2 = A04;
        return Arrays.equals(bArr, header2);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final long A07(C8145I4 c8145i4) {
        return A04(A00(c8145i4.A00));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final void A09(boolean z2) {
        super.A09(z2);
        if (z2) {
            this.A00 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final boolean A0A(C8145I4 c8145i4, long j3, C7846Cs c7846Cs) throws InterruptedException, IOException {
        if (!this.A00) {
            byte[] bArrCopyOf = Arrays.copyOf(c8145i4.A00, c8145i4.A07());
            int i3 = bArrCopyOf[9] & 255;
            int i4 = ((bArrCopyOf[11] & 255) << 8) | (bArrCopyOf[10] & 255);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(bArrCopyOf);
            A03(arrayList, i4);
            A03(arrayList, 3840);
            c7846Cs.A00 = Format.A07(null, A01(4, 10, 75), null, -1, -1, i3, 48000, arrayList, null, 0, null);
            this.A00 = true;
            return true;
        }
        boolean headerPacket = c8145i4.A08() == A03;
        String[] strArr = A02;
        if (strArr[2].charAt(8) == strArr[0].charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[2] = "JHJxUYNn6gdFJmATsQeXbTNgPw95NmiQ";
        strArr2[0] = "1OX1ZlBLBQsnobg1X9ALf0NdaXPdAO6N";
        c8145i4.A0Y(0);
        return headerPacket;
    }
}
