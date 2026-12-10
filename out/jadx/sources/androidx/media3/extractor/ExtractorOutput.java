package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public interface ExtractorOutput {

    /* JADX INFO: renamed from: i8 */
    public static final ExtractorOutput f44029i8 = new ExtractorOutput() { // from class: androidx.media3.extractor.ExtractorOutput.1
        @Override // androidx.media3.extractor.ExtractorOutput
        /* JADX INFO: renamed from: c */
        public void mo35208c(SeekMap seekMap) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public void endTracks() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public TrackOutput track(int i3, int i4) {
            throw new UnsupportedOperationException();
        }
    };

    /* JADX INFO: renamed from: c */
    void mo35208c(SeekMap seekMap);

    void endTracks();

    TrackOutput track(int i3, int i4);
}
