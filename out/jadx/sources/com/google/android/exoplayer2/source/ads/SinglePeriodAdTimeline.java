package com.google.android.exoplayer2.source.ads;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
@Deprecated
public final class SinglePeriodAdTimeline extends ForwardingTimeline {

    /* JADX INFO: renamed from: i */
    private final AdPlaybackState f77398i;

    public SinglePeriodAdTimeline(Timeline timeline, AdPlaybackState adPlaybackState) {
        super(timeline);
        Assertions.m73588g(timeline.mo68032m() == 1);
        Assertions.m73588g(timeline.mo68033t() == 1);
        this.f77398i = adPlaybackState;
    }

    @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: k */
    public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
        this.f77001h.mo67159k(i3, period, z2);
        long j3 = period.f74235f;
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.f77398i.f77322f;
        }
        period.m68286x(period.f74232b, period.f74233c, period.f74234d, j3, period.m68280r(), this.f77398i, period.f74237h);
        return period;
    }
}
