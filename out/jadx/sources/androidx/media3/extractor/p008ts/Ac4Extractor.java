package androidx.media3.extractor.p008ts;

import android.net.Uri;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class Ac4Extractor implements Extractor {

    /* JADX INFO: renamed from: d */
    public static final ExtractorsFactory f45231d = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.b
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Ac4Extractor.m38268f();
        }
    };

    /* JADX INFO: renamed from: a */
    private final Ac4Reader f45232a = new Ac4Reader();

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45233b = new ParsableByteArray(Http2.INITIAL_MAX_FRAME_SIZE);

    /* JADX INFO: renamed from: c */
    private boolean f45234c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Extractor[] m38268f() {
        return new Extractor[]{new Ac4Extractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i3 = extractorInput.read(this.f45233b.m32857e(), 0, Http2.INITIAL_MAX_FRAME_SIZE);
        if (i3 == -1) {
            return -1;
        }
        this.f45233b.m32852U(0);
        this.f45233b.m32851T(i3);
        if (!this.f45234c) {
            this.f45232a.mo38264b(0L, 4);
            this.f45234c = true;
        }
        this.f45232a.mo38263a(this.f45233b);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        int i3 = 0;
        while (true) {
            extractorInput.peekFully(parsableByteArray.m32857e(), 0, 10);
            parsableByteArray.m32852U(0);
            if (parsableByteArray.m32842K() != 4801587) {
                break;
            }
            parsableByteArray.m32853V(3);
            int iM32838G = parsableByteArray.m32838G();
            i3 += iM32838G + 10;
            extractorInput.advancePeekPosition(iM32838G);
        }
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(i3);
        int i4 = i3;
        while (true) {
            int i5 = 0;
            while (true) {
                extractorInput.peekFully(parsableByteArray.m32857e(), 0, 7);
                parsableByteArray.m32852U(0);
                int iM32845N = parsableByteArray.m32845N();
                if (iM32845N == 44096 || iM32845N == 44097) {
                    i5++;
                    if (i5 >= 4) {
                        return true;
                    }
                    int iM37179e = Ac4Util.m37179e(parsableByteArray.m32857e(), iM32845N);
                    if (iM37179e == -1) {
                        return false;
                    }
                    extractorInput.advancePeekPosition(iM37179e - 7);
                }
            }
            extractorInput.resetPeekPosition();
            i4++;
            if (i4 - i3 >= 8192) {
                return false;
            }
            extractorInput.advancePeekPosition(i4);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f45232a.mo38265c(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.endTracks();
        extractorOutput.mo35208c(new SeekMap.Unseekable(C16907C.TIME_UNSET));
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f45234c = false;
        this.f45232a.seek();
    }
}
