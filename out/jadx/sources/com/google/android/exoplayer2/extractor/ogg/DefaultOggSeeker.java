package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class DefaultOggSeeker implements OggSeeker {

    /* JADX INFO: renamed from: a */
    private final OggPageHeader f75849a;

    /* JADX INFO: renamed from: b */
    private final long f75850b;

    /* JADX INFO: renamed from: c */
    private final long f75851c;

    /* JADX INFO: renamed from: d */
    private final StreamReader f75852d;

    /* JADX INFO: renamed from: e */
    private int f75853e;

    /* JADX INFO: renamed from: f */
    private long f75854f;

    /* JADX INFO: renamed from: g */
    private long f75855g;

    /* JADX INFO: renamed from: h */
    private long f75856h;

    /* JADX INFO: renamed from: i */
    private long f75857i;

    /* JADX INFO: renamed from: j */
    private long f75858j;

    /* JADX INFO: renamed from: k */
    private long f75859k;

    /* JADX INFO: renamed from: l */
    private long f75860l;

    /* JADX INFO: loaded from: classes11.dex */
    private final class OggSeekMap implements SeekMap {
        private OggSeekMap() {
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return DefaultOggSeeker.this.f75852d.m69812b(DefaultOggSeeker.this.f75854f);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            return new SeekMap.SeekPoints(new SeekPoint(j3, Util.m74052r((DefaultOggSeeker.this.f75850b + BigInteger.valueOf(DefaultOggSeeker.this.f75852d.m69813c(j3)).multiply(BigInteger.valueOf(DefaultOggSeeker.this.f75851c - DefaultOggSeeker.this.f75850b)).divide(BigInteger.valueOf(DefaultOggSeeker.this.f75854f)).longValue()) - 30000, DefaultOggSeeker.this.f75850b, DefaultOggSeeker.this.f75851c - 1)));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }
    }

    public DefaultOggSeeker(StreamReader streamReader, long j3, long j4, long j5, long j6, boolean z2) {
        Assertions.m73582a(j3 >= 0 && j4 > j3);
        this.f75852d = streamReader;
        this.f75850b = j3;
        this.f75851c = j4;
        if (j5 == j4 - j3 || z2) {
            this.f75854f = j6;
            this.f75853e = 4;
        } else {
            this.f75853e = 0;
        }
        this.f75849a = new OggPageHeader();
    }

    /* JADX INFO: renamed from: g */
    private long m69780g(ExtractorInput extractorInput) throws IOException {
        if (this.f75857i == this.f75858j) {
            return -1L;
        }
        long position = extractorInput.getPosition();
        if (!this.f75849a.m69805d(extractorInput, this.f75858j)) {
            long j3 = this.f75857i;
            if (j3 != position) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f75849a.m69802a(extractorInput, false);
        extractorInput.resetPeekPosition();
        long j4 = this.f75856h;
        OggPageHeader oggPageHeader = this.f75849a;
        long j5 = oggPageHeader.f75879c;
        long j6 = j4 - j5;
        int i3 = oggPageHeader.f75884h + oggPageHeader.f75885i;
        if (0 <= j6 && j6 < 72000) {
            return -1L;
        }
        if (j6 < 0) {
            this.f75858j = position;
            this.f75860l = j5;
        } else {
            this.f75857i = extractorInput.getPosition() + ((long) i3);
            this.f75859k = this.f75849a.f75879c;
        }
        long j7 = this.f75858j;
        long j8 = this.f75857i;
        if (j7 - j8 < 100000) {
            this.f75858j = j8;
            return j8;
        }
        long position2 = extractorInput.getPosition() - (((long) i3) * (j6 <= 0 ? 2L : 1L));
        long j9 = this.f75858j;
        long j10 = this.f75857i;
        return Util.m74052r(position2 + ((j6 * (j9 - j10)) / (this.f75860l - this.f75859k)), j10, j9 - 1);
    }

    /* JADX INFO: renamed from: i */
    private void m69781i(ExtractorInput extractorInput) throws ParserException {
        while (true) {
            this.f75849a.m69804c(extractorInput);
            this.f75849a.m69802a(extractorInput, false);
            OggPageHeader oggPageHeader = this.f75849a;
            if (oggPageHeader.f75879c > this.f75856h) {
                extractorInput.resetPeekPosition();
                return;
            } else {
                extractorInput.skipFully(oggPageHeader.f75884h + oggPageHeader.f75885i);
                this.f75857i = extractorInput.getPosition();
                this.f75859k = this.f75849a.f75879c;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    /* JADX INFO: renamed from: a */
    public long mo69782a(ExtractorInput extractorInput) throws IOException {
        int i3 = this.f75853e;
        if (i3 == 0) {
            long position = extractorInput.getPosition();
            this.f75855g = position;
            this.f75853e = 1;
            long j3 = this.f75851c - 65307;
            if (j3 > position) {
                return j3;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                long jM69780g = m69780g(extractorInput);
                if (jM69780g != -1) {
                    return jM69780g;
                }
                this.f75853e = 3;
            } else if (i3 != 3) {
                if (i3 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m69781i(extractorInput);
            this.f75853e = 4;
            return -(this.f75859k + 2);
        }
        this.f75854f = m69784h(extractorInput);
        this.f75853e = 4;
        return this.f75855g;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public OggSeekMap createSeekMap() {
        if (this.f75854f != 0) {
            return new OggSeekMap();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    long m69784h(ExtractorInput extractorInput) throws ParserException, EOFException {
        this.f75849a.m69803b();
        if (!this.f75849a.m69804c(extractorInput)) {
            throw new EOFException();
        }
        this.f75849a.m69802a(extractorInput, false);
        OggPageHeader oggPageHeader = this.f75849a;
        extractorInput.skipFully(oggPageHeader.f75884h + oggPageHeader.f75885i);
        long j3 = this.f75849a.f75879c;
        while (true) {
            OggPageHeader oggPageHeader2 = this.f75849a;
            if ((oggPageHeader2.f75878b & 4) == 4 || !oggPageHeader2.m69804c(extractorInput) || extractorInput.getPosition() >= this.f75851c || !this.f75849a.m69802a(extractorInput, true)) {
                break;
            }
            OggPageHeader oggPageHeader3 = this.f75849a;
            if (!ExtractorUtil.m69342e(extractorInput, oggPageHeader3.f75884h + oggPageHeader3.f75885i)) {
                break;
            }
            j3 = this.f75849a.f75879c;
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    public void startSeek(long j3) {
        this.f75856h = Util.m74052r(j3, 0L, this.f75854f - 1);
        this.f75853e = 2;
        this.f75857i = this.f75850b;
        this.f75858j = this.f75851c;
        this.f75859k = 0L;
        this.f75860l = this.f75854f;
    }
}
