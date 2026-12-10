package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
final class TimeOffsetMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: b */
    private final MediaPeriod f42888b;

    /* JADX INFO: renamed from: c */
    private final long f42889c;

    /* JADX INFO: renamed from: d */
    private MediaPeriod.Callback f42890d;

    private static final class TimeOffsetSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final SampleStream f42891b;

        /* JADX INFO: renamed from: c */
        private final long f42892c;

        public TimeOffsetSampleStream(SampleStream sampleStream, long j3) {
            this.f42891b = sampleStream;
            this.f42892c = j3;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            int iMo35160a = this.f42891b.mo35160a(formatHolder, decoderInputBuffer, i3);
            if (iMo35160a == -4) {
                decoderInputBuffer.f40327h += this.f42892c;
            }
            return iMo35160a;
        }

        /* JADX INFO: renamed from: b */
        public SampleStream m36215b() {
            return this.f42891b;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return this.f42891b.isReady();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public void maybeThrowError() {
            this.f42891b.maybeThrowError();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public int skipData(long j3) {
            return this.f42891b.skipData(j3 - this.f42892c);
        }
    }

    public TimeOffsetMediaPeriod(MediaPeriod mediaPeriod, long j3) {
        this.f42888b = mediaPeriod;
        this.f42889c = j3;
    }

    /* JADX INFO: renamed from: a */
    public MediaPeriod m36213a() {
        return this.f42888b;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        return this.f42888b.mo35129b(loadingInfo.m33832a().m33839f(loadingInfo.f40670a - this.f42889c).m33837d());
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo35131d(long j3, SeekParameters seekParameters) {
        return this.f42888b.mo35131d(j3 - this.f42889c, seekParameters) + this.f42889c;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        this.f42888b.discardBuffer(j3 - this.f42889c, z2);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: e */
    public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        SampleStream[] sampleStreamArr2 = new SampleStream[sampleStreamArr.length];
        int i3 = 0;
        while (true) {
            SampleStream sampleStreamM36215b = null;
            if (i3 >= sampleStreamArr.length) {
                break;
            }
            TimeOffsetSampleStream timeOffsetSampleStream = (TimeOffsetSampleStream) sampleStreamArr[i3];
            if (timeOffsetSampleStream != null) {
                sampleStreamM36215b = timeOffsetSampleStream.m36215b();
            }
            sampleStreamArr2[i3] = sampleStreamM36215b;
            i3++;
        }
        long jMo35132e = this.f42888b.mo35132e(exoTrackSelectionArr, zArr, sampleStreamArr2, zArr2, j3 - this.f42889c);
        for (int i4 = 0; i4 < sampleStreamArr.length; i4++) {
            SampleStream sampleStream = sampleStreamArr2[i4];
            if (sampleStream == null) {
                sampleStreamArr[i4] = null;
            } else {
                SampleStream sampleStream2 = sampleStreamArr[i4];
                if (sampleStream2 == null || ((TimeOffsetSampleStream) sampleStream2).m36215b() != sampleStream) {
                    sampleStreamArr[i4] = new TimeOffsetSampleStream(sampleStream, this.f42889c);
                }
            }
        }
        return jMo35132e + this.f42889c;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo35133f(MediaPeriod.Callback callback, long j3) {
        this.f42890d = callback;
        this.f42888b.mo35133f(this, j3 - this.f42889c);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo33808g(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42890d)).mo33808g(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f42888b.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f42889c + bufferedPositionUs;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f42888b.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f42889c + nextLoadPositionUs;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f42888b.getTrackGroups();
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo33809h(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42890d)).mo33809h(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f42888b.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void maybeThrowPrepareError() {
        this.f42888b.maybeThrowPrepareError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long readDiscontinuity() {
        long discontinuity = this.f42888b.readDiscontinuity();
        return discontinuity == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : this.f42889c + discontinuity;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f42888b.reevaluateBuffer(j3 - this.f42889c);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long seekToUs(long j3) {
        return this.f42888b.seekToUs(j3 - this.f42889c) + this.f42889c;
    }
}
