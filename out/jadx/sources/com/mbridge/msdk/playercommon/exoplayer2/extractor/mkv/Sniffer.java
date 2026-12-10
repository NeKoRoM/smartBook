package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class Sniffer {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final ParsableByteArray scratch = new ParsableByteArray(8);

    private long readUint(ExtractorInput extractorInput) throws InterruptedException, IOException {
        int i3 = 0;
        extractorInput.peekFully(this.scratch.data, 0, 1);
        int i4 = this.scratch.data[0] & 255;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int i5 = 128;
        int i6 = 0;
        while ((i4 & i5) == 0) {
            i5 >>= 1;
            i6++;
        }
        int i7 = i4 & (~i5);
        extractorInput.peekFully(this.scratch.data, 1, i6);
        while (i3 < i6) {
            i3++;
            i7 = (this.scratch.data[i3] & 255) + (i7 << 8);
        }
        this.peekLength += i6 + 1;
        return i7;
    }

    public final boolean sniff(ExtractorInput extractorInput) throws InterruptedException, IOException {
        long length = extractorInput.getLength();
        long j3 = 1024;
        if (length != -1 && length <= 1024) {
            j3 = length;
        }
        int i3 = (int) j3;
        extractorInput.peekFully(this.scratch.data, 0, 4);
        long unsignedInt = this.scratch.readUnsignedInt();
        this.peekLength = 4;
        while (unsignedInt != 440786851) {
            int i4 = this.peekLength + 1;
            this.peekLength = i4;
            if (i4 == i3) {
                return false;
            }
            extractorInput.peekFully(this.scratch.data, 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.scratch.data[0] & 255));
        }
        long uint = readUint(extractorInput);
        long j4 = this.peekLength;
        if (uint == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j4 + uint >= length) {
            return false;
        }
        while (true) {
            int i5 = this.peekLength;
            long j5 = j4 + uint;
            if (i5 >= j5) {
                return ((long) i5) == j5;
            }
            if (readUint(extractorInput) == Long.MIN_VALUE) {
                return false;
            }
            long uint2 = readUint(extractorInput);
            if (uint2 < 0 || uint2 > 2147483647L) {
                return false;
            }
            if (uint2 != 0) {
                int i6 = (int) uint2;
                extractorInput.advancePeekPosition(i6);
                this.peekLength += i6;
            }
        }
    }
}
