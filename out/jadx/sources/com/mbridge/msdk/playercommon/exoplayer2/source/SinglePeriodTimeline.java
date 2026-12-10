package com.mbridge.msdk.playercommon.exoplayer2.source;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes11.dex */
public final class SinglePeriodTimeline extends Timeline {
    private static final Object UID = new Object();
    private final boolean isDynamic;
    private final boolean isSeekable;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;

    @Nullable
    private final Object tag;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;

    public SinglePeriodTimeline(long j3, long j4, long j5, long j6, long j7, long j8, boolean z2, boolean z3, @Nullable Object obj) {
        this.presentationStartTimeMs = j3;
        this.windowStartTimeMs = j4;
        this.periodDurationUs = j5;
        this.windowDurationUs = j6;
        this.windowPositionInPeriodUs = j7;
        this.windowDefaultStartPositionUs = j8;
        this.isSeekable = z2;
        this.isDynamic = z3;
        this.tag = obj;
    }

    public SinglePeriodTimeline(long j3, long j4, long j5, long j6, boolean z2, boolean z3, @Nullable Object obj) {
        this(C16907C.TIME_UNSET, C16907C.TIME_UNSET, j3, j4, j5, j6, z2, z3, obj);
    }

    public SinglePeriodTimeline(long j3, boolean z2, boolean z3) {
        this(j3, z2, z3, null);
    }

    public SinglePeriodTimeline(long j3, boolean z2, boolean z3, @Nullable Object obj) {
        this(j3, j3, 0L, 0L, z2, z3, obj);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final int getIndexOfPeriod(Object obj) {
        return UID.equals(obj) ? 0 : -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final Timeline.Period getPeriod(int i3, Timeline.Period period, boolean z2) {
        Assertions.checkIndex(i3, 0, 1);
        return period.set(null, z2 ? UID : null, 0, this.periodDurationUs, -this.windowPositionInPeriodUs);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final int getPeriodCount() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[PHI: r1
      0x0031: PHI (r1v4 long) = (r1v3 long), (r1v3 long), (r1v7 long) binds: [B:8:0x0015, B:10:0x001b, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final Timeline.Window getWindow(int i3, Timeline.Window window, boolean z2, long j3) {
        long j4;
        Assertions.checkIndex(i3, 0, 1);
        Object obj = z2 ? this.tag : null;
        long j5 = this.windowDefaultStartPositionUs;
        boolean z3 = this.isDynamic;
        if (!z3 || j3 == 0) {
            j4 = j5;
        } else {
            long j6 = this.windowDurationUs;
            if (j6 != C16907C.TIME_UNSET) {
                j5 += j3;
                if (j5 <= j6) {
                    j4 = j5;
                }
            }
            j4 = -9223372036854775807L;
        }
        return window.set(obj, this.presentationStartTimeMs, this.windowStartTimeMs, this.isSeekable, z3, j4, this.windowDurationUs, 0, 0, this.windowPositionInPeriodUs);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public final int getWindowCount() {
        return 1;
    }
}
