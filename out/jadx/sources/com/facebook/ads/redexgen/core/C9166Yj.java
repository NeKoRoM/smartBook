package com.facebook.ads.redexgen.core;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9166Yj implements InterfaceC7789Bx {
    public static byte[] A0F;
    public static String[] A0G = {"zt1pBITgxzsmHMUWvaAytB5oIAm5U4mW", "7u7ZtLLpgpZX2JaKu3RBSVq4wIGxJUML", "IvG2IiuARv1bNydH7ZsGtUjBB55Zn0nQ", "kdo0JSRc9pvnigPvue4Xab18IyA3oBmw", "se0649YBVELxvg2u8qjfRL4a8hOqLiYD", "LLzBmDnTsaXnYpxdfV28zI1qxXqBoOSY", "SE3z471WcNKVQWc5YUCjUdJ92skp7xN1", "sOf0Ss8IsRLfs7RvuxpnH3345ckjOUQ1"};
    public static final InterfaceC7792C0 A0H;
    public static final int A0I;
    public int A00;
    public int A02;
    public int A03;
    public long A05;
    public InterfaceC7791Bz A06;
    public C9168Yl A07;
    public C9163Yg A08;
    public boolean A09;
    public final C8145I4 A0C = new C8145I4(4);
    public final C8145I4 A0B = new C8145I4(9);
    public final C8145I4 A0E = new C8145I4(11);
    public final C8145I4 A0D = new C8145I4();
    public final C9165Yi A0A = new C9165Yi();
    public int A01 = 1;
    public long A04 = C16907C.TIME_UNSET;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0F = new byte[]{53, Utf8.REPLACEMENT_BYTE, 37};
    }

    static {
        A03();
        A0H = new C9167Yk();
        A0I = AbstractC8161IK.A08(A01(0, 3, 2));
    }

    private C8145I4 A00(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (this.A02 > this.A0D.A05()) {
            this.A0D.A0b(new byte[Math.max(this.A0D.A05() * 2, this.A02)], 0);
        } else {
            this.A0D.A0Y(0);
        }
        this.A0D.A0X(this.A02);
        interfaceC7790By.readFully(this.A0D.A00, 0, this.A02);
        return this.A0D;
    }

    private void A02() {
        if (!this.A09) {
            this.A06.AG8(new C9171Yo(C16907C.TIME_UNSET));
            this.A09 = true;
        }
        if (this.A04 != C16907C.TIME_UNSET) {
            return;
        }
        this.A04 = this.A0A.A0D() == C16907C.TIME_UNSET ? -this.A05 : 0L;
    }

    private void A04(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        interfaceC7790By.AGq(this.A00);
        this.A00 = 0;
        this.A01 = 3;
    }

    private boolean A05(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (!interfaceC7790By.AEp(this.A0B.A00, 0, 9, true)) {
            return false;
        }
        this.A0B.A0Y(0);
        this.A0B.A0Z(4);
        int iA0E = this.A0B.A0E();
        int flags = iA0E & 4;
        boolean hasVideo = flags != 0;
        int flags2 = iA0E & 1;
        boolean z2 = flags2 != 0;
        if (hasVideo && this.A07 == null) {
            this.A07 = new C9168Yl(this.A06.AHA(8, 1));
        }
        if (z2 && this.A08 == null) {
            this.A08 = new C9163Yg(this.A06.AHA(9, 2));
        }
        this.A06.A5u();
        int flags3 = this.A0B.A08();
        this.A00 = (flags3 - 9) + 4;
        this.A01 = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    private boolean A06(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        boolean z2 = true;
        if (this.A03 == 8 && this.A07 != null) {
            A02();
            this.A07.A00(A00(interfaceC7790By), this.A04 + this.A05);
        } else if (this.A03 == 9 && this.A08 != null) {
            A02();
            this.A08.A00(A00(interfaceC7790By), this.A04 + this.A05);
        } else if (this.A03 == 18) {
            boolean wasConsumed = this.A09;
            if (!wasConsumed) {
                C9165Yi c9165Yi = this.A0A;
                C8145I4 c8145i4A00 = A00(interfaceC7790By);
                long j3 = this.A05;
                if (A0G[5].charAt(21) == 'w') {
                    throw new RuntimeException();
                }
                String[] strArr = A0G;
                strArr[7] = "mj80KOMEu16tqWUXBnNHxeaKVPo5oU6C";
                strArr[1] = "zxPOngcXIHhvnVp4vPZDAIcXSgjgtU2G";
                c9165Yi.A00(c8145i4A00, j3);
                long jA0D = this.A0A.A0D();
                if (jA0D != C16907C.TIME_UNSET) {
                    this.A06.AG8(new C9171Yo(jA0D));
                    this.A09 = true;
                }
            } else {
                interfaceC7790By.AGq(this.A02);
                z2 = false;
            }
        } else {
            interfaceC7790By.AGq(this.A02);
            z2 = false;
        }
        String[] strArr2 = A0G;
        if (strArr2[3].charAt(30) != strArr2[0].charAt(30)) {
            throw new RuntimeException();
        }
        A0G[5] = "NAWWjYKyn9shN6r2ddcZ6FkIefXbre7e";
        this.A00 = 4;
        this.A01 = 2;
        return z2;
    }

    private boolean A07(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (!interfaceC7790By.AEp(this.A0E.A00, 0, 11, true)) {
            return false;
        }
        this.A0E.A0Y(0);
        this.A03 = this.A0E.A0E();
        this.A02 = this.A0E.A0G();
        this.A05 = this.A0E.A0G();
        this.A05 = (((long) (this.A0E.A0E() << 24)) | this.A05) * 1000;
        this.A0E.A0Z(3);
        this.A01 = 4;
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A06 = interfaceC7791Bz;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        while (true) {
            switch (this.A01) {
                case 1:
                    boolean zA05 = A05(interfaceC7790By);
                    if (A0G[2].charAt(16) != '7') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0G;
                    strArr[3] = "lzNTxUwdPYSEX7KxXdfoU9Jel9TdPRmy";
                    strArr[0] = "dwxFKqzmLOpJEVaesL1sqXFx2quAiAmV";
                    if (!zA05) {
                        return -1;
                    }
                    break;
                case 2:
                    A04(interfaceC7790By);
                    break;
                case 3:
                    if (!A07(interfaceC7790By)) {
                        return -1;
                    }
                    break;
                    break;
                case 4:
                    if (A06(interfaceC7790By)) {
                        return 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A01 = 1;
        this.A04 = C16907C.TIME_UNSET;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        interfaceC7790By.AEO(this.A0C.A00, 0, 3);
        this.A0C.A0Y(0);
        if (this.A0C.A0G() != A0I) {
            return false;
        }
        interfaceC7790By.AEO(this.A0C.A00, 0, 2);
        this.A0C.A0Y(0);
        if ((this.A0C.A0I() & IronSourceConstants.INTERSTITIAL_DAILY_CAPPED) != 0) {
            return false;
        }
        interfaceC7790By.AEO(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int iA08 = this.A0C.A08();
        interfaceC7790By.AFq();
        if (A0G[2].charAt(16) != '7') {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[3] = "jHm5wQ2h5CdJRaHq01DeTIzeP75tyemy";
        strArr[0] = "1pZwakHop6oqeKEv01FiWhbI6ptDvumC";
        interfaceC7790By.A3s(iA08);
        interfaceC7790By.AEO(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int dataOffset = this.A0C.A08();
        return dataOffset == 0;
    }
}
