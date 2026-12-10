package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class MaskingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: b */
    public final MediaSource.MediaPeriodId f42620b;

    /* JADX INFO: renamed from: c */
    private final long f42621c;

    /* JADX INFO: renamed from: d */
    private final Allocator f42622d;

    /* JADX INFO: renamed from: f */
    private MediaSource f42623f;

    /* JADX INFO: renamed from: g */
    private MediaPeriod f42624g;

    /* JADX INFO: renamed from: h */
    private MediaPeriod.Callback f42625h;

    /* JADX INFO: renamed from: i */
    private PrepareListener f42626i;

    /* JADX INFO: renamed from: j */
    private boolean f42627j;

    /* JADX INFO: renamed from: k */
    private long f42628k = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes8.dex */
    public interface PrepareListener {
        /* JADX INFO: renamed from: a */
        void mo35990a(MediaSource.MediaPeriodId mediaPeriodId);

        /* JADX INFO: renamed from: b */
        void mo35991b(MediaSource.MediaPeriodId mediaPeriodId, IOException iOException);
    }

    public MaskingMediaPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        this.f42620b = mediaPeriodId;
        this.f42622d = allocator;
        this.f42621c = j3;
    }

    /* JADX INFO: renamed from: k */
    private long m35981k(long j3) {
        long j4 = this.f42628k;
        return j4 != C16907C.TIME_UNSET ? j4 : j3;
    }

    /* JADX INFO: renamed from: a */
    public void m35982a(MediaSource.MediaPeriodId mediaPeriodId) {
        long jM35981k = m35981k(this.f42621c);
        MediaPeriod mediaPeriodMo35147L = ((MediaSource) Assertions.m32644e(this.f42623f)).mo35147L(mediaPeriodId, this.f42622d, jM35981k);
        this.f42624g = mediaPeriodMo35147L;
        if (this.f42625h != null) {
            mediaPeriodMo35147L.mo35133f(this, jM35981k);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        MediaPeriod mediaPeriod = this.f42624g;
        return mediaPeriod != null && mediaPeriod.mo35129b(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo35131d(long j3, SeekParameters seekParameters) {
        return ((MediaPeriod) Util.m32999i(this.f42624g)).mo35131d(j3, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        ((MediaPeriod) Util.m32999i(this.f42624g)).discardBuffer(j3, z2);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: e */
    public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        long j4 = this.f42628k;
        long j5 = (j4 == C16907C.TIME_UNSET || j3 != this.f42621c) ? j3 : j4;
        this.f42628k = C16907C.TIME_UNSET;
        return ((MediaPeriod) Util.m32999i(this.f42624g)).mo35132e(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j5);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo35133f(MediaPeriod.Callback callback, long j3) {
        this.f42625h = callback;
        MediaPeriod mediaPeriod = this.f42624g;
        if (mediaPeriod != null) {
            mediaPeriod.mo35133f(this, m35981k(this.f42621c));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo33808g(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Util.m32999i(this.f42625h)).mo33808g(this);
        PrepareListener prepareListener = this.f42626i;
        if (prepareListener != null) {
            prepareListener.mo35990a(this.f42620b);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return ((MediaPeriod) Util.m32999i(this.f42624g)).getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return ((MediaPeriod) Util.m32999i(this.f42624g)).getNextLoadPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return ((MediaPeriod) Util.m32999i(this.f42624g)).getTrackGroups();
    }

    /* JADX INFO: renamed from: i */
    public long m35983i() {
        return this.f42628k;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        MediaPeriod mediaPeriod = this.f42624g;
        return mediaPeriod != null && mediaPeriod.isLoading();
    }

    /* JADX INFO: renamed from: j */
    public long m35984j() {
        return this.f42621c;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo33809h(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Util.m32999i(this.f42625h)).mo33809h(this);
    }

    /* JADX INFO: renamed from: m */
    public void m35986m(long j3) {
        this.f42628k = j3;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        try {
            MediaPeriod mediaPeriod = this.f42624g;
            if (mediaPeriod != null) {
                mediaPeriod.maybeThrowPrepareError();
            } else {
                MediaSource mediaSource = this.f42623f;
                if (mediaSource != null) {
                    mediaSource.maybeThrowSourceInfoRefreshError();
                }
            }
        } catch (IOException e3) {
            PrepareListener prepareListener = this.f42626i;
            if (prepareListener == null) {
                throw e3;
            }
            if (this.f42627j) {
                return;
            }
            this.f42627j = true;
            prepareListener.mo35991b(this.f42620b, e3);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m35987n() {
        if (this.f42624g != null) {
            ((MediaSource) Assertions.m32644e(this.f42623f)).mo35145A(this.f42624g);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m35988o(MediaSource mediaSource) {
        Assertions.m32646g(this.f42623f == null);
        this.f42623f = mediaSource;
    }

    /* JADX INFO: renamed from: p */
    public void m35989p(PrepareListener prepareListener) {
        this.f42626i = prepareListener;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long readDiscontinuity() {
        return ((MediaPeriod) Util.m32999i(this.f42624g)).readDiscontinuity();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        ((MediaPeriod) Util.m32999i(this.f42624g)).reevaluateBuffer(j3);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long seekToUs(long j3) {
        return ((MediaPeriod) Util.m32999i(this.f42624g)).seekToUs(j3);
    }
}
