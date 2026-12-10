package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.Allocator;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public abstract class WrappingMediaSource extends CompositeMediaSource<Void> {

    /* JADX INFO: renamed from: n */
    private static final Void f42901n = null;

    /* JADX INFO: renamed from: m */
    protected final MediaSource f42902m;

    protected WrappingMediaSource(MediaSource mediaSource) {
        this.f42902m = mediaSource;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        this.f42902m.mo35145A(mediaPeriod);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public final void m35888p0(Void r2, MediaSource mediaSource, Timeline timeline) {
        mo35885z0(timeline);
    }

    /* JADX INFO: renamed from: B0 */
    protected final void m36222B0() {
        m35895r0(f42901n, this.f42902m);
    }

    /* JADX INFO: renamed from: C0 */
    protected void mo35995C0() {
        m36222B0();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return this.f42902m.mo35147L(mediaPeriodId, allocator, j3);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public void mo35148U(MediaItem mediaItem) {
        this.f42902m.mo35148U(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected final void mo35149g0(TransferListener transferListener) {
        super.mo35149g0(transferListener);
        mo35995C0();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f42902m.getMediaItem();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: l */
    public Timeline mo35869l() {
        return this.f42902m.mo35869l();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: s */
    public boolean mo35870s() {
        return this.f42902m.mo35870s();
    }

    /* JADX INFO: renamed from: t0 */
    protected MediaSource.MediaPeriodId mo35980t0(MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final MediaSource.MediaPeriodId mo35891m0(Void r2, MediaSource.MediaPeriodId mediaPeriodId) {
        return mo35980t0(mediaPeriodId);
    }

    /* JADX INFO: renamed from: v0 */
    protected long m36224v0(long j3, MediaSource.MediaPeriodId mediaPeriodId) {
        return j3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final long mo35892n0(Void r2, long j3, MediaSource.MediaPeriodId mediaPeriodId) {
        return m36224v0(j3, mediaPeriodId);
    }

    /* JADX INFO: renamed from: x0 */
    protected int m36226x0(int i3) {
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public final int mo35893o0(Void r2, int i3) {
        return m36226x0(i3);
    }

    /* JADX INFO: renamed from: z0 */
    protected void mo35885z0(Timeline timeline) {
        m35868h0(timeline);
    }
}
