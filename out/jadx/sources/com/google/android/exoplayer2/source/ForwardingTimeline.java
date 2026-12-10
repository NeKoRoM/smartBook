package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public abstract class ForwardingTimeline extends Timeline {

    /* JADX INFO: renamed from: h */
    protected final Timeline f77001h;

    public ForwardingTimeline(Timeline timeline) {
        this.f77001h = timeline;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: e */
    public int mo67155e(boolean z2) {
        return this.f77001h.mo67155e(z2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: f */
    public int mo67156f(Object obj) {
        return this.f77001h.mo67156f(obj);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: g */
    public int mo67157g(boolean z2) {
        return this.f77001h.mo67157g(z2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: i */
    public int mo67158i(int i3, int i4, boolean z2) {
        return this.f77001h.mo67158i(i3, i4, z2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: k */
    public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
        return this.f77001h.mo67159k(i3, period, z2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: m */
    public int mo68032m() {
        return this.f77001h.mo68032m();
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: p */
    public int mo67161p(int i3, int i4, boolean z2) {
        return this.f77001h.mo67161p(i3, i4, z2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: q */
    public Object mo67162q(int i3) {
        return this.f77001h.mo67162q(i3);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: s */
    public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
        return this.f77001h.mo67163s(i3, window, j3);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: t */
    public int mo68033t() {
        return this.f77001h.mo68033t();
    }
}
