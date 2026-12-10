package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class VarintReader {

    /* JADX INFO: renamed from: d */
    private static final long[] f75619d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    private final byte[] f75620a = new byte[8];

    /* JADX INFO: renamed from: b */
    private int f75621b;

    /* JADX INFO: renamed from: c */
    private int f75622c;

    /* JADX INFO: renamed from: a */
    public static long m69575a(byte[] bArr, int i3, boolean z2) {
        long j3 = ((long) bArr[0]) & 255;
        if (z2) {
            j3 &= ~f75619d[i3 - 1];
        }
        for (int i4 = 1; i4 < i3; i4++) {
            j3 = (j3 << 8) | (((long) bArr[i4]) & 255);
        }
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static int m69576c(int i3) {
        int i4 = 0;
        while (true) {
            long[] jArr = f75619d;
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
    public int m69577b() {
        return this.f75622c;
    }

    /* JADX INFO: renamed from: d */
    public long m69578d(ExtractorInput extractorInput, boolean z2, boolean z3, int i3) {
        if (this.f75621b == 0) {
            if (!extractorInput.readFully(this.f75620a, 0, 1, z2)) {
                return -1L;
            }
            int iM69576c = m69576c(this.f75620a[0] & 255);
            this.f75622c = iM69576c;
            if (iM69576c == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f75621b = 1;
        }
        int i4 = this.f75622c;
        if (i4 > i3) {
            this.f75621b = 0;
            return -2L;
        }
        if (i4 != 1) {
            extractorInput.readFully(this.f75620a, 1, i4 - 1);
        }
        this.f75621b = 0;
        return m69575a(this.f75620a, this.f75622c, z3);
    }

    /* JADX INFO: renamed from: e */
    public void m69579e() {
        this.f75621b = 0;
        this.f75622c = 0;
    }
}
