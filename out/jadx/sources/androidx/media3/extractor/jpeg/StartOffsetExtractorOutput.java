package androidx.media3.extractor.jpeg;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class StartOffsetExtractorOutput implements ExtractorOutput {

    /* JADX INFO: renamed from: b */
    private final long f44270b;

    /* JADX INFO: renamed from: c */
    private final ExtractorOutput f44271c;

    public StartOffsetExtractorOutput(long j3, ExtractorOutput extractorOutput) {
        this.f44270b = j3;
        this.f44271c = extractorOutput;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    /* JADX INFO: renamed from: c */
    public void mo35208c(final SeekMap seekMap) {
        this.f44271c.mo35208c(new ForwardingSeekMap(seekMap) { // from class: androidx.media3.extractor.jpeg.StartOffsetExtractorOutput.1
            @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
            public SeekMap.SeekPoints getSeekPoints(long j3) {
                SeekMap.SeekPoints seekPoints = seekMap.getSeekPoints(j3);
                SeekPoint seekPoint = seekPoints.f44085a;
                SeekPoint seekPoint2 = new SeekPoint(seekPoint.f44090a, seekPoint.f44091b + StartOffsetExtractorOutput.this.f44270b);
                SeekPoint seekPoint3 = seekPoints.f44086b;
                return new SeekMap.SeekPoints(seekPoint2, new SeekPoint(seekPoint3.f44090a, seekPoint3.f44091b + StartOffsetExtractorOutput.this.f44270b));
            }
        });
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        this.f44271c.endTracks();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        return this.f44271c.track(i3, i4);
    }
}
