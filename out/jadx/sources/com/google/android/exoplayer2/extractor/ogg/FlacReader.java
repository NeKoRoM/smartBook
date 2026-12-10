package com.google.android.exoplayer2.extractor.ogg;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class FlacReader extends StreamReader {

    /* JADX INFO: renamed from: n */
    private FlacStreamMetadata f75862n;

    /* JADX INFO: renamed from: o */
    private FlacOggSeeker f75863o;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class FlacOggSeeker implements OggSeeker {

        /* JADX INFO: renamed from: a */
        private FlacStreamMetadata f75864a;

        /* JADX INFO: renamed from: b */
        private FlacStreamMetadata.SeekTable f75865b;

        /* JADX INFO: renamed from: c */
        private long f75866c = -1;

        /* JADX INFO: renamed from: d */
        private long f75867d = -1;

        public FlacOggSeeker(FlacStreamMetadata flacStreamMetadata, FlacStreamMetadata.SeekTable seekTable) {
            this.f75864a = flacStreamMetadata;
            this.f75865b = seekTable;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: a */
        public long mo69782a(ExtractorInput extractorInput) {
            long j3 = this.f75867d;
            if (j3 < 0) {
                return -1L;
            }
            long j4 = -(j3 + 2);
            this.f75867d = -1L;
            return j4;
        }

        /* JADX INFO: renamed from: b */
        public void m69791b(long j3) {
            this.f75866c = j3;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public SeekMap createSeekMap() {
            Assertions.m73588g(this.f75866c != -1);
            return new FlacSeekTableSeekMap(this.f75864a, this.f75866c);
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        public void startSeek(long j3) {
            long[] jArr = this.f75865b.f75304a;
            this.f75867d = jArr[Util.m74033i(jArr, j3, true, true)];
        }
    }

    FlacReader() {
    }

    /* JADX INFO: renamed from: n */
    private int m69785n(ParsableByteArray parsableByteArray) {
        int i3 = (parsableByteArray.m73858e()[2] & 255) >> 4;
        if (i3 == 6 || i3 == 7) {
            parsableByteArray.m73854V(4);
            parsableByteArray.m73847O();
        }
        int iM69352j = FlacFrameReader.m69352j(parsableByteArray, i3);
        parsableByteArray.m73853U(0);
        return iM69352j;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m69786o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m69787p(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m73855a() >= 5 && parsableByteArray.m73840H() == 127 && parsableByteArray.m73842J() == 1179402563;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: f */
    protected long mo69788f(ParsableByteArray parsableByteArray) {
        if (m69786o(parsableByteArray.m73858e())) {
            return m69785n(parsableByteArray);
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: i */
    protected boolean mo69789i(ParsableByteArray parsableByteArray, long j3, StreamReader.SetupData setupData) {
        byte[] bArrM73858e = parsableByteArray.m73858e();
        FlacStreamMetadata flacStreamMetadata = this.f75862n;
        if (flacStreamMetadata == null) {
            FlacStreamMetadata flacStreamMetadata2 = new FlacStreamMetadata(bArrM73858e, 17);
            this.f75862n = flacStreamMetadata2;
            setupData.f75904a = flacStreamMetadata2.m69371g(Arrays.copyOfRange(bArrM73858e, 9, parsableByteArray.m73860g()), null);
            return true;
        }
        if ((bArrM73858e[0] & Ascii.DEL) == 3) {
            FlacStreamMetadata.SeekTable seekTableM69359g = FlacMetadataReader.m69359g(parsableByteArray);
            FlacStreamMetadata flacStreamMetadataM69367b = flacStreamMetadata.m69367b(seekTableM69359g);
            this.f75862n = flacStreamMetadataM69367b;
            this.f75863o = new FlacOggSeeker(flacStreamMetadataM69367b, seekTableM69359g);
            return true;
        }
        if (!m69786o(bArrM73858e)) {
            return true;
        }
        FlacOggSeeker flacOggSeeker = this.f75863o;
        if (flacOggSeeker != null) {
            flacOggSeeker.m69791b(j3);
            setupData.f75905b = this.f75863o;
        }
        Assertions.m73586e(setupData.f75904a);
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: l */
    protected void mo69790l(boolean z2) {
        super.mo69790l(z2);
        if (z2) {
            this.f75862n = null;
            this.f75863o = null;
        }
    }
}
