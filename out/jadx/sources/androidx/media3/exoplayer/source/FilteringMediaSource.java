package androidx.media3.exoplayer.source;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class FilteringMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final ImmutableSet f42594o;

    /* JADX INFO: loaded from: classes9.dex */
    private static final class FilteringMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

        /* JADX INFO: renamed from: b */
        public final MediaPeriod f42595b;

        /* JADX INFO: renamed from: c */
        private final ImmutableSet f42596c;

        /* JADX INFO: renamed from: d */
        private MediaPeriod.Callback f42597d;

        /* JADX INFO: renamed from: f */
        private TrackGroupArray f42598f;

        public FilteringMediaPeriod(MediaPeriod mediaPeriod, ImmutableSet immutableSet) {
            this.f42595b = mediaPeriod;
            this.f42596c = immutableSet;
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo33809h(MediaPeriod mediaPeriod) {
            ((MediaPeriod.Callback) Assertions.m32644e(this.f42597d)).mo33809h(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: b */
        public boolean mo35129b(LoadingInfo loadingInfo) {
            return this.f42595b.mo35129b(loadingInfo);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: d */
        public long mo35131d(long j3, SeekParameters seekParameters) {
            return this.f42595b.mo35131d(j3, seekParameters);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public void discardBuffer(long j3, boolean z2) {
            this.f42595b.discardBuffer(j3, z2);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: e */
        public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            return this.f42595b.mo35132e(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j3);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: f */
        public void mo35133f(MediaPeriod.Callback callback, long j3) {
            this.f42597d = callback;
            this.f42595b.mo35133f(this, j3);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: g */
        public void mo33808g(MediaPeriod mediaPeriod) {
            TrackGroupArray trackGroups = mediaPeriod.getTrackGroups();
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i3 = 0; i3 < trackGroups.f42897b; i3++) {
                TrackGroup trackGroupM36219b = trackGroups.m36219b(i3);
                if (this.f42596c.contains(Integer.valueOf(trackGroupM36219b.f39525d))) {
                    builderM80202o.mo80186a(trackGroupM36219b);
                }
            }
            this.f42598f = new TrackGroupArray((TrackGroup[]) builderM80202o.m80218m().toArray(new TrackGroup[0]));
            ((MediaPeriod.Callback) Assertions.m32644e(this.f42597d)).mo33808g(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return this.f42595b.getBufferedPositionUs();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return this.f42595b.getNextLoadPositionUs();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return (TrackGroupArray) Assertions.m32644e(this.f42598f);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public boolean isLoading() {
            return this.f42595b.isLoading();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public void maybeThrowPrepareError() {
            this.f42595b.maybeThrowPrepareError();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public long readDiscontinuity() {
            return this.f42595b.readDiscontinuity();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public void reevaluateBuffer(long j3) {
            this.f42595b.reevaluateBuffer(j3);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public long seekToUs(long j3) {
            return this.f42595b.seekToUs(j3);
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        super.mo35145A(((FilteringMediaPeriod) mediaPeriod).f42595b);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return new FilteringMediaPeriod(super.mo35147L(mediaPeriodId, allocator, j3), this.f42594o);
    }
}
