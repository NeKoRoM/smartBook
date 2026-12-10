package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7843Cp {
    public static byte[] A0B;
    public static String[] A0C = {"M4x7QQAOQI6QpLL27N40r77s8H3llNt7", "VbZ8gbE", "3mu4QP6lx6JwSRsSGHM9", "iNtvqmskXB4EiLFcreKpIjIsuOWl8BZN", "UGy7XP0WguBLL8fH3nmB9M42lC44", "4IqsIePyereERaJF3xBx8LZ4CJfzZOfk", "eqBm2QP", "urYUV7oulzGfvchXsojW"};
    public static final int A0D;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public final int[] A09 = new int[255];
    public final C8145I4 A0A = new C8145I4(255);

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0B = new byte[]{Ascii.CAN, 48, 48, 4, Ascii.f52493VT, Ascii.SYN, Ascii.f52488RS, Ascii.f52493VT, Ascii.f52480CR, Ascii.SUB, Ascii.f52493VT, 10, 78, 33, 9, 9, 61, 78, Ascii.f52480CR, Ascii.f52489SI, Ascii.f52488RS, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52493VT, 78, Ascii.f52488RS, Ascii.f52489SI, Ascii.SUB, Ascii.SUB, Ascii.f52493VT, Ascii.f52483FS, 0, 78, Ascii.f52489SI, Ascii.SUB, 78, Ascii.f52482FF, Ascii.f52493VT, 9, 7, 0, 78, 1, 8, 78, Ascii.f52488RS, Ascii.f52489SI, 9, Ascii.f52493VT, 44, 55, 42, 44, 41, 41, 54, 43, 45, 60, 61, 121, 59, 48, 45, 121, 42, 45, 43, 60, 56, 52, 121, 43, 60, 47, 48, 42, 48, 54, 55};
    }

    static {
        A01();
        A0D = AbstractC8161IK.A08(A00(0, 4, 8));
    }

    public final void A02() {
        this.A03 = 0;
        this.A04 = 0;
        this.A05 = 0L;
        this.A08 = 0L;
        this.A07 = 0L;
        this.A06 = 0L;
        this.A02 = 0;
        this.A01 = 0;
        this.A00 = 0;
    }

    public final boolean A03(InterfaceC7790By interfaceC7790By, boolean z2) throws InterruptedException, IOException {
        this.A0A.A0V();
        A02();
        boolean hasEnoughBytes = interfaceC7790By.A7g() == -1 || interfaceC7790By.A7g() - interfaceC7790By.A81() >= 27;
        if (hasEnoughBytes) {
            boolean hasEnoughBytes2 = interfaceC7790By.AEP(this.A0A.A00, 0, 27, true);
            if (hasEnoughBytes2) {
                if (this.A0A.A0M() != A0D) {
                    if (z2) {
                        return false;
                    }
                    throw new C7670A0(A00(4, 46, 49));
                }
                this.A03 = this.A0A.A0E();
                if (A0C[4].length() == 23) {
                    throw new RuntimeException();
                }
                String[] strArr = A0C;
                strArr[2] = "QaTpKwTFDbpFrUb1B9Gy";
                strArr[7] = "wbjClO29YNoAV26336Re";
                if (this.A03 != 0) {
                    if (z2) {
                        return false;
                    }
                    throw new C7670A0(A00(50, 31, 6));
                }
                this.A04 = this.A0A.A0E();
                this.A05 = this.A0A.A0J();
                this.A08 = this.A0A.A0K();
                this.A07 = this.A0A.A0K();
                this.A06 = this.A0A.A0K();
                this.A02 = this.A0A.A0E();
                this.A01 = this.A02 + 27;
                this.A0A.A0V();
                interfaceC7790By.AEO(this.A0A.A00, 0, this.A02);
                for (int i3 = 0; i3 < this.A02; i3++) {
                    this.A09[i3] = this.A0A.A0E();
                    int i4 = this.A00;
                    this.A00 = i4 + this.A09[i3];
                }
                return true;
            }
        }
        if (z2) {
            return false;
        }
        throw new EOFException();
    }
}
