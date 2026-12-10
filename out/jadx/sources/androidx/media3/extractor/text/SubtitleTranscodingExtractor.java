package androidx.media3.extractor.text;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public class SubtitleTranscodingExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    private final Extractor f44853a;

    /* JADX INFO: renamed from: b */
    private final SubtitleParser.Factory f44854b;

    /* JADX INFO: renamed from: c */
    private SubtitleTranscodingExtractorOutput f44855c;

    public SubtitleTranscodingExtractor(Extractor extractor, SubtitleParser.Factory factory) {
        this.f44853a = extractor;
        this.f44854b = factory;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public Extractor mo35242b() {
        return this.f44853a;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        return this.f44853a.mo35243c(extractorInput, positionHolder);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        return this.f44853a.mo35244d(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        SubtitleTranscodingExtractorOutput subtitleTranscodingExtractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.f44854b);
        this.f44855c = subtitleTranscodingExtractorOutput;
        this.f44853a.mo35245e(subtitleTranscodingExtractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
        this.f44853a.release();
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        SubtitleTranscodingExtractorOutput subtitleTranscodingExtractorOutput = this.f44855c;
        if (subtitleTranscodingExtractorOutput != null) {
            subtitleTranscodingExtractorOutput.m37922a();
        }
        this.f44853a.seek(j3, j4);
    }
}
