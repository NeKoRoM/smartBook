package androidx.media3.exoplayer.source.ads;

import androidx.annotation.VisibleForTesting;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
@UnstableApi
public final class SinglePeriodAdTimeline extends ForwardingTimeline {

    /* JADX INFO: renamed from: i */
    private final AdPlaybackState f42961i;

    public SinglePeriodAdTimeline(Timeline timeline, AdPlaybackState adPlaybackState) {
        super(timeline);
        Assertions.m32646g(timeline.mo32286m() == 1);
        Assertions.m32646g(timeline.mo32290t() == 1);
        this.f42961i = adPlaybackState;
    }

    @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
    /* JADX INFO: renamed from: k */
    public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
        this.f42599h.mo32284k(i3, period, z2);
        long j3 = period.f39478f;
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.f42961i.f38793f;
        }
        period.m32387x(period.f39475b, period.f39476c, period.f39477d, j3, period.m32381r(), this.f42961i, period.f39480h);
        return period;
    }
}
