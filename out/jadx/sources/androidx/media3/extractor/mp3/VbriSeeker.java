package androidx.media3.extractor.mp3;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes3.dex */
final class VbriSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long[] f44564a;

    /* JADX INFO: renamed from: b */
    private final long[] f44565b;

    /* JADX INFO: renamed from: c */
    private final long f44566c;

    /* JADX INFO: renamed from: d */
    private final long f44567d;

    private VbriSeeker(long[] jArr, long[] jArr2, long j3, long j4) {
        this.f44564a = jArr;
        this.f44565b = jArr2;
        this.f44566c = j3;
        this.f44567d = j4;
    }

    /* JADX INFO: renamed from: b */
    public static VbriSeeker m37669b(long j3, long j4, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int iM32839H;
        parsableByteArray.m32853V(10);
        int iM32867q = parsableByteArray.m32867q();
        if (iM32867q <= 0) {
            return null;
        }
        int i3 = header.f44080d;
        long jM32960S0 = Util.m32960S0(iM32867q, ((long) (i3 >= 32000 ? 1152 : 576)) * 1000000, i3);
        int iM32845N = parsableByteArray.m32845N();
        int iM32845N2 = parsableByteArray.m32845N();
        int iM32845N3 = parsableByteArray.m32845N();
        parsableByteArray.m32853V(2);
        long j5 = j4 + ((long) header.f44079c);
        long[] jArr = new long[iM32845N];
        long[] jArr2 = new long[iM32845N];
        int i4 = 0;
        long j6 = j4;
        while (i4 < iM32845N) {
            int i5 = iM32845N2;
            long j7 = j5;
            jArr[i4] = (((long) i4) * jM32960S0) / ((long) iM32845N);
            jArr2[i4] = Math.max(j6, j7);
            if (iM32845N3 == 1) {
                iM32839H = parsableByteArray.m32839H();
            } else if (iM32845N3 == 2) {
                iM32839H = parsableByteArray.m32845N();
            } else if (iM32845N3 == 3) {
                iM32839H = parsableByteArray.m32842K();
            } else {
                if (iM32845N3 != 4) {
                    return null;
                }
                iM32839H = parsableByteArray.m32843L();
            }
            j6 += ((long) iM32839H) * ((long) i5);
            i4++;
            jArr = jArr;
            iM32845N2 = i5;
            j5 = j7;
        }
        long[] jArr3 = jArr;
        if (j3 != -1 && j3 != j6) {
            Log.m32767i("VbriSeeker", "VBRI data size mismatch: " + j3 + ", " + j6);
        }
        return new VbriSeeker(jArr3, jArr2, jM32960S0, j6);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo37645a() {
        return this.f44567d;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44566c;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        int iM32996h = Util.m32996h(this.f44564a, j3, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f44564a[iM32996h], this.f44565b[iM32996h]);
        if (seekPoint.f44090a >= j3 || iM32996h == this.f44564a.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM32996h + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f44564a[i3], this.f44565b[i3]));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return this.f44564a[Util.m32996h(this.f44565b, j3, true, true)];
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
