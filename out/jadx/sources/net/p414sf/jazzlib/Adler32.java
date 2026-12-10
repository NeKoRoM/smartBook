package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes3.dex */
public class Adler32 implements Checksum {

    /* JADX INFO: renamed from: a */
    private int f183787a;

    public Adler32() {
        m161594b();
    }

    /* JADX INFO: renamed from: a */
    public long m161593a() {
        return ((long) this.f183787a) & 4294967295L;
    }

    /* JADX INFO: renamed from: b */
    public void m161594b() {
        this.f183787a = 1;
    }

    @Override // net.p414sf.jazzlib.Checksum
    public void update(int i3) {
        int i4 = this.f183787a;
        int i5 = ((65535 & i4) + (i3 & 255)) % 65521;
        this.f183787a = ((((i4 >>> 16) + i5) % 65521) << 16) + i5;
    }

    @Override // net.p414sf.jazzlib.Checksum
    public void update(byte[] bArr, int i3, int i4) {
        int i5 = this.f183787a;
        int i6 = 65535 & i5;
        int i7 = i5 >>> 16;
        while (i4 > 0) {
            int i8 = 3800 > i4 ? i4 : 3800;
            i4 -= i8;
            while (true) {
                i8--;
                if (i8 >= 0) {
                    i6 += bArr[i3] & 255;
                    i7 += i6;
                    i3++;
                }
            }
            i6 %= 65521;
            i7 %= 65521;
        }
        this.f183787a = (i7 << 16) | i6;
    }
}
