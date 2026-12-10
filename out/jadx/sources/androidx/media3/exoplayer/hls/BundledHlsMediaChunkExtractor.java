package androidx.media3.exoplayer.hls;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.p008ts.Ac3Extractor;
import androidx.media3.extractor.p008ts.Ac4Extractor;
import androidx.media3.extractor.p008ts.AdtsExtractor;
import androidx.media3.extractor.p008ts.TsExtractor;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class BundledHlsMediaChunkExtractor implements HlsMediaChunkExtractor {

    /* JADX INFO: renamed from: d */
    private static final PositionHolder f41687d = new PositionHolder();

    /* JADX INFO: renamed from: a */
    final Extractor f41688a;

    /* JADX INFO: renamed from: b */
    private final Format f41689b;

    /* JADX INFO: renamed from: c */
    private final TimestampAdjuster f41690c;

    public BundledHlsMediaChunkExtractor(Extractor extractor, Format format, TimestampAdjuster timestampAdjuster) {
        this.f41688a = extractor;
        this.f41689b = format;
        this.f41690c = timestampAdjuster;
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo35052a(ExtractorInput extractorInput) {
        return this.f41688a.mo35243c(extractorInput, f41687d) == 0;
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo35053b() {
        this.f41688a.seek(0L, 0L);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: d */
    public boolean mo35054d() {
        Extractor extractorMo35242b = this.f41688a.mo35242b();
        return (extractorMo35242b instanceof TsExtractor) || (extractorMo35242b instanceof FragmentedMp4Extractor);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: e */
    public void mo35055e(ExtractorOutput extractorOutput) {
        this.f41688a.mo35245e(extractorOutput);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: f */
    public boolean mo35056f() {
        Extractor extractorMo35242b = this.f41688a.mo35242b();
        return (extractorMo35242b instanceof AdtsExtractor) || (extractorMo35242b instanceof Ac3Extractor) || (extractorMo35242b instanceof Ac4Extractor) || (extractorMo35242b instanceof Mp3Extractor);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: g */
    public HlsMediaChunkExtractor mo35057g() {
        Extractor mp3Extractor;
        Assertions.m32646g(!mo35054d());
        Assertions.m32647h(this.f41688a.mo35242b() == this.f41688a, "Can't recreate wrapped extractors. Outer type: " + this.f41688a.getClass());
        Extractor extractor = this.f41688a;
        if (extractor instanceof WebvttExtractor) {
            mp3Extractor = new WebvttExtractor(this.f41689b.f38938d, this.f41690c);
        } else if (extractor instanceof AdtsExtractor) {
            mp3Extractor = new AdtsExtractor();
        } else if (extractor instanceof Ac3Extractor) {
            mp3Extractor = new Ac3Extractor();
        } else if (extractor instanceof Ac4Extractor) {
            mp3Extractor = new Ac4Extractor();
        } else {
            if (!(extractor instanceof Mp3Extractor)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f41688a.getClass().getSimpleName());
            }
            mp3Extractor = new Mp3Extractor();
        }
        return new BundledHlsMediaChunkExtractor(mp3Extractor, this.f41689b, this.f41690c);
    }
}
