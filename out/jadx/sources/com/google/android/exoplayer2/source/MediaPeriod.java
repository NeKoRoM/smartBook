package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public interface MediaPeriod extends SequenceableLoader {

    /* JADX INFO: loaded from: classes4.dex */
    public interface Callback extends SequenceableLoader.Callback<MediaPeriod> {
        /* JADX INFO: renamed from: g */
        void mo67545g(MediaPeriod mediaPeriod);
    }

    /* JADX INFO: renamed from: b */
    long mo70674b(long j3, SeekParameters seekParameters);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    boolean continueLoading(long j3);

    /* JADX INFO: renamed from: d */
    long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3);

    void discardBuffer(long j3, boolean z2);

    /* JADX INFO: renamed from: f */
    void mo70676f(Callback callback, long j3);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    long getBufferedPositionUs();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    long getNextLoadPositionUs();

    TrackGroupArray getTrackGroups();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    boolean isLoading();

    void maybeThrowPrepareError();

    long readDiscontinuity();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    void reevaluateBuffer(long j3);

    long seekToUs(long j3);
}
