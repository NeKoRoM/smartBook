package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class FlacFrameReader {

    public static final class SampleNumberHolder {

        /* JADX INFO: renamed from: a */
        public long f75288a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m69343a(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i3) {
        int iM69352j = m69352j(parsableByteArray, i3);
        return iM69352j != -1 && iM69352j <= flacStreamMetadata.f75293b;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m69344b(ParsableByteArray parsableByteArray, int i3) {
        return parsableByteArray.m73840H() == Util.m74058u(parsableByteArray.m73858e(), i3, parsableByteArray.m73859f() - 1, 0);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m69345c(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, boolean z2, SampleNumberHolder sampleNumberHolder) {
        try {
            long jM73847O = parsableByteArray.m73847O();
            if (!z2) {
                jM73847O *= (long) flacStreamMetadata.f75293b;
            }
            sampleNumberHolder.f75288a = jM73847O;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m69346d(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i3, SampleNumberHolder sampleNumberHolder) {
        int iM73859f = parsableByteArray.m73859f();
        long jM73842J = parsableByteArray.m73842J();
        long j3 = jM73842J >>> 16;
        if (j3 != i3) {
            return false;
        }
        return m69349g((int) (15 & (jM73842J >> 4)), flacStreamMetadata) && m69348f((int) ((jM73842J >> 1) & 7), flacStreamMetadata) && !(((jM73842J & 1) > 1L ? 1 : ((jM73842J & 1) == 1L ? 0 : -1)) == 0) && m69345c(parsableByteArray, flacStreamMetadata, ((j3 & 1) > 1L ? 1 : ((j3 & 1) == 1L ? 0 : -1)) == 0, sampleNumberHolder) && m69343a(parsableByteArray, flacStreamMetadata, (int) ((jM73842J >> 12) & 15)) && m69347e(parsableByteArray, flacStreamMetadata, (int) ((jM73842J >> 8) & 15)) && m69344b(parsableByteArray, iM73859f);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m69347e(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i3) {
        int i4 = flacStreamMetadata.f75296e;
        if (i3 == 0) {
            return true;
        }
        if (i3 <= 11) {
            return i3 == flacStreamMetadata.f75297f;
        }
        if (i3 == 12) {
            return parsableByteArray.m73840H() * 1000 == i4;
        }
        if (i3 > 14) {
            return false;
        }
        int iM73846N = parsableByteArray.m73846N();
        if (i3 == 14) {
            iM73846N *= 10;
        }
        return iM73846N == i4;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m69348f(int i3, FlacStreamMetadata flacStreamMetadata) {
        return i3 == 0 || i3 == flacStreamMetadata.f75300i;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m69349g(int i3, FlacStreamMetadata flacStreamMetadata) {
        if (i3 <= 7) {
            return i3 == flacStreamMetadata.f75298g - 1;
        }
        return i3 <= 10 && flacStreamMetadata.f75298g == 2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m69350h(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata, int i3, SampleNumberHolder sampleNumberHolder) {
        long peekPosition = extractorInput.getPeekPosition();
        byte[] bArr = new byte[2];
        extractorInput.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i3) {
            extractorInput.resetPeekPosition();
            extractorInput.advancePeekPosition((int) (peekPosition - extractorInput.getPosition()));
            return false;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        System.arraycopy(bArr, 0, parsableByteArray.m73858e(), 0, 2);
        parsableByteArray.m73852T(ExtractorUtil.m69340c(extractorInput, parsableByteArray.m73858e(), 2, 14));
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition((int) (peekPosition - extractorInput.getPosition()));
        return m69346d(parsableByteArray, flacStreamMetadata, i3, sampleNumberHolder);
    }

    /* JADX INFO: renamed from: i */
    public static long m69351i(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata) throws ParserException {
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        extractorInput.peekFully(bArr, 0, 1);
        boolean z2 = (bArr[0] & 1) == 1;
        extractorInput.advancePeekPosition(2);
        int i3 = z2 ? 7 : 6;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        parsableByteArray.m73852T(ExtractorUtil.m69340c(extractorInput, parsableByteArray.m73858e(), 0, i3));
        extractorInput.resetPeekPosition();
        SampleNumberHolder sampleNumberHolder = new SampleNumberHolder();
        if (m69345c(parsableByteArray, flacStreamMetadata, z2, sampleNumberHolder)) {
            return sampleNumberHolder.f75288a;
        }
        throw ParserException.m67974a(null, null);
    }

    /* JADX INFO: renamed from: j */
    public static int m69352j(ParsableByteArray parsableByteArray, int i3) {
        switch (i3) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i3 - 2);
            case 6:
                return parsableByteArray.m73840H() + 1;
            case 7:
                return parsableByteArray.m73846N() + 1;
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
