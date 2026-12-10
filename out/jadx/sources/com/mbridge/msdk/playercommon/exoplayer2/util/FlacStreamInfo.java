package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes13.dex */
public final class FlacStreamInfo {
    public final int bitsPerSample;
    public final int channels;
    public final int maxBlockSize;
    public final int maxFrameSize;
    public final int minBlockSize;
    public final int minFrameSize;
    public final int sampleRate;
    public final long totalSamples;

    public FlacStreamInfo(int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3) {
        this.minBlockSize = i3;
        this.maxBlockSize = i4;
        this.minFrameSize = i5;
        this.maxFrameSize = i6;
        this.sampleRate = i7;
        this.channels = i8;
        this.bitsPerSample = i9;
        this.totalSamples = j3;
    }

    public FlacStreamInfo(byte[] bArr, int i3) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.setPosition(i3 * 8);
        this.minBlockSize = parsableBitArray.readBits(16);
        this.maxBlockSize = parsableBitArray.readBits(16);
        this.minFrameSize = parsableBitArray.readBits(24);
        this.maxFrameSize = parsableBitArray.readBits(24);
        this.sampleRate = parsableBitArray.readBits(20);
        this.channels = parsableBitArray.readBits(3) + 1;
        this.bitsPerSample = parsableBitArray.readBits(5) + 1;
        this.totalSamples = ((((long) parsableBitArray.readBits(4)) & 15) << 32) | (((long) parsableBitArray.readBits(32)) & 4294967295L);
    }

    public final int bitRate() {
        return this.bitsPerSample * this.sampleRate;
    }

    public final long durationUs() {
        return (this.totalSamples * 1000000) / ((long) this.sampleRate);
    }

    public final long getApproxBytesPerFrame() {
        long j3;
        long j4;
        int i3 = this.maxFrameSize;
        if (i3 > 0) {
            j3 = (((long) i3) + ((long) this.minFrameSize)) / 2;
            j4 = 1;
        } else {
            int i4 = this.minBlockSize;
            j3 = ((((i4 != this.maxBlockSize || i4 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i4) * ((long) this.channels)) * ((long) this.bitsPerSample)) / 8;
            j4 = 64;
        }
        return j3 + j4;
    }

    public final long getSampleIndex(long j3) {
        return Util.constrainValue((j3 * ((long) this.sampleRate)) / 1000000, 0L, this.totalSamples - 1);
    }

    public final int maxDecodedFrameSize() {
        return this.maxBlockSize * this.channels * (this.bitsPerSample / 8);
    }
}
