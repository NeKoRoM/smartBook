package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class SilenceMediaSource extends BaseMediaSource {

    /* JADX INFO: renamed from: l */
    private static final Format f77229l;

    /* JADX INFO: renamed from: m */
    private static final MediaItem f77230m;

    /* JADX INFO: renamed from: n */
    private static final byte[] f77231n;

    /* JADX INFO: renamed from: j */
    private final long f77232j;

    /* JADX INFO: renamed from: k */
    private final MediaItem f77233k;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Factory {
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class SilenceMediaPeriod implements MediaPeriod {

        /* JADX INFO: renamed from: d */
        private static final TrackGroupArray f77234d = new TrackGroupArray(new TrackGroup(SilenceMediaSource.f77229l));

        /* JADX INFO: renamed from: b */
        private final long f77235b;

        /* JADX INFO: renamed from: c */
        private final ArrayList f77236c = new ArrayList();

        public SilenceMediaPeriod(long j3) {
            this.f77235b = j3;
        }

        /* JADX INFO: renamed from: a */
        private long m71005a(long j3) {
            return Util.m74052r(j3, 0L, this.f77235b);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: b */
        public long mo70674b(long j3, SeekParameters seekParameters) {
            return m71005a(j3);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean continueLoading(long j3) {
            return false;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: d */
        public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            long jM71005a = m71005a(j3);
            for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
                SampleStream sampleStream = sampleStreamArr[i3];
                if (sampleStream != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                    this.f77236c.remove(sampleStream);
                    sampleStreamArr[i3] = null;
                }
                if (sampleStreamArr[i3] == null && exoTrackSelectionArr[i3] != null) {
                    SilenceSampleStream silenceSampleStream = new SilenceSampleStream(this.f77235b);
                    silenceSampleStream.m71006b(jM71005a);
                    this.f77236c.add(silenceSampleStream);
                    sampleStreamArr[i3] = silenceSampleStream;
                    zArr2[i3] = true;
                }
            }
            return jM71005a;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void discardBuffer(long j3, boolean z2) {
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: f */
        public void mo70676f(MediaPeriod.Callback callback, long j3) {
            callback.mo67545g(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return f77234d;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void maybeThrowPrepareError() {
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long readDiscontinuity() {
            return C16907C.TIME_UNSET;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public void reevaluateBuffer(long j3) {
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long seekToUs(long j3) {
            long jM71005a = m71005a(j3);
            for (int i3 = 0; i3 < this.f77236c.size(); i3++) {
                ((SilenceSampleStream) this.f77236c.get(i3)).m71006b(jM71005a);
            }
            return jM71005a;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class SilenceSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final long f77237b;

        /* JADX INFO: renamed from: c */
        private boolean f77238c;

        /* JADX INFO: renamed from: d */
        private long f77239d;

        public SilenceSampleStream(long j3) {
            this.f77237b = SilenceMediaSource.m71003m0(j3);
            m71006b(0L);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            if (!this.f77238c || (i3 & 2) != 0) {
                formatHolder.f73643b = SilenceMediaSource.f77229l;
                this.f77238c = true;
                return -5;
            }
            long j3 = this.f77237b;
            long j4 = this.f77239d;
            long j5 = j3 - j4;
            if (j5 == 0) {
                decoderInputBuffer.m69042a(4);
                return -4;
            }
            decoderInputBuffer.f75034h = SilenceMediaSource.m71004n0(j4);
            decoderInputBuffer.m69042a(1);
            int iMin = (int) Math.min(SilenceMediaSource.f77231n.length, j5);
            if ((i3 & 4) == 0) {
                decoderInputBuffer.m69062n(iMin);
                decoderInputBuffer.f75032f.put(SilenceMediaSource.f77231n, 0, iMin);
            }
            if ((i3 & 1) == 0) {
                this.f77239d += (long) iMin;
            }
            return -4;
        }

        /* JADX INFO: renamed from: b */
        public void m71006b(long j3) {
            this.f77239d = Util.m74052r(SilenceMediaSource.m71003m0(j3), 0L, this.f77237b);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return true;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() {
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            long j4 = this.f77239d;
            m71006b(j3);
            return (int) ((this.f77239d - j4) / ((long) SilenceMediaSource.f77231n.length));
        }
    }

    static {
        Format formatM67608G = new Format.Builder().m67634g0(MimeTypes.AUDIO_RAW).m67611J(2).m67635h0(44100).m67628a0(2).m67608G();
        f77229l = formatM67608G;
        f77230m = new MediaItem.Builder().m67659e("SilenceMediaSource").m67664j(Uri.EMPTY).m67660f(formatM67608G.f73597n).m67655a();
        f77231n = new byte[Util.m74010a0(2, 2) * 1024];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static long m71003m0(long j3) {
        return ((long) Util.m74010a0(2, 2)) * ((j3 * 44100) / 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static long m71004n0(long j3) {
        return ((j3 / ((long) Util.m74010a0(2, 2))) * 1000000) / 44100;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return new SilenceMediaPeriod(this.f77232j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        m70662g0(new SinglePeriodTimeline(this.f77232j, true, false, false, null, this.f77233k));
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77233k;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }
}
