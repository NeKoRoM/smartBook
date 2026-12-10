package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p197ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p197ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.p197ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p197ts.TsExtractor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class BundledHlsMediaChunkExtractor implements HlsMediaChunkExtractor {

    /* JADX INFO: renamed from: d */
    private static final PositionHolder f77785d = new PositionHolder();

    /* JADX INFO: renamed from: a */
    final Extractor f77786a;

    /* JADX INFO: renamed from: b */
    private final Format f77787b;

    /* JADX INFO: renamed from: c */
    private final TimestampAdjuster f77788c;

    public BundledHlsMediaChunkExtractor(Extractor extractor, Format format, TimestampAdjuster timestampAdjuster) {
        this.f77786a = extractor;
        this.f77787b = format;
        this.f77788c = timestampAdjuster;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: a */
    public boolean mo71500a(ExtractorInput extractorInput) {
        return this.f77786a.mo69337e(extractorInput, f77785d) == 0;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: b */
    public void mo71501b() {
        this.f77786a.seek(0L, 0L);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: c */
    public void mo71502c(ExtractorOutput extractorOutput) {
        this.f77786a.mo69335c(extractorOutput);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: d */
    public boolean mo71503d() {
        Extractor extractor = this.f77786a;
        return (extractor instanceof TsExtractor) || (extractor instanceof FragmentedMp4Extractor);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: f */
    public boolean mo71504f() {
        Extractor extractor = this.f77786a;
        return (extractor instanceof AdtsExtractor) || (extractor instanceof Ac3Extractor) || (extractor instanceof Ac4Extractor) || (extractor instanceof Mp3Extractor);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* JADX INFO: renamed from: g */
    public HlsMediaChunkExtractor mo71505g() {
        Extractor mp3Extractor;
        Assertions.m73588g(!mo71503d());
        Extractor extractor = this.f77786a;
        if (extractor instanceof WebvttExtractor) {
            mp3Extractor = new WebvttExtractor(this.f77787b.f73588d, this.f77788c);
        } else if (extractor instanceof AdtsExtractor) {
            mp3Extractor = new AdtsExtractor();
        } else if (extractor instanceof Ac3Extractor) {
            mp3Extractor = new Ac3Extractor();
        } else if (extractor instanceof Ac4Extractor) {
            mp3Extractor = new Ac4Extractor();
        } else {
            if (!(extractor instanceof Mp3Extractor)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f77786a.getClass().getSimpleName());
            }
            mp3Extractor = new Mp3Extractor();
        }
        return new BundledHlsMediaChunkExtractor(mp3Extractor, this.f77787b, this.f77788c);
    }
}
