package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.I5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8146I5 {
    public static String[] A04 = {"oaZzVubNOElt02WGCaqvSJ1WhomZeIvc", "NwYbQLWQDzvN9xZwkujqy0rFcq6udtvI", "H4XFnNQqwOU0BBxHSKtA4senwYzulcFS", "6", "HCjDr2k1", "fTBcqf", "mKK7C24ZHr99ntzK4hjILwnVN9oEe41m", "tX5KRUyTrTKIf2eU3tc1SLWDMoaFB6a3"};
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public C8146I5(byte[] bArr, int i3, int i4) {
        A08(bArr, i3, i4);
    }

    private int A00() {
        int i3 = 0;
        while (!A0A()) {
            i3++;
        }
        int i4 = (1 << i3) - 1;
        int leadingZeros = i3 > 0 ? A05(i3) : 0;
        return i4 + leadingZeros;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    private void A01() {
        boolean z2;
        if (this.A02 >= 0) {
            if (this.A02 >= this.A01) {
                int i3 = this.A02;
                int i4 = this.A01;
                String[] strArr = A04;
                if (strArr[1].charAt(30) != strArr[0].charAt(30)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A04;
                strArr2[1] = "lxsNfGUZSrZFSvWPNZMKZyaq3XZkRgvL";
                strArr2[0] = "zOz33HhI6vVy8NnH7CZd9hDrdqmOlIvR";
                z2 = i3 == i4 && this.A00 == 0;
            }
        }
        AbstractC8120Hf.A04(z2);
    }

    private boolean A02(int i3) {
        return 2 <= i3 && i3 < this.A01 && this.A03[i3] == 3 && this.A03[i3 + (-2)] == 0 && this.A03[i3 + (-1)] == 0;
    }

    public final int A03() {
        int iA00 = A00();
        int codeNum = iA00 % 2;
        int i3 = codeNum == 0 ? -1 : 1;
        int codeNum2 = iA00 + 1;
        int i4 = codeNum2 / 2;
        if (A04[5].length() != 6) {
            throw new RuntimeException();
        }
        String[] strArr = A04;
        strArr[6] = "Qnd9EPcWsl8U4hISHZt2qAi8nsbxDXMp";
        strArr[7] = "09Jd7FyqOKiNQBHflHU03VyjNv0fpOtt";
        return i3 * i4;
    }

    public final int A04() {
        return A00();
    }

    public final int A05(int i3) {
        int i4 = 0;
        int returnValue = this.A00;
        this.A00 = returnValue + i3;
        while (true) {
            int returnValue2 = this.A00;
            int i5 = 2;
            if (returnValue2 <= 8) {
                break;
            }
            int returnValue3 = this.A00;
            this.A00 = returnValue3 - 8;
            byte[] bArr = this.A03;
            int returnValue4 = this.A02;
            int i6 = bArr[returnValue4] & 255;
            int returnValue5 = this.A00;
            i4 |= i6 << returnValue5;
            int i7 = this.A02;
            int returnValue6 = this.A02;
            if (!A02(returnValue6 + 1)) {
                i5 = 1;
            }
            this.A02 = i7 + i5;
        }
        byte[] bArr2 = this.A03;
        int returnValue7 = this.A02;
        int i8 = bArr2[returnValue7] & 255;
        int returnValue8 = this.A00;
        int i9 = i4 | (i8 >> (8 - returnValue8));
        int returnValue9 = (-1) >>> (32 - i3);
        int i10 = i9 & returnValue9;
        int returnValue10 = this.A00;
        if (returnValue10 == 8) {
            this.A00 = 0;
            int i11 = this.A02;
            int returnValue11 = this.A02;
            this.A02 = i11 + (A02(returnValue11 + 1) ? 2 : 1);
        }
        A01();
        return i10;
    }

    public final void A06() {
        int i3 = this.A00 + 1;
        this.A00 = i3;
        if (i3 == 8) {
            this.A00 = 0;
            this.A02 += A02(this.A02 + 1) ? 2 : 1;
        }
        A01();
    }

    public final void A07(int i3) {
        int i4 = this.A02;
        int i5 = i3 / 8;
        int oldByteOffset = this.A02;
        this.A02 = oldByteOffset + i5;
        int numBytes = this.A00;
        int oldByteOffset2 = i5 * 8;
        this.A00 = numBytes + (i3 - oldByteOffset2);
        int numBytes2 = this.A00;
        if (numBytes2 > 7) {
            int oldByteOffset3 = this.A02;
            this.A02 = oldByteOffset3 + 1;
            int oldByteOffset4 = this.A00;
            this.A00 = oldByteOffset4 - 8;
        }
        int numBytes3 = i4 + 1;
        while (numBytes3 <= oldByteOffset) {
            if (A02(numBytes3)) {
                int oldByteOffset5 = this.A02;
                this.A02 = oldByteOffset5 + 1;
                numBytes3 += 2;
            }
            numBytes3++;
        }
        A01();
    }

    public final void A08(byte[] bArr, int i3, int i4) {
        this.A03 = bArr;
        this.A02 = i3;
        this.A01 = i4;
        this.A00 = 0;
        A01();
    }

    public final boolean A09() {
        int i3 = this.A02;
        int i4 = this.A00;
        int i5 = 0;
        while (initialBitOffset < initialByteOffset && !A0A()) {
            i5++;
        }
        int i6 = this.A02;
        int initialByteOffset = this.A01;
        int initialByteOffset2 = i6 == initialByteOffset ? 1 : 0;
        this.A02 = i3;
        this.A00 = i4;
        if (initialByteOffset2 != 0) {
            return false;
        }
        int initialByteOffset3 = i5 * 2;
        return A0B(initialByteOffset3 + 1);
    }

    public final boolean A0A() {
        boolean returnValue = (this.A03[this.A02] & (128 >> this.A00)) != 0;
        A06();
        return returnValue;
    }

    public final boolean A0B(int i3) {
        int numBytes = this.A02;
        int oldByteOffset = i3 / 8;
        int i4 = this.A02 + oldByteOffset;
        int newBitOffset = (this.A00 + i3) - (oldByteOffset * 8);
        if (newBitOffset > 7) {
            i4++;
            newBitOffset -= 8;
        }
        int i5 = numBytes + 1;
        while (numBytes == 6) {
            String[] strArr = A04;
            strArr[4] = "E0yrE6bE";
            strArr[3] = "S";
            if (i5 <= i4 && i4 < this.A01) {
                if (A02(i5)) {
                    i4++;
                    int numBytes2 = A04[5].length();
                    if (numBytes2 != 6) {
                        i5 += 2;
                    } else {
                        A04[5] = "J0s770";
                        i5 += 2;
                    }
                }
                i5++;
            } else {
                if (i4 >= this.A01) {
                    return i4 == this.A01 && newBitOffset == 0;
                }
                return true;
            }
        }
        throw new RuntimeException();
    }
}
