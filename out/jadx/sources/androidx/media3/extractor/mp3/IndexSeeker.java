package androidx.media3.extractor.mp3;

import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes13.dex */
final class IndexSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long f44535a;

    /* JADX INFO: renamed from: b */
    private final LongArray f44536b;

    /* JADX INFO: renamed from: c */
    private final LongArray f44537c;

    /* JADX INFO: renamed from: d */
    private long f44538d;

    public IndexSeeker(long j3, long j4, long j5) {
        this.f44538d = j3;
        this.f44535a = j5;
        LongArray longArray = new LongArray();
        this.f44536b = longArray;
        LongArray longArray2 = new LongArray();
        this.f44537c = longArray2;
        longArray.m32773a(0L);
        longArray2.m32773a(j4);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo37645a() {
        return this.f44535a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m37646b(long j3) {
        LongArray longArray = this.f44536b;
        return j3 - longArray.m32774b(longArray.m32775c() - 1) < 100000;
    }

    /* JADX INFO: renamed from: c */
    public void m37647c(long j3, long j4) {
        if (m37646b(j3)) {
            return;
        }
        this.f44536b.m32773a(j3);
        this.f44537c.m32773a(j4);
    }

    /* JADX INFO: renamed from: d */
    void m37648d(long j3) {
        this.f44538d = j3;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44538d;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        int iM32987e = Util.m32987e(this.f44536b, j3, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f44536b.m32774b(iM32987e), this.f44537c.m32774b(iM32987e));
        if (seekPoint.f44090a == j3 || iM32987e == this.f44536b.m32775c() - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM32987e + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f44536b.m32774b(i3), this.f44537c.m32774b(i3)));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return this.f44536b.m32774b(Util.m32987e(this.f44537c, j3, true, true));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
