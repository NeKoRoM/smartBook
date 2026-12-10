package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class FilteringMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: o */
    private final ImmutableSet f76996o;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class FilteringMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

        /* JADX INFO: renamed from: b */
        public final MediaPeriod f76997b;

        /* JADX INFO: renamed from: c */
        private final ImmutableSet f76998c;

        /* JADX INFO: renamed from: d */
        private MediaPeriod.Callback f76999d;

        /* JADX INFO: renamed from: f */
        private TrackGroupArray f77000f;

        public FilteringMediaPeriod(MediaPeriod mediaPeriod, ImmutableSet immutableSet) {
            this.f76997b = mediaPeriod;
            this.f76998c = immutableSet;
        }

        @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo67543e(MediaPeriod mediaPeriod) {
            ((MediaPeriod.Callback) Assertions.m73586e(this.f76999d)).mo67543e(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: b */
        public long mo70674b(long j3, SeekParameters seekParameters) {
            return this.f76997b.mo70674b(j3, seekParameters);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean continueLoading(long j3) {
            return this.f76997b.continueLoading(j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: d */
        public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            return this.f76997b.mo70675d(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void discardBuffer(long j3, boolean z2) {
            this.f76997b.discardBuffer(j3, z2);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: f */
        public void mo70676f(MediaPeriod.Callback callback, long j3) {
            this.f76999d = callback;
            this.f76997b.mo70676f(this, j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: g */
        public void mo67545g(MediaPeriod mediaPeriod) {
            TrackGroupArray trackGroups = mediaPeriod.getTrackGroups();
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (int i3 = 0; i3 < trackGroups.f77304b; i3++) {
                TrackGroup trackGroupM71037b = trackGroups.m71037b(i3);
                if (this.f76998c.contains(Integer.valueOf(trackGroupM71037b.f77298d))) {
                    builderM80202o.mo80186a(trackGroupM71037b);
                }
            }
            this.f77000f = new TrackGroupArray((TrackGroup[]) builderM80202o.m80218m().toArray(new TrackGroup[0]));
            ((MediaPeriod.Callback) Assertions.m73586e(this.f76999d)).mo67545g(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return this.f76997b.getBufferedPositionUs();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return this.f76997b.getNextLoadPositionUs();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return (TrackGroupArray) Assertions.m73586e(this.f77000f);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
            return this.f76997b.isLoading();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void maybeThrowPrepareError() {
            this.f76997b.maybeThrowPrepareError();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long readDiscontinuity() {
            return this.f76997b.readDiscontinuity();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public void reevaluateBuffer(long j3) {
            this.f76997b.reevaluateBuffer(j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long seekToUs(long j3) {
            return this.f76997b.seekToUs(j3);
        }
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return new FilteringMediaPeriod(super.mo70684E(mediaPeriodId, allocator, j3), this.f76996o);
    }

    @Override // com.google.android.exoplayer2.source.WrappingMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        super.mo70685N(((FilteringMediaPeriod) mediaPeriod).f76997b);
    }
}
