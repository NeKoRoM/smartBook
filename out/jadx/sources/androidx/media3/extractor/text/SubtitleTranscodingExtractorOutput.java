package androidx.media3.extractor.text;

import android.util.SparseArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes11.dex */
class SubtitleTranscodingExtractorOutput implements ExtractorOutput {

    /* JADX INFO: renamed from: b */
    private final ExtractorOutput f44856b;

    /* JADX INFO: renamed from: c */
    private final SubtitleParser.Factory f44857c;

    /* JADX INFO: renamed from: d */
    private final SparseArray f44858d = new SparseArray();

    public SubtitleTranscodingExtractorOutput(ExtractorOutput extractorOutput, SubtitleParser.Factory factory) {
        this.f44856b = extractorOutput;
        this.f44857c = factory;
    }

    /* JADX INFO: renamed from: a */
    public void m37922a() {
        for (int i3 = 0; i3 < this.f44858d.size(); i3++) {
            ((SubtitleTranscodingTrackOutput) this.f44858d.valueAt(i3)).m37927k();
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: c */
    public void mo35208c(SeekMap seekMap) {
        this.f44856b.mo35208c(seekMap);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.f44856b.endTracks();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        if (i4 != 3) {
            return this.f44856b.track(i3, i4);
        }
        SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput = (SubtitleTranscodingTrackOutput) this.f44858d.get(i3);
        if (subtitleTranscodingTrackOutput != null) {
            return subtitleTranscodingTrackOutput;
        }
        SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput2 = new SubtitleTranscodingTrackOutput(this.f44856b.track(i3, i4), this.f44857c);
        this.f44858d.put(i3, subtitleTranscodingTrackOutput2);
        return subtitleTranscodingTrackOutput2;
    }
}
