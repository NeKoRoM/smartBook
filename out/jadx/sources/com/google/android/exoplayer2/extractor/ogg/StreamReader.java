package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
abstract class StreamReader {

    /* JADX INFO: renamed from: b */
    private TrackOutput f75892b;

    /* JADX INFO: renamed from: c */
    private ExtractorOutput f75893c;

    /* JADX INFO: renamed from: d */
    private OggSeeker f75894d;

    /* JADX INFO: renamed from: e */
    private long f75895e;

    /* JADX INFO: renamed from: f */
    private long f75896f;

    /* JADX INFO: renamed from: g */
    private long f75897g;

    /* JADX INFO: renamed from: h */
    private int f75898h;

    /* JADX INFO: renamed from: i */
    private int f75899i;

    /* JADX INFO: renamed from: k */
    private long f75901k;

    /* JADX INFO: renamed from: l */
    private boolean f75902l;

    /* JADX INFO: renamed from: m */
    private boolean f75903m;

    /* JADX INFO: renamed from: a */
    private final OggPacket f75891a = new OggPacket();

    /* JADX INFO: renamed from: j */
    private SetupData f75900j = new SetupData();

    /* JADX INFO: loaded from: classes11.dex */
    static class SetupData {

        /* JADX INFO: renamed from: a */
        Format f75904a;

        /* JADX INFO: renamed from: b */
        OggSeeker f75905b;

        SetupData() {
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class UnseekableOggSeeker implements OggSeeker {
        private UnseekableOggSeeker() {
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: a */
        public long mo69782a(ExtractorInput extractorInput) {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public SeekMap createSeekMap() {
            return new SeekMap.Unseekable(C16907C.TIME_UNSET);
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public void startSeek(long j3) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m69808a() {
        Assertions.m73590i(this.f75892b);
        Util.m74036j(this.f75893c);
    }

    /* JADX INFO: renamed from: h */
    private boolean m69809h(ExtractorInput extractorInput) {
        while (this.f75891a.m69799d(extractorInput)) {
            this.f75901k = extractorInput.getPosition() - this.f75896f;
            if (!mo69789i(this.f75891a.m69798c(), this.f75896f, this.f75900j)) {
                return true;
            }
            this.f75896f = extractorInput.getPosition();
        }
        this.f75898h = 3;
        return false;
    }

    /* JADX INFO: renamed from: j */
    private int m69810j(ExtractorInput extractorInput) {
        if (!m69809h(extractorInput)) {
            return -1;
        }
        Format format = this.f75900j.f75904a;
        this.f75899i = format.f73577B;
        if (!this.f75903m) {
            this.f75892b.mo69332d(format);
            this.f75903m = true;
        }
        OggSeeker oggSeeker = this.f75900j.f75905b;
        if (oggSeeker != null) {
            this.f75894d = oggSeeker;
        } else if (extractorInput.getLength() == -1) {
            this.f75894d = new UnseekableOggSeeker();
        } else {
            OggPageHeader oggPageHeaderM69797b = this.f75891a.m69797b();
            this.f75894d = new DefaultOggSeeker(this, this.f75896f, extractorInput.getLength(), oggPageHeaderM69797b.f75884h + oggPageHeaderM69797b.f75885i, oggPageHeaderM69797b.f75879c, (oggPageHeaderM69797b.f75878b & 4) != 0);
        }
        this.f75898h = 2;
        this.f75891a.m69801f();
        return 0;
    }

    /* JADX INFO: renamed from: k */
    private int m69811k(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long jMo69782a = this.f75894d.mo69782a(extractorInput);
        if (jMo69782a >= 0) {
            positionHolder.f75315a = jMo69782a;
            return 1;
        }
        if (jMo69782a < -1) {
            mo69815e(-(jMo69782a + 2));
        }
        if (!this.f75902l) {
            this.f75893c.mo69328e((SeekMap) Assertions.m73590i(this.f75894d.createSeekMap()));
            this.f75902l = true;
        }
        if (this.f75901k <= 0 && !this.f75891a.m69799d(extractorInput)) {
            this.f75898h = 3;
            return -1;
        }
        this.f75901k = 0L;
        ParsableByteArray parsableByteArrayM69798c = this.f75891a.m69798c();
        long jMo69788f = mo69788f(parsableByteArrayM69798c);
        if (jMo69788f >= 0) {
            long j3 = this.f75897g;
            if (j3 + jMo69788f >= this.f75895e) {
                long jM69812b = m69812b(j3);
                this.f75892b.mo69331c(parsableByteArrayM69798c, parsableByteArrayM69798c.m73860g());
                this.f75892b.mo69333e(jM69812b, 1, parsableByteArrayM69798c.m73860g(), 0, null);
                this.f75895e = -1L;
            }
        }
        this.f75897g += jMo69788f;
        return 0;
    }

    /* JADX INFO: renamed from: b */
    protected long m69812b(long j3) {
        return (j3 * 1000000) / ((long) this.f75899i);
    }

    /* JADX INFO: renamed from: c */
    protected long m69813c(long j3) {
        return (((long) this.f75899i) * j3) / 1000000;
    }

    /* JADX INFO: renamed from: d */
    void m69814d(ExtractorOutput extractorOutput, TrackOutput trackOutput) {
        this.f75893c = extractorOutput;
        this.f75892b = trackOutput;
        mo69790l(true);
    }

    /* JADX INFO: renamed from: e */
    protected void mo69815e(long j3) {
        this.f75897g = j3;
    }

    /* JADX INFO: renamed from: f */
    protected abstract long mo69788f(ParsableByteArray parsableByteArray);

    /* JADX INFO: renamed from: g */
    final int m69816g(ExtractorInput extractorInput, PositionHolder positionHolder) {
        m69808a();
        int i3 = this.f75898h;
        if (i3 == 0) {
            return m69810j(extractorInput);
        }
        if (i3 == 1) {
            extractorInput.skipFully((int) this.f75896f);
            this.f75898h = 2;
            return 0;
        }
        if (i3 == 2) {
            Util.m74036j(this.f75894d);
            return m69811k(extractorInput, positionHolder);
        }
        if (i3 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: i */
    protected abstract boolean mo69789i(ParsableByteArray parsableByteArray, long j3, SetupData setupData);

    /* JADX INFO: renamed from: l */
    protected void mo69790l(boolean z2) {
        if (z2) {
            this.f75900j = new SetupData();
            this.f75896f = 0L;
            this.f75898h = 0;
        } else {
            this.f75898h = 1;
        }
        this.f75895e = -1L;
        this.f75897g = 0L;
    }

    /* JADX INFO: renamed from: m */
    final void m69817m(long j3, long j4) {
        this.f75891a.m69800e();
        if (j3 == 0) {
            mo69790l(!this.f75902l);
        } else if (this.f75898h != 0) {
            this.f75895e = m69813c(j4);
            ((OggSeeker) Util.m74036j(this.f75894d)).startSeek(this.f75895e);
            this.f75898h = 2;
        }
    }
}
