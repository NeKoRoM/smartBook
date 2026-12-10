package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: b */
    public final MediaPeriod f76889b;

    /* JADX INFO: renamed from: c */
    private MediaPeriod.Callback f76890c;

    /* JADX INFO: renamed from: d */
    private ClippingSampleStream[] f76891d = new ClippingSampleStream[0];

    /* JADX INFO: renamed from: f */
    private long f76892f;

    /* JADX INFO: renamed from: g */
    long f76893g;

    /* JADX INFO: renamed from: h */
    long f76894h;

    /* JADX INFO: renamed from: i */
    private ClippingMediaSource.IllegalClippingException f76895i;

    /* JADX INFO: loaded from: classes7.dex */
    private final class ClippingSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        public final SampleStream f76896b;

        /* JADX INFO: renamed from: c */
        private boolean f76897c;

        public ClippingSampleStream(SampleStream sampleStream) {
            this.f76896b = sampleStream;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            if (ClippingMediaPeriod.this.m70677h()) {
                return -3;
            }
            if (this.f76897c) {
                decoderInputBuffer.m69052l(4);
                return -4;
            }
            long bufferedPositionUs = ClippingMediaPeriod.this.getBufferedPositionUs();
            int iMo70681a = this.f76896b.mo70681a(formatHolder, decoderInputBuffer, i3);
            if (iMo70681a == -5) {
                Format format = (Format) Assertions.m73586e(formatHolder.f73643b);
                int i4 = format.f73579D;
                if (i4 != 0 || format.f73580E != 0) {
                    ClippingMediaPeriod clippingMediaPeriod = ClippingMediaPeriod.this;
                    if (clippingMediaPeriod.f76893g != 0) {
                        i4 = 0;
                    }
                    formatHolder.f73643b = format.m67570b().m67617P(i4).m67618Q(clippingMediaPeriod.f76894h == Long.MIN_VALUE ? format.f73580E : 0).m67608G();
                }
                return -5;
            }
            long j3 = ClippingMediaPeriod.this.f76894h;
            if (j3 == Long.MIN_VALUE || ((iMo70681a != -4 || decoderInputBuffer.f75034h < j3) && !(iMo70681a == -3 && bufferedPositionUs == Long.MIN_VALUE && !decoderInputBuffer.f75033g))) {
                return iMo70681a;
            }
            decoderInputBuffer.mo69043b();
            decoderInputBuffer.m69052l(4);
            this.f76897c = true;
            return -4;
        }

        /* JADX INFO: renamed from: b */
        public void m70682b() {
            this.f76897c = false;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return !ClippingMediaPeriod.this.m70677h() && this.f76896b.isReady();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() {
            this.f76896b.maybeThrowError();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            if (ClippingMediaPeriod.this.m70677h()) {
                return -3;
            }
            return this.f76896b.skipData(j3);
        }
    }

    public ClippingMediaPeriod(MediaPeriod mediaPeriod, boolean z2, long j3, long j4) {
        this.f76889b = mediaPeriod;
        this.f76892f = z2 ? j3 : C16907C.TIME_UNSET;
        this.f76893g = j3;
        this.f76894h = j4;
    }

    /* JADX INFO: renamed from: a */
    private SeekParameters m70672a(long j3, SeekParameters seekParameters) {
        long jM74052r = Util.m74052r(seekParameters.f74088a, 0L, j3 - this.f76893g);
        long j4 = seekParameters.f74089b;
        long j5 = this.f76894h;
        long jM74052r2 = Util.m74052r(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j3);
        return (jM74052r == seekParameters.f74088a && jM74052r2 == seekParameters.f74089b) ? seekParameters : new SeekParameters(jM74052r, jM74052r2);
    }

    /* JADX INFO: renamed from: k */
    private static boolean m70673k(long j3, ExoTrackSelection[] exoTrackSelectionArr) {
        if (j3 != 0) {
            for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
                if (exoTrackSelection != null) {
                    Format selectedFormat = exoTrackSelection.getSelectedFormat();
                    if (!MimeTypes.m73764a(selectedFormat.f73597n, selectedFormat.f73594k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        long j4 = this.f76893g;
        if (j3 == j4) {
            return j4;
        }
        return this.f76889b.mo70674b(j3, m70672a(j3, seekParameters));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        return this.f76889b.continueLoading(j3);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        long j4;
        boolean z2;
        this.f76891d = new ClippingSampleStream[sampleStreamArr.length];
        SampleStream[] sampleStreamArr2 = new SampleStream[sampleStreamArr.length];
        int i3 = 0;
        while (true) {
            SampleStream sampleStream = null;
            if (i3 >= sampleStreamArr.length) {
                break;
            }
            ClippingSampleStream[] clippingSampleStreamArr = this.f76891d;
            ClippingSampleStream clippingSampleStream = (ClippingSampleStream) sampleStreamArr[i3];
            clippingSampleStreamArr[i3] = clippingSampleStream;
            if (clippingSampleStream != null) {
                sampleStream = clippingSampleStream.f76896b;
            }
            sampleStreamArr2[i3] = sampleStream;
            i3++;
        }
        long jMo70675d = this.f76889b.mo70675d(exoTrackSelectionArr, zArr, sampleStreamArr2, zArr2, j3);
        if (m70677h()) {
            long j5 = this.f76893g;
            if (j3 == j5 && m70673k(j5, exoTrackSelectionArr)) {
                j4 = jMo70675d;
            } else {
                j4 = C16907C.TIME_UNSET;
            }
        } else {
            j4 = C16907C.TIME_UNSET;
        }
        this.f76892f = j4;
        if (jMo70675d != j3) {
            if (jMo70675d >= this.f76893g) {
                long j6 = this.f76894h;
                z2 = j6 == Long.MIN_VALUE || jMo70675d <= j6;
            }
        }
        Assertions.m73588g(z2);
        for (int i4 = 0; i4 < sampleStreamArr.length; i4++) {
            SampleStream sampleStream2 = sampleStreamArr2[i4];
            if (sampleStream2 == null) {
                this.f76891d[i4] = null;
            } else {
                ClippingSampleStream[] clippingSampleStreamArr2 = this.f76891d;
                ClippingSampleStream clippingSampleStream2 = clippingSampleStreamArr2[i4];
                if (clippingSampleStream2 == null || clippingSampleStream2.f76896b != sampleStream2) {
                    clippingSampleStreamArr2[i4] = new ClippingSampleStream(sampleStream2);
                }
            }
            sampleStreamArr[i4] = this.f76891d[i4];
        }
        return jMo70675d;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        this.f76889b.discardBuffer(j3, z2);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f76890c = callback;
        this.f76889b.mo70676f(this, j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo67545g(MediaPeriod mediaPeriod) {
        if (this.f76895i != null) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.m73586e(this.f76890c)).mo67545g(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f76889b.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j3 = this.f76894h;
            if (j3 == Long.MIN_VALUE || bufferedPositionUs < j3) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f76889b.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j3 = this.f76894h;
            if (j3 == Long.MIN_VALUE || nextLoadPositionUs < j3) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f76889b.getTrackGroups();
    }

    /* JADX INFO: renamed from: h */
    boolean m70677h() {
        return this.f76892f != C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo67543e(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m73586e(this.f76890c)).mo67543e(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f76889b.isLoading();
    }

    /* JADX INFO: renamed from: j */
    public void m70679j(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f76895i = illegalClippingException;
    }

    /* JADX INFO: renamed from: l */
    public void m70680l(long j3, long j4) {
        this.f76893g = j3;
        this.f76894h = j4;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws ClippingMediaSource.IllegalClippingException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f76895i;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f76889b.maybeThrowPrepareError();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        if (m70677h()) {
            long j3 = this.f76892f;
            this.f76892f = C16907C.TIME_UNSET;
            long discontinuity = readDiscontinuity();
            return discontinuity != C16907C.TIME_UNSET ? discontinuity : j3;
        }
        long discontinuity2 = this.f76889b.readDiscontinuity();
        if (discontinuity2 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        Assertions.m73588g(discontinuity2 >= this.f76893g);
        long j4 = this.f76894h;
        Assertions.m73588g(j4 == Long.MIN_VALUE || discontinuity2 <= j4);
        return discontinuity2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f76889b.reevaluateBuffer(j3);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        this.f76892f = C16907C.TIME_UNSET;
        boolean z2 = false;
        for (ClippingSampleStream clippingSampleStream : this.f76891d) {
            if (clippingSampleStream != null) {
                clippingSampleStream.m70682b();
            }
        }
        long jSeekToUs = this.f76889b.seekToUs(j3);
        if (jSeekToUs == j3) {
            z2 = true;
        } else if (jSeekToUs >= this.f76893g) {
            long j4 = this.f76894h;
            if (j4 == Long.MIN_VALUE || jSeekToUs <= j4) {
                z2 = true;
            }
        }
        Assertions.m73588g(z2);
        return jSeekToUs;
    }
}
