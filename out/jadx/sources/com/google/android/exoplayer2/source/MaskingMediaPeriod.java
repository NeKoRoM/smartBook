package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class MaskingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: b */
    public final MediaSource.MediaPeriodId f77022b;

    /* JADX INFO: renamed from: c */
    private final long f77023c;

    /* JADX INFO: renamed from: d */
    private final Allocator f77024d;

    /* JADX INFO: renamed from: f */
    private MediaSource f77025f;

    /* JADX INFO: renamed from: g */
    private MediaPeriod f77026g;

    /* JADX INFO: renamed from: h */
    private MediaPeriod.Callback f77027h;

    /* JADX INFO: renamed from: i */
    private PrepareListener f77028i;

    /* JADX INFO: renamed from: j */
    private boolean f77029j;

    /* JADX INFO: renamed from: k */
    private long f77030k = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes2.dex */
    public interface PrepareListener {
        /* JADX INFO: renamed from: a */
        void mo70793a(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException);

        /* JADX INFO: renamed from: b */
        void mo70794b(MediaSource.MediaPeriodId mediaPeriodId);
    }

    public MaskingMediaPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        this.f77022b = mediaPeriodId;
        this.f77024d = allocator;
        this.f77023c = j3;
    }

    /* JADX INFO: renamed from: j */
    private long m70784j(long j3) {
        long j4 = this.f77030k;
        return j4 != C16907C.TIME_UNSET ? j4 : j3;
    }

    /* JADX INFO: renamed from: a */
    public void m70785a(MediaSource.MediaPeriodId mediaPeriodId) {
        long jM70784j = m70784j(this.f77023c);
        MediaPeriod mediaPeriodMo70684E = ((MediaSource) Assertions.m73586e(this.f77025f)).mo70684E(mediaPeriodId, this.f77024d, jM70784j);
        this.f77026g = mediaPeriodMo70684E;
        if (this.f77027h != null) {
            mediaPeriodMo70684E.mo70676f(this, jM70784j);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        return ((MediaPeriod) Util.m74036j(this.f77026g)).mo70674b(j3, seekParameters);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        MediaPeriod mediaPeriod = this.f77026g;
        return mediaPeriod != null && mediaPeriod.continueLoading(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        long j4;
        long j5 = this.f77030k;
        if (j5 == C16907C.TIME_UNSET || j3 != this.f77023c) {
            j4 = j3;
        } else {
            this.f77030k = C16907C.TIME_UNSET;
            j4 = j5;
        }
        return ((MediaPeriod) Util.m74036j(this.f77026g)).mo70675d(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j4);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        ((MediaPeriod) Util.m74036j(this.f77026g)).discardBuffer(j3, z2);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f77027h = callback;
        MediaPeriod mediaPeriod = this.f77026g;
        if (mediaPeriod != null) {
            mediaPeriod.mo70676f(this, m70784j(this.f77023c));
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo67545g(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Util.m74036j(this.f77027h)).mo67545g(this);
        PrepareListener prepareListener = this.f77028i;
        if (prepareListener != null) {
            prepareListener.mo70794b(this.f77022b);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return ((MediaPeriod) Util.m74036j(this.f77026g)).getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return ((MediaPeriod) Util.m74036j(this.f77026g)).getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return ((MediaPeriod) Util.m74036j(this.f77026g)).getTrackGroups();
    }

    /* JADX INFO: renamed from: h */
    public long m70786h() {
        return this.f77030k;
    }

    /* JADX INFO: renamed from: i */
    public long m70787i() {
        return this.f77023c;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        MediaPeriod mediaPeriod = this.f77026g;
        return mediaPeriod != null && mediaPeriod.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo67543e(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Util.m74036j(this.f77027h)).mo67543e(this);
    }

    /* JADX INFO: renamed from: l */
    public void m70789l(long j3) {
        this.f77030k = j3;
    }

    /* JADX INFO: renamed from: m */
    public void m70790m() {
        if (this.f77026g != null) {
            ((MediaSource) Assertions.m73586e(this.f77025f)).mo70685N(this.f77026g);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        try {
            MediaPeriod mediaPeriod = this.f77026g;
            if (mediaPeriod != null) {
                mediaPeriod.maybeThrowPrepareError();
            } else {
                MediaSource mediaSource = this.f77025f;
                if (mediaSource != null) {
                    mediaSource.maybeThrowSourceInfoRefreshError();
                }
            }
        } catch (IOException e3) {
            PrepareListener prepareListener = this.f77028i;
            if (prepareListener == null) {
                throw e3;
            }
            if (this.f77029j) {
                return;
            }
            this.f77029j = true;
            prepareListener.mo70793a(this.f77022b, e3);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m70791n(MediaSource mediaSource) {
        Assertions.m73588g(this.f77025f == null);
        this.f77025f = mediaSource;
    }

    /* JADX INFO: renamed from: o */
    public void m70792o(PrepareListener prepareListener) {
        this.f77028i = prepareListener;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return ((MediaPeriod) Util.m74036j(this.f77026g)).readDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        ((MediaPeriod) Util.m74036j(this.f77026g)).reevaluateBuffer(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        return ((MediaPeriod) Util.m74036j(this.f77026g)).seekToUs(j3);
    }
}
