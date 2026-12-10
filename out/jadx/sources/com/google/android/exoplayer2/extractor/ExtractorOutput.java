package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public interface ExtractorOutput {

    /* JADX INFO: renamed from: q8 */
    public static final ExtractorOutput f75286q8 = new ExtractorOutput() { // from class: com.google.android.exoplayer2.extractor.ExtractorOutput.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* JADX INFO: renamed from: e */
        public void mo69328e(SeekMap seekMap) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public void endTracks() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public TrackOutput track(int i3, int i4) {
            throw new UnsupportedOperationException();
        }
    };

    /* JADX INFO: renamed from: e */
    void mo69328e(SeekMap seekMap);

    void endTracks();

    TrackOutput track(int i3, int i4);
}
