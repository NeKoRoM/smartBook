package androidx.media3.extractor.mp3;

import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes13.dex */
final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    public ConstantBitrateSeeker(long j3, long j4, MpegAudioUtil.Header header, boolean z2) {
        super(j3, j4, header.f44082f, header.f44079c, z2);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo37645a() {
        return -1L;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return m37229c(j3);
    }
}
