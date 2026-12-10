package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9162Yf implements InterfaceC7807CF {
    public static byte[] A07;
    public static String[] A08 = {"B", "", "BrvSCWdfcuCaq5cVU07ZhXt", "qubJP7lsNWbo", "NFdit9VNslJwWcMc3jsN0gE8Kfr4ZGkz", "XUMceIPS5Pe", "7dzq6MzNvuPcuITQcDTRqTS6G3kR4", "NdQzj"};
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC7809CH A03;
    public final byte[] A06 = new byte[8];
    public final ArrayDeque<C7806CE> A05 = new ArrayDeque<>();
    public final C7814CM A04 = new C7814CM();

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ InterfaceC13347c3.d.b.f99519j);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A07 = new byte[]{Ascii.SUB, 61, 37, 50, Utf8.REPLACEMENT_BYTE, 58, 55, 115, 54, Utf8.REPLACEMENT_BYTE, 54, 62, 54, 61, 39, 115, 39, 42, 35, 54, 115, 87, 112, 104, Ascii.DEL, 114, 119, 122, 62, 120, 114, 113, Ascii.DEL, 106, 62, 109, 119, 100, 123, 36, 62, 79, 104, 112, 103, 106, 111, 98, 38, 111, 104, 114, 99, 97, 99, 116, 38, 117, 111, 124, 99, 60, 38, 74, 109, 107, 112, 119, 126, 57, 124, 117, 124, 116, 124, 119, 109, 57, 106, 112, 99, 124, 35, 57};
    }

    static {
        A05();
    }

    private double A00(InterfaceC7790By interfaceC7790By, int i3) throws InterruptedException, IOException {
        long jA02 = A02(interfaceC7790By, i3);
        if (i3 == 4) {
            return Float.intBitsToFloat((int) jA02);
        }
        return Double.longBitsToDouble(jA02);
    }

    private long A01(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        interfaceC7790By.AFq();
        while (true) {
            interfaceC7790By.AEO(this.A06, 0, 4);
            int iA00 = C7814CM.A00(this.A06[0]);
            if (iA00 != -1 && iA00 <= 4) {
                int iA01 = (int) C7814CM.A01(this.A06, iA00, false);
                if (this.A03.A9V(iA01)) {
                    interfaceC7790By.AGq(iA00);
                    return iA01;
                }
            }
            interfaceC7790By.AGq(1);
        }
    }

    private long A02(InterfaceC7790By interfaceC7790By, int i3) throws InterruptedException, IOException {
        interfaceC7790By.readFully(this.A06, 0, i3);
        long j3 = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            long value = this.A06[i4] & 255;
            j3 = (j3 << 8) | value;
        }
        return j3;
    }

    private String A04(InterfaceC7790By interfaceC7790By, int i3) throws InterruptedException, IOException {
        if (i3 == 0) {
            return A03(0, 0, 30);
        }
        byte[] bArr = new byte[i3];
        interfaceC7790By.readFully(bArr, 0, i3);
        while (i3 > 0 && bArr[i3 - 1] == 0) {
            i3--;
        }
        return new String(bArr, 0, i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7807CF
    public final void A9E(InterfaceC7809CH interfaceC7809CH) {
        this.A03 = interfaceC7809CH;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7807CF
    public final boolean AEm(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        AbstractC8120Hf.A04(this.A03 != null);
        while (true) {
            if (!this.A05.isEmpty() && interfaceC7790By.A86() >= this.A05.peek().A01) {
                this.A03.A5t(this.A05.pop().A00);
                return true;
            }
            if (this.A01 == 0) {
                long jA05 = this.A04.A05(interfaceC7790By, true, false, 4);
                if (jA05 == -2) {
                    jA05 = A01(interfaceC7790By);
                }
                if (jA05 == -1) {
                    return false;
                }
                this.A00 = (int) jA05;
                this.A01 = 1;
            }
            if (this.A01 == 1) {
                this.A02 = this.A04.A05(interfaceC7790By, false, true, 8);
                this.A01 = 2;
            }
            int iA7G = this.A03.A7G(this.A00);
            switch (iA7G) {
                case 0:
                    int type = (int) this.A02;
                    interfaceC7790By.AGq(type);
                    this.A01 = 0;
                    break;
                case 1:
                    long jA86 = interfaceC7790By.A86();
                    this.A05.push(new C7806CE(this.A00, jA86 + this.A02));
                    this.A03.AGv(this.A00, jA86, this.A02);
                    this.A01 = 0;
                    return true;
                case 2:
                    if (this.A02 <= 8) {
                        this.A03.A9I(this.A00, A02(interfaceC7790By, (int) this.A02));
                        this.A01 = 0;
                        return true;
                    }
                    throw new C7670A0(A03(41, 22, 118) + this.A02);
                case 3:
                    if (this.A02 <= 2147483647L) {
                        this.A03.AH4(this.A00, A04(interfaceC7790By, (int) this.A02));
                        String[] strArr = A08;
                        if (strArr[1].length() != strArr[6].length()) {
                            A08[5] = "v9OYcHmszrYMWEDCAU9Hgpqe";
                            this.A01 = 0;
                            return true;
                        }
                    } else {
                        throw new C7670A0(A03(63, 21, 105) + this.A02);
                    }
                case 4:
                    this.A03.A4O(this.A00, (int) this.A02, interfaceC7790By);
                    this.A01 = 0;
                    return true;
                case 5:
                    long j3 = this.A02;
                    String[] strArr2 = A08;
                    if (strArr2[0].length() != strArr2[7].length()) {
                        A08[5] = "vAyuGOD2hEh31pcAQ6Q6YJ2Y";
                        if (j3 == 4 || this.A02 == 8) {
                            InterfaceC7809CH interfaceC7809CH = this.A03;
                            int i3 = this.A00;
                            int i4 = (int) this.A02;
                            String[] strArr3 = A08;
                            if (strArr3[0].length() != strArr3[7].length()) {
                                String[] strArr4 = A08;
                                strArr4[1] = "";
                                strArr4[6] = "C2oGTReXvdUdZ5Jz61Ig1r0mq6v7c";
                                interfaceC7809CH.A65(i3, A00(interfaceC7790By, i4));
                                this.A01 = 0;
                                return true;
                            }
                            interfaceC7809CH.A65(i3, A00(interfaceC7790By, i4));
                            this.A01 = 0;
                            return true;
                        }
                        throw new C7670A0(A03(21, 20, InterfaceC13347c3.d.b.f99517h) + this.A02);
                    }
                    break;
                default:
                    throw new C7670A0(A03(0, 21, 35) + iA7G);
            }
            throw new RuntimeException();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7807CF
    public final void reset() {
        this.A01 = 0;
        this.A05.clear();
        this.A04.A06();
    }
}
