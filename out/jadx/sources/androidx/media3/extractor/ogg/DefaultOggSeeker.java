package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes13.dex */
final class DefaultOggSeeker implements OggSeeker {

    /* JADX INFO: renamed from: a */
    private final OggPageHeader f44757a;

    /* JADX INFO: renamed from: b */
    private final long f44758b;

    /* JADX INFO: renamed from: c */
    private final long f44759c;

    /* JADX INFO: renamed from: d */
    private final StreamReader f44760d;

    /* JADX INFO: renamed from: e */
    private int f44761e;

    /* JADX INFO: renamed from: f */
    private long f44762f;

    /* JADX INFO: renamed from: g */
    private long f44763g;

    /* JADX INFO: renamed from: h */
    private long f44764h;

    /* JADX INFO: renamed from: i */
    private long f44765i;

    /* JADX INFO: renamed from: j */
    private long f44766j;

    /* JADX INFO: renamed from: k */
    private long f44767k;

    /* JADX INFO: renamed from: l */
    private long f44768l;

    /* JADX INFO: loaded from: classes11.dex */
    private final class OggSeekMap implements SeekMap {
        private OggSeekMap() {
        }

        @Override // androidx.media3.extractor.SeekMap
        public long getDurationUs() {
            return DefaultOggSeeker.this.f44760d.m37877b(DefaultOggSeeker.this.f44762f);
        }

        @Override // androidx.media3.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            return new SeekMap.SeekPoints(new SeekPoint(j3, Util.m33022q((DefaultOggSeeker.this.f44758b + BigInteger.valueOf(DefaultOggSeeker.this.f44760d.m37878c(j3)).multiply(BigInteger.valueOf(DefaultOggSeeker.this.f44759c - DefaultOggSeeker.this.f44758b)).divide(BigInteger.valueOf(DefaultOggSeeker.this.f44762f)).longValue()) - 30000, DefaultOggSeeker.this.f44758b, DefaultOggSeeker.this.f44759c - 1)));
        }

        @Override // androidx.media3.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }
    }

    public DefaultOggSeeker(StreamReader streamReader, long j3, long j4, long j5, long j6, boolean z2) {
        Assertions.m32640a(j3 >= 0 && j4 > j3);
        this.f44760d = streamReader;
        this.f44758b = j3;
        this.f44759c = j4;
        if (j5 == j4 - j3 || z2) {
            this.f44762f = j6;
            this.f44761e = 4;
        } else {
            this.f44761e = 0;
        }
        this.f44757a = new OggPageHeader();
    }

    /* JADX INFO: renamed from: g */
    private long m37845g(ExtractorInput extractorInput) throws IOException {
        if (this.f44765i == this.f44766j) {
            return -1L;
        }
        long position = extractorInput.getPosition();
        if (!this.f44757a.m37870d(extractorInput, this.f44766j)) {
            long j3 = this.f44765i;
            if (j3 != position) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f44757a.m37867a(extractorInput, false);
        extractorInput.resetPeekPosition();
        long j4 = this.f44764h;
        OggPageHeader oggPageHeader = this.f44757a;
        long j5 = oggPageHeader.f44787c;
        long j6 = j4 - j5;
        int i3 = oggPageHeader.f44792h + oggPageHeader.f44793i;
        if (0 <= j6 && j6 < 72000) {
            return -1L;
        }
        if (j6 < 0) {
            this.f44766j = position;
            this.f44768l = j5;
        } else {
            this.f44765i = extractorInput.getPosition() + ((long) i3);
            this.f44767k = this.f44757a.f44787c;
        }
        long j7 = this.f44766j;
        long j8 = this.f44765i;
        if (j7 - j8 < 100000) {
            this.f44766j = j8;
            return j8;
        }
        long position2 = extractorInput.getPosition() - (((long) i3) * (j6 <= 0 ? 2L : 1L));
        long j9 = this.f44766j;
        long j10 = this.f44765i;
        return Util.m33022q(position2 + ((j6 * (j9 - j10)) / (this.f44768l - this.f44767k)), j10, j9 - 1);
    }

    /* JADX INFO: renamed from: i */
    private void m37846i(ExtractorInput extractorInput) throws ParserException {
        while (true) {
            this.f44757a.m37869c(extractorInput);
            this.f44757a.m37867a(extractorInput, false);
            OggPageHeader oggPageHeader = this.f44757a;
            if (oggPageHeader.f44787c > this.f44764h) {
                extractorInput.resetPeekPosition();
                return;
            } else {
                extractorInput.skipFully(oggPageHeader.f44792h + oggPageHeader.f44793i);
                this.f44765i = extractorInput.getPosition();
                this.f44767k = this.f44757a.f44787c;
            }
        }
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    /* JADX INFO: renamed from: a */
    public long mo37847a(ExtractorInput extractorInput) throws IOException {
        int i3 = this.f44761e;
        if (i3 == 0) {
            long position = extractorInput.getPosition();
            this.f44763g = position;
            this.f44761e = 1;
            long j3 = this.f44759c - 65307;
            if (j3 > position) {
                return j3;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                long jM37845g = m37845g(extractorInput);
                if (jM37845g != -1) {
                    return jM37845g;
                }
                this.f44761e = 3;
            } else if (i3 != 3) {
                if (i3 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m37846i(extractorInput);
            this.f44761e = 4;
            return -(this.f44767k + 2);
        }
        this.f44762f = m37849h(extractorInput);
        this.f44761e = 4;
        return this.f44763g;
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public OggSeekMap createSeekMap() {
        if (this.f44762f != 0) {
            return new OggSeekMap();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    long m37849h(ExtractorInput extractorInput) throws ParserException, EOFException {
        this.f44757a.m37868b();
        if (!this.f44757a.m37869c(extractorInput)) {
            throw new EOFException();
        }
        this.f44757a.m37867a(extractorInput, false);
        OggPageHeader oggPageHeader = this.f44757a;
        extractorInput.skipFully(oggPageHeader.f44792h + oggPageHeader.f44793i);
        long j3 = this.f44757a.f44787c;
        while (true) {
            OggPageHeader oggPageHeader2 = this.f44757a;
            if ((oggPageHeader2.f44786b & 4) == 4 || !oggPageHeader2.m37869c(extractorInput) || extractorInput.getPosition() >= this.f44759c || !this.f44757a.m37867a(extractorInput, true)) {
                break;
            }
            OggPageHeader oggPageHeader3 = this.f44757a;
            if (!ExtractorUtil.m37259e(extractorInput, oggPageHeader3.f44792h + oggPageHeader3.f44793i)) {
                break;
            }
            j3 = this.f44757a.f44787c;
        }
        return j3;
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    public void startSeek(long j3) {
        this.f44764h = Util.m33022q(j3, 0L, this.f44762f - 1);
        this.f44761e = 2;
        this.f44765i = this.f44758b;
        this.f44766j = this.f44759c;
        this.f44767k = 0L;
        this.f44768l = this.f44762f;
    }
}
