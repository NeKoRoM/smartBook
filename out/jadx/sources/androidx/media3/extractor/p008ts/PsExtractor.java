package androidx.media3.extractor.p008ts;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class PsExtractor implements Extractor {

    /* JADX INFO: renamed from: l */
    public static final ExtractorsFactory f45496l = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.d
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return PsExtractor.m38393f();
        }
    };

    /* JADX INFO: renamed from: a */
    private final TimestampAdjuster f45497a;

    /* JADX INFO: renamed from: b */
    private final SparseArray f45498b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f45499c;

    /* JADX INFO: renamed from: d */
    private final PsDurationReader f45500d;

    /* JADX INFO: renamed from: e */
    private boolean f45501e;

    /* JADX INFO: renamed from: f */
    private boolean f45502f;

    /* JADX INFO: renamed from: g */
    private boolean f45503g;

    /* JADX INFO: renamed from: h */
    private long f45504h;

    /* JADX INFO: renamed from: i */
    private PsBinarySearchSeeker f45505i;

    /* JADX INFO: renamed from: j */
    private ExtractorOutput f45506j;

    /* JADX INFO: renamed from: k */
    private boolean f45507k;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class PesReader {

        /* JADX INFO: renamed from: a */
        private final ElementaryStreamReader f45508a;

        /* JADX INFO: renamed from: b */
        private final TimestampAdjuster f45509b;

        /* JADX INFO: renamed from: c */
        private final ParsableBitArray f45510c = new ParsableBitArray(new byte[64]);

        /* JADX INFO: renamed from: d */
        private boolean f45511d;

        /* JADX INFO: renamed from: e */
        private boolean f45512e;

        /* JADX INFO: renamed from: f */
        private boolean f45513f;

        /* JADX INFO: renamed from: g */
        private int f45514g;

        /* JADX INFO: renamed from: h */
        private long f45515h;

        public PesReader(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.f45508a = elementaryStreamReader;
            this.f45509b = timestampAdjuster;
        }

        /* JADX INFO: renamed from: b */
        private void m38395b() {
            this.f45510c.m32826r(8);
            this.f45511d = this.f45510c.m32815g();
            this.f45512e = this.f45510c.m32815g();
            this.f45510c.m32826r(6);
            this.f45514g = this.f45510c.m32816h(8);
        }

        /* JADX INFO: renamed from: c */
        private void m38396c() {
            this.f45515h = 0L;
            if (this.f45511d) {
                this.f45510c.m32826r(4);
                long jM32816h = ((long) this.f45510c.m32816h(3)) << 30;
                this.f45510c.m32826r(1);
                long jM32816h2 = jM32816h | ((long) (this.f45510c.m32816h(15) << 15));
                this.f45510c.m32826r(1);
                long jM32816h3 = jM32816h2 | ((long) this.f45510c.m32816h(15));
                this.f45510c.m32826r(1);
                if (!this.f45513f && this.f45512e) {
                    this.f45510c.m32826r(4);
                    long jM32816h4 = ((long) this.f45510c.m32816h(3)) << 30;
                    this.f45510c.m32826r(1);
                    long jM32816h5 = jM32816h4 | ((long) (this.f45510c.m32816h(15) << 15));
                    this.f45510c.m32826r(1);
                    long jM32816h6 = jM32816h5 | ((long) this.f45510c.m32816h(15));
                    this.f45510c.m32826r(1);
                    this.f45509b.m32906b(jM32816h6);
                    this.f45513f = true;
                }
                this.f45515h = this.f45509b.m32906b(jM32816h3);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m38397a(ParsableByteArray parsableByteArray) {
            parsableByteArray.m32863l(this.f45510c.f39910a, 0, 3);
            this.f45510c.m32824p(0);
            m38395b();
            parsableByteArray.m32863l(this.f45510c.f39910a, 0, this.f45514g);
            this.f45510c.m32824p(0);
            m38396c();
            this.f45508a.mo38264b(this.f45515h, 4);
            this.f45508a.mo38263a(parsableByteArray);
            this.f45508a.mo38266d(false);
        }

        /* JADX INFO: renamed from: d */
        public void m38398d() {
            this.f45513f = false;
            this.f45508a.seek();
        }
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    public PsExtractor(TimestampAdjuster timestampAdjuster) {
        this.f45497a = timestampAdjuster;
        this.f45499c = new ParsableByteArray(4096);
        this.f45498b = new SparseArray();
        this.f45500d = new PsDurationReader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Extractor[] m38393f() {
        return new Extractor[]{new PsExtractor()};
    }

    /* JADX INFO: renamed from: g */
    private void m38394g(long j3) {
        if (this.f45507k) {
            return;
        }
        this.f45507k = true;
        if (this.f45500d.m38388c() == C16907C.TIME_UNSET) {
            this.f45506j.mo35208c(new SeekMap.Unseekable(this.f45500d.m38388c()));
            return;
        }
        PsBinarySearchSeeker psBinarySearchSeeker = new PsBinarySearchSeeker(this.f45500d.m38389d(), this.f45500d.m38388c(), j3);
        this.f45505i = psBinarySearchSeeker;
        this.f45506j.mo35208c(psBinarySearchSeeker.m37184b());
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        ElementaryStreamReader h262Reader;
        Assertions.m32648i(this.f45506j);
        long length = extractorInput.getLength();
        if (length != -1 && !this.f45500d.m38390e()) {
            return this.f45500d.m38391g(extractorInput, positionHolder);
        }
        m38394g(length);
        PsBinarySearchSeeker psBinarySearchSeeker = this.f45505i;
        if (psBinarySearchSeeker != null && psBinarySearchSeeker.m37186d()) {
            return this.f45505i.m37185c(extractorInput, positionHolder);
        }
        extractorInput.resetPeekPosition();
        long peekPosition = length != -1 ? length - extractorInput.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !extractorInput.peekFully(this.f45499c.m32857e(), 0, 4, true)) {
            return -1;
        }
        this.f45499c.m32852U(0);
        int iM32867q = this.f45499c.m32867q();
        if (iM32867q == 441) {
            return -1;
        }
        if (iM32867q == 442) {
            extractorInput.peekFully(this.f45499c.m32857e(), 0, 10);
            this.f45499c.m32852U(9);
            extractorInput.skipFully((this.f45499c.m32839H() & 7) + 14);
            return 0;
        }
        if (iM32867q == 443) {
            extractorInput.peekFully(this.f45499c.m32857e(), 0, 2);
            this.f45499c.m32852U(0);
            extractorInput.skipFully(this.f45499c.m32845N() + 6);
            return 0;
        }
        if (((iM32867q & (-256)) >> 8) != 1) {
            extractorInput.skipFully(1);
            return 0;
        }
        int i3 = iM32867q & 255;
        PesReader pesReader = (PesReader) this.f45498b.get(i3);
        if (!this.f45501e) {
            if (pesReader == null) {
                if (i3 == 189) {
                    h262Reader = new Ac3Reader();
                    this.f45502f = true;
                    this.f45504h = extractorInput.getPosition();
                } else if ((iM32867q & 224) == 192) {
                    h262Reader = new MpegAudioReader();
                    this.f45502f = true;
                    this.f45504h = extractorInput.getPosition();
                } else if ((iM32867q & com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    h262Reader = new H262Reader();
                    this.f45503g = true;
                    this.f45504h = extractorInput.getPosition();
                } else {
                    h262Reader = null;
                }
                if (h262Reader != null) {
                    h262Reader.mo38265c(this.f45506j, new TsPayloadReader.TrackIdGenerator(i3, 256));
                    pesReader = new PesReader(h262Reader, this.f45497a);
                    this.f45498b.put(i3, pesReader);
                }
            }
            if (extractorInput.getPosition() > ((this.f45502f && this.f45503g) ? this.f45504h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f45501e = true;
                this.f45506j.endTracks();
            }
        }
        extractorInput.peekFully(this.f45499c.m32857e(), 0, 2);
        this.f45499c.m32852U(0);
        int iM32845N = this.f45499c.m32845N() + 6;
        if (pesReader == null) {
            extractorInput.skipFully(iM32845N);
        } else {
            this.f45499c.m32848Q(iM32845N);
            extractorInput.readFully(this.f45499c.m32857e(), 0, iM32845N);
            this.f45499c.m32852U(6);
            pesReader.m38397a(this.f45499c);
            ParsableByteArray parsableByteArray = this.f45499c;
            parsableByteArray.m32851T(parsableByteArray.m32855b());
        }
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        byte[] bArr = new byte[14];
        extractorInput.peekFully(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        extractorInput.advancePeekPosition(bArr[13] & 7);
        extractorInput.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f45506j = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        boolean z2 = this.f45497a.m32910f() == C16907C.TIME_UNSET;
        if (!z2) {
            long jM32908d = this.f45497a.m32908d();
            z2 = (jM32908d == C16907C.TIME_UNSET || jM32908d == 0 || jM32908d == j4) ? false : true;
        }
        if (z2) {
            this.f45497a.m32912i(j4);
        }
        PsBinarySearchSeeker psBinarySearchSeeker = this.f45505i;
        if (psBinarySearchSeeker != null) {
            psBinarySearchSeeker.m37190h(j4);
        }
        for (int i3 = 0; i3 < this.f45498b.size(); i3++) {
            ((PesReader) this.f45498b.valueAt(i3)).m38398d();
        }
    }
}
