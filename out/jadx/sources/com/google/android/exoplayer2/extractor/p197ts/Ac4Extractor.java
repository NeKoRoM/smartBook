package com.google.android.exoplayer2.extractor.p197ts;

import android.net.Uri;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class Ac4Extractor implements Extractor {

    /* JADX INFO: renamed from: d */
    public static final ExtractorsFactory f75932d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.b
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Ac4Extractor.m69832b();
        }
    };

    /* JADX INFO: renamed from: a */
    private final Ac4Reader f75933a = new Ac4Reader();

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75934b = new ParsableByteArray(Http2.INITIAL_MAX_FRAME_SIZE);

    /* JADX INFO: renamed from: c */
    private boolean f75935c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Extractor[] m69832b() {
        return new Extractor[]{new Ac4Extractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75933a.mo69830d(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.endTracks();
        extractorOutput.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        int i3 = 0;
        while (true) {
            extractorInput.peekFully(parsableByteArray.m73858e(), 0, 10);
            parsableByteArray.m73853U(0);
            if (parsableByteArray.m73843K() != 4801587) {
                break;
            }
            parsableByteArray.m73854V(3);
            int iM73839G = parsableByteArray.m73839G();
            i3 += iM73839G + 10;
            extractorInput.advancePeekPosition(iM73839G);
        }
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(i3);
        int i4 = i3;
        while (true) {
            int i5 = 0;
            while (true) {
                extractorInput.peekFully(parsableByteArray.m73858e(), 0, 7);
                parsableByteArray.m73853U(0);
                int iM73846N = parsableByteArray.m73846N();
                if (iM73846N == 44096 || iM73846N == 44097) {
                    i5++;
                    if (i5 >= 4) {
                        return true;
                    }
                    int iM68663e = Ac4Util.m68663e(parsableByteArray.m73858e(), iM73846N);
                    if (iM68663e == -1) {
                        return false;
                    }
                    extractorInput.advancePeekPosition(iM68663e - 7);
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

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i3 = extractorInput.read(this.f75934b.m73858e(), 0, Http2.INITIAL_MAX_FRAME_SIZE);
        if (i3 == -1) {
            return -1;
        }
        this.f75934b.m73853U(0);
        this.f75934b.m73852T(i3);
        if (!this.f75935c) {
            this.f75933a.mo69828b(0L, 4);
            this.f75935c = true;
        }
        this.f75933a.mo69829c(this.f75934b);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75935c = false;
        this.f75933a.seek();
    }
}
