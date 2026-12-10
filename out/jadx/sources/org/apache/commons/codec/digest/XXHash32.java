package org.apache.commons.codec.digest;

import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes12.dex */
public class XXHash32 implements Checksum {

    /* JADX INFO: renamed from: a */
    private final byte[] f184412a;

    /* JADX INFO: renamed from: b */
    private final int[] f184413b;

    /* JADX INFO: renamed from: c */
    private final byte[] f184414c;

    /* JADX INFO: renamed from: d */
    private final int f184415d;

    /* JADX INFO: renamed from: e */
    private int f184416e;

    /* JADX INFO: renamed from: f */
    private int f184417f;

    /* JADX INFO: renamed from: g */
    private boolean f184418g;

    /* JADX INFO: renamed from: a */
    private static int m162007a(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: b */
    private void m162008b() {
        int[] iArr = this.f184413b;
        int i3 = this.f184415d;
        iArr[0] = 606290984 + i3;
        iArr[1] = (-2048144777) + i3;
        iArr[2] = i3;
        iArr[3] = i3 - (-1640531535);
    }

    /* JADX INFO: renamed from: c */
    private void m162009c(byte[] bArr, int i3) {
        int[] iArr = this.f184413b;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        int iRotateLeft = Integer.rotateLeft(i4 + (m162007a(bArr, i3) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft2 = Integer.rotateLeft(i5 + (m162007a(bArr, i3 + 4) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft3 = Integer.rotateLeft(i6 + (m162007a(bArr, i3 + 8) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft4 = Integer.rotateLeft(i7 + (m162007a(bArr, i3 + 12) * (-2048144777)), 13) * (-1640531535);
        int[] iArr2 = this.f184413b;
        iArr2[0] = iRotateLeft;
        iArr2[1] = iRotateLeft2;
        iArr2[2] = iRotateLeft3;
        iArr2[3] = iRotateLeft4;
        this.f184418g = true;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        int i3 = 0;
        int iRotateLeft = (this.f184418g ? Integer.rotateLeft(this.f184413b[0], 1) + Integer.rotateLeft(this.f184413b[1], 7) + Integer.rotateLeft(this.f184413b[2], 12) + Integer.rotateLeft(this.f184413b[3], 18) : this.f184413b[2] + 374761393) + this.f184416e;
        int i4 = this.f184417f - 4;
        while (i3 <= i4) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + (m162007a(this.f184414c, i3) * (-1028477379)), 17) * 668265263;
            i3 += 4;
        }
        while (i3 < this.f184417f) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + ((this.f184414c[i3] & 255) * 374761393), 11) * (-1640531535);
            i3++;
        }
        int i5 = (iRotateLeft ^ (iRotateLeft >>> 15)) * (-2048144777);
        int i6 = (i5 ^ (i5 >>> 13)) * (-1028477379);
        return ((long) (i6 ^ (i6 >>> 16))) & 4294967295L;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        m162008b();
        this.f184416e = 0;
        this.f184417f = 0;
        this.f184418g = false;
    }

    @Override // java.util.zip.Checksum
    public void update(int i3) {
        byte[] bArr = this.f184412a;
        bArr[0] = (byte) (i3 & 255);
        update(bArr, 0, 1);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i3, int i4) {
        if (i4 <= 0) {
            return;
        }
        this.f184416e += i4;
        int i5 = i3 + i4;
        int i6 = this.f184417f;
        if ((i6 + i4) - 16 < 0) {
            System.arraycopy(bArr, i3, this.f184414c, i6, i4);
            this.f184417f += i4;
            return;
        }
        if (i6 > 0) {
            int i7 = 16 - i6;
            System.arraycopy(bArr, i3, this.f184414c, i6, i7);
            m162009c(this.f184414c, 0);
            i3 += i7;
        }
        int i8 = i5 - 16;
        while (i3 <= i8) {
            m162009c(bArr, i3);
            i3 += 16;
        }
        if (i3 >= i5) {
            this.f184417f = 0;
            return;
        }
        int i9 = i5 - i3;
        this.f184417f = i9;
        System.arraycopy(bArr, i3, this.f184414c, 0, i9);
    }
}
