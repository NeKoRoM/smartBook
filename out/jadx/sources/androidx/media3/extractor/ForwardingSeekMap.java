package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ForwardingSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final SeekMap f44050a;

    public ForwardingSeekMap(SeekMap seekMap) {
        this.f44050a = seekMap;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44050a.getDurationUs();
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        return this.f44050a.getSeekPoints(j3);
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return this.f44050a.isSeekable();
    }
}
