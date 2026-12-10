package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class StartOffsetExtractorOutput implements ExtractorOutput {

    /* JADX INFO: renamed from: b */
    private final long f75488b;

    /* JADX INFO: renamed from: c */
    private final ExtractorOutput f75489c;

    public StartOffsetExtractorOutput(long j3, ExtractorOutput extractorOutput) {
        this.f75488b = j3;
        this.f75489c = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* JADX INFO: renamed from: e */
    public void mo69328e(final SeekMap seekMap) {
        this.f75489c.mo69328e(new SeekMap() { // from class: com.google.android.exoplayer2.extractor.jpeg.StartOffsetExtractorOutput.1
            @Override // com.google.android.exoplayer2.extractor.SeekMap
            public long getDurationUs() {
                return seekMap.getDurationUs();
            }

            @Override // com.google.android.exoplayer2.extractor.SeekMap
            public SeekMap.SeekPoints getSeekPoints(long j3) {
                SeekMap.SeekPoints seekPoints = seekMap.getSeekPoints(j3);
                SeekPoint seekPoint = seekPoints.f75316a;
                SeekPoint seekPoint2 = new SeekPoint(seekPoint.f75321a, seekPoint.f75322b + StartOffsetExtractorOutput.this.f75488b);
                SeekPoint seekPoint3 = seekPoints.f75317b;
                return new SeekMap.SeekPoints(seekPoint2, new SeekPoint(seekPoint3.f75321a, seekPoint3.f75322b + StartOffsetExtractorOutput.this.f75488b));
            }

            @Override // com.google.android.exoplayer2.extractor.SeekMap
            public boolean isSeekable() {
                return seekMap.isSeekable();
            }
        });
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
        this.f75489c.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i3, int i4) {
        return this.f75489c.track(i3, i4);
    }
}
