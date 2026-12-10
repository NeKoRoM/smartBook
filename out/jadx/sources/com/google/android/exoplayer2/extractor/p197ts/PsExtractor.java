package com.google.android.exoplayer2.extractor.p197ts;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class PsExtractor implements Extractor {

    /* JADX INFO: renamed from: l */
    public static final ExtractorsFactory f76196l = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.d
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return PsExtractor.m69955b();
        }
    };

    /* JADX INFO: renamed from: a */
    private final TimestampAdjuster f76197a;

    /* JADX INFO: renamed from: b */
    private final SparseArray f76198b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f76199c;

    /* JADX INFO: renamed from: d */
    private final PsDurationReader f76200d;

    /* JADX INFO: renamed from: e */
    private boolean f76201e;

    /* JADX INFO: renamed from: f */
    private boolean f76202f;

    /* JADX INFO: renamed from: g */
    private boolean f76203g;

    /* JADX INFO: renamed from: h */
    private long f76204h;

    /* JADX INFO: renamed from: i */
    private PsBinarySearchSeeker f76205i;

    /* JADX INFO: renamed from: j */
    private ExtractorOutput f76206j;

    /* JADX INFO: renamed from: k */
    private boolean f76207k;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class PesReader {

        /* JADX INFO: renamed from: a */
        private final ElementaryStreamReader f76208a;

        /* JADX INFO: renamed from: b */
        private final TimestampAdjuster f76209b;

        /* JADX INFO: renamed from: c */
        private final ParsableBitArray f76210c = new ParsableBitArray(new byte[64]);

        /* JADX INFO: renamed from: d */
        private boolean f76211d;

        /* JADX INFO: renamed from: e */
        private boolean f76212e;

        /* JADX INFO: renamed from: f */
        private boolean f76213f;

        /* JADX INFO: renamed from: g */
        private int f76214g;

        /* JADX INFO: renamed from: h */
        private long f76215h;

        public PesReader(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.f76208a = elementaryStreamReader;
            this.f76209b = timestampAdjuster;
        }

        /* JADX INFO: renamed from: b */
        private void m69957b() {
            this.f76210c.m73827r(8);
            this.f76211d = this.f76210c.m73816g();
            this.f76212e = this.f76210c.m73816g();
            this.f76210c.m73827r(6);
            this.f76214g = this.f76210c.m73817h(8);
        }

        /* JADX INFO: renamed from: c */
        private void m69958c() {
            this.f76215h = 0L;
            if (this.f76211d) {
                this.f76210c.m73827r(4);
                long jM73817h = ((long) this.f76210c.m73817h(3)) << 30;
                this.f76210c.m73827r(1);
                long jM73817h2 = jM73817h | ((long) (this.f76210c.m73817h(15) << 15));
                this.f76210c.m73827r(1);
                long jM73817h3 = jM73817h2 | ((long) this.f76210c.m73817h(15));
                this.f76210c.m73827r(1);
                if (!this.f76213f && this.f76212e) {
                    this.f76210c.m73827r(4);
                    long jM73817h4 = ((long) this.f76210c.m73817h(3)) << 30;
                    this.f76210c.m73827r(1);
                    long jM73817h5 = jM73817h4 | ((long) (this.f76210c.m73817h(15) << 15));
                    this.f76210c.m73827r(1);
                    long jM73817h6 = jM73817h5 | ((long) this.f76210c.m73817h(15));
                    this.f76210c.m73827r(1);
                    this.f76209b.m73941b(jM73817h6);
                    this.f76213f = true;
                }
                this.f76215h = this.f76209b.m73941b(jM73817h3);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m69959a(ParsableByteArray parsableByteArray) {
            parsableByteArray.m73864l(this.f76210c.f80562a, 0, 3);
            this.f76210c.m73825p(0);
            m69957b();
            parsableByteArray.m73864l(this.f76210c.f80562a, 0, this.f76214g);
            this.f76210c.m73825p(0);
            m69958c();
            this.f76208a.mo69828b(this.f76215h, 4);
            this.f76208a.mo69829c(parsableByteArray);
            this.f76208a.packetFinished();
        }

        /* JADX INFO: renamed from: d */
        public void m69960d() {
            this.f76213f = false;
            this.f76208a.seek();
        }
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    public PsExtractor(TimestampAdjuster timestampAdjuster) {
        this.f76197a = timestampAdjuster;
        this.f76199c = new ParsableByteArray(4096);
        this.f76198b = new SparseArray();
        this.f76200d = new PsDurationReader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Extractor[] m69955b() {
        return new Extractor[]{new PsExtractor()};
    }

    /* JADX INFO: renamed from: f */
    private void m69956f(long j3) {
        if (this.f76207k) {
            return;
        }
        this.f76207k = true;
        if (this.f76200d.m69950c() == C16907C.TIME_UNSET) {
            this.f76206j.mo69328e(new SeekMap.Unseekable(this.f76200d.m69950c()));
            return;
        }
        PsBinarySearchSeeker psBinarySearchSeeker = new PsBinarySearchSeeker(this.f76200d.m69951d(), this.f76200d.m69950c(), j3);
        this.f76205i = psBinarySearchSeeker;
        this.f76206j.mo69328e(psBinarySearchSeeker.m69265b());
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f76206j = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        byte[] bArr = new byte[14];
        extractorInput.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        extractorInput.advancePeekPosition(bArr[13] & 7);
        extractorInput.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
        ElementaryStreamReader h262Reader;
        Assertions.m73590i(this.f76206j);
        long length = extractorInput.getLength();
        if (length != -1 && !this.f76200d.m69952e()) {
            return this.f76200d.m69953g(extractorInput, positionHolder);
        }
        m69956f(length);
        PsBinarySearchSeeker psBinarySearchSeeker = this.f76205i;
        if (psBinarySearchSeeker != null && psBinarySearchSeeker.m69267d()) {
            return this.f76205i.m69266c(extractorInput, positionHolder);
        }
        extractorInput.resetPeekPosition();
        long peekPosition = length != -1 ? length - extractorInput.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !extractorInput.peekFully(this.f76199c.m73858e(), 0, 4, true)) {
            return -1;
        }
        this.f76199c.m73853U(0);
        int iM73868q = this.f76199c.m73868q();
        if (iM73868q == 441) {
            return -1;
        }
        if (iM73868q == 442) {
            extractorInput.peekFully(this.f76199c.m73858e(), 0, 10);
            this.f76199c.m73853U(9);
            extractorInput.skipFully((this.f76199c.m73840H() & 7) + 14);
            return 0;
        }
        if (iM73868q == 443) {
            extractorInput.peekFully(this.f76199c.m73858e(), 0, 2);
            this.f76199c.m73853U(0);
            extractorInput.skipFully(this.f76199c.m73846N() + 6);
            return 0;
        }
        if (((iM73868q & (-256)) >> 8) != 1) {
            extractorInput.skipFully(1);
            return 0;
        }
        int i3 = iM73868q & 255;
        PesReader pesReader = (PesReader) this.f76198b.get(i3);
        if (!this.f76201e) {
            if (pesReader == null) {
                if (i3 == 189) {
                    h262Reader = new Ac3Reader();
                    this.f76202f = true;
                    this.f76204h = extractorInput.getPosition();
                } else if ((iM73868q & 224) == 192) {
                    h262Reader = new MpegAudioReader();
                    this.f76202f = true;
                    this.f76204h = extractorInput.getPosition();
                } else if ((iM73868q & com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    h262Reader = new H262Reader();
                    this.f76203g = true;
                    this.f76204h = extractorInput.getPosition();
                } else {
                    h262Reader = null;
                }
                if (h262Reader != null) {
                    h262Reader.mo69830d(this.f76206j, new TsPayloadReader.TrackIdGenerator(i3, 256));
                    pesReader = new PesReader(h262Reader, this.f76197a);
                    this.f76198b.put(i3, pesReader);
                }
            }
            if (extractorInput.getPosition() > ((this.f76202f && this.f76203g) ? this.f76204h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f76201e = true;
                this.f76206j.endTracks();
            }
        }
        extractorInput.peekFully(this.f76199c.m73858e(), 0, 2);
        this.f76199c.m73853U(0);
        int iM73846N = this.f76199c.m73846N() + 6;
        if (pesReader == null) {
            extractorInput.skipFully(iM73846N);
        } else {
            this.f76199c.m73849Q(iM73846N);
            extractorInput.readFully(this.f76199c.m73858e(), 0, iM73846N);
            this.f76199c.m73853U(6);
            pesReader.m69959a(this.f76199c);
            ParsableByteArray parsableByteArray = this.f76199c;
            parsableByteArray.m73852T(parsableByteArray.m73856b());
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        boolean z2 = this.f76197a.m73944e() == C16907C.TIME_UNSET;
        if (!z2) {
            long jM73942c = this.f76197a.m73942c();
            z2 = (jM73942c == C16907C.TIME_UNSET || jM73942c == 0 || jM73942c == j4) ? false : true;
        }
        if (z2) {
            this.f76197a.m73946h(j4);
        }
        PsBinarySearchSeeker psBinarySearchSeeker = this.f76205i;
        if (psBinarySearchSeeker != null) {
            psBinarySearchSeeker.m69271h(j4);
        }
        for (int i3 = 0; i3 < this.f76198b.size(); i3++) {
            ((PesReader) this.f76198b.valueAt(i3)).m69960d();
        }
    }
}
