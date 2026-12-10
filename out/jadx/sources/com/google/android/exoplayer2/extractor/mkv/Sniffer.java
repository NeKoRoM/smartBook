package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class Sniffer {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f75617a = new ParsableByteArray(8);

    /* JADX INFO: renamed from: b */
    private int f75618b;

    /* JADX INFO: renamed from: a */
    private long m69573a(ExtractorInput extractorInput) {
        int i3 = 0;
        extractorInput.peekFully(this.f75617a.m73858e(), 0, 1);
        int i4 = this.f75617a.m73858e()[0] & 255;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int i5 = 128;
        int i6 = 0;
        while ((i4 & i5) == 0) {
            i5 >>= 1;
            i6++;
        }
        int i7 = i4 & (~i5);
        extractorInput.peekFully(this.f75617a.m73858e(), 1, i6);
        while (i3 < i6) {
            i3++;
            i7 = (this.f75617a.m73858e()[i3] & 255) + (i7 << 8);
        }
        this.f75618b += i6 + 1;
        return i7;
    }

    /* JADX INFO: renamed from: b */
    public boolean m69574b(ExtractorInput extractorInput) {
        long length = extractorInput.getLength();
        long j3 = 1024;
        if (length != -1 && length <= 1024) {
            j3 = length;
        }
        int i3 = (int) j3;
        extractorInput.peekFully(this.f75617a.m73858e(), 0, 4);
        long jM73842J = this.f75617a.m73842J();
        this.f75618b = 4;
        while (jM73842J != 440786851) {
            int i4 = this.f75618b + 1;
            this.f75618b = i4;
            if (i4 == i3) {
                return false;
            }
            extractorInput.peekFully(this.f75617a.m73858e(), 0, 1);
            jM73842J = ((jM73842J << 8) & (-256)) | ((long) (this.f75617a.m73858e()[0] & 255));
        }
        long jM69573a = m69573a(extractorInput);
        long j4 = this.f75618b;
        if (jM69573a == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j4 + jM69573a >= length) {
            return false;
        }
        while (true) {
            int i5 = this.f75618b;
            long j5 = j4 + jM69573a;
            if (i5 >= j5) {
                return ((long) i5) == j5;
            }
            if (m69573a(extractorInput) == Long.MIN_VALUE) {
                return false;
            }
            long jM69573a2 = m69573a(extractorInput);
            if (jM69573a2 < 0 || jM69573a2 > 2147483647L) {
                return false;
            }
            if (jM69573a2 != 0) {
                int i6 = (int) jM69573a2;
                extractorInput.advancePeekPosition(i6);
                this.f75618b += i6;
            }
        }
    }
}
