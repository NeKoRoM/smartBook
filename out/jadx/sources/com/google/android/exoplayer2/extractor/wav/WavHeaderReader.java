package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class WavHeaderReader {

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ChunkHeader {

        /* JADX INFO: renamed from: a */
        public final int f76315a;

        /* JADX INFO: renamed from: b */
        public final long f76316b;

        private ChunkHeader(int i3, long j3) {
            this.f76315a = i3;
            this.f76316b = j3;
        }

        /* JADX INFO: renamed from: a */
        public static ChunkHeader m70028a(ExtractorInput extractorInput, ParsableByteArray parsableByteArray) {
            extractorInput.peekFully(parsableByteArray.m73858e(), 0, 8);
            parsableByteArray.m73853U(0);
            return new ChunkHeader(parsableByteArray.m73868q(), parsableByteArray.m73875x());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m70023a(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        int i3 = ChunkHeader.m70028a(extractorInput, parsableByteArray).f76315a;
        if (i3 != 1380533830 && i3 != 1380333108) {
            return false;
        }
        extractorInput.peekFully(parsableByteArray.m73858e(), 0, 4);
        parsableByteArray.m73853U(0);
        int iM73868q = parsableByteArray.m73868q();
        if (iM73868q == 1463899717) {
            return true;
        }
        Log.m73736c("WavHeaderReader", "Unsupported form type: " + iM73868q);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static WavFormat m70024b(ExtractorInput extractorInput) throws ParserException {
        byte[] bArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        ChunkHeader chunkHeaderM70026d = m70026d(1718449184, extractorInput, parsableByteArray);
        Assertions.m73588g(chunkHeaderM70026d.f76316b >= 16);
        extractorInput.peekFully(parsableByteArray.m73858e(), 0, 16);
        parsableByteArray.m73853U(0);
        int iM73877z = parsableByteArray.m73877z();
        int iM73877z2 = parsableByteArray.m73877z();
        int iM73876y = parsableByteArray.m73876y();
        int iM73876y2 = parsableByteArray.m73876y();
        int iM73877z3 = parsableByteArray.m73877z();
        int iM73877z4 = parsableByteArray.m73877z();
        int i3 = ((int) chunkHeaderM70026d.f76316b) - 16;
        if (i3 > 0) {
            byte[] bArr2 = new byte[i3];
            extractorInput.peekFully(bArr2, 0, i3);
            bArr = bArr2;
        } else {
            bArr = Util.f80622f;
        }
        extractorInput.skipFully((int) (extractorInput.getPeekPosition() - extractorInput.getPosition()));
        return new WavFormat(iM73877z, iM73877z2, iM73876y, iM73876y2, iM73877z3, iM73877z4, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static long m70025c(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        ChunkHeader chunkHeaderM70028a = ChunkHeader.m70028a(extractorInput, parsableByteArray);
        if (chunkHeaderM70028a.f76315a != 1685272116) {
            extractorInput.resetPeekPosition();
            return -1L;
        }
        extractorInput.advancePeekPosition(8);
        parsableByteArray.m73853U(0);
        extractorInput.peekFully(parsableByteArray.m73858e(), 0, 8);
        long jM73873v = parsableByteArray.m73873v();
        extractorInput.skipFully(((int) chunkHeaderM70028a.f76316b) + 8);
        return jM73873v;
    }

    /* JADX INFO: renamed from: d */
    private static ChunkHeader m70026d(int i3, ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws ParserException {
        ChunkHeader chunkHeaderM70028a = ChunkHeader.m70028a(extractorInput, parsableByteArray);
        while (chunkHeaderM70028a.f76315a != i3) {
            Log.m73742i("WavHeaderReader", "Ignoring unknown WAV chunk: " + chunkHeaderM70028a.f76315a);
            long j3 = chunkHeaderM70028a.f76316b + 8;
            if (j3 > 2147483647L) {
                throw ParserException.m67978e("Chunk is too large (~2GB+) to skip; id: " + chunkHeaderM70028a.f76315a);
            }
            extractorInput.skipFully((int) j3);
            chunkHeaderM70028a = ChunkHeader.m70028a(extractorInput, parsableByteArray);
        }
        return chunkHeaderM70028a;
    }

    /* JADX INFO: renamed from: e */
    public static Pair m70027e(ExtractorInput extractorInput) throws ParserException {
        extractorInput.resetPeekPosition();
        ChunkHeader chunkHeaderM70026d = m70026d(1684108385, extractorInput, new ParsableByteArray(8));
        extractorInput.skipFully(8);
        return Pair.create(Long.valueOf(extractorInput.getPosition()), Long.valueOf(chunkHeaderM70026d.f76316b));
    }
}
