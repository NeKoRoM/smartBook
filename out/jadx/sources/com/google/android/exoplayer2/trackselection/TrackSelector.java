package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class TrackSelector {

    /* JADX INFO: renamed from: a */
    private InvalidationListener f79468a;

    /* JADX INFO: renamed from: b */
    private BandwidthMeter f79469b;

    /* JADX INFO: loaded from: classes14.dex */
    public interface InvalidationListener {
        /* JADX INFO: renamed from: a */
        void mo67538a(Renderer renderer);

        void onTrackSelectionsInvalidated();
    }

    /* JADX INFO: renamed from: b */
    protected final BandwidthMeter m72847b() {
        return (BandwidthMeter) Assertions.m73590i(this.f79469b);
    }

    /* JADX INFO: renamed from: c */
    public TrackSelectionParameters mo72651c() {
        return TrackSelectionParameters.f79387C;
    }

    /* JADX INFO: renamed from: d */
    protected final void m72848d() {
        InvalidationListener invalidationListener = this.f79468a;
        if (invalidationListener != null) {
            invalidationListener.onTrackSelectionsInvalidated();
        }
    }

    /* JADX INFO: renamed from: e */
    protected final void m72849e(Renderer renderer) {
        InvalidationListener invalidationListener = this.f79468a;
        if (invalidationListener != null) {
            invalidationListener.mo67538a(renderer);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean mo72652f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo72770g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract TrackSelectorResult mo72771h(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);

    /* JADX INFO: renamed from: i */
    public void mo72653i(TrackSelectionParameters trackSelectionParameters) {
    }
}
