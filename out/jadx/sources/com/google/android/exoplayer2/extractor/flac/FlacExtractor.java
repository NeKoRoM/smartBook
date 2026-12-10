package com.google.android.exoplayer2.extractor.flac;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class FlacExtractor implements Extractor {

    /* JADX INFO: renamed from: o */
    public static final ExtractorsFactory f75424o = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.flac.b
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return FlacExtractor.m69467i();
        }
    };

    /* JADX INFO: renamed from: a */
    private final byte[] f75425a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75426b;

    /* JADX INFO: renamed from: c */
    private final boolean f75427c;

    /* JADX INFO: renamed from: d */
    private final FlacFrameReader.SampleNumberHolder f75428d;

    /* JADX INFO: renamed from: e */
    private ExtractorOutput f75429e;

    /* JADX INFO: renamed from: f */
    private TrackOutput f75430f;

    /* JADX INFO: renamed from: g */
    private int f75431g;

    /* JADX INFO: renamed from: h */
    private Metadata f75432h;

    /* JADX INFO: renamed from: i */
    private FlacStreamMetadata f75433i;

    /* JADX INFO: renamed from: j */
    private int f75434j;

    /* JADX INFO: renamed from: k */
    private int f75435k;

    /* JADX INFO: renamed from: l */
    private FlacBinarySearchSeeker f75436l;

    /* JADX INFO: renamed from: m */
    private int f75437m;

    /* JADX INFO: renamed from: n */
    private long f75438n;

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public FlacExtractor() {
        this(0);
    }

    public FlacExtractor(int i3) {
        this.f75425a = new byte[42];
        this.f75426b = new ParsableByteArray(new byte[32768], 0);
        this.f75427c = (i3 & 1) != 0;
        this.f75428d = new FlacFrameReader.SampleNumberHolder();
        this.f75431g = 0;
    }

    /* JADX INFO: renamed from: b */
    private long m69463b(ParsableByteArray parsableByteArray, boolean z2) {
        boolean zM69346d;
        Assertions.m73586e(this.f75433i);
        int iM73859f = parsableByteArray.m73859f();
        while (iM73859f <= parsableByteArray.m73860g() - 16) {
            parsableByteArray.m73853U(iM73859f);
            if (FlacFrameReader.m69346d(parsableByteArray, this.f75433i, this.f75435k, this.f75428d)) {
                parsableByteArray.m73853U(iM73859f);
                return this.f75428d.f75288a;
            }
            iM73859f++;
        }
        if (!z2) {
            parsableByteArray.m73853U(iM73859f);
            return -1L;
        }
        while (iM73859f <= parsableByteArray.m73860g() - this.f75434j) {
            parsableByteArray.m73853U(iM73859f);
            try {
                zM69346d = FlacFrameReader.m69346d(parsableByteArray, this.f75433i, this.f75435k, this.f75428d);
            } catch (IndexOutOfBoundsException unused) {
                zM69346d = false;
            }
            if (parsableByteArray.m73859f() <= parsableByteArray.m73860g() ? zM69346d : false) {
                parsableByteArray.m73853U(iM73859f);
                return this.f75428d.f75288a;
            }
            iM73859f++;
        }
        parsableByteArray.m73853U(parsableByteArray.m73860g());
        return -1L;
    }

    /* JADX INFO: renamed from: f */
    private void m69464f(ExtractorInput extractorInput) {
        this.f75435k = FlacMetadataReader.m69354b(extractorInput);
        ((ExtractorOutput) Util.m74036j(this.f75429e)).mo69328e(m69465g(extractorInput.getPosition(), extractorInput.getLength()));
        this.f75431g = 5;
    }

    /* JADX INFO: renamed from: g */
    private SeekMap m69465g(long j3, long j4) {
        Assertions.m73586e(this.f75433i);
        FlacStreamMetadata flacStreamMetadata = this.f75433i;
        if (flacStreamMetadata.f75302k != null) {
            return new FlacSeekTableSeekMap(flacStreamMetadata, j3);
        }
        if (j4 == -1 || flacStreamMetadata.f75301j <= 0) {
            return new SeekMap.Unseekable(flacStreamMetadata.m69370f());
        }
        FlacBinarySearchSeeker flacBinarySearchSeeker = new FlacBinarySearchSeeker(flacStreamMetadata, this.f75435k, j3, j4);
        this.f75436l = flacBinarySearchSeeker;
        return flacBinarySearchSeeker.m69265b();
    }

    /* JADX INFO: renamed from: h */
    private void m69466h(ExtractorInput extractorInput) {
        byte[] bArr = this.f75425a;
        extractorInput.peekFully(bArr, 0, bArr.length);
        extractorInput.resetPeekPosition();
        this.f75431g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Extractor[] m69467i() {
        return new Extractor[]{new FlacExtractor()};
    }

    /* JADX INFO: renamed from: j */
    private void m69468j() {
        ((TrackOutput) Util.m74036j(this.f75430f)).mo69333e((this.f75438n * 1000000) / ((long) ((FlacStreamMetadata) Util.m74036j(this.f75433i)).f75296e), 1, this.f75437m, 0, null);
    }

    /* JADX INFO: renamed from: k */
    private int m69469k(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z2;
        Assertions.m73586e(this.f75430f);
        Assertions.m73586e(this.f75433i);
        FlacBinarySearchSeeker flacBinarySearchSeeker = this.f75436l;
        if (flacBinarySearchSeeker != null && flacBinarySearchSeeker.m69267d()) {
            return this.f75436l.m69266c(extractorInput, positionHolder);
        }
        if (this.f75438n == -1) {
            this.f75438n = FlacFrameReader.m69351i(extractorInput, this.f75433i);
            return 0;
        }
        int iM73860g = this.f75426b.m73860g();
        if (iM73860g < 32768) {
            int i3 = extractorInput.read(this.f75426b.m73858e(), iM73860g, 32768 - iM73860g);
            z2 = i3 == -1;
            if (!z2) {
                this.f75426b.m73852T(iM73860g + i3);
            } else if (this.f75426b.m73855a() == 0) {
                m69468j();
                return -1;
            }
        } else {
            z2 = false;
        }
        int iM73859f = this.f75426b.m73859f();
        int i4 = this.f75437m;
        int i5 = this.f75434j;
        if (i4 < i5) {
            ParsableByteArray parsableByteArray = this.f75426b;
            parsableByteArray.m73854V(Math.min(i5 - i4, parsableByteArray.m73855a()));
        }
        long jM69463b = m69463b(this.f75426b, z2);
        int iM73859f2 = this.f75426b.m73859f() - iM73859f;
        this.f75426b.m73853U(iM73859f);
        this.f75430f.mo69331c(this.f75426b, iM73859f2);
        this.f75437m += iM73859f2;
        if (jM69463b != -1) {
            m69468j();
            this.f75437m = 0;
            this.f75438n = jM69463b;
        }
        if (this.f75426b.m73855a() < 16) {
            int iM73855a = this.f75426b.m73855a();
            System.arraycopy(this.f75426b.m73858e(), this.f75426b.m73859f(), this.f75426b.m73858e(), 0, iM73855a);
            this.f75426b.m73853U(0);
            this.f75426b.m73852T(iM73855a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    private void m69470l(ExtractorInput extractorInput) {
        this.f75432h = FlacMetadataReader.m69356d(extractorInput, !this.f75427c);
        this.f75431g = 1;
    }

    /* JADX INFO: renamed from: m */
    private void m69471m(ExtractorInput extractorInput) {
        FlacMetadataReader.FlacStreamMetadataHolder flacStreamMetadataHolder = new FlacMetadataReader.FlacStreamMetadataHolder(this.f75433i);
        boolean zM69357e = false;
        while (!zM69357e) {
            zM69357e = FlacMetadataReader.m69357e(extractorInput, flacStreamMetadataHolder);
            this.f75433i = (FlacStreamMetadata) Util.m74036j(flacStreamMetadataHolder.f75289a);
        }
        Assertions.m73586e(this.f75433i);
        this.f75434j = Math.max(this.f75433i.f75294c, 6);
        ((TrackOutput) Util.m74036j(this.f75430f)).mo69332d(this.f75433i.m69371g(this.f75425a, this.f75432h));
        this.f75431g = 4;
    }

    /* JADX INFO: renamed from: n */
    private void m69472n(ExtractorInput extractorInput) throws ParserException {
        FlacMetadataReader.m69361i(extractorInput);
        this.f75431g = 3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75429e = extractorOutput;
        this.f75430f = extractorOutput.track(0, 1);
        extractorOutput.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        FlacMetadataReader.m69355c(extractorInput, false);
        return FlacMetadataReader.m69353a(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int i3 = this.f75431g;
        if (i3 == 0) {
            m69470l(extractorInput);
            return 0;
        }
        if (i3 == 1) {
            m69466h(extractorInput);
            return 0;
        }
        if (i3 == 2) {
            m69472n(extractorInput);
            return 0;
        }
        if (i3 == 3) {
            m69471m(extractorInput);
            return 0;
        }
        if (i3 == 4) {
            m69464f(extractorInput);
            return 0;
        }
        if (i3 == 5) {
            return m69469k(extractorInput, positionHolder);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        if (j3 == 0) {
            this.f75431g = 0;
        } else {
            FlacBinarySearchSeeker flacBinarySearchSeeker = this.f75436l;
            if (flacBinarySearchSeeker != null) {
                flacBinarySearchSeeker.m69271h(j4);
            }
        }
        this.f75438n = j4 != 0 ? -1L : 0L;
        this.f75437m = 0;
        this.f75426b.m73849Q(0);
    }
}
