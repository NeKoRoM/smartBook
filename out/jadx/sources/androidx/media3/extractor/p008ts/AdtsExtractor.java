package androidx.media3.extractor.p008ts;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class AdtsExtractor implements Extractor {

    /* JADX INFO: renamed from: m */
    public static final ExtractorsFactory f45248m = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.c
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return AdtsExtractor.m38276i();
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f45249a;

    /* JADX INFO: renamed from: b */
    private final AdtsReader f45250b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f45251c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f45252d;

    /* JADX INFO: renamed from: e */
    private final ParsableBitArray f45253e;

    /* JADX INFO: renamed from: f */
    private ExtractorOutput f45254f;

    /* JADX INFO: renamed from: g */
    private long f45255g;

    /* JADX INFO: renamed from: h */
    private long f45256h;

    /* JADX INFO: renamed from: i */
    private int f45257i;

    /* JADX INFO: renamed from: j */
    private boolean f45258j;

    /* JADX INFO: renamed from: k */
    private boolean f45259k;

    /* JADX INFO: renamed from: l */
    private boolean f45260l;

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public AdtsExtractor() {
        this(0);
    }

    public AdtsExtractor(int i3) {
        this.f45249a = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f45250b = new AdtsReader(true);
        this.f45251c = new ParsableByteArray(C13781a.f101803n);
        this.f45257i = -1;
        this.f45256h = -1L;
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        this.f45252d = parsableByteArray;
        this.f45253e = new ParsableBitArray(parsableByteArray.m32857e());
    }

    /* JADX INFO: renamed from: f */
    private void m38273f(ExtractorInput extractorInput) throws ParserException {
        if (this.f45258j) {
            return;
        }
        this.f45257i = -1;
        extractorInput.resetPeekPosition();
        long j3 = 0;
        if (extractorInput.getPosition() == 0) {
            m38278k(extractorInput);
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            try {
                if (extractorInput.peekFully(this.f45252d.m32857e(), 0, 2, true)) {
                    this.f45252d.m32852U(0);
                    if (!AdtsReader.m38285l(this.f45252d.m32845N())) {
                        break;
                    }
                    if (extractorInput.peekFully(this.f45252d.m32857e(), 0, 4, true)) {
                        this.f45253e.m32824p(14);
                        int iM32816h = this.f45253e.m32816h(13);
                        if (iM32816h <= 6) {
                            this.f45258j = true;
                            throw ParserException.m32133a("Malformed ADTS stream", null);
                        }
                        j3 += (long) iM32816h;
                        i4++;
                        if (i4 != 1000 && extractorInput.advancePeekPosition(iM32816h - 6, true)) {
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
            this.f45257i = (int) (j3 / ((long) i3));
        } else {
            this.f45257i = -1;
        }
        this.f45258j = true;
    }

    /* JADX INFO: renamed from: g */
    private static int m38274g(int i3, long j3) {
        return (int) ((((long) i3) * 8000000) / j3);
    }

    /* JADX INFO: renamed from: h */
    private SeekMap m38275h(long j3, boolean z2) {
        return new ConstantBitrateSeekMap(j3, this.f45256h, m38274g(this.f45257i, this.f45250b.m38296j()), this.f45257i, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Extractor[] m38276i() {
        return new Extractor[]{new AdtsExtractor()};
    }

    /* JADX INFO: renamed from: j */
    private void m38277j(long j3, boolean z2) {
        if (this.f45260l) {
            return;
        }
        boolean z3 = (this.f45249a & 1) != 0 && this.f45257i > 0;
        if (z3 && this.f45250b.m38296j() == C16907C.TIME_UNSET && !z2) {
            return;
        }
        if (!z3 || this.f45250b.m38296j() == C16907C.TIME_UNSET) {
            this.f45254f.mo35208c(new SeekMap.Unseekable(C16907C.TIME_UNSET));
        } else {
            this.f45254f.mo35208c(m38275h(j3, (this.f45249a & 2) != 0));
        }
        this.f45260l = true;
    }

    /* JADX INFO: renamed from: k */
    private int m38278k(ExtractorInput extractorInput) {
        int i3 = 0;
        while (true) {
            extractorInput.peekFully(this.f45252d.m32857e(), 0, 10);
            this.f45252d.m32852U(0);
            if (this.f45252d.m32842K() != 4801587) {
                break;
            }
            this.f45252d.m32853V(3);
            int iM32838G = this.f45252d.m32838G();
            i3 += iM32838G + 10;
            extractorInput.advancePeekPosition(iM32838G);
        }
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(i3);
        if (this.f45256h == -1) {
            this.f45256h = i3;
        }
        return i3;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        Assertions.m32648i(this.f45254f);
        long length = extractorInput.getLength();
        int i3 = this.f45249a;
        if ((i3 & 2) != 0 || ((i3 & 1) != 0 && length != -1)) {
            m38273f(extractorInput);
        }
        int i4 = extractorInput.read(this.f45251c.m32857e(), 0, C13781a.f101803n);
        boolean z2 = i4 == -1;
        m38277j(length, z2);
        if (z2) {
            return -1;
        }
        this.f45251c.m32852U(0);
        this.f45251c.m32851T(i4);
        if (!this.f45259k) {
            this.f45250b.mo38264b(this.f45255g, 4);
            this.f45259k = true;
        }
        this.f45250b.mo38263a(this.f45251c);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        int iM38278k = m38278k(extractorInput);
        int i3 = iM38278k;
        int i4 = 0;
        int i5 = 0;
        do {
            extractorInput.peekFully(this.f45252d.m32857e(), 0, 2);
            this.f45252d.m32852U(0);
            if (AdtsReader.m38285l(this.f45252d.m32845N())) {
                i4++;
                if (i4 >= 4 && i5 > 188) {
                    return true;
                }
                extractorInput.peekFully(this.f45252d.m32857e(), 0, 4);
                this.f45253e.m32824p(14);
                int iM32816h = this.f45253e.m32816h(13);
                if (iM32816h <= 6) {
                    i3++;
                    extractorInput.resetPeekPosition();
                    extractorInput.advancePeekPosition(i3);
                } else {
                    extractorInput.advancePeekPosition(iM32816h - 6);
                    i5 += iM32816h;
                }
            } else {
                i3++;
                extractorInput.resetPeekPosition();
                extractorInput.advancePeekPosition(i3);
            }
            i4 = 0;
            i5 = 0;
        } while (i3 - iM38278k < 8192);
        return false;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f45254f = extractorOutput;
        this.f45250b.mo38265c(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.endTracks();
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f45259k = false;
        this.f45250b.seek();
        this.f45255g = j4;
    }
}
