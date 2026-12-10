package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class FlacFrameReader {

    /* JADX INFO: loaded from: classes14.dex */
    public static final class SampleNumberHolder {

        /* JADX INFO: renamed from: a */
        public long f44031a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m37260a(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i3) {
        int iM37269j = m37269j(parsableByteArray, i3);
        return iM37269j != -1 && iM37269j <= flacStreamMetadata.f44036b;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m37261b(ParsableByteArray parsableByteArray, int i3) {
        return parsableByteArray.m32839H() == Util.m33028t(parsableByteArray.m32857e(), i3, parsableByteArray.m32858f() - 1, 0);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m37262c(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, boolean z2, SampleNumberHolder sampleNumberHolder) {
        try {
            long jM32846O = parsableByteArray.m32846O();
            if (!z2) {
                jM32846O *= (long) flacStreamMetadata.f44036b;
            }
            sampleNumberHolder.f44031a = jM32846O;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m37263d(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i3, SampleNumberHolder sampleNumberHolder) {
        int iM32858f = parsableByteArray.m32858f();
        long jM32841J = parsableByteArray.m32841J();
        long j3 = jM32841J >>> 16;
        if (j3 != i3) {
            return false;
        }
        return m37266g((int) (15 & (jM32841J >> 4)), flacStreamMetadata) && m37265f((int) ((jM32841J >> 1) & 7), flacStreamMetadata) && !(((jM32841J & 1) > 1L ? 1 : ((jM32841J & 1) == 1L ? 0 : -1)) == 0) && m37262c(parsableByteArray, flacStreamMetadata, ((j3 & 1) > 1L ? 1 : ((j3 & 1) == 1L ? 0 : -1)) == 0, sampleNumberHolder) && m37260a(parsableByteArray, flacStreamMetadata, (int) ((jM32841J >> 12) & 15)) && m37264e(parsableByteArray, flacStreamMetadata, (int) ((jM32841J >> 8) & 15)) && m37261b(parsableByteArray, iM32858f);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m37264e(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i3) {
        int i4 = flacStreamMetadata.f44039e;
        if (i3 == 0) {
            return true;
        }
        if (i3 <= 11) {
            return i3 == flacStreamMetadata.f44040f;
        }
        if (i3 == 12) {
            return parsableByteArray.m32839H() * 1000 == i4;
        }
        if (i3 > 14) {
            return false;
        }
        int iM32845N = parsableByteArray.m32845N();
        if (i3 == 14) {
            iM32845N *= 10;
        }
        return iM32845N == i4;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m37265f(int i3, FlacStreamMetadata flacStreamMetadata) {
        return i3 == 0 || i3 == flacStreamMetadata.f44043i;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m37266g(int i3, FlacStreamMetadata flacStreamMetadata) {
        if (i3 <= 7) {
            return i3 == flacStreamMetadata.f44041g - 1;
        }
        return i3 <= 10 && flacStreamMetadata.f44041g == 2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m37267h(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata, int i3, SampleNumberHolder sampleNumberHolder) {
        long peekPosition = extractorInput.getPeekPosition();
        byte[] bArr = new byte[2];
        extractorInput.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i3) {
            extractorInput.resetPeekPosition();
            extractorInput.advancePeekPosition((int) (peekPosition - extractorInput.getPosition()));
            return false;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        System.arraycopy(bArr, 0, parsableByteArray.m32857e(), 0, 2);
        parsableByteArray.m32851T(ExtractorUtil.m37257c(extractorInput, parsableByteArray.m32857e(), 2, 14));
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition((int) (peekPosition - extractorInput.getPosition()));
        return m37263d(parsableByteArray, flacStreamMetadata, i3, sampleNumberHolder);
    }

    /* JADX INFO: renamed from: i */
    public static long m37268i(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata) throws ParserException {
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        extractorInput.peekFully(bArr, 0, 1);
        boolean z2 = (bArr[0] & 1) == 1;
        extractorInput.advancePeekPosition(2);
        int i3 = z2 ? 7 : 6;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        parsableByteArray.m32851T(ExtractorUtil.m37257c(extractorInput, parsableByteArray.m32857e(), 0, i3));
        extractorInput.resetPeekPosition();
        SampleNumberHolder sampleNumberHolder = new SampleNumberHolder();
        if (m37262c(parsableByteArray, flacStreamMetadata, z2, sampleNumberHolder)) {
            return sampleNumberHolder.f44031a;
        }
        throw ParserException.m32133a(null, null);
    }

    /* JADX INFO: renamed from: j */
    public static int m37269j(ParsableByteArray parsableByteArray, int i3) {
        switch (i3) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i3 - 2);
            case 6:
                return parsableByteArray.m32839H() + 1;
            case 7:
                return parsableByteArray.m32845N() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i3 - 8);
            default:
                return -1;
        }
    }
}
