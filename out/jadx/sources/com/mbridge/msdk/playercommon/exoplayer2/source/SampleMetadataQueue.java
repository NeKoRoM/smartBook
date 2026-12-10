package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
final class SampleMetadataQueue {
    private static final int SAMPLE_CAPACITY_INCREMENT = 1000;
    private int absoluteFirstIndex;
    private int length;
    private int readPosition;
    private int relativeFirstIndex;
    private Format upstreamFormat;
    private int upstreamSourceId;
    private int capacity = 1000;
    private int[] sourceIds = new int[1000];
    private long[] offsets = new long[1000];
    private long[] timesUs = new long[1000];
    private int[] flags = new int[1000];
    private int[] sizes = new int[1000];
    private TrackOutput.CryptoData[] cryptoDatas = new TrackOutput.CryptoData[1000];
    private Format[] formats = new Format[1000];
    private long largestDiscardedTimestampUs = Long.MIN_VALUE;
    private long largestQueuedTimestampUs = Long.MIN_VALUE;
    private boolean upstreamFormatRequired = true;
    private boolean upstreamKeyframeRequired = true;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class SampleExtrasHolder {
        public TrackOutput.CryptoData cryptoData;
        public long offset;
        public int size;
    }

    private long discardSamples(int i3) {
        this.largestDiscardedTimestampUs = Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(i3));
        int i4 = this.length - i3;
        this.length = i4;
        this.absoluteFirstIndex += i3;
        int i5 = this.relativeFirstIndex + i3;
        this.relativeFirstIndex = i5;
        int i6 = this.capacity;
        if (i5 >= i6) {
            this.relativeFirstIndex = i5 - i6;
        }
        int i7 = this.readPosition - i3;
        this.readPosition = i7;
        if (i7 < 0) {
            this.readPosition = 0;
        }
        if (i4 != 0) {
            return this.offsets[this.relativeFirstIndex];
        }
        int i8 = this.relativeFirstIndex;
        if (i8 != 0) {
            i6 = i8;
        }
        int i9 = i6 - 1;
        return this.offsets[i9] + ((long) this.sizes[i9]);
    }

    private int findSampleBefore(int i3, int i4, long j3, boolean z2) {
        int i5 = -1;
        for (int i6 = 0; i6 < i4 && this.timesUs[i3] <= j3; i6++) {
            if (!z2 || (this.flags[i3] & 1) != 0) {
                i5 = i6;
            }
            i3++;
            if (i3 == this.capacity) {
                i3 = 0;
            }
        }
        return i5;
    }

    private long getLargestTimestamp(int i3) {
        long jMax = Long.MIN_VALUE;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int relativeIndex = getRelativeIndex(i3 - 1);
        for (int i4 = 0; i4 < i3; i4++) {
            jMax = Math.max(jMax, this.timesUs[relativeIndex]);
            if ((this.flags[relativeIndex] & 1) != 0) {
                break;
            }
            relativeIndex--;
            if (relativeIndex == -1) {
                relativeIndex = this.capacity - 1;
            }
        }
        return jMax;
    }

    private int getRelativeIndex(int i3) {
        int i4 = this.relativeFirstIndex + i3;
        int i5 = this.capacity;
        return i4 < i5 ? i4 : i4 - i5;
    }

    public final synchronized int advanceTo(long j3, boolean z2, boolean z3) {
        int relativeIndex = getRelativeIndex(this.readPosition);
        if (hasNextSample() && j3 >= this.timesUs[relativeIndex] && (j3 <= this.largestQueuedTimestampUs || z3)) {
            int iFindSampleBefore = findSampleBefore(relativeIndex, this.length - this.readPosition, j3, z2);
            if (iFindSampleBefore == -1) {
                return -1;
            }
            this.readPosition += iFindSampleBefore;
            return iFindSampleBefore;
        }
        return -1;
    }

    public final synchronized int advanceToEnd() {
        int i3;
        int i4 = this.length;
        i3 = i4 - this.readPosition;
        this.readPosition = i4;
        return i3;
    }

    public final synchronized boolean attemptSplice(long j3) {
        if (this.length == 0) {
            return j3 > this.largestDiscardedTimestampUs;
        }
        if (Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(this.readPosition)) >= j3) {
            return false;
        }
        int i3 = this.length;
        int relativeIndex = getRelativeIndex(i3 - 1);
        while (i3 > this.readPosition && this.timesUs[relativeIndex] >= j3) {
            i3--;
            relativeIndex--;
            if (relativeIndex == -1) {
                relativeIndex = this.capacity - 1;
            }
        }
        discardUpstreamSamples(this.absoluteFirstIndex + i3);
        return true;
    }

    public final synchronized void commitSample(long j3, int i3, long j4, int i4, TrackOutput.CryptoData cryptoData) {
        try {
            if (this.upstreamKeyframeRequired) {
                if ((i3 & 1) == 0) {
                    return;
                } else {
                    this.upstreamKeyframeRequired = false;
                }
            }
            Assertions.checkState(!this.upstreamFormatRequired);
            commitSampleTimestamp(j3);
            int relativeIndex = getRelativeIndex(this.length);
            this.timesUs[relativeIndex] = j3;
            long[] jArr = this.offsets;
            jArr[relativeIndex] = j4;
            this.sizes[relativeIndex] = i4;
            this.flags[relativeIndex] = i3;
            this.cryptoDatas[relativeIndex] = cryptoData;
            this.formats[relativeIndex] = this.upstreamFormat;
            this.sourceIds[relativeIndex] = this.upstreamSourceId;
            int i5 = this.length + 1;
            this.length = i5;
            int i6 = this.capacity;
            if (i5 == i6) {
                int i7 = i6 + 1000;
                int[] iArr = new int[i7];
                long[] jArr2 = new long[i7];
                long[] jArr3 = new long[i7];
                int[] iArr2 = new int[i7];
                int[] iArr3 = new int[i7];
                TrackOutput.CryptoData[] cryptoDataArr = new TrackOutput.CryptoData[i7];
                Format[] formatArr = new Format[i7];
                int i8 = this.relativeFirstIndex;
                int i9 = i6 - i8;
                System.arraycopy(jArr, i8, jArr2, 0, i9);
                System.arraycopy(this.timesUs, this.relativeFirstIndex, jArr3, 0, i9);
                System.arraycopy(this.flags, this.relativeFirstIndex, iArr2, 0, i9);
                System.arraycopy(this.sizes, this.relativeFirstIndex, iArr3, 0, i9);
                System.arraycopy(this.cryptoDatas, this.relativeFirstIndex, cryptoDataArr, 0, i9);
                System.arraycopy(this.formats, this.relativeFirstIndex, formatArr, 0, i9);
                System.arraycopy(this.sourceIds, this.relativeFirstIndex, iArr, 0, i9);
                int i10 = this.relativeFirstIndex;
                System.arraycopy(this.offsets, 0, jArr2, i9, i10);
                System.arraycopy(this.timesUs, 0, jArr3, i9, i10);
                System.arraycopy(this.flags, 0, iArr2, i9, i10);
                System.arraycopy(this.sizes, 0, iArr3, i9, i10);
                System.arraycopy(this.cryptoDatas, 0, cryptoDataArr, i9, i10);
                System.arraycopy(this.formats, 0, formatArr, i9, i10);
                System.arraycopy(this.sourceIds, 0, iArr, i9, i10);
                this.offsets = jArr2;
                this.timesUs = jArr3;
                this.flags = iArr2;
                this.sizes = iArr3;
                this.cryptoDatas = cryptoDataArr;
                this.formats = formatArr;
                this.sourceIds = iArr;
                this.relativeFirstIndex = 0;
                this.length = this.capacity;
                this.capacity = i7;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void commitSampleTimestamp(long j3) {
        this.largestQueuedTimestampUs = Math.max(this.largestQueuedTimestampUs, j3);
    }

    public final synchronized long discardTo(long j3, boolean z2, boolean z3) {
        int i3;
        try {
            int i4 = this.length;
            if (i4 != 0) {
                long[] jArr = this.timesUs;
                int i5 = this.relativeFirstIndex;
                if (j3 >= jArr[i5]) {
                    if (z3 && (i3 = this.readPosition) != i4) {
                        i4 = i3 + 1;
                    }
                    int iFindSampleBefore = findSampleBefore(i5, i4, j3, z2);
                    if (iFindSampleBefore == -1) {
                        return -1L;
                    }
                    return discardSamples(iFindSampleBefore);
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long discardToEnd() {
        int i3 = this.length;
        if (i3 == 0) {
            return -1L;
        }
        return discardSamples(i3);
    }

    public final synchronized long discardToRead() {
        int i3 = this.readPosition;
        if (i3 == 0) {
            return -1L;
        }
        return discardSamples(i3);
    }

    public final long discardUpstreamSamples(int i3) {
        int writeIndex = getWriteIndex() - i3;
        Assertions.checkArgument(writeIndex >= 0 && writeIndex <= this.length - this.readPosition);
        int i4 = this.length - writeIndex;
        this.length = i4;
        this.largestQueuedTimestampUs = Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(i4));
        int i5 = this.length;
        if (i5 == 0) {
            return 0L;
        }
        int relativeIndex = getRelativeIndex(i5 - 1);
        return this.offsets[relativeIndex] + ((long) this.sizes[relativeIndex]);
    }

    public final synchronized boolean format(Format format) {
        try {
            if (format == null) {
                this.upstreamFormatRequired = true;
                return false;
            }
            this.upstreamFormatRequired = false;
            if (Util.areEqual(format, this.upstreamFormat)) {
                return false;
            }
            this.upstreamFormat = format;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int getFirstIndex() {
        return this.absoluteFirstIndex;
    }

    public final synchronized long getFirstTimestampUs() {
        return this.length == 0 ? Long.MIN_VALUE : this.timesUs[this.relativeFirstIndex];
    }

    public final synchronized long getLargestQueuedTimestampUs() {
        return this.largestQueuedTimestampUs;
    }

    public final int getReadIndex() {
        return this.absoluteFirstIndex + this.readPosition;
    }

    public final synchronized Format getUpstreamFormat() {
        return this.upstreamFormatRequired ? null : this.upstreamFormat;
    }

    public final int getWriteIndex() {
        return this.absoluteFirstIndex + this.length;
    }

    public final synchronized boolean hasNextSample() {
        return this.readPosition != this.length;
    }

    public final int peekSourceId() {
        return hasNextSample() ? this.sourceIds[getRelativeIndex(this.readPosition)] : this.upstreamSourceId;
    }

    public final synchronized int read(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z2, boolean z3, Format format, SampleExtrasHolder sampleExtrasHolder) {
        if (!hasNextSample()) {
            if (z3) {
                decoderInputBuffer.setFlags(4);
                return -4;
            }
            Format format2 = this.upstreamFormat;
            if (format2 == null || (!z2 && format2 == format)) {
                return -3;
            }
            formatHolder.format = format2;
            return -5;
        }
        int relativeIndex = getRelativeIndex(this.readPosition);
        if (!z2 && this.formats[relativeIndex] == format) {
            if (decoderInputBuffer.isFlagsOnly()) {
                return -3;
            }
            decoderInputBuffer.timeUs = this.timesUs[relativeIndex];
            decoderInputBuffer.setFlags(this.flags[relativeIndex]);
            sampleExtrasHolder.size = this.sizes[relativeIndex];
            sampleExtrasHolder.offset = this.offsets[relativeIndex];
            sampleExtrasHolder.cryptoData = this.cryptoDatas[relativeIndex];
            this.readPosition++;
            return -4;
        }
        formatHolder.format = this.formats[relativeIndex];
        return -5;
    }

    public final void reset(boolean z2) {
        this.length = 0;
        this.absoluteFirstIndex = 0;
        this.relativeFirstIndex = 0;
        this.readPosition = 0;
        this.upstreamKeyframeRequired = true;
        this.largestDiscardedTimestampUs = Long.MIN_VALUE;
        this.largestQueuedTimestampUs = Long.MIN_VALUE;
        if (z2) {
            this.upstreamFormat = null;
            this.upstreamFormatRequired = true;
        }
    }

    public final synchronized void rewind() {
        this.readPosition = 0;
    }

    public final synchronized boolean setReadPosition(int i3) {
        int i4 = this.absoluteFirstIndex;
        if (i4 > i3 || i3 > this.length + i4) {
            return false;
        }
        this.readPosition = i3 - i4;
        return true;
    }

    public final void sourceId(int i3) {
        this.upstreamSourceId = i3;
    }
}
