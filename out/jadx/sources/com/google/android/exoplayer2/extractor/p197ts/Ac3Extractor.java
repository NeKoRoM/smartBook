package com.google.android.exoplayer2.extractor.p197ts;

import android.net.Uri;
import com.google.android.exoplayer2.audio.Ac3Util;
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

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class Ac3Extractor implements Extractor {

    /* JADX INFO: renamed from: d */
    public static final ExtractorsFactory f75916d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Ac3Extractor.m69824b();
        }
    };

    /* JADX INFO: renamed from: a */
    private final Ac3Reader f75917a = new Ac3Reader();

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75918b = new ParsableByteArray(2786);

    /* JADX INFO: renamed from: c */
    private boolean f75919c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Extractor[] m69824b() {
        return new Extractor[]{new Ac3Extractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75917a.mo69830d(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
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
                extractorInput.peekFully(parsableByteArray.m73858e(), 0, 6);
                parsableByteArray.m73853U(0);
                if (parsableByteArray.m73846N() != 2935) {
                    break;
                }
                i5++;
                if (i5 >= 4) {
                    return true;
                }
                int iM68655g = Ac3Util.m68655g(parsableByteArray.m73858e());
                if (iM68655g == -1) {
                    return false;
                }
                extractorInput.advancePeekPosition(iM68655g - 6);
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
        int i3 = extractorInput.read(this.f75918b.m73858e(), 0, 2786);
        if (i3 == -1) {
            return -1;
        }
        this.f75918b.m73853U(0);
        this.f75918b.m73852T(i3);
        if (!this.f75919c) {
            this.f75917a.mo69828b(0L, 4);
            this.f75919c = true;
        }
        this.f75917a.mo69829c(this.f75918b);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75919c = false;
        this.f75917a.seek();
    }
}
