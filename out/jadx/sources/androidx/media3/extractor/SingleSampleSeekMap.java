package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class SingleSampleSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final long f44099a;

    /* JADX INFO: renamed from: b */
    private final long f44100b;

    public SingleSampleSeekMap(long j3) {
        this(j3, 0L);
    }

    public SingleSampleSeekMap(long j3, long j4) {
        this.f44099a = j3;
        this.f44100b = j4;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44099a;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        return new SeekMap.SeekPoints(new SeekPoint(j3, this.f44100b));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
