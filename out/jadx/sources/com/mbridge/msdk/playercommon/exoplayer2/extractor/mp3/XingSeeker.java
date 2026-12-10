package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class XingSeeker implements Mp3Extractor.Seeker {
    private static final String TAG = "XingSeeker";
    private final long dataSize;
    private final long dataStartPosition;
    private final long durationUs;
    private final long[] tableOfContents;
    private final int xingFrameSize;

    private XingSeeker(long j3, int i3, long j4) {
        this(j3, i3, j4, -1L, null);
    }

    private XingSeeker(long j3, int i3, long j4, long j5, long[] jArr) {
        this.dataStartPosition = j3;
        this.xingFrameSize = i3;
        this.durationUs = j4;
        this.dataSize = j5;
        this.tableOfContents = jArr;
    }

    public static XingSeeker create(long j3, long j4, MpegAudioHeader mpegAudioHeader, ParsableByteArray parsableByteArray) {
        int unsignedIntToInt;
        int i3 = mpegAudioHeader.samplesPerFrame;
        int i4 = mpegAudioHeader.sampleRate;
        int i5 = parsableByteArray.readInt();
        if ((i5 & 1) != 1 || (unsignedIntToInt = parsableByteArray.readUnsignedIntToInt()) == 0) {
            return null;
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(unsignedIntToInt, ((long) i3) * 1000000, i4);
        if ((i5 & 6) != 6) {
            return new XingSeeker(j4, mpegAudioHeader.frameSize, jScaleLargeTimestamp);
        }
        long unsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[100];
        for (int i6 = 0; i6 < 100; i6++) {
            jArr[i6] = parsableByteArray.readUnsignedByte();
        }
        if (j3 != -1) {
            long j5 = j4 + unsignedIntToInt2;
            if (j3 != j5) {
                Log.w(TAG, "XING data size mismatch: " + j3 + ", " + j5);
            }
        }
        return new XingSeeker(j4, mpegAudioHeader.frameSize, jScaleLargeTimestamp, unsignedIntToInt2, jArr);
    }

    private long getTimeUsForTableIndex(int i3) {
        return (this.durationUs * ((long) i3)) / 100;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public final long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public final SeekMap.SeekPoints getSeekPoints(long j3) {
        if (!isSeekable()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.dataStartPosition + ((long) this.xingFrameSize)));
        }
        long jConstrainValue = Util.constrainValue(j3, 0L, this.durationUs);
        double d3 = (jConstrainValue * 100.0d) / this.durationUs;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i3 = (int) d3;
                long[] jArr = this.tableOfContents;
                double d5 = jArr[i3];
                d4 = d5 + ((d3 - ((double) i3)) * ((i3 == 99 ? 256.0d : jArr[i3 + 1]) - d5));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jConstrainValue, this.dataStartPosition + Util.constrainValue(Math.round((d4 / 256.0d) * this.dataSize), this.xingFrameSize, this.dataSize - 1)));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.Mp3Extractor.Seeker
    public final long getTimeUs(long j3) {
        long j4 = j3 - this.dataStartPosition;
        if (!isSeekable() || j4 <= this.xingFrameSize) {
            return 0L;
        }
        double d3 = (j4 * 256.0d) / this.dataSize;
        int iBinarySearchFloor = Util.binarySearchFloor(this.tableOfContents, (long) d3, true, true);
        long timeUsForTableIndex = getTimeUsForTableIndex(iBinarySearchFloor);
        long j5 = this.tableOfContents[iBinarySearchFloor];
        int i3 = iBinarySearchFloor + 1;
        long timeUsForTableIndex2 = getTimeUsForTableIndex(i3);
        long j6 = iBinarySearchFloor == 99 ? 256L : this.tableOfContents[i3];
        return timeUsForTableIndex + Math.round((j5 == j6 ? 0.0d : (d3 - j5) / (j6 - j5)) * (timeUsForTableIndex2 - timeUsForTableIndex));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public final boolean isSeekable() {
        return this.tableOfContents != null;
    }
}
