package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class VbriSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long[] f75652a;

    /* JADX INFO: renamed from: b */
    private final long[] f75653b;

    /* JADX INFO: renamed from: c */
    private final long f75654c;

    /* JADX INFO: renamed from: d */
    private final long f75655d;

    private VbriSeeker(long[] jArr, long[] jArr2, long j3, long j4) {
        this.f75652a = jArr;
        this.f75653b = jArr2;
        this.f75654c = j3;
        this.f75655d = j4;
    }

    /* JADX INFO: renamed from: b */
    public static VbriSeeker m69604b(long j3, long j4, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int iM73840H;
        parsableByteArray.m73854V(10);
        int iM73868q = parsableByteArray.m73868q();
        if (iM73868q <= 0) {
            return null;
        }
        int i3 = header.f74871d;
        long jM73986O0 = Util.m73986O0(iM73868q, ((long) (i3 >= 32000 ? 1152 : 576)) * 1000000, i3);
        int iM73846N = parsableByteArray.m73846N();
        int iM73846N2 = parsableByteArray.m73846N();
        int iM73846N3 = parsableByteArray.m73846N();
        parsableByteArray.m73854V(2);
        long j5 = j4 + ((long) header.f74870c);
        long[] jArr = new long[iM73846N];
        long[] jArr2 = new long[iM73846N];
        int i4 = 0;
        long j6 = j4;
        while (i4 < iM73846N) {
            int i5 = iM73846N2;
            long j7 = j5;
            jArr[i4] = (((long) i4) * jM73986O0) / ((long) iM73846N);
            jArr2[i4] = Math.max(j6, j7);
            if (iM73846N3 == 1) {
                iM73840H = parsableByteArray.m73840H();
            } else if (iM73846N3 == 2) {
                iM73840H = parsableByteArray.m73846N();
            } else if (iM73846N3 == 3) {
                iM73840H = parsableByteArray.m73843K();
            } else {
                if (iM73846N3 != 4) {
                    return null;
                }
                iM73840H = parsableByteArray.m73844L();
            }
            j6 += ((long) iM73840H) * ((long) i5);
            i4++;
            jArr = jArr;
            iM73846N2 = i5;
            j5 = j7;
        }
        long[] jArr3 = jArr;
        if (j3 != -1 && j3 != j6) {
            Log.m73742i("VbriSeeker", "VBRI data size mismatch: " + j3 + ", " + j6);
        }
        return new VbriSeeker(jArr3, jArr2, jM73986O0, j6);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo69580a() {
        return this.f75655d;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75654c;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        int iM74033i = Util.m74033i(this.f75652a, j3, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f75652a[iM74033i], this.f75653b[iM74033i]);
        if (seekPoint.f75321a >= j3 || iM74033i == this.f75652a.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM74033i + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f75652a[i3], this.f75653b[i3]));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return this.f75652a[Util.m74033i(this.f75653b, j3, true, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
