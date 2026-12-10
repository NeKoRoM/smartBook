package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: b */
    public final MediaPeriod f42486b;

    /* JADX INFO: renamed from: c */
    private MediaPeriod.Callback f42487c;

    /* JADX INFO: renamed from: d */
    private ClippingSampleStream[] f42488d = new ClippingSampleStream[0];

    /* JADX INFO: renamed from: f */
    private long f42489f;

    /* JADX INFO: renamed from: g */
    long f42490g;

    /* JADX INFO: renamed from: h */
    long f42491h;

    /* JADX INFO: renamed from: i */
    private ClippingMediaSource.IllegalClippingException f42492i;

    /* JADX INFO: loaded from: classes7.dex */
    private final class ClippingSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        public final SampleStream f42493b;

        /* JADX INFO: renamed from: c */
        private boolean f42494c;

        public ClippingSampleStream(SampleStream sampleStream) {
            this.f42493b = sampleStream;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            if (ClippingMediaPeriod.this.m35879i()) {
                return -3;
            }
            if (this.f42494c) {
                decoderInputBuffer.m33359l(4);
                return -4;
            }
            long bufferedPositionUs = ClippingMediaPeriod.this.getBufferedPositionUs();
            int iMo35160a = this.f42493b.mo35160a(formatHolder, decoderInputBuffer, i3);
            if (iMo35160a == -5) {
                Format format = (Format) Assertions.m32644e(formatHolder.f40669b);
                int i4 = format.f38928D;
                if (i4 != 0 || format.f38929E != 0) {
                    ClippingMediaPeriod clippingMediaPeriod = ClippingMediaPeriod.this;
                    if (clippingMediaPeriod.f42490g != 0) {
                        i4 = 0;
                    }
                    formatHolder.f40669b = format.m31843b().m31892R(i4).m31893S(clippingMediaPeriod.f42491h == Long.MIN_VALUE ? format.f38929E : 0).m31882H();
                }
                return -5;
            }
            long j3 = ClippingMediaPeriod.this.f42491h;
            if (j3 == Long.MIN_VALUE || ((iMo35160a != -4 || decoderInputBuffer.f40327h < j3) && !(iMo35160a == -3 && bufferedPositionUs == Long.MIN_VALUE && !decoderInputBuffer.f40326g))) {
                return iMo35160a;
            }
            decoderInputBuffer.mo33350b();
            decoderInputBuffer.m33359l(4);
            this.f42494c = true;
            return -4;
        }

        /* JADX INFO: renamed from: b */
        public void m35883b() {
            this.f42494c = false;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return !ClippingMediaPeriod.this.m35879i() && this.f42493b.isReady();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public void maybeThrowError() {
            this.f42493b.maybeThrowError();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public int skipData(long j3) {
            if (ClippingMediaPeriod.this.m35879i()) {
                return -3;
            }
            return this.f42493b.skipData(j3);
        }
    }

    public ClippingMediaPeriod(MediaPeriod mediaPeriod, boolean z2, long j3, long j4) {
        this.f42486b = mediaPeriod;
        this.f42489f = z2 ? j3 : C16907C.TIME_UNSET;
        this.f42490g = j3;
        this.f42491h = j4;
    }

    /* JADX INFO: renamed from: a */
    private SeekParameters m35877a(long j3, SeekParameters seekParameters) {
        long jM33022q = Util.m33022q(seekParameters.f40810a, 0L, j3 - this.f42490g);
        long j4 = seekParameters.f40811b;
        long j5 = this.f42491h;
        long jM33022q2 = Util.m33022q(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j3);
        return (jM33022q == seekParameters.f40810a && jM33022q2 == seekParameters.f40811b) ? seekParameters : new SeekParameters(jM33022q, jM33022q2);
    }

    /* JADX INFO: renamed from: l */
    private static boolean m35878l(long j3, ExoTrackSelection[] exoTrackSelectionArr) {
        if (j3 != 0) {
            for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
                if (exoTrackSelection != null) {
                    Format selectedFormat = exoTrackSelection.getSelectedFormat();
                    if (!MimeTypes.m32113a(selectedFormat.f38947n, selectedFormat.f38944k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        return this.f42486b.mo35129b(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo35131d(long j3, SeekParameters seekParameters) {
        long j4 = this.f42490g;
        if (j3 == j4) {
            return j4;
        }
        return this.f42486b.mo35131d(j3, m35877a(j3, seekParameters));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        this.f42486b.discardBuffer(j3, z2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: e */
    public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        long j4;
        boolean z2;
        this.f42488d = new ClippingSampleStream[sampleStreamArr.length];
        SampleStream[] sampleStreamArr2 = new SampleStream[sampleStreamArr.length];
        int i3 = 0;
        while (true) {
            SampleStream sampleStream = null;
            if (i3 >= sampleStreamArr.length) {
                break;
            }
            ClippingSampleStream[] clippingSampleStreamArr = this.f42488d;
            ClippingSampleStream clippingSampleStream = (ClippingSampleStream) sampleStreamArr[i3];
            clippingSampleStreamArr[i3] = clippingSampleStream;
            if (clippingSampleStream != null) {
                sampleStream = clippingSampleStream.f42493b;
            }
            sampleStreamArr2[i3] = sampleStream;
            i3++;
        }
        long jMo35132e = this.f42486b.mo35132e(exoTrackSelectionArr, zArr, sampleStreamArr2, zArr2, j3);
        if (m35879i()) {
            long j5 = this.f42490g;
            if (j3 == j5 && m35878l(j5, exoTrackSelectionArr)) {
                j4 = jMo35132e;
            } else {
                j4 = C16907C.TIME_UNSET;
            }
        } else {
            j4 = C16907C.TIME_UNSET;
        }
        this.f42489f = j4;
        if (jMo35132e != j3) {
            if (jMo35132e >= this.f42490g) {
                long j6 = this.f42491h;
                z2 = j6 == Long.MIN_VALUE || jMo35132e <= j6;
            }
        }
        Assertions.m32646g(z2);
        for (int i4 = 0; i4 < sampleStreamArr.length; i4++) {
            SampleStream sampleStream2 = sampleStreamArr2[i4];
            if (sampleStream2 == null) {
                this.f42488d[i4] = null;
            } else {
                ClippingSampleStream[] clippingSampleStreamArr2 = this.f42488d;
                ClippingSampleStream clippingSampleStream2 = clippingSampleStreamArr2[i4];
                if (clippingSampleStream2 == null || clippingSampleStream2.f42493b != sampleStream2) {
                    clippingSampleStreamArr2[i4] = new ClippingSampleStream(sampleStream2);
                }
            }
            sampleStreamArr[i4] = this.f42488d[i4];
        }
        return jMo35132e;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo35133f(MediaPeriod.Callback callback, long j3) {
        this.f42487c = callback;
        this.f42486b.mo35133f(this, j3);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo33808g(MediaPeriod mediaPeriod) {
        if (this.f42492i != null) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42487c)).mo33808g(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f42486b.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j3 = this.f42491h;
            if (j3 == Long.MIN_VALUE || bufferedPositionUs < j3) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f42486b.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j3 = this.f42491h;
            if (j3 == Long.MIN_VALUE || nextLoadPositionUs < j3) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f42486b.getTrackGroups();
    }

    /* JADX INFO: renamed from: i */
    boolean m35879i() {
        return this.f42489f != C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f42486b.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo33809h(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42487c)).mo33809h(this);
    }

    /* JADX INFO: renamed from: k */
    public void m35881k(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f42492i = illegalClippingException;
    }

    /* JADX INFO: renamed from: m */
    public void m35882m(long j3, long j4) {
        this.f42490g = j3;
        this.f42491h = j4;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void maybeThrowPrepareError() throws ClippingMediaSource.IllegalClippingException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f42492i;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f42486b.maybeThrowPrepareError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long readDiscontinuity() {
        if (m35879i()) {
            long j3 = this.f42489f;
            this.f42489f = C16907C.TIME_UNSET;
            long discontinuity = readDiscontinuity();
            return discontinuity != C16907C.TIME_UNSET ? discontinuity : j3;
        }
        long discontinuity2 = this.f42486b.readDiscontinuity();
        if (discontinuity2 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        Assertions.m32646g(discontinuity2 >= this.f42490g);
        long j4 = this.f42491h;
        Assertions.m32646g(j4 == Long.MIN_VALUE || discontinuity2 <= j4);
        return discontinuity2;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f42486b.reevaluateBuffer(j3);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long seekToUs(long j3) {
        this.f42489f = C16907C.TIME_UNSET;
        boolean z2 = false;
        for (ClippingSampleStream clippingSampleStream : this.f42488d) {
            if (clippingSampleStream != null) {
                clippingSampleStream.m35883b();
            }
        }
        long jSeekToUs = this.f42486b.seekToUs(j3);
        if (jSeekToUs == j3) {
            z2 = true;
        } else if (jSeekToUs >= this.f42490g) {
            long j4 = this.f42491h;
            if (j4 == Long.MIN_VALUE || jSeekToUs <= j4) {
                z2 = true;
            }
        }
        Assertions.m32646g(z2);
        return jSeekToUs;
    }
}
