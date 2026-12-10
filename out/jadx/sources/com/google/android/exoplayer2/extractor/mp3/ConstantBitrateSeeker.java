package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    public ConstantBitrateSeeker(long j3, long j4, MpegAudioUtil.Header header, boolean z2) {
        super(j3, j4, header.f74873f, header.f74870c, z2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo69580a() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return m69310c(j3);
    }
}
