package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;

/* JADX INFO: loaded from: classes11.dex */
final class MediaPeriodInfo {
    public final long contentPositionUs;
    public final long durationUs;
    public final long endPositionUs;

    /* JADX INFO: renamed from: id */
    public final MediaSource.MediaPeriodId f124971id;
    public final boolean isFinal;
    public final boolean isLastInTimelinePeriod;
    public final long startPositionUs;

    MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4, long j5, long j6, boolean z2, boolean z3) {
        this.f124971id = mediaPeriodId;
        this.startPositionUs = j3;
        this.endPositionUs = j4;
        this.contentPositionUs = j5;
        this.durationUs = j6;
        this.isLastInTimelinePeriod = z2;
        this.isFinal = z3;
    }

    public final MediaPeriodInfo copyWithPeriodIndex(int i3) {
        return new MediaPeriodInfo(this.f124971id.copyWithPeriodIndex(i3), this.startPositionUs, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }

    public final MediaPeriodInfo copyWithStartPositionUs(long j3) {
        return new MediaPeriodInfo(this.f124971id, j3, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }
}
