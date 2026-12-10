package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public abstract class ForwardingTimeline extends Timeline {

    /* JADX INFO: renamed from: h */
    protected final Timeline f42599h;

    public ForwardingTimeline(Timeline timeline) {
        this.f42599h = timeline;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: e */
    public int mo32280e(boolean z2) {
        return this.f42599h.mo32280e(z2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: f */
    public int mo32281f(Object obj) {
        return this.f42599h.mo32281f(obj);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: g */
    public int mo32282g(boolean z2) {
        return this.f42599h.mo32282g(z2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: i */
    public int mo32283i(int i3, int i4, boolean z2) {
        return this.f42599h.mo32283i(i3, i4, z2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: k */
    public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
        return this.f42599h.mo32284k(i3, period, z2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: m */
    public int mo32286m() {
        return this.f42599h.mo32286m();
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: p */
    public int mo32287p(int i3, int i4, boolean z2) {
        return this.f42599h.mo32287p(i3, i4, z2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: q */
    public Object mo32288q(int i3) {
        return this.f42599h.mo32288q(i3);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: s */
    public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
        return this.f42599h.mo32289s(i3, window, j3);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: t */
    public int mo32290t() {
        return this.f42599h.mo32290t();
    }
}
