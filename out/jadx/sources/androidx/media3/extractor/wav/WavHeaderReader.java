package androidx.media3.extractor.wav;

import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes12.dex */
final class WavHeaderReader {

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ChunkHeader {

        /* JADX INFO: renamed from: a */
        public final int f45615a;

        /* JADX INFO: renamed from: b */
        public final long f45616b;

        private ChunkHeader(int i3, long j3) {
            this.f45615a = i3;
            this.f45616b = j3;
        }

        /* JADX INFO: renamed from: a */
        public static ChunkHeader m38466a(ExtractorInput extractorInput, ParsableByteArray parsableByteArray) {
            extractorInput.peekFully(parsableByteArray.m32857e(), 0, 8);
            parsableByteArray.m32852U(0);
            return new ChunkHeader(parsableByteArray.m32867q(), parsableByteArray.m32874x());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38461a(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        int i3 = ChunkHeader.m38466a(extractorInput, parsableByteArray).f45615a;
        if (i3 != 1380533830 && i3 != 1380333108) {
            return false;
        }
        extractorInput.peekFully(parsableByteArray.m32857e(), 0, 4);
        parsableByteArray.m32852U(0);
        int iM32867q = parsableByteArray.m32867q();
        if (iM32867q == 1463899717) {
            return true;
        }
        Log.m32761c("WavHeaderReader", "Unsupported form type: " + iM32867q);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static WavFormat m38462b(ExtractorInput extractorInput) throws ParserException {
        byte[] bArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        ChunkHeader chunkHeaderM38464d = m38464d(1718449184, extractorInput, parsableByteArray);
        Assertions.m32646g(chunkHeaderM38464d.f45616b >= 16);
        extractorInput.peekFully(parsableByteArray.m32857e(), 0, 16);
        parsableByteArray.m32852U(0);
        int iM32876z = parsableByteArray.m32876z();
        int iM32876z2 = parsableByteArray.m32876z();
        int iM32875y = parsableByteArray.m32875y();
        int iM32875y2 = parsableByteArray.m32875y();
        int iM32876z3 = parsableByteArray.m32876z();
        int iM32876z4 = parsableByteArray.m32876z();
        int i3 = ((int) chunkHeaderM38464d.f45616b) - 16;
        if (i3 > 0) {
            byte[] bArr2 = new byte[i3];
            extractorInput.peekFully(bArr2, 0, i3);
            bArr = bArr2;
        } else {
            bArr = Util.f39948f;
        }
        extractorInput.skipFully((int) (extractorInput.getPeekPosition() - extractorInput.getPosition()));
        return new WavFormat(iM32876z, iM32876z2, iM32875y, iM32875y2, iM32876z3, iM32876z4, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static long m38463c(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        ChunkHeader chunkHeaderM38466a = ChunkHeader.m38466a(extractorInput, parsableByteArray);
        if (chunkHeaderM38466a.f45615a != 1685272116) {
            extractorInput.resetPeekPosition();
            return -1L;
        }
        extractorInput.advancePeekPosition(8);
        parsableByteArray.m32852U(0);
        extractorInput.peekFully(parsableByteArray.m32857e(), 0, 8);
        long jM32872v = parsableByteArray.m32872v();
        extractorInput.skipFully(((int) chunkHeaderM38466a.f45616b) + 8);
        return jM32872v;
    }

    /* JADX INFO: renamed from: d */
    private static ChunkHeader m38464d(int i3, ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws ParserException {
        ChunkHeader chunkHeaderM38466a = ChunkHeader.m38466a(extractorInput, parsableByteArray);
        while (chunkHeaderM38466a.f45615a != i3) {
            Log.m32767i("WavHeaderReader", "Ignoring unknown WAV chunk: " + chunkHeaderM38466a.f45615a);
            long j3 = chunkHeaderM38466a.f45616b + 8;
            if (j3 > 2147483647L) {
                throw ParserException.m32136d("Chunk is too large (~2GB+) to skip; id: " + chunkHeaderM38466a.f45615a);
            }
            extractorInput.skipFully((int) j3);
            chunkHeaderM38466a = ChunkHeader.m38466a(extractorInput, parsableByteArray);
        }
        return chunkHeaderM38466a;
    }

    /* JADX INFO: renamed from: e */
    public static Pair m38465e(ExtractorInput extractorInput) throws ParserException {
        extractorInput.resetPeekPosition();
        ChunkHeader chunkHeaderM38464d = m38464d(1684108385, extractorInput, new ParsableByteArray(8));
        extractorInput.skipFully(8);
        return Pair.create(Long.valueOf(extractorInput.getPosition()), Long.valueOf(chunkHeaderM38464d.f45616b));
    }
}
