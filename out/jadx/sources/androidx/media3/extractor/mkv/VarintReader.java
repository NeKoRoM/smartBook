package androidx.media3.extractor.mkv;

import androidx.media3.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes14.dex */
final class VarintReader {

    /* JADX INFO: renamed from: d */
    private static final long[] f44531d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    private final byte[] f44532a = new byte[8];

    /* JADX INFO: renamed from: b */
    private int f44533b;

    /* JADX INFO: renamed from: c */
    private int f44534c;

    /* JADX INFO: renamed from: a */
    public static long m37640a(byte[] bArr, int i3, boolean z2) {
        long j3 = ((long) bArr[0]) & 255;
        if (z2) {
            j3 &= ~f44531d[i3 - 1];
        }
        for (int i4 = 1; i4 < i3; i4++) {
            j3 = (j3 << 8) | (((long) bArr[i4]) & 255);
        }
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static int m37641c(int i3) {
        int i4 = 0;
        while (true) {
            long[] jArr = f44531d;
            if (i4 >= jArr.length) {
                return -1;
            }
            if ((jArr[i4] & ((long) i3)) != 0) {
                return i4 + 1;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m37642b() {
        return this.f44534c;
    }

    /* JADX INFO: renamed from: d */
    public long m37643d(ExtractorInput extractorInput, boolean z2, boolean z3, int i3) {
        if (this.f44533b == 0) {
            if (!extractorInput.readFully(this.f44532a, 0, 1, z2)) {
                return -1L;
            }
            int iM37641c = m37641c(this.f44532a[0] & 255);
            this.f44534c = iM37641c;
            if (iM37641c == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f44533b = 1;
        }
        int i4 = this.f44534c;
        if (i4 > i3) {
            this.f44533b = 0;
            return -2L;
        }
        if (i4 != 1) {
            extractorInput.readFully(this.f44532a, 1, i4 - 1);
        }
        this.f44533b = 0;
        return m37640a(this.f44532a, this.f44534c, z3);
    }

    /* JADX INFO: renamed from: e */
    public void m37644e() {
        this.f44533b = 0;
        this.f44534c = 0;
    }
}
