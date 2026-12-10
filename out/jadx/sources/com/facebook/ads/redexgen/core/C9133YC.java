package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9133YC implements InterfaceC7789Bx {
    public static byte[] A04;
    public static String[] A05 = {"N3GpeYjJMdKFRv0SshHJKYsMOuO8p0tA", "wiC15XfKNpxiBv337rdfaN7iMk56huNL", "A3rsL6GYIxDIsUnc56leVSLnuuwWJE", "ZqwBdGbE4SmgDsULJVLTHbFOP2ezpJEQ", "xoPpoqfJCAQQdXeq5BVdnLmzIY6pHKhI", "B8ZA", "v1zw", "7spihzsXhr8LXNxcY6XClUbYBtHjjuHe"};
    public static final InterfaceC7792C0 A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final C9132YB A02;
    public final C8145I4 A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = bArrCopyOfRange[i6];
            if (A05[2].length() != 30) {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[3] = "3ZPkzOiGV9NVnE4h3utFZ5OzDgmotOaN";
            strArr[1] = "eEVTlcljeWNjgsJMtw5K8hnVppEY0YPV";
            bArrCopyOfRange[i6] = (byte) ((b3 ^ i5) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{79, 66, 53};
    }

    static {
        A01();
        A06 = new C9134YD();
        A07 = AbstractC8161IK.A08(A00(0, 3, 93));
    }

    public C9133YC() {
        this(0L);
    }

    public C9133YC(long j3) {
        this.A01 = j3;
        this.A02 = new C9132YB(true);
        this.A03 = new C8145I4(200);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A02.A5B(interfaceC7791Bz, new C7871DH(0, 1));
        interfaceC7791Bz.A5u();
        interfaceC7791Bz.AG8(new C9171Yo(C16907C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        int i3 = interfaceC7790By.read(this.A03.A00, 0, 200);
        if (i3 == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(i3);
        if (!this.A00) {
            C9132YB c9132yb = this.A02;
            long j3 = this.A01;
            String[] strArr = A05;
            String str = strArr[3];
            String str2 = strArr[1];
            int iCharAt = str.charAt(14);
            int bytesRead = str2.charAt(14);
            if (iCharAt == bytesRead) {
                throw new RuntimeException();
            }
            A05[6] = "35by";
            c9132yb.AEM(j3, true);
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
        C8144I3 c8144i3 = new C8144I3(c8145i4.A00);
        int startPosition = 0;
        while (true) {
            interfaceC7790By.AEO(c8145i4.A00, 0, 10);
            c8145i4.A0Y(0);
            if (c8145i4.A0G() != A07) {
                break;
            }
            c8145i4.A0Z(3);
            int iA0D = c8145i4.A0D();
            startPosition += iA0D + 10;
            interfaceC7790By.A3s(iA0D);
        }
        interfaceC7790By.AFq();
        interfaceC7790By.A3s(startPosition);
        int syncBytes = startPosition;
        int validFramesCount = 0;
        int i3 = 0;
        while (true) {
            interfaceC7790By.AEO(c8145i4.A00, 0, 2);
            c8145i4.A0Y(0);
            int headerPosition = 65526 & c8145i4.A0I();
            if (headerPosition != 65520) {
                i3 = 0;
                validFramesCount = 0;
                interfaceC7790By.AFq();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                interfaceC7790By.A3s(syncBytes);
            } else {
                i3++;
                if (i3 >= 4 && validFramesCount > 188) {
                    return true;
                }
                interfaceC7790By.AEO(c8145i4.A00, 0, 4);
                c8144i3.A07(14);
                int headerPosition3 = c8144i3.A04(13);
                if (headerPosition3 <= 6) {
                    return false;
                }
                interfaceC7790By.A3s(headerPosition3 - 6);
                validFramesCount += headerPosition3;
            }
        }
    }
}
