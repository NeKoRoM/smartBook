package androidx.media3.extractor.ogg;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public class OggExtractor implements Extractor {

    /* JADX INFO: renamed from: d */
    public static final ExtractorsFactory f44776d = new ExtractorsFactory() { // from class: androidx.media3.extractor.ogg.a
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return OggExtractor.m37858f();
        }
    };

    /* JADX INFO: renamed from: a */
    private ExtractorOutput f44777a;

    /* JADX INFO: renamed from: b */
    private StreamReader f44778b;

    /* JADX INFO: renamed from: c */
    private boolean f44779c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Extractor[] m37858f() {
        return new Extractor[]{new OggExtractor()};
    }

    /* JADX INFO: renamed from: g */
    private static ParsableByteArray m37859g(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32852U(0);
        return parsableByteArray;
    }

    /* JADX INFO: renamed from: h */
    private boolean m37860h(ExtractorInput extractorInput) {
        OggPageHeader oggPageHeader = new OggPageHeader();
        if (oggPageHeader.m37867a(extractorInput, true) && (oggPageHeader.f44786b & 2) == 2) {
            int iMin = Math.min(oggPageHeader.f44793i, 8);
            ParsableByteArray parsableByteArray = new ParsableByteArray(iMin);
            extractorInput.peekFully(parsableByteArray.m32857e(), 0, iMin);
            if (FlacReader.m37852p(m37859g(parsableByteArray))) {
                this.f44778b = new FlacReader();
            } else if (VorbisReader.m37886r(m37859g(parsableByteArray))) {
                this.f44778b = new VorbisReader();
            } else if (OpusReader.m37872o(m37859g(parsableByteArray))) {
                this.f44778b = new OpusReader();
            }
            return true;
        }
        return false;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        Assertions.m32648i(this.f44777a);
        if (this.f44778b == null) {
            if (!m37860h(extractorInput)) {
                throw ParserException.m32133a("Failed to determine bitstream type", null);
            }
            extractorInput.resetPeekPosition();
        }
        if (!this.f44779c) {
            TrackOutput trackOutputTrack = this.f44777a.track(0, 1);
            this.f44777a.endTracks();
            this.f44778b.m37879d(this.f44777a, trackOutputTrack);
            this.f44779c = true;
        }
        return this.f44778b.m37881g(extractorInput, positionHolder);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        try {
            return m37860h(extractorInput);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44777a = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        StreamReader streamReader = this.f44778b;
        if (streamReader != null) {
            streamReader.m37882m(j3, j4);
        }
    }
}
