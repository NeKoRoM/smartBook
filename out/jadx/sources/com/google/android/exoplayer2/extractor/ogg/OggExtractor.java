package com.google.android.exoplayer2.extractor.ogg;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class OggExtractor implements Extractor {

    /* JADX INFO: renamed from: d */
    public static final ExtractorsFactory f75868d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ogg.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return OggExtractor.m69793b();
        }
    };

    /* JADX INFO: renamed from: a */
    private ExtractorOutput f75869a;

    /* JADX INFO: renamed from: b */
    private StreamReader f75870b;

    /* JADX INFO: renamed from: c */
    private boolean f75871c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Extractor[] m69793b() {
        return new Extractor[]{new OggExtractor()};
    }

    /* JADX INFO: renamed from: f */
    private static ParsableByteArray m69794f(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73853U(0);
        return parsableByteArray;
    }

    /* JADX INFO: renamed from: g */
    private boolean m69795g(ExtractorInput extractorInput) {
        OggPageHeader oggPageHeader = new OggPageHeader();
        if (oggPageHeader.m69802a(extractorInput, true) && (oggPageHeader.f75878b & 2) == 2) {
            int iMin = Math.min(oggPageHeader.f75885i, 8);
            ParsableByteArray parsableByteArray = new ParsableByteArray(iMin);
            extractorInput.peekFully(parsableByteArray.m73858e(), 0, iMin);
            if (FlacReader.m69787p(m69794f(parsableByteArray))) {
                this.f75870b = new FlacReader();
            } else if (VorbisReader.m69821r(m69794f(parsableByteArray))) {
                this.f75870b = new VorbisReader();
            } else if (OpusReader.m69807o(m69794f(parsableByteArray))) {
                this.f75870b = new OpusReader();
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75869a = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        try {
            return m69795g(extractorInput);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        Assertions.m73590i(this.f75869a);
        if (this.f75870b == null) {
            if (!m69795g(extractorInput)) {
                throw ParserException.m67974a("Failed to determine bitstream type", null);
            }
            extractorInput.resetPeekPosition();
        }
        if (!this.f75871c) {
            TrackOutput trackOutputTrack = this.f75869a.track(0, 1);
            this.f75869a.endTracks();
            this.f75870b.m69814d(this.f75869a, trackOutputTrack);
            this.f75871c = true;
        }
        return this.f75870b.m69816g(extractorInput, positionHolder);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        StreamReader streamReader = this.f75870b;
        if (streamReader != null) {
            streamReader.m69817m(j3, j4);
        }
    }
}
