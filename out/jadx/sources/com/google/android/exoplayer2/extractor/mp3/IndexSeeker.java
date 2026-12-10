package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class IndexSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long f75623a;

    /* JADX INFO: renamed from: b */
    private final LongArray f75624b;

    /* JADX INFO: renamed from: c */
    private final LongArray f75625c;

    /* JADX INFO: renamed from: d */
    private long f75626d;

    public IndexSeeker(long j3, long j4, long j5) {
        this.f75626d = j3;
        this.f75623a = j5;
        LongArray longArray = new LongArray();
        this.f75624b = longArray;
        LongArray longArray2 = new LongArray();
        this.f75625c = longArray2;
        longArray.m73748a(0L);
        longArray2.m73748a(j4);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo69580a() {
        return this.f75623a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m69581b(long j3) {
        LongArray longArray = this.f75624b;
        return j3 - longArray.m73749b(longArray.m73750c() - 1) < 100000;
    }

    /* JADX INFO: renamed from: c */
    public void m69582c(long j3, long j4) {
        if (m69581b(j3)) {
            return;
        }
        this.f75624b.m73748a(j3);
        this.f75625c.m73748a(j4);
    }

    /* JADX INFO: renamed from: d */
    void m69583d(long j3) {
        this.f75626d = j3;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75626d;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        int iM74024f = Util.m74024f(this.f75624b, j3, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f75624b.m73749b(iM74024f), this.f75625c.m73749b(iM74024f));
        if (seekPoint.f75321a == j3 || iM74024f == this.f75624b.m73750c() - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM74024f + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f75624b.m73749b(i3), this.f75625c.m73749b(i3)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return this.f75624b.m73749b(Util.m74024f(this.f75625c, j3, true, true));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
