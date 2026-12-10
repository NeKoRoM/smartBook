package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class DummyExtractorOutput implements ExtractorOutput {
    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* JADX INFO: renamed from: e */
    public void mo69328e(SeekMap seekMap) {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        return new DummyTrackOutput();
    }
}
