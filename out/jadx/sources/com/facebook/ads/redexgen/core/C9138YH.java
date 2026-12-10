package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9138YH extends AbstractC7847Ct {
    public static byte[] A05;
    public static String[] A06 = {"CfiERA", "aqzXLhx7II0vO15jWMUzXt7FO8HYio", "dQDUGs", "rXJ7u9pv7eoczgkakx2iUXR9KJyxjBER", "IxZhnB", "GbKHkLTg9xu9ykL3hBwLplXSwxhS4HIM", "Fj9fDEC3pUeWSTLe", "BpYov1BGFgNJjphL"};
    public int A00;
    public C7849Cv A01;
    public C7851Cx A02;
    public C7853Cz A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C7849Cv A02(C8145I4 c8145i4) throws IOException {
        if (this.A03 == null) {
            this.A03 = AbstractC7854D0.A04(c8145i4);
            return null;
        }
        if (this.A02 == null) {
            this.A02 = AbstractC7854D0.A03(c8145i4);
            return null;
        }
        byte[] bArr = new byte[c8145i4.A07()];
        System.arraycopy(c8145i4.A00, 0, bArr, 0, c8145i4.A07());
        C7852Cy[] c7852CyArrA0C = AbstractC7854D0.A0C(c8145i4, this.A03.A05);
        return new C7849Cv(this.A03, this.A02, bArr, c7852CyArrA0C, AbstractC7854D0.A00(c7852CyArrA0C.length - 1));
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{117, 97, 112, 125, 123, 59, 98, 123, 102, 118, 125, 103};
    }

    static {
        A04();
    }

    public static int A00(byte b3, int i3, int i4) {
        return (b3 >> i4) & (255 >>> (8 - i3));
    }

    public static int A01(byte b3, C7849Cv c7849Cv) {
        if (!c7849Cv.A04[A00(b3, c7849Cv.A00, 1)].A03) {
            C7853Cz c7853Cz = c7849Cv.A02;
            String[] strArr = A06;
            String str = strArr[4];
            String str2 = strArr[2];
            int length = str.length();
            int modeNumber = str2.length();
            if (length != modeNumber) {
                throw new RuntimeException();
            }
            A06[6] = "By5V";
            int modeNumber2 = c7853Cz.A03;
            return modeNumber2;
        }
        int modeNumber3 = c7849Cv.A02.A04;
        return modeNumber3;
    }

    public static void A05(C8145I4 c8145i4, long j3) {
        c8145i4.A0X(c8145i4.A07() + 4);
        c8145i4.A00[c8145i4.A07() - 4] = (byte) (j3 & 255);
        c8145i4.A00[c8145i4.A07() - 3] = (byte) ((j3 >>> 8) & 255);
        c8145i4.A00[c8145i4.A07() - 2] = (byte) ((j3 >>> 16) & 255);
        c8145i4.A00[c8145i4.A07() - 1] = (byte) (255 & (j3 >>> 24));
    }

    public static boolean A06(C8145I4 c8145i4) {
        try {
            return AbstractC7854D0.A0A(1, c8145i4, true);
        } catch (C7670A0 unused) {
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final long A07(C8145I4 c8145i4) {
        int i3 = 0;
        if ((c8145i4.A00[0] & 1) == 1) {
            return -1L;
        }
        byte[] bArr = c8145i4.A00;
        if (A06[6].length() == 5) {
            throw new RuntimeException();
        }
        A06[7] = "dvcdmR";
        int samplesInPacket = A01(bArr[0], this.A01);
        if (this.A04) {
            int packetBlockSize = this.A00;
            i3 = (packetBlockSize + samplesInPacket) / 4;
        }
        A05(c8145i4, i3);
        this.A04 = true;
        this.A00 = samplesInPacket;
        return i3;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final void A08(long j3) {
        super.A08(j3);
        this.A04 = j3 != 0;
        this.A00 = this.A03 != null ? this.A03.A03 : 0;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final void A09(boolean z2) {
        super.A09(z2);
        if (z2) {
            this.A01 = null;
            this.A03 = null;
            this.A02 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7847Ct
    public final boolean A0A(C8145I4 c8145i4, long j3, C7846Cs c7846Cs) throws InterruptedException, IOException {
        if (this.A01 == null) {
            this.A01 = A02(c8145i4);
            if (this.A01 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.A01.A02.A09);
            arrayList.add(this.A01.A03);
            c7846Cs.A00 = Format.A07(null, A03(0, 12, 66), null, this.A01.A02.A02, -1, this.A01.A02.A05, (int) this.A01.A02.A06, arrayList, null, 0, null);
            return true;
        }
        return false;
    }
}
