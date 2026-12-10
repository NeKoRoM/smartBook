package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public interface LoadControl {
    /* JADX INFO: renamed from: a */
    boolean mo67241a(long j3, long j4, float f3);

    /* JADX INFO: renamed from: b */
    boolean mo67242b(Timeline timeline, MediaPeriodId mediaPeriodId, long j3, float f3, boolean z2, long j4);

    /* JADX INFO: renamed from: c */
    void mo67243c(Timeline timeline, MediaPeriodId mediaPeriodId, Renderer[] rendererArr, TrackGroupArray trackGroupArray, ExoTrackSelection[] exoTrackSelectionArr);

    Allocator getAllocator();

    void onPrepared();

    void onReleased();

    void onStopped();
}
