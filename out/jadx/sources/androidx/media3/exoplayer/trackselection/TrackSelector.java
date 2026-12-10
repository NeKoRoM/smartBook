package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public abstract class TrackSelector {

    /* JADX INFO: renamed from: a */
    private InvalidationListener f43342a;

    /* JADX INFO: renamed from: b */
    private BandwidthMeter f43343b;

    /* JADX INFO: loaded from: classes14.dex */
    public interface InvalidationListener {
        /* JADX INFO: renamed from: a */
        void mo33805a(Renderer renderer);

        void onTrackSelectionsInvalidated();
    }

    /* JADX INFO: renamed from: b */
    protected final BandwidthMeter m36643b() {
        return (BandwidthMeter) Assertions.m32648i(this.f43343b);
    }

    /* JADX INFO: renamed from: c */
    public RendererCapabilities.Listener mo36506c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m36644d(InvalidationListener invalidationListener, BandwidthMeter bandwidthMeter) {
        this.f43342a = invalidationListener;
        this.f43343b = bandwidthMeter;
    }

    /* JADX INFO: renamed from: e */
    protected final void m36645e() {
        InvalidationListener invalidationListener = this.f43342a;
        if (invalidationListener != null) {
            invalidationListener.onTrackSelectionsInvalidated();
        }
    }

    /* JADX INFO: renamed from: f */
    protected final void m36646f(Renderer renderer) {
        InvalidationListener invalidationListener = this.f43342a;
        if (invalidationListener != null) {
            invalidationListener.mo33805a(renderer);
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean mo36509g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo36626h(Object obj);

    /* JADX INFO: renamed from: i */
    public void mo36510i() {
        this.f43342a = null;
        this.f43343b = null;
    }

    /* JADX INFO: renamed from: j */
    public abstract TrackSelectorResult mo36627j(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);

    /* JADX INFO: renamed from: k */
    public void mo36511k(AudioAttributes audioAttributes) {
    }
}
