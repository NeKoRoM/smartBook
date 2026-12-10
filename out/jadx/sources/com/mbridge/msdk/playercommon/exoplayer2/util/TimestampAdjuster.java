package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
public final class TimestampAdjuster {
    public static final long DO_NOT_OFFSET = Long.MAX_VALUE;
    private static final long MAX_PTS_PLUS_ONE = 8589934592L;
    private long firstSampleTimestampUs;
    private volatile long lastSampleTimestampUs = C16907C.TIME_UNSET;
    private long timestampOffsetUs;

    public TimestampAdjuster(long j3) {
        setFirstSampleTimestampUs(j3);
    }

    public static long ptsToUs(long j3) {
        return (j3 * 1000000) / 90000;
    }

    public static long usToPts(long j3) {
        return (j3 * 90000) / 1000000;
    }

    public final long adjustSampleTimestamp(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        if (this.lastSampleTimestampUs != C16907C.TIME_UNSET) {
            this.lastSampleTimestampUs = j3;
        } else {
            long j4 = this.firstSampleTimestampUs;
            if (j4 != Long.MAX_VALUE) {
                this.timestampOffsetUs = j4 - j3;
            }
            synchronized (this) {
                this.lastSampleTimestampUs = j3;
                notifyAll();
            }
        }
        return j3 + this.timestampOffsetUs;
    }

    public final long adjustTsTimestamp(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        if (this.lastSampleTimestampUs != C16907C.TIME_UNSET) {
            long jUsToPts = usToPts(this.lastSampleTimestampUs);
            long j4 = (4294967296L + jUsToPts) / MAX_PTS_PLUS_ONE;
            long j5 = ((j4 - 1) * MAX_PTS_PLUS_ONE) + j3;
            j3 += j4 * MAX_PTS_PLUS_ONE;
            if (Math.abs(j5 - jUsToPts) < Math.abs(j3 - jUsToPts)) {
                j3 = j5;
            }
        }
        return adjustSampleTimestamp(ptsToUs(j3));
    }

    public final long getFirstSampleTimestampUs() {
        return this.firstSampleTimestampUs;
    }

    public final long getLastAdjustedTimestampUs() {
        if (this.lastSampleTimestampUs != C16907C.TIME_UNSET) {
            return this.timestampOffsetUs + this.lastSampleTimestampUs;
        }
        long j3 = this.firstSampleTimestampUs;
        return j3 != Long.MAX_VALUE ? j3 : C16907C.TIME_UNSET;
    }

    public final long getTimestampOffsetUs() {
        if (this.firstSampleTimestampUs == Long.MAX_VALUE) {
            return 0L;
        }
        return this.lastSampleTimestampUs == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : this.timestampOffsetUs;
    }

    public final void reset() {
        this.lastSampleTimestampUs = C16907C.TIME_UNSET;
    }

    public final synchronized void setFirstSampleTimestampUs(long j3) {
        Assertions.checkState(this.lastSampleTimestampUs == C16907C.TIME_UNSET);
        this.firstSampleTimestampUs = j3;
    }

    public final synchronized void waitUntilInitialized() throws InterruptedException {
        while (this.lastSampleTimestampUs == C16907C.TIME_UNSET) {
            wait();
        }
    }
}
