package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacMetadataReader;
import androidx.media3.extractor.FlacSeekTableSeekMap;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.SeekMap;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class FlacReader extends StreamReader {

    /* JADX INFO: renamed from: n */
    private FlacStreamMetadata f44770n;

    /* JADX INFO: renamed from: o */
    private FlacOggSeeker f44771o;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class FlacOggSeeker implements OggSeeker {

        /* JADX INFO: renamed from: a */
        private FlacStreamMetadata f44772a;

        /* JADX INFO: renamed from: b */
        private FlacStreamMetadata.SeekTable f44773b;

        /* JADX INFO: renamed from: c */
        private long f44774c = -1;

        /* JADX INFO: renamed from: d */
        private long f44775d = -1;

        public FlacOggSeeker(FlacStreamMetadata flacStreamMetadata, FlacStreamMetadata.SeekTable seekTable) {
            this.f44772a = flacStreamMetadata;
            this.f44773b = seekTable;
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: a */
        public long mo37847a(ExtractorInput extractorInput) {
            long j3 = this.f44775d;
            if (j3 < 0) {
                return -1L;
            }
            long j4 = -(j3 + 2);
            this.f44775d = -1L;
            return j4;
        }

        /* JADX INFO: renamed from: b */
        public void m37856b(long j3) {
            this.f44774c = j3;
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public SeekMap createSeekMap() {
            Assertions.m32646g(this.f44774c != -1);
            return new FlacSeekTableSeekMap(this.f44772a, this.f44774c);
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public void startSeek(long j3) {
            long[] jArr = this.f44773b.f44047a;
            this.f44775d = jArr[Util.m32996h(jArr, j3, true, true)];
        }
    }

    FlacReader() {
    }

    /* JADX INFO: renamed from: n */
    private int m37850n(ParsableByteArray parsableByteArray) {
        int i3 = (parsableByteArray.m32857e()[2] & 255) >> 4;
        if (i3 == 6 || i3 == 7) {
            parsableByteArray.m32853V(4);
            parsableByteArray.m32846O();
        }
        int iM37269j = FlacFrameReader.m37269j(parsableByteArray, i3);
        parsableByteArray.m32852U(0);
        return iM37269j;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m37851o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m37852p(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m32854a() >= 5 && parsableByteArray.m32839H() == 127 && parsableByteArray.m32841J() == 1179402563;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: f */
    protected long mo37853f(ParsableByteArray parsableByteArray) {
        if (m37851o(parsableByteArray.m32857e())) {
            return m37850n(parsableByteArray);
        }
        return -1L;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: h */
    protected boolean mo37854h(ParsableByteArray parsableByteArray, long j3, StreamReader.SetupData setupData) {
        byte[] bArrM32857e = parsableByteArray.m32857e();
        FlacStreamMetadata flacStreamMetadata = this.f44770n;
        if (flacStreamMetadata == null) {
            FlacStreamMetadata flacStreamMetadata2 = new FlacStreamMetadata(bArrM32857e, 17);
            this.f44770n = flacStreamMetadata2;
            setupData.f44812a = flacStreamMetadata2.m37288g(Arrays.copyOfRange(bArrM32857e, 9, parsableByteArray.m32859g()), null);
            return true;
        }
        if ((bArrM32857e[0] & Ascii.DEL) == 3) {
            FlacStreamMetadata.SeekTable seekTableM37275f = FlacMetadataReader.m37275f(parsableByteArray);
            FlacStreamMetadata flacStreamMetadataM37284b = flacStreamMetadata.m37284b(seekTableM37275f);
            this.f44770n = flacStreamMetadataM37284b;
            this.f44771o = new FlacOggSeeker(flacStreamMetadataM37284b, seekTableM37275f);
            return true;
        }
        if (!m37851o(bArrM32857e)) {
            return true;
        }
        FlacOggSeeker flacOggSeeker = this.f44771o;
        if (flacOggSeeker != null) {
            flacOggSeeker.m37856b(j3);
            setupData.f44813b = this.f44771o;
        }
        Assertions.m32644e(setupData.f44812a);
        return false;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: l */
    protected void mo37855l(boolean z2) {
        super.mo37855l(z2);
        if (z2) {
            this.f44770n = null;
            this.f44771o = null;
        }
    }
}
