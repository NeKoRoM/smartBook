package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9143YM extends AbstractC7847Ct {
    public static byte[] A02;
    public static String[] A03 = {"P4OcMr", "yzGUgjKhy2TcBuT81YWAaiS5", "V9Tib6IfMi4NOqM1D0u830Y2yBdPdBt7", "OFAtjnGVyOXYsjxgv2tUilfsOLsGPVA2", "mLmiaTwnnACP94", "cQZMgeBNGwnvvvB3OnriOOb2AFb6ME4P", "wxDgqbrpyTXZpGk4hb9UcFKfmJ4Jr8rC", "ZIsPCe9SsRFytxGe4XrO3tcn"};
    public C9144YN A00;
    public C8132Hr A01;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {34, 54, 39, 42, 44, 108, 37, 47, 34, 32};
        String[] strArr = A03;
        if (strArr[2].charAt(3) == strArr[3].charAt(3)) {
            throw new RuntimeException();
        }
        A03[0] = "xoHdp6";
        A02 = bArr;
    }

    static {
        A03();
    }

    private int A00(C8145I4 c8145i4) {
        int value = (c8145i4.A00[2] & 255) >> 4;
        switch (value) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                int blockSizeCode = 576 << (value - 2);
                return blockSizeCode;
            case 6:
            case 7:
                c8145i4.A0Z(4);
                c8145i4.A0O();
                int value2 = value == 6 ? c8145i4.A0E() : c8145i4.A0I();
                c8145i4.A0Y(0);
                int blockSizeCode2 = value2 + 1;
                return blockSizeCode2;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                int blockSizeCode3 = 256 << (value - 8);
                return blockSizeCode3;
            default:
                return -1;
        }
    }

    public static boolean A04(C8145I4 c8145i4) {
        if (c8145i4.A04() >= 5 && c8145i4.A0E() == 127) {
            long jA0M = c8145i4.A0M();
            String[] strArr = A03;
            if (strArr[7].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A03[4] = "cSF3Iph02w2lMO";
            if (jA0M == 1179402563) {
                return true;
            }
        }
        return false;
    }

    public static boolean A05(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final long A07(C8145I4 c8145i4) {
        if (!A05(c8145i4.A00)) {
            return -1L;
        }
        return A00(c8145i4);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final void A09(boolean z2) {
        super.A09(z2);
        if (z2) {
            if (A03[5].charAt(28) != 'M') {
                throw new RuntimeException();
            }
            A03[5] = "Lwh1jCIc51N2CryTcfCaB8rWVU2cMDKL";
            this.A01 = null;
            this.A00 = null;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final boolean A0A(C8145I4 c8145i4, long j3, C7846Cs c7846Cs) throws InterruptedException, IOException {
        byte[] bArr = c8145i4.A00;
        if (this.A01 == null) {
            this.A01 = new C8132Hr(bArr, 17);
            byte[] data = Arrays.copyOfRange(bArr, 9, c8145i4.A07());
            data[4] = -128;
            List listSingletonList = Collections.singletonList(data);
            c7846Cs.A00 = Format.A07(null, A02(0, 10, 37), null, -1, this.A01.A00(), this.A01.A01, this.A01.A06, listSingletonList, null, 0, null);
            return true;
        }
        if ((bArr[0] & Ascii.DEL) == 3) {
            this.A00 = new C9144YN(this);
            this.A00.A01(c8145i4);
            return true;
        }
        if (!A05(bArr)) {
            return true;
        }
        if (this.A00 != null) {
            this.A00.A00(j3);
            c7846Cs.A01 = this.A00;
        }
        return false;
    }
}
