package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public abstract class WrappingMediaSource extends CompositeMediaSource<Void> {

    /* JADX INFO: renamed from: n */
    private static final Void f77308n = null;

    /* JADX INFO: renamed from: m */
    protected final MediaSource f77309m;

    protected WrappingMediaSource(MediaSource mediaSource) {
        this.f77309m = mediaSource;
    }

    /* JADX INFO: renamed from: A0 */
    protected final void m71039A0() {
        m70696q0(f77308n, this.f77309m);
    }

    /* JADX INFO: renamed from: B0 */
    protected void mo70798B0() {
        m71039A0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return this.f77309m.mo70684E(mediaPeriodId, allocator, j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        this.f77309m.mo70685N(mediaPeriod);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected final void mo70661f0(TransferListener transferListener) {
        super.mo70661f0(transferListener);
        mo70798B0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77309m.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: l */
    public Timeline mo70664l() {
        return this.f77309m.mo70664l();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: s */
    public boolean mo70665s() {
        return this.f77309m.mo70665s();
    }

    /* JADX INFO: renamed from: s0 */
    protected MediaSource.MediaPeriodId mo70783s0(MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public final MediaSource.MediaPeriodId mo70692l0(Void r2, MediaSource.MediaPeriodId mediaPeriodId) {
        return mo70783s0(mediaPeriodId);
    }

    /* JADX INFO: renamed from: u0 */
    protected long m71041u0(long j3) {
        return j3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final long mo70693m0(Void r2, long j3) {
        return m71041u0(j3);
    }

    /* JADX INFO: renamed from: w0 */
    protected int m71043w0(int i3) {
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public final int mo70694n0(Void r2, int i3) {
        return m71043w0(i3);
    }

    /* JADX INFO: renamed from: y0 */
    protected void mo70686y0(Timeline timeline) {
        m70662g0(timeline);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public final void m70689o0(Void r2, MediaSource mediaSource, Timeline timeline) {
        mo70686y0(timeline);
    }
}
