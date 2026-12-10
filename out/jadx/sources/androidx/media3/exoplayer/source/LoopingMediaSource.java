package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.AbstractConcatenatedTimeline;
import androidx.media3.exoplayer.upstream.Allocator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
@Deprecated
public final class LoopingMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final int f42613o;

    /* JADX INFO: renamed from: p */
    private final Map f42614p;

    /* JADX INFO: renamed from: q */
    private final Map f42615q;

    private static final class InfinitelyLoopingTimeline extends ForwardingTimeline {
        public InfinitelyLoopingTimeline(Timeline timeline) {
            super(timeline);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: i */
        public int mo32283i(int i3, int i4, boolean z2) {
            int iMo32283i = this.f42599h.mo32283i(i3, i4, z2);
            return iMo32283i == -1 ? mo32280e(z2) : iMo32283i;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: p */
        public int mo32287p(int i3, int i4, boolean z2) {
            int iMo32287p = this.f42599h.mo32287p(i3, i4, z2);
            return iMo32287p == -1 ? mo32282g(z2) : iMo32287p;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class LoopingTimeline extends AbstractConcatenatedTimeline {

        /* JADX INFO: renamed from: k */
        private final Timeline f42616k;

        /* JADX INFO: renamed from: l */
        private final int f42617l;

        /* JADX INFO: renamed from: m */
        private final int f42618m;

        /* JADX INFO: renamed from: n */
        private final int f42619n;

        public LoopingTimeline(Timeline timeline, int i3) {
            super(false, new ShuffleOrder.UnshuffledShuffleOrder(i3));
            this.f42616k = timeline;
            int iMo32286m = timeline.mo32286m();
            this.f42617l = iMo32286m;
            this.f42618m = timeline.mo32290t();
            this.f42619n = i3;
            if (iMo32286m > 0) {
                Assertions.m32647h(i3 <= Integer.MAX_VALUE / iMo32286m, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: B */
        protected Object mo33400B(int i3) {
            return Integer.valueOf(i3);
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: D */
        protected int mo33401D(int i3) {
            return i3 * this.f42617l;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: E */
        protected int mo33402E(int i3) {
            return i3 * this.f42618m;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: H */
        protected Timeline mo33403H(int i3) {
            return this.f42616k;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: m */
        public int mo32286m() {
            return this.f42617l * this.f42619n;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: t */
        public int mo32290t() {
            return this.f42618m * this.f42619n;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: w */
        protected int mo33404w(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: x */
        protected int mo33405x(int i3) {
            return i3 / this.f42617l;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: y */
        protected int mo33406y(int i3) {
            return i3 / this.f42618m;
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        this.f42902m.mo35145A(mediaPeriod);
        MediaSource.MediaPeriodId mediaPeriodId = (MediaSource.MediaPeriodId) this.f42615q.remove(mediaPeriod);
        if (mediaPeriodId != null) {
            this.f42614p.remove(mediaPeriodId);
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        if (this.f42613o == Integer.MAX_VALUE) {
            return this.f42902m.mo35147L(mediaPeriodId, allocator, j3);
        }
        MediaSource.MediaPeriodId mediaPeriodIdM36006a = mediaPeriodId.m36006a(AbstractConcatenatedTimeline.m33399z(mediaPeriodId.f42654a));
        this.f42614p.put(mediaPeriodIdM36006a, mediaPeriodId);
        MediaPeriod mediaPeriodMo35147L = this.f42902m.mo35147L(mediaPeriodIdM36006a, allocator, j3);
        this.f42615q.put(mediaPeriodMo35147L, mediaPeriodIdM36006a);
        return mediaPeriodMo35147L;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: l */
    public Timeline mo35869l() {
        MaskingMediaSource maskingMediaSource = (MaskingMediaSource) this.f42902m;
        return this.f42613o != Integer.MAX_VALUE ? new LoopingTimeline(maskingMediaSource.m35997G0(), this.f42613o) : new InfinitelyLoopingTimeline(maskingMediaSource.m35997G0());
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: s */
    public boolean mo35870s() {
        return false;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: t0 */
    protected MediaSource.MediaPeriodId mo35980t0(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f42613o != Integer.MAX_VALUE ? (MediaSource.MediaPeriodId) this.f42614p.get(mediaPeriodId) : mediaPeriodId;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: z0 */
    protected void mo35885z0(Timeline timeline) {
        m35868h0(this.f42613o != Integer.MAX_VALUE ? new LoopingTimeline(timeline, this.f42613o) : new InfinitelyLoopingTimeline(timeline));
    }
}
