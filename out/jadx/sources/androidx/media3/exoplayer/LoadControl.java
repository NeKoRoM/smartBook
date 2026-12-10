package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public interface LoadControl {
    /* JADX INFO: renamed from: a */
    boolean mo33479a(long j3, long j4, float f3);

    /* JADX INFO: renamed from: b */
    void mo33480b(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Renderer[] rendererArr, TrackGroupArray trackGroupArray, ExoTrackSelection[] exoTrackSelectionArr);

    /* JADX INFO: renamed from: c */
    boolean mo33481c(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3, float f3, boolean z2, long j4);

    Allocator getAllocator();

    long getBackBufferDurationUs();

    void onPrepared();

    void onReleased();

    void onStopped();

    boolean retainBackBufferFromKeyframe();
}
