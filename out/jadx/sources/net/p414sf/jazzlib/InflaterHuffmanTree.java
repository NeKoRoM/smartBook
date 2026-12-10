package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes9.dex */
public class InflaterHuffmanTree {

    /* JADX INFO: renamed from: b */
    public static InflaterHuffmanTree f183888b;

    /* JADX INFO: renamed from: c */
    public static InflaterHuffmanTree f183889c;

    /* JADX INFO: renamed from: a */
    private short[] f183890a;

    static {
        try {
            byte[] bArr = new byte[288];
            int i3 = 0;
            while (i3 < 144) {
                bArr[i3] = 8;
                i3++;
            }
            while (i3 < 256) {
                bArr[i3] = 9;
                i3++;
            }
            while (i3 < 280) {
                bArr[i3] = 7;
                i3++;
            }
            while (i3 < 288) {
                bArr[i3] = 8;
                i3++;
            }
            f183888b = new InflaterHuffmanTree(bArr);
            byte[] bArr2 = new byte[32];
            for (int i4 = 0; i4 < 32; i4++) {
                bArr2[i4] = 5;
            }
            f183889c = new InflaterHuffmanTree(bArr2);
        } catch (DataFormatException unused) {
            throw new InternalError("InflaterHuffmanTree: static tree length illegal");
        }
    }

    public InflaterHuffmanTree(byte[] bArr) throws DataFormatException {
        m161661a(bArr);
    }

    /* JADX INFO: renamed from: a */
    private void m161661a(byte[] bArr) throws DataFormatException {
        int i3;
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        for (byte b3 : bArr) {
            if (b3 > 0) {
                iArr[b3] = iArr[b3] + 1;
            }
        }
        int i4 = 1;
        int i5 = 0;
        int i6 = 512;
        while (true) {
            if (i4 > 15) {
                break;
            }
            iArr2[i4] = i5;
            int i7 = 16 - i4;
            int i8 = (iArr[i4] << i7) + i5;
            if (i4 >= 10) {
                i6 += ((i8 & 130944) - (i5 & 130944)) >> i7;
            }
            i4++;
            i5 = i8;
        }
        if (i5 != 65536) {
            throw new DataFormatException("Code lengths don't add up properly.");
        }
        this.f183890a = new short[i6];
        int i9 = 512;
        for (i3 = 15; i3 >= 10; i3--) {
            int i10 = i5 & 130944;
            i5 -= iArr[i3] << (16 - i3);
            for (int i11 = i5 & 130944; i11 < i10; i11 += 128) {
                this.f183890a[DeflaterHuffman.m161620a(i11)] = (short) (((-i9) << 4) | i3);
                i9 += 1 << (i3 - 9);
            }
        }
        for (int i12 = 0; i12 < bArr.length; i12++) {
            byte b4 = bArr[i12];
            if (b4 != 0) {
                int i13 = iArr2[b4];
                int iM161620a = DeflaterHuffman.m161620a(i13);
                if (b4 <= 9) {
                    do {
                        this.f183890a[iM161620a] = (short) ((i12 << 4) | b4);
                        iM161620a += 1 << b4;
                    } while (iM161620a < 512);
                } else {
                    short s2 = this.f183890a[iM161620a & 511];
                    int i14 = 1 << (s2 & 15);
                    int i15 = -(s2 >> 4);
                    do {
                        this.f183890a[(iM161620a >> 9) | i15] = (short) ((i12 << 4) | b4);
                        iM161620a += 1 << b4;
                    } while (iM161620a < i14);
                }
                iArr2[b4] = i13 + (1 << (16 - b4));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m161662b(StreamManipulator streamManipulator) {
        int i3;
        int iM161685f = streamManipulator.m161685f(9);
        if (iM161685f < 0) {
            int iM161682c = streamManipulator.m161682c();
            short s2 = this.f183890a[streamManipulator.m161685f(iM161682c)];
            if (s2 < 0 || (i3 = s2 & 15) > iM161682c) {
                return -1;
            }
            streamManipulator.m161681b(i3);
            return s2 >> 4;
        }
        short s3 = this.f183890a[iM161685f];
        if (s3 >= 0) {
            streamManipulator.m161681b(s3 & 15);
            return s3 >> 4;
        }
        int i4 = -(s3 >> 4);
        int iM161685f2 = streamManipulator.m161685f(s3 & 15);
        if (iM161685f2 >= 0) {
            short s4 = this.f183890a[(iM161685f2 >> 9) | i4];
            streamManipulator.m161681b(s4 & 15);
            return s4 >> 4;
        }
        int iM161682c2 = streamManipulator.m161682c();
        short s5 = this.f183890a[(streamManipulator.m161685f(iM161682c2) >> 9) | i4];
        int i5 = s5 & 15;
        if (i5 > iM161682c2) {
            return -1;
        }
        streamManipulator.m161681b(i5);
        return s5 >> 4;
    }
}
