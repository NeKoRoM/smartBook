package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public interface MediaPeriod extends SequenceableLoader {

    /* JADX INFO: loaded from: classes13.dex */
    public interface Callback extends SequenceableLoader.Callback<MediaPeriod> {
        /* JADX INFO: renamed from: g */
        void mo33808g(MediaPeriod mediaPeriod);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    boolean mo35129b(LoadingInfo loadingInfo);

    /* JADX INFO: renamed from: d */
    long mo35131d(long j3, SeekParameters seekParameters);

    void discardBuffer(long j3, boolean z2);

    /* JADX INFO: renamed from: e */
    long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3);

    /* JADX INFO: renamed from: f */
    void mo35133f(Callback callback, long j3);

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    long getBufferedPositionUs();

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    long getNextLoadPositionUs();

    TrackGroupArray getTrackGroups();

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    boolean isLoading();

    void maybeThrowPrepareError();

    long readDiscontinuity();

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    void reevaluateBuffer(long j3);

    long seekToUs(long j3);
}
