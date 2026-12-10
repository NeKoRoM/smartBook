package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public class ConstantBitrateSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final long f43986a;

    /* JADX INFO: renamed from: b */
    private final long f43987b;

    /* JADX INFO: renamed from: c */
    private final int f43988c;

    /* JADX INFO: renamed from: d */
    private final long f43989d;

    /* JADX INFO: renamed from: e */
    private final int f43990e;

    /* JADX INFO: renamed from: f */
    private final long f43991f;

    /* JADX INFO: renamed from: g */
    private final boolean f43992g;

    public ConstantBitrateSeekMap(long j3, long j4, int i3, int i4, boolean z2) {
        this.f43986a = j3;
        this.f43987b = j4;
        this.f43988c = i4 == -1 ? 1 : i4;
        this.f43990e = i3;
        this.f43992g = z2;
        if (j3 == -1) {
            this.f43989d = -1L;
            this.f43991f = C16907C.TIME_UNSET;
        } else {
            this.f43989d = j3 - j4;
            this.f43991f = m37228d(j3, j4, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    private long m37227b(long j3) {
        long j4 = (j3 * ((long) this.f43990e)) / 8000000;
        int i3 = this.f43988c;
        long jMin = (j4 / ((long) i3)) * ((long) i3);
        long j5 = this.f43989d;
        if (j5 != -1) {
            jMin = Math.min(jMin, j5 - ((long) i3));
        }
        return this.f43987b + Math.max(jMin, 0L);
    }

    /* JADX INFO: renamed from: d */
    private static long m37228d(long j3, long j4, int i3) {
        return (Math.max(0L, j3 - j4) * 8000000) / ((long) i3);
    }

    /* JADX INFO: renamed from: c */
    public long m37229c(long j3) {
        return m37228d(j3, this.f43987b, this.f43990e);
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f43991f;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        if (this.f43989d == -1 && !this.f43992g) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f43987b));
        }
        long jM37227b = m37227b(j3);
        long jM37229c = m37229c(jM37227b);
        SeekPoint seekPoint = new SeekPoint(jM37229c, jM37227b);
        if (this.f43989d != -1 && jM37229c < j3) {
            int i3 = this.f43988c;
            if (((long) i3) + jM37227b < this.f43986a) {
                long j4 = jM37227b + ((long) i3);
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m37229c(j4), j4));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return this.f43989d != -1 || this.f43992g;
    }
}
