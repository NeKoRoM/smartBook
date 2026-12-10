package androidx.media3.extractor.flac;

import android.net.Uri;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacMetadataReader;
import androidx.media3.extractor.FlacSeekTableSeekMap;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class FlacExtractor implements Extractor {

    /* JADX INFO: renamed from: o */
    public static final ExtractorsFactory f44203o = new ExtractorsFactory() { // from class: androidx.media3.extractor.flac.b
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return FlacExtractor.m37415j();
        }
    };

    /* JADX INFO: renamed from: a */
    private final byte[] f44204a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f44205b;

    /* JADX INFO: renamed from: c */
    private final boolean f44206c;

    /* JADX INFO: renamed from: d */
    private final FlacFrameReader.SampleNumberHolder f44207d;

    /* JADX INFO: renamed from: e */
    private ExtractorOutput f44208e;

    /* JADX INFO: renamed from: f */
    private TrackOutput f44209f;

    /* JADX INFO: renamed from: g */
    private int f44210g;

    /* JADX INFO: renamed from: h */
    private Metadata f44211h;

    /* JADX INFO: renamed from: i */
    private FlacStreamMetadata f44212i;

    /* JADX INFO: renamed from: j */
    private int f44213j;

    /* JADX INFO: renamed from: k */
    private int f44214k;

    /* JADX INFO: renamed from: l */
    private FlacBinarySearchSeeker f44215l;

    /* JADX INFO: renamed from: m */
    private int f44216m;

    /* JADX INFO: renamed from: n */
    private long f44217n;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public FlacExtractor() {
        this(0);
    }

    public FlacExtractor(int i3) {
        this.f44204a = new byte[42];
        this.f44205b = new ParsableByteArray(new byte[32768], 0);
        this.f44206c = (i3 & 1) != 0;
        this.f44207d = new FlacFrameReader.SampleNumberHolder();
        this.f44210g = 0;
    }

    /* JADX INFO: renamed from: f */
    private long m37411f(ParsableByteArray parsableByteArray, boolean z2) {
        boolean zM37263d;
        Assertions.m32644e(this.f44212i);
        int iM32858f = parsableByteArray.m32858f();
        while (iM32858f <= parsableByteArray.m32859g() - 16) {
            parsableByteArray.m32852U(iM32858f);
            if (FlacFrameReader.m37263d(parsableByteArray, this.f44212i, this.f44214k, this.f44207d)) {
                parsableByteArray.m32852U(iM32858f);
                return this.f44207d.f44031a;
            }
            iM32858f++;
        }
        if (!z2) {
            parsableByteArray.m32852U(iM32858f);
            return -1L;
        }
        while (iM32858f <= parsableByteArray.m32859g() - this.f44213j) {
            parsableByteArray.m32852U(iM32858f);
            try {
                zM37263d = FlacFrameReader.m37263d(parsableByteArray, this.f44212i, this.f44214k, this.f44207d);
            } catch (IndexOutOfBoundsException unused) {
                zM37263d = false;
            }
            if (parsableByteArray.m32858f() <= parsableByteArray.m32859g() ? zM37263d : false) {
                parsableByteArray.m32852U(iM32858f);
                return this.f44207d.f44031a;
            }
            iM32858f++;
        }
        parsableByteArray.m32852U(parsableByteArray.m32859g());
        return -1L;
    }

    /* JADX INFO: renamed from: g */
    private void m37412g(ExtractorInput extractorInput) {
        this.f44214k = FlacMetadataReader.m37271b(extractorInput);
        ((ExtractorOutput) Util.m32999i(this.f44208e)).mo35208c(m37413h(extractorInput.getPosition(), extractorInput.getLength()));
        this.f44210g = 5;
    }

    /* JADX INFO: renamed from: h */
    private SeekMap m37413h(long j3, long j4) {
        Assertions.m32644e(this.f44212i);
        FlacStreamMetadata flacStreamMetadata = this.f44212i;
        if (flacStreamMetadata.f44045k != null) {
            return new FlacSeekTableSeekMap(flacStreamMetadata, j3);
        }
        if (j4 == -1 || flacStreamMetadata.f44044j <= 0) {
            return new SeekMap.Unseekable(flacStreamMetadata.m37287f());
        }
        FlacBinarySearchSeeker flacBinarySearchSeeker = new FlacBinarySearchSeeker(flacStreamMetadata, this.f44214k, j3, j4);
        this.f44215l = flacBinarySearchSeeker;
        return flacBinarySearchSeeker.m37184b();
    }

    /* JADX INFO: renamed from: i */
    private void m37414i(ExtractorInput extractorInput) {
        byte[] bArr = this.f44204a;
        extractorInput.peekFully(bArr, 0, bArr.length);
        extractorInput.resetPeekPosition();
        this.f44210g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Extractor[] m37415j() {
        return new Extractor[]{new FlacExtractor()};
    }

    /* JADX INFO: renamed from: k */
    private void m37416k() {
        ((TrackOutput) Util.m32999i(this.f44209f)).mo35225f((this.f44217n * 1000000) / ((long) ((FlacStreamMetadata) Util.m32999i(this.f44212i)).f44039e), 1, this.f44216m, 0, null);
    }

    /* JADX INFO: renamed from: l */
    private int m37417l(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z2;
        Assertions.m32644e(this.f44209f);
        Assertions.m32644e(this.f44212i);
        FlacBinarySearchSeeker flacBinarySearchSeeker = this.f44215l;
        if (flacBinarySearchSeeker != null && flacBinarySearchSeeker.m37186d()) {
            return this.f44215l.m37185c(extractorInput, positionHolder);
        }
        if (this.f44217n == -1) {
            this.f44217n = FlacFrameReader.m37268i(extractorInput, this.f44212i);
            return 0;
        }
        int iM32859g = this.f44205b.m32859g();
        if (iM32859g < 32768) {
            int i3 = extractorInput.read(this.f44205b.m32857e(), iM32859g, 32768 - iM32859g);
            z2 = i3 == -1;
            if (!z2) {
                this.f44205b.m32851T(iM32859g + i3);
            } else if (this.f44205b.m32854a() == 0) {
                m37416k();
                return -1;
            }
        } else {
            z2 = false;
        }
        int iM32858f = this.f44205b.m32858f();
        int i4 = this.f44216m;
        int i5 = this.f44213j;
        if (i4 < i5) {
            ParsableByteArray parsableByteArray = this.f44205b;
            parsableByteArray.m32853V(Math.min(i5 - i4, parsableByteArray.m32854a()));
        }
        long jM37411f = m37411f(this.f44205b, z2);
        int iM32858f2 = this.f44205b.m32858f() - iM32858f;
        this.f44205b.m32852U(iM32858f);
        this.f44209f.mo35221b(this.f44205b, iM32858f2);
        this.f44216m += iM32858f2;
        if (jM37411f != -1) {
            m37416k();
            this.f44216m = 0;
            this.f44217n = jM37411f;
        }
        if (this.f44205b.m32854a() < 16) {
            int iM32854a = this.f44205b.m32854a();
            System.arraycopy(this.f44205b.m32857e(), this.f44205b.m32858f(), this.f44205b.m32857e(), 0, iM32854a);
            this.f44205b.m32852U(0);
            this.f44205b.m32851T(iM32854a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    private void m37418m(ExtractorInput extractorInput) {
        this.f44211h = FlacMetadataReader.m37273d(extractorInput, !this.f44206c);
        this.f44210g = 1;
    }

    /* JADX INFO: renamed from: n */
    private void m37419n(ExtractorInput extractorInput) {
        FlacMetadataReader.FlacStreamMetadataHolder flacStreamMetadataHolder = new FlacMetadataReader.FlacStreamMetadataHolder(this.f44212i);
        boolean zM37274e = false;
        while (!zM37274e) {
            zM37274e = FlacMetadataReader.m37274e(extractorInput, flacStreamMetadataHolder);
            this.f44212i = (FlacStreamMetadata) Util.m32999i(flacStreamMetadataHolder.f44032a);
        }
        Assertions.m32644e(this.f44212i);
        this.f44213j = Math.max(this.f44212i.f44037c, 6);
        ((TrackOutput) Util.m32999i(this.f44209f)).mo35223d(this.f44212i.m37288g(this.f44204a, this.f44211h));
        this.f44210g = 4;
    }

    /* JADX INFO: renamed from: o */
    private void m37420o(ExtractorInput extractorInput) throws ParserException {
        FlacMetadataReader.m37278i(extractorInput);
        this.f44210g = 3;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int i3 = this.f44210g;
        if (i3 == 0) {
            m37418m(extractorInput);
            return 0;
        }
        if (i3 == 1) {
            m37414i(extractorInput);
            return 0;
        }
        if (i3 == 2) {
            m37420o(extractorInput);
            return 0;
        }
        if (i3 == 3) {
            m37419n(extractorInput);
            return 0;
        }
        if (i3 == 4) {
            m37412g(extractorInput);
            return 0;
        }
        if (i3 == 5) {
            return m37417l(extractorInput, positionHolder);
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        FlacMetadataReader.m37272c(extractorInput, false);
        return FlacMetadataReader.m37270a(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44208e = extractorOutput;
        this.f44209f = extractorOutput.track(0, 1);
        extractorOutput.endTracks();
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        if (j3 == 0) {
            this.f44210g = 0;
        } else {
            FlacBinarySearchSeeker flacBinarySearchSeeker = this.f44215l;
            if (flacBinarySearchSeeker != null) {
                flacBinarySearchSeeker.m37190h(j4);
            }
        }
        this.f44217n = j4 != 0 ? -1L : 0L;
        this.f44216m = 0;
        this.f44205b.m32848Q(0);
    }
}
