package net.lingala.zip4j.crypto.engine;

/* JADX INFO: loaded from: classes6.dex */
public class ZipCryptoEngine {

    /* JADX INFO: renamed from: b */
    private static final int[] f183581b = new int[256];

    /* JADX INFO: renamed from: a */
    private final int[] f183582a = new int[3];

    static {
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = i3;
            for (int i5 = 0; i5 < 8; i5++) {
                i4 = (i4 & 1) == 1 ? (i4 >>> 1) ^ (-306674912) : i4 >>> 1;
            }
            f183581b[i3] = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    private int m161247a(int i3, byte b3) {
        return f183581b[(i3 ^ b3) & 255] ^ (i3 >>> 8);
    }

    /* JADX INFO: renamed from: b */
    public byte m161248b() {
        int i3 = this.f183582a[2] | 2;
        return (byte) ((i3 * (i3 ^ 1)) >>> 8);
    }

    /* JADX INFO: renamed from: c */
    public void m161249c(String str) {
        int[] iArr = this.f183582a;
        iArr[0] = 305419896;
        iArr[1] = 591751049;
        iArr[2] = 878082192;
        for (int i3 = 0; i3 < str.length(); i3++) {
            m161250d((byte) (str.charAt(i3) & 255));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m161250d(byte b3) {
        int[] iArr = this.f183582a;
        iArr[0] = m161247a(iArr[0], b3);
        int[] iArr2 = this.f183582a;
        int i3 = iArr2[1] + (iArr2[0] & 255);
        iArr2[1] = i3;
        int i4 = (i3 * 134775813) + 1;
        iArr2[1] = i4;
        iArr2[2] = m161247a(iArr2[2], (byte) (i4 >> 24));
    }
}
