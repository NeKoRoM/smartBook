package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
abstract class StreamReader {

    /* JADX INFO: renamed from: b */
    private TrackOutput f44800b;

    /* JADX INFO: renamed from: c */
    private ExtractorOutput f44801c;

    /* JADX INFO: renamed from: d */
    private OggSeeker f44802d;

    /* JADX INFO: renamed from: e */
    private long f44803e;

    /* JADX INFO: renamed from: f */
    private long f44804f;

    /* JADX INFO: renamed from: g */
    private long f44805g;

    /* JADX INFO: renamed from: h */
    private int f44806h;

    /* JADX INFO: renamed from: i */
    private int f44807i;

    /* JADX INFO: renamed from: k */
    private long f44809k;

    /* JADX INFO: renamed from: l */
    private boolean f44810l;

    /* JADX INFO: renamed from: m */
    private boolean f44811m;

    /* JADX INFO: renamed from: a */
    private final OggPacket f44799a = new OggPacket();

    /* JADX INFO: renamed from: j */
    private SetupData f44808j = new SetupData();

    /* JADX INFO: loaded from: classes11.dex */
    static class SetupData {

        /* JADX INFO: renamed from: a */
        Format f44812a;

        /* JADX INFO: renamed from: b */
        OggSeeker f44813b;

        SetupData() {
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class UnseekableOggSeeker implements OggSeeker {
        private UnseekableOggSeeker() {
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: a */
        public long mo37847a(ExtractorInput extractorInput) {
            return -1L;
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public SeekMap createSeekMap() {
            return new SeekMap.Unseekable(C16907C.TIME_UNSET);
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public void startSeek(long j3) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37873a() {
        Assertions.m32648i(this.f44800b);
        Util.m32999i(this.f44801c);
    }

    /* JADX INFO: renamed from: i */
    private boolean m37874i(ExtractorInput extractorInput) {
        while (this.f44799a.m37864d(extractorInput)) {
            this.f44809k = extractorInput.getPosition() - this.f44804f;
            if (!mo37854h(this.f44799a.m37863c(), this.f44804f, this.f44808j)) {
                return true;
            }
            this.f44804f = extractorInput.getPosition();
        }
        this.f44806h = 3;
        return false;
    }

    /* JADX INFO: renamed from: j */
    private int m37875j(ExtractorInput extractorInput) {
        if (!m37874i(extractorInput)) {
            return -1;
        }
        Format format = this.f44808j.f44812a;
        this.f44807i = format.f38926B;
        if (!this.f44811m) {
            this.f44800b.mo35223d(format);
            this.f44811m = true;
        }
        OggSeeker oggSeeker = this.f44808j.f44813b;
        if (oggSeeker != null) {
            this.f44802d = oggSeeker;
        } else if (extractorInput.getLength() == -1) {
            this.f44802d = new UnseekableOggSeeker();
        } else {
            OggPageHeader oggPageHeaderM37862b = this.f44799a.m37862b();
            this.f44802d = new DefaultOggSeeker(this, this.f44804f, extractorInput.getLength(), oggPageHeaderM37862b.f44792h + oggPageHeaderM37862b.f44793i, oggPageHeaderM37862b.f44787c, (oggPageHeaderM37862b.f44786b & 4) != 0);
        }
        this.f44806h = 2;
        this.f44799a.m37866f();
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private int m37876k(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long jMo37847a = this.f44802d.mo37847a(extractorInput);
        if (jMo37847a >= 0) {
            positionHolder.f44084a = jMo37847a;
            return 1;
        }
        if (jMo37847a < -1) {
            mo37880e(-(jMo37847a + 2));
        }
        if (!this.f44810l) {
            this.f44801c.mo35208c((SeekMap) Assertions.m32648i(this.f44802d.createSeekMap()));
            this.f44810l = true;
        }
        if (this.f44809k <= 0 && !this.f44799a.m37864d(extractorInput)) {
            this.f44806h = 3;
            return -1;
        }
        this.f44809k = 0L;
        ParsableByteArray parsableByteArrayM37863c = this.f44799a.m37863c();
        long jMo37853f = mo37853f(parsableByteArrayM37863c);
        if (jMo37853f >= 0) {
            long j3 = this.f44805g;
            if (j3 + jMo37853f >= this.f44803e) {
                long jM37877b = m37877b(j3);
                this.f44800b.mo35221b(parsableByteArrayM37863c, parsableByteArrayM37863c.m32859g());
                this.f44800b.mo35225f(jM37877b, 1, parsableByteArrayM37863c.m32859g(), 0, null);
                this.f44803e = -1L;
            }
        }
        this.f44805g += jMo37853f;
        return 0;
    }

    /* JADX INFO: renamed from: b */
    protected long m37877b(long j3) {
        return (j3 * 1000000) / ((long) this.f44807i);
    }

    /* JADX INFO: renamed from: c */
    protected long m37878c(long j3) {
        return (((long) this.f44807i) * j3) / 1000000;
    }

    /* JADX INFO: renamed from: d */
    void m37879d(ExtractorOutput extractorOutput, TrackOutput trackOutput) {
        this.f44801c = extractorOutput;
        this.f44800b = trackOutput;
        mo37855l(true);
    }

    /* JADX INFO: renamed from: e */
    protected void mo37880e(long j3) {
        this.f44805g = j3;
    }

    /* JADX INFO: renamed from: f */
    protected abstract long mo37853f(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: g */
    final int m37881g(ExtractorInput extractorInput, PositionHolder positionHolder) {
        m37873a();
        int i3 = this.f44806h;
        if (i3 == 0) {
            return m37875j(extractorInput);
        }
        if (i3 == 1) {
            extractorInput.skipFully((int) this.f44804f);
            this.f44806h = 2;
            return 0;
        }
        if (i3 == 2) {
            Util.m32999i(this.f44802d);
            return m37876k(extractorInput, positionHolder);
        }
        if (i3 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: h */
    protected abstract boolean mo37854h(ParsableByteArray parsableByteArray, long j3, SetupData setupData);

    /* JADX INFO: renamed from: l */
    protected void mo37855l(boolean z2) {
        if (z2) {
            this.f44808j = new SetupData();
            this.f44804f = 0L;
            this.f44806h = 0;
        } else {
            this.f44806h = 1;
        }
        this.f44803e = -1L;
        this.f44805g = 0L;
    }

    /* JADX INFO: renamed from: m */
    final void m37882m(long j3, long j4) {
        this.f44799a.m37865e();
        if (j3 == 0) {
            mo37855l(!this.f44810l);
        } else if (this.f44806h != 0) {
            this.f44803e = m37878c(j4);
            ((OggSeeker) Util.m32999i(this.f44802d)).startSeek(this.f44803e);
            this.f44806h = 2;
        }
    }
}
