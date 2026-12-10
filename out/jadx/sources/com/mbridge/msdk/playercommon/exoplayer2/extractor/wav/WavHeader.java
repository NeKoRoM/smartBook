package com.mbridge.msdk.playercommon.exoplayer2.extractor.wav;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes2.dex */
final class WavHeader implements SeekMap {
    private final int averageBytesPerSecond;
    private final int bitsPerSample;
    private final int blockAlignment;
    private long dataSize;
    private long dataStartPosition;
    private final int encoding;
    private final int numChannels;
    private final int sampleRateHz;

    public WavHeader(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.numChannels = i3;
        this.sampleRateHz = i4;
        this.averageBytesPerSecond = i5;
        this.blockAlignment = i6;
        this.bitsPerSample = i7;
        this.encoding = i8;
    }

    public final int getBitrate() {
        return this.sampleRateHz * this.bitsPerSample * this.numChannels;
    }

    public final int getBytesPerFrame() {
        return this.blockAlignment;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public final long getDurationUs() {
        return ((this.dataSize / ((long) this.blockAlignment)) * 1000000) / ((long) this.sampleRateHz);
    }

    public final int getEncoding() {
        return this.encoding;
    }

    public final int getNumChannels() {
        return this.numChannels;
    }

    public final int getSampleRateHz() {
        return this.sampleRateHz;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public final SeekMap.SeekPoints getSeekPoints(long j3) {
        long j4 = (((long) this.averageBytesPerSecond) * j3) / 1000000;
        int i3 = this.blockAlignment;
        long jConstrainValue = Util.constrainValue((j4 / ((long) i3)) * ((long) i3), 0L, this.dataSize - ((long) i3));
        long j5 = this.dataStartPosition + jConstrainValue;
        long timeUs = getTimeUs(j5);
        SeekPoint seekPoint = new SeekPoint(timeUs, j5);
        if (timeUs < j3) {
            long j6 = this.dataSize;
            int i4 = this.blockAlignment;
            if (jConstrainValue != j6 - ((long) i4)) {
                long j7 = j5 + ((long) i4);
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(getTimeUs(j7), j7));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    public final long getTimeUs(long j3) {
        return (Math.max(0L, j3 - this.dataStartPosition) * 1000000) / ((long) this.averageBytesPerSecond);
    }

    public final boolean hasDataBounds() {
        return (this.dataStartPosition == 0 || this.dataSize == 0) ? false : true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public final boolean isSeekable() {
        return true;
    }

    public final void setDataBounds(long j3, long j4) {
        this.dataStartPosition = j3;
        this.dataSize = j4;
    }
}
