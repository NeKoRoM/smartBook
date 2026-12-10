package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.AbstractConcatenatedTimeline;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class LoopingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final int f77015o;

    /* JADX INFO: renamed from: p */
    private final Map f77016p;

    /* JADX INFO: renamed from: q */
    private final Map f77017q;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class InfinitelyLoopingTimeline extends ForwardingTimeline {
        public InfinitelyLoopingTimeline(Timeline timeline) {
            super(timeline);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: i */
        public int mo67158i(int i3, int i4, boolean z2) {
            int iMo67158i = this.f77001h.mo67158i(i3, i4, z2);
            return iMo67158i == -1 ? mo67155e(z2) : iMo67158i;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: p */
        public int mo67161p(int i3, int i4, boolean z2) {
            int iMo67161p = this.f77001h.mo67161p(i3, i4, z2);
            return iMo67161p == -1 ? mo67157g(z2) : iMo67161p;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class LoopingTimeline extends AbstractConcatenatedTimeline {

        /* JADX INFO: renamed from: k */
        private final Timeline f77018k;

        /* JADX INFO: renamed from: l */
        private final int f77019l;

        /* JADX INFO: renamed from: m */
        private final int f77020m;

        /* JADX INFO: renamed from: n */
        private final int f77021n;

        public LoopingTimeline(Timeline timeline, int i3) {
            super(false, new ShuffleOrder.UnshuffledShuffleOrder(i3));
            this.f77018k = timeline;
            int iMo68032m = timeline.mo68032m();
            this.f77019l = iMo68032m;
            this.f77020m = timeline.mo68033t();
            this.f77021n = i3;
            if (iMo68032m > 0) {
                Assertions.m73589h(i3 <= Integer.MAX_VALUE / iMo68032m, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: B */
        protected Object mo67151B(int i3) {
            return Integer.valueOf(i3);
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: D */
        protected int mo67152D(int i3) {
            return i3 * this.f77019l;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: E */
        protected int mo67153E(int i3) {
            return i3 * this.f77020m;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: H */
        protected Timeline mo67154H(int i3) {
            return this.f77018k;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return this.f77019l * this.f77021n;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return this.f77020m * this.f77021n;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: w */
        protected int mo67164w(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: x */
        protected int mo67165x(int i3) {
            return i3 / this.f77019l;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: y */
        protected int mo67166y(int i3) {
            return i3 / this.f77020m;
        }
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        if (this.f77015o == Integer.MAX_VALUE) {
            return this.f77309m.mo70684E(mediaPeriodId, allocator, j3);
        }
        MediaSource.MediaPeriodId mediaPeriodIdM70808d = mediaPeriodId.m70808d(AbstractConcatenatedTimeline.m67150z(mediaPeriodId.f77055a));
        this.f77016p.put(mediaPeriodIdM70808d, mediaPeriodId);
        MediaPeriod mediaPeriodMo70684E = this.f77309m.mo70684E(mediaPeriodIdM70808d, allocator, j3);
        this.f77017q.put(mediaPeriodMo70684E, mediaPeriodIdM70808d);
        return mediaPeriodMo70684E;
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        this.f77309m.mo70685N(mediaPeriod);
        MediaSource.MediaPeriodId mediaPeriodId = (MediaSource.MediaPeriodId) this.f77017q.remove(mediaPeriod);
        if (mediaPeriodId != null) {
            this.f77016p.remove(mediaPeriodId);
        }
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: l */
    public Timeline mo70664l() {
        MaskingMediaSource maskingMediaSource = (MaskingMediaSource) this.f77309m;
        return this.f77015o != Integer.MAX_VALUE ? new LoopingTimeline(maskingMediaSource.m70800F0(), this.f77015o) : new InfinitelyLoopingTimeline(maskingMediaSource.m70800F0());
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: s */
    public boolean mo70665s() {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource
    /* JADX INFO: renamed from: s0 */
    protected MediaSource.MediaPeriodId mo70783s0(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f77015o != Integer.MAX_VALUE ? (MediaSource.MediaPeriodId) this.f77016p.get(mediaPeriodId) : mediaPeriodId;
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource
    /* JADX INFO: renamed from: y0 */
    protected void mo70686y0(Timeline timeline) {
        m70662g0(this.f77015o != Integer.MAX_VALUE ? new LoopingTimeline(timeline, this.f77015o) : new InfinitelyLoopingTimeline(timeline));
    }
}
