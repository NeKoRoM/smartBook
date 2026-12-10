package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9136YF implements InterfaceC7789Bx {
    public static byte[] A04;
    public static String[] A05 = {"AiK3pMNNShJak6s4MDLMsY9qimC26KFX", "M3v5gYKO4WFk3hn1", "2bb5Udvw00t6fegOsnQl4tXMAy7GQwkC", "3", "dcu35K4BbIgCoJa", "BMLQYda91yK3g7bccAaGNV4e5Wl83Iq9", "nA", "RGGuL4yAG6ucZ0xM2RL0jO8aPQRkkz4r"};
    public static final InterfaceC7792C0 A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final C9135YE A02;
    public final C8145I4 A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-99, -104, -121};
        if (A05[5].charAt(3) == 'n') {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[7] = "7bqpxfmR5XZPxNNPiA9CZDDyjHiTp2U9";
        strArr[2] = "KfpMkYA6TjN2MknexbVN3Qli6xlYiONa";
        A04 = bArr;
    }

    static {
        A01();
        A06 = new C9137YG();
        A07 = AbstractC8161IK.A08(A00(0, 3, 5));
    }

    public C9136YF() {
        this(0L);
    }

    public C9136YF(long j3) {
        this.A01 = j3;
        this.A02 = new C9135YE();
        this.A03 = new C8145I4(2786);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A02.A5B(interfaceC7791Bz, new C7871DH(0, 1));
        interfaceC7791Bz.A5u();
        interfaceC7791Bz.AG8(new C9171Yo(C16907C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        int i3 = interfaceC7790By.read(this.A03.A00, 0, 2786);
        if (i3 == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(i3);
        if (!this.A00) {
            this.A02.AEM(this.A01, true);
            if (A05[5].charAt(3) == 'n') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[3] = "3";
            strArr[4] = "MtZ9V1bvQ7N7yp1";
            this.A00 = true;
        }
        this.A02.A4n(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A00 = false;
        this.A02.AG6();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        C8145I4 c8145i4 = new C8145I4(10);
        int frameSize = 0;
        while (true) {
            interfaceC7790By.AEO(c8145i4.A00, 0, 10);
            c8145i4.A0Y(0);
            if (c8145i4.A0G() != A07) {
                break;
            }
            c8145i4.A0Z(3);
            int iA0D = c8145i4.A0D();
            frameSize += iA0D + 10;
            interfaceC7790By.A3s(iA0D);
        }
        interfaceC7790By.AFq();
        interfaceC7790By.A3s(frameSize);
        if (A05[1].length() == 16) {
            A05[0] = "tOwruLAkjfEjUTDr1GyBFqGyTAmtcW9W";
            int validFramesCount = frameSize;
            int i3 = 0;
            while (true) {
                interfaceC7790By.AEO(c8145i4.A00, 0, 5);
                c8145i4.A0Y(0);
                int headerPosition = c8145i4.A0I();
                if (headerPosition != 2935) {
                    i3 = 0;
                    int headerPosition2 = A05[1].length();
                    if (headerPosition2 != 16) {
                        throw new RuntimeException();
                    }
                    A05[0] = "KHjFfqD3l504BCehGNYpAbtEvQEoYsdd";
                    interfaceC7790By.AFq();
                    validFramesCount++;
                    int headerPosition3 = validFramesCount - frameSize;
                    if (headerPosition3 >= 8192) {
                        return false;
                    }
                    interfaceC7790By.A3s(validFramesCount);
                } else {
                    i3++;
                    int headerPosition4 = A05[1].length();
                    if (headerPosition4 == 16) {
                        A05[0] = "LsSuBgAQvpKIYN4XhQWhBdLWOoSFJdWu";
                        if (i3 >= 4) {
                            return true;
                        }
                        int headerPosition5 = AbstractC7701AV.A05(c8145i4.A00);
                        if (headerPosition5 == -1) {
                            return false;
                        }
                        int i4 = headerPosition5 - 5;
                        String[] strArr = A05;
                        String str = strArr[7];
                        String str2 = strArr[2];
                        int headerPosition6 = str.charAt(2);
                        if (headerPosition6 != str2.charAt(2)) {
                            A05[5] = "PITbGjnQaqQDwu6bC7Vc8Pqy2Vnu7Nmf";
                            interfaceC7790By.A3s(i4);
                        }
                    }
                }
            }
        }
        throw new RuntimeException();
    }
}
