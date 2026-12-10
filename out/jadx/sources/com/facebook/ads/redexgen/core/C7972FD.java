package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7972FD {
    public static String[] A0I = {"eg4X", "Nz0nuhBBXIgKGoX4FaY", "pup", "Qfko2ZJrbd8qm9P7Z", "VNYZn1e9X4HoU78C3Y7Is8XN4Zmjwad1", "gssx", "oXowgT48tsY3I7JxijMLCGdkVoBj4zuG", "nF70W2ZNTzYocw3julTnZ7qnHb7KYrhT"};
    public int A00;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Format A08;
    public int A01 = 1000;
    public int[] A0D = new int[this.A01];
    public long[] A0E = new long[this.A01];
    public long[] A0F = new long[this.A01];
    public int[] A0B = new int[this.A01];
    public int[] A0C = new int[this.A01];
    public C7800C8[] A0H = new C7800C8[this.A01];
    public Format[] A0G = new Format[this.A01];
    public long A06 = Long.MIN_VALUE;
    public long A07 = Long.MIN_VALUE;
    public boolean A09 = true;
    public boolean A0A = true;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09(C76649u c76649u, C9179Yw c9179Yw, boolean z2, boolean z3, Format format, C7971FC c7971fc) {
        if (!A0I()) {
            if (z3) {
                c9179Yw.A02(4);
                return -4;
            }
            if (this.A08 == null || (!z2 && this.A08 == format)) {
                return -3;
            }
            c76649u.A00 = this.A08;
            return -5;
        }
        int iA00 = A00(this.A03);
        if (z2 || this.A0G[iA00] != format) {
            c76649u.A00 = this.A0G[iA00];
            return -5;
        }
        if (c9179Yw.A0B()) {
            return -3;
        }
        c9179Yw.A00 = this.A0F[iA00];
        c9179Yw.A02(this.A0B[iA00]);
        c7971fc.A00 = this.A0C[iA00];
        c7971fc.A01 = this.A0E[iA00];
        c7971fc.A02 = this.A0H[iA00];
        this.A03++;
        return -4;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0G(long j3, int i3, long j4, int i4, C7800C8 c7800c8) {
        if (this.A0A) {
            if ((i3 & 1) == 0) {
                return;
            } else {
                this.A0A = false;
            }
        }
        AbstractC8120Hf.A04(!this.A09);
        A04(j3);
        int iA00 = A00(this.A02);
        this.A0F[iA00] = j3;
        this.A0E[iA00] = j4;
        this.A0C[iA00] = i4;
        this.A0B[iA00] = i3;
        this.A0H[iA00] = c7800c8;
        this.A0G[iA00] = this.A08;
        this.A0D[iA00] = this.A05;
        this.A02++;
        if (this.A02 == this.A01) {
            int i5 = this.A01 + 1000;
            int[] iArr = new int[i5];
            long[] jArr = new long[i5];
            long[] jArr2 = new long[i5];
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            C7800C8[] c7800c8Arr = new C7800C8[i5];
            Format[] formatArr = new Format[i5];
            int i6 = this.A01 - this.A04;
            System.arraycopy(this.A0E, this.A04, jArr, 0, i6);
            System.arraycopy(this.A0F, this.A04, jArr2, 0, i6);
            System.arraycopy(this.A0B, this.A04, iArr2, 0, i6);
            System.arraycopy(this.A0C, this.A04, iArr3, 0, i6);
            System.arraycopy(this.A0H, this.A04, c7800c8Arr, 0, i6);
            System.arraycopy(this.A0G, this.A04, formatArr, 0, i6);
            System.arraycopy(this.A0D, this.A04, iArr, 0, i6);
            int i7 = this.A04;
            System.arraycopy(this.A0E, 0, jArr, i6, i7);
            System.arraycopy(this.A0F, 0, jArr2, i6, i7);
            System.arraycopy(this.A0B, 0, iArr2, i6, i7);
            System.arraycopy(this.A0C, 0, iArr3, i6, i7);
            System.arraycopy(this.A0H, 0, c7800c8Arr, i6, i7);
            System.arraycopy(this.A0G, 0, formatArr, i6, i7);
            System.arraycopy(this.A0D, 0, iArr, i6, i7);
            this.A0E = jArr;
            this.A0F = jArr2;
            this.A0B = iArr2;
            this.A0C = iArr3;
            this.A0H = c7800c8Arr;
            this.A0G = formatArr;
            this.A0D = iArr;
            this.A04 = 0;
            this.A02 = this.A01;
            this.A01 = i5;
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized boolean A0J(long j3) {
        if (this.A02 == 0) {
            return j3 > this.A06;
        }
        if (Math.max(this.A06, A03(this.A03)) >= j3) {
            return false;
        }
        int i3 = this.A02;
        int iA00 = A00(this.A02 - 1);
        while (i3 > this.A03 && this.A0F[iA00] >= j3) {
            i3--;
            iA00--;
            if (iA00 == -1) {
                iA00 = this.A01 - 1;
            }
        }
        A0C(this.A00 + i3);
        return true;
    }

    private int A00(int i3) {
        int i4 = this.A04 + i3;
        int relativeIndex = this.A01;
        if (i4 < relativeIndex) {
            return i4;
        }
        int relativeIndex2 = this.A01;
        return i4 - relativeIndex2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    private int A01(int i3, int i4, long j3, boolean z2) {
        int i5 = -1;
        for (int i6 = 0; i6 < i4; i6++) {
            long j4 = this.A0F[i3];
            int searchIndex = A0I[4].charAt(28);
            if (searchIndex != 119) {
                throw new RuntimeException();
            }
            A0I[7] = "2t88pR0KuusKqROhFGTpPzoT6JtiYocO";
            if (j4 > j3) {
                break;
            }
            if (z2) {
                int sampleCountToTarget = this.A0B[i3];
                if ((sampleCountToTarget & 1) != 0) {
                    i5 = i6;
                }
            } else {
                i5 = i6;
            }
            i3++;
            int sampleCountToTarget2 = this.A01;
            if (i3 == sampleCountToTarget2) {
                i3 = 0;
            }
        }
        return i5;
    }

    private long A02(int i3) {
        this.A06 = Math.max(this.A06, A03(i3));
        this.A02 -= i3;
        this.A00 += i3;
        this.A04 += i3;
        if (this.A04 >= this.A01) {
            this.A04 -= this.A01;
        }
        this.A03 -= i3;
        if (this.A03 < 0) {
            this.A03 = 0;
        }
        if (this.A02 == 0) {
            int relativeLastDiscardIndex = this.A04 == 0 ? this.A01 : this.A04;
            int i4 = relativeLastDiscardIndex - 1;
            long j3 = this.A0E[i4];
            int relativeLastDiscardIndex2 = this.A0C[i4];
            return j3 + ((long) relativeLastDiscardIndex2);
        }
        return this.A0E[this.A04];
    }

    private long A03(int i3) {
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        long jMax = Long.MIN_VALUE;
        int iA00 = A00(i3 - 1);
        for (int i4 = 0; i4 < i3; i4++) {
            long largestTimestampUs = this.A0F[iA00];
            jMax = Math.max(jMax, largestTimestampUs);
            if ((this.A0B[iA00] & 1) != 0) {
                break;
            }
            iA00--;
            if (iA00 == -1) {
                iA00 = this.A01 - 1;
                if (A0I[1].length() != 19) {
                    throw new RuntimeException();
                }
                A0I[6] = "3SlA6b43nql7FrrkKRcIyQIEhITz0K6U";
            }
        }
        return jMax;
    }

    private final synchronized void A04(long j3) {
        this.A07 = Math.max(this.A07, j3);
    }

    public final int A05() {
        return this.A00 + this.A03;
    }

    public final int A06() {
        return this.A00 + this.A02;
    }

    public final synchronized int A07() {
        int i3;
        i3 = this.A02 - this.A03;
        int skipCount = this.A02;
        this.A03 = skipCount;
        return i3;
    }

    public final synchronized int A08(long j3, boolean z2, boolean z3) {
        int iA00 = A00(this.A03);
        if (!A0I() || j3 < this.A0F[iA00] || (j3 > this.A07 && !z3)) {
            return -1;
        }
        int i3 = this.A02;
        int relativeReadIndex = this.A03;
        int offset = A01(iA00, i3 - relativeReadIndex, j3, z2);
        if (offset == -1) {
            return -1;
        }
        int relativeReadIndex2 = this.A03;
        this.A03 = relativeReadIndex2 + offset;
        return offset;
    }

    public final synchronized long A0A() {
        if (this.A02 == 0) {
            return -1L;
        }
        return A02(this.A02);
    }

    public final synchronized long A0B() {
        return this.A07;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    public final long A0C(int i3) {
        boolean z2;
        int iA06 = A06() - i3;
        if (iA06 >= 0) {
            int i4 = this.A02;
            int discardCount = this.A03;
            if (iA06 <= i4 - discardCount) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        AbstractC8120Hf.A03(z2);
        int discardCount2 = this.A02;
        this.A02 = discardCount2 - iA06;
        long j3 = this.A06;
        int discardCount3 = this.A02;
        this.A07 = Math.max(j3, A03(discardCount3));
        int discardCount4 = this.A02;
        if (discardCount4 == 0) {
            return 0L;
        }
        int discardCount5 = this.A02;
        int relativeLastWriteIndex = A00(discardCount5 - 1);
        long j4 = this.A0E[relativeLastWriteIndex];
        int discardCount6 = this.A0C[relativeLastWriteIndex];
        return j4 + ((long) discardCount6);
    }

    public final synchronized long A0D(long j3, boolean z2, boolean z3) {
        if (this.A02 != 0 && j3 >= this.A0F[this.A04]) {
            int iA01 = A01(this.A04, (!z3 || this.A03 == this.A02) ? this.A02 : this.A03 + 1, j3, z2);
            if (iA01 == -1) {
                return -1L;
            }
            return A02(iA01);
        }
        return -1L;
    }

    public final synchronized Format A0E() {
        return this.A09 ? null : this.A08;
    }

    public final synchronized void A0F() {
        this.A03 = 0;
    }

    public final void A0H(boolean z2) {
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A0A = true;
        this.A06 = Long.MIN_VALUE;
        this.A07 = Long.MIN_VALUE;
        if (z2) {
            this.A08 = null;
            this.A09 = true;
        }
    }

    public final synchronized boolean A0I() {
        return this.A03 != this.A02;
    }

    public final synchronized boolean A0K(Format format) {
        try {
            if (format == null) {
                this.A09 = true;
                return false;
            }
            this.A09 = false;
            if (AbstractC8161IK.A0g(format, this.A08)) {
                return false;
            }
            this.A08 = format;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
