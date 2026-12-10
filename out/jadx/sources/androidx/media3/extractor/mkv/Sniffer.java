package androidx.media3.extractor.mkv;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes5.dex */
final class Sniffer {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f44529a = new ParsableByteArray(8);

    /* JADX INFO: renamed from: b */
    private int f44530b;

    /* JADX INFO: renamed from: a */
    private long m37638a(ExtractorInput extractorInput) {
        int i3 = 0;
        extractorInput.peekFully(this.f44529a.m32857e(), 0, 1);
        int i4 = this.f44529a.m32857e()[0] & 255;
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
        extractorInput.peekFully(this.f44529a.m32857e(), 1, i6);
        while (i3 < i6) {
            i3++;
            i7 = (this.f44529a.m32857e()[i3] & 255) + (i7 << 8);
        }
        this.f44530b += i6 + 1;
        return i7;
    }

    /* JADX INFO: renamed from: b */
    public boolean m37639b(ExtractorInput extractorInput) {
        long length = extractorInput.getLength();
        long j3 = 1024;
        if (length != -1 && length <= 1024) {
            j3 = length;
        }
        int i3 = (int) j3;
        extractorInput.peekFully(this.f44529a.m32857e(), 0, 4);
        long jM32841J = this.f44529a.m32841J();
        this.f44530b = 4;
        while (jM32841J != 440786851) {
            int i4 = this.f44530b + 1;
            this.f44530b = i4;
            if (i4 == i3) {
                return false;
            }
            extractorInput.peekFully(this.f44529a.m32857e(), 0, 1);
            jM32841J = ((jM32841J << 8) & (-256)) | ((long) (this.f44529a.m32857e()[0] & 255));
        }
        long jM37638a = m37638a(extractorInput);
        long j4 = this.f44530b;
        if (jM37638a == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j4 + jM37638a >= length) {
            return false;
        }
        while (true) {
            int i5 = this.f44530b;
            long j5 = j4 + jM37638a;
            if (i5 >= j5) {
                return ((long) i5) == j5;
            }
            if (m37638a(extractorInput) == Long.MIN_VALUE) {
                return false;
            }
            long jM37638a2 = m37638a(extractorInput);
            if (jM37638a2 < 0 || jM37638a2 > 2147483647L) {
                return false;
            }
            if (jM37638a2 != 0) {
                int i6 = (int) jM37638a2;
                extractorInput.advancePeekPosition(i6);
                this.f44530b += i6;
            }
        }
    }
}
