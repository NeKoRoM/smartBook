package com.google.android.exoplayer2.extractor.p197ts;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class AdtsExtractor implements Extractor {

    /* JADX INFO: renamed from: m */
    public static final ExtractorsFactory f75949m = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.c
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return AdtsExtractor.m69840h();
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f75950a;

    /* JADX INFO: renamed from: b */
    private final AdtsReader f75951b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f75952c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f75953d;

    /* JADX INFO: renamed from: e */
    private final ParsableBitArray f75954e;

    /* JADX INFO: renamed from: f */
    private ExtractorOutput f75955f;

    /* JADX INFO: renamed from: g */
    private long f75956g;

    /* JADX INFO: renamed from: h */
    private long f75957h;

    /* JADX INFO: renamed from: i */
    private int f75958i;

    /* JADX INFO: renamed from: j */
    private boolean f75959j;

    /* JADX INFO: renamed from: k */
    private boolean f75960k;

    /* JADX INFO: renamed from: l */
    private boolean f75961l;

    /* JADX INFO: loaded from: classes13.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public AdtsExtractor() {
        this(0);
    }

    public AdtsExtractor(int i3) {
        this.f75950a = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f75951b = new AdtsReader(true);
        this.f75952c = new ParsableByteArray(C13781a.f101803n);
        this.f75958i = -1;
        this.f75957h = -1L;
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        this.f75953d = parsableByteArray;
        this.f75954e = new ParsableBitArray(parsableByteArray.m73858e());
    }

    /* JADX INFO: renamed from: b */
    private void m69837b(ExtractorInput extractorInput) throws ParserException {
        if (this.f75959j) {
            return;
        }
        this.f75958i = -1;
        extractorInput.resetPeekPosition();
        long j3 = 0;
        if (extractorInput.getPosition() == 0) {
            m69842j(extractorInput);
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            try {
                if (extractorInput.peekFully(this.f75953d.m73858e(), 0, 2, true)) {
                    this.f75953d.m73853U(0);
                    if (!AdtsReader.m69849k(this.f75953d.m73846N())) {
                        break;
                    }
                    if (extractorInput.peekFully(this.f75953d.m73858e(), 0, 4, true)) {
                        this.f75954e.m73825p(14);
                        int iM73817h = this.f75954e.m73817h(13);
                        if (iM73817h <= 6) {
                            this.f75959j = true;
                            throw ParserException.m67974a("Malformed ADTS stream", null);
                        }
                        j3 += (long) iM73817h;
                        i4++;
                        if (i4 != 1000 && extractorInput.advancePeekPosition(iM73817h - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i3 = i4;
            break;
        }
        extractorInput.resetPeekPosition();
        if (i3 > 0) {
            this.f75958i = (int) (j3 / ((long) i3));
        } else {
            this.f75958i = -1;
        }
        this.f75959j = true;
    }

    /* JADX INFO: renamed from: f */
    private static int m69838f(int i3, long j3) {
        return (int) ((((long) i3) * 8000000) / j3);
    }

    /* JADX INFO: renamed from: g */
    private SeekMap m69839g(long j3, boolean z2) {
        return new ConstantBitrateSeekMap(j3, this.f75957h, m69838f(this.f75958i, this.f75951b.m69860i()), this.f75958i, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Extractor[] m69840h() {
        return new Extractor[]{new AdtsExtractor()};
    }

    /* JADX INFO: renamed from: i */
    private void m69841i(long j3, boolean z2) {
        if (this.f75961l) {
            return;
        }
        boolean z3 = (this.f75950a & 1) != 0 && this.f75958i > 0;
        if (z3 && this.f75951b.m69860i() == C16907C.TIME_UNSET && !z2) {
            return;
        }
        if (!z3 || this.f75951b.m69860i() == C16907C.TIME_UNSET) {
            this.f75955f.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
        } else {
            this.f75955f.mo69328e(m69839g(j3, (this.f75950a & 2) != 0));
        }
        this.f75961l = true;
    }

    /* JADX INFO: renamed from: j */
    private int m69842j(ExtractorInput extractorInput) {
        int i3 = 0;
        while (true) {
            extractorInput.peekFully(this.f75953d.m73858e(), 0, 10);
            this.f75953d.m73853U(0);
            if (this.f75953d.m73843K() != 4801587) {
                break;
            }
            this.f75953d.m73854V(3);
            int iM73839G = this.f75953d.m73839G();
            i3 += iM73839G + 10;
            extractorInput.advancePeekPosition(iM73839G);
        }
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(i3);
        if (this.f75957h == -1) {
            this.f75957h = i3;
        }
        return i3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75955f = extractorOutput;
        this.f75951b.mo69830d(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        int iM69842j = m69842j(extractorInput);
        int i3 = iM69842j;
        int i4 = 0;
        int i5 = 0;
        do {
            extractorInput.peekFully(this.f75953d.m73858e(), 0, 2);
            this.f75953d.m73853U(0);
            if (AdtsReader.m69849k(this.f75953d.m73846N())) {
                i4++;
                if (i4 >= 4 && i5 > 188) {
                    return true;
                }
                extractorInput.peekFully(this.f75953d.m73858e(), 0, 4);
                this.f75954e.m73825p(14);
                int iM73817h = this.f75954e.m73817h(13);
                if (iM73817h <= 6) {
                    i3++;
                    extractorInput.resetPeekPosition();
                    extractorInput.advancePeekPosition(i3);
                } else {
                    extractorInput.advancePeekPosition(iM73817h - 6);
                    i5 += iM73817h;
                }
            } else {
                i3++;
                extractorInput.resetPeekPosition();
                extractorInput.advancePeekPosition(i3);
            }
            i4 = 0;
            i5 = 0;
        } while (i3 - iM69842j < 8192);
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        Assertions.m73590i(this.f75955f);
        long length = extractorInput.getLength();
        int i3 = this.f75950a;
        if ((i3 & 2) != 0 || ((i3 & 1) != 0 && length != -1)) {
            m69837b(extractorInput);
        }
        int i4 = extractorInput.read(this.f75952c.m73858e(), 0, C13781a.f101803n);
        boolean z2 = i4 == -1;
        m69841i(length, z2);
        if (z2) {
            return -1;
        }
        this.f75952c.m73853U(0);
        this.f75952c.m73852T(i4);
        if (!this.f75960k) {
            this.f75951b.mo69828b(this.f75956g, 4);
            this.f75960k = true;
        }
        this.f75951b.mo69829c(this.f75952c);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75960k = false;
        this.f75951b.seek();
        this.f75956g = j4;
    }
}
