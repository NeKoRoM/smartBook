package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes7.dex */
public class CRC32 implements Checksum {

    /* JADX INFO: renamed from: b */
    private static int[] f183788b = m161595b();

    /* JADX INFO: renamed from: a */
    private int f183789a = 0;

    /* JADX INFO: renamed from: b */
    private static int[] m161595b() {
        int[] iArr = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = 8;
            int i5 = i3;
            while (true) {
                i4--;
                if (i4 >= 0) {
                    i5 = (i5 & 1) != 0 ? (i5 >>> 1) ^ (-306674912) : i5 >>> 1;
                }
            }
            iArr[i3] = i5;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public long m161596a() {
        return ((long) this.f183789a) & 4294967295L;
    }

    /* JADX INFO: renamed from: c */
    public void m161597c() {
        this.f183789a = 0;
    }

    @Override // net.p414sf.jazzlib.Checksum
    public void update(int i3) {
        int i4 = ~this.f183789a;
        this.f183789a = ~(f183788b[(i3 ^ i4) & 255] ^ (i4 >>> 8));
    }

    @Override // net.p414sf.jazzlib.Checksum
    public void update(byte[] bArr, int i3, int i4) {
        int i5 = ~this.f183789a;
        while (true) {
            i4--;
            if (i4 < 0) {
                this.f183789a = ~i5;
                return;
            }
            i5 = (i5 >>> 8) ^ f183788b[(bArr[i3] ^ i5) & 255];
            i3++;
        }
    }
}
