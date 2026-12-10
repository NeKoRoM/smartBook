package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class SilenceMediaSource extends BaseMediaSource {

    /* JADX INFO: renamed from: l */
    private static final Format f42824l;

    /* JADX INFO: renamed from: m */
    private static final MediaItem f42825m;

    /* JADX INFO: renamed from: n */
    private static final byte[] f42826n;

    /* JADX INFO: renamed from: j */
    private final long f42827j;

    /* JADX INFO: renamed from: k */
    private MediaItem f42828k;

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Factory {
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class SilenceMediaPeriod implements MediaPeriod {

        /* JADX INFO: renamed from: d */
        private static final TrackGroupArray f42829d = new TrackGroupArray(new TrackGroup(SilenceMediaSource.f42824l));

        /* JADX INFO: renamed from: b */
        private final long f42830b;

        /* JADX INFO: renamed from: c */
        private final ArrayList f42831c = new ArrayList();

        public SilenceMediaPeriod(long j3) {
            this.f42830b = j3;
        }

        /* JADX INFO: renamed from: a */
        private long m36193a(long j3) {
            return Util.m33022q(j3, 0L, this.f42830b);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: b */
        public boolean mo35129b(LoadingInfo loadingInfo) {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: d */
        public long mo35131d(long j3, SeekParameters seekParameters) {
            return m36193a(j3);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public void discardBuffer(long j3, boolean z2) {
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: e */
        public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            long jM36193a = m36193a(j3);
            for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
                SampleStream sampleStream = sampleStreamArr[i3];
                if (sampleStream != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                    this.f42831c.remove(sampleStream);
                    sampleStreamArr[i3] = null;
                }
                if (sampleStreamArr[i3] == null && exoTrackSelectionArr[i3] != null) {
                    SilenceSampleStream silenceSampleStream = new SilenceSampleStream(this.f42830b);
                    silenceSampleStream.m36194b(jM36193a);
                    this.f42831c.add(silenceSampleStream);
                    sampleStreamArr[i3] = silenceSampleStream;
                    zArr2[i3] = true;
                }
            }
            return jM36193a;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: f */
        public void mo35133f(MediaPeriod.Callback callback, long j3) {
            callback.mo33808g(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return Long.MIN_VALUE;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return Long.MIN_VALUE;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return f42829d;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public boolean isLoading() {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public void maybeThrowPrepareError() {
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public long readDiscontinuity() {
            return C16907C.TIME_UNSET;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        public void reevaluateBuffer(long j3) {
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        public long seekToUs(long j3) {
            long jM36193a = m36193a(j3);
            for (int i3 = 0; i3 < this.f42831c.size(); i3++) {
                ((SilenceSampleStream) this.f42831c.get(i3)).m36194b(jM36193a);
            }
            return jM36193a;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class SilenceSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final long f42832b;

        /* JADX INFO: renamed from: c */
        private boolean f42833c;

        /* JADX INFO: renamed from: d */
        private long f42834d;

        public SilenceSampleStream(long j3) {
            this.f42832b = SilenceMediaSource.m36191n0(j3);
            m36194b(0L);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo35160a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            if (!this.f42833c || (i3 & 2) != 0) {
                formatHolder.f40669b = SilenceMediaSource.f42824l;
                this.f42833c = true;
                return -5;
            }
            long j3 = this.f42832b;
            long j4 = this.f42834d;
            long j5 = j3 - j4;
            if (j5 == 0) {
                decoderInputBuffer.m33349a(4);
                return -4;
            }
            decoderInputBuffer.f40327h = SilenceMediaSource.m36192o0(j4);
            decoderInputBuffer.m33349a(1);
            int iMin = (int) Math.min(SilenceMediaSource.f42826n.length, j5);
            if ((i3 & 4) == 0) {
                decoderInputBuffer.m33368n(iMin);
                decoderInputBuffer.f40325f.put(SilenceMediaSource.f42826n, 0, iMin);
            }
            if ((i3 & 1) == 0) {
                this.f42834d += (long) iMin;
            }
            return -4;
        }

        /* JADX INFO: renamed from: b */
        public void m36194b(long j3) {
            this.f42834d = Util.m33022q(SilenceMediaSource.m36191n0(j3), 0L, this.f42832b);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return true;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public void maybeThrowError() {
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public int skipData(long j3) {
            long j4 = this.f42834d;
            m36194b(j3);
            return (int) ((this.f42834d - j4) / ((long) SilenceMediaSource.f42826n.length));
        }
    }

    static {
        Format formatM31882H = new Format.Builder().m31909i0(MimeTypes.AUDIO_RAW).m31885K(2).m31910j0(44100).m31903c0(2).m31882H();
        f42824l = formatM31882H;
        f42825m = new MediaItem.Builder().m31939e("SilenceMediaSource").m31944j(Uri.EMPTY).m31940f(formatM31882H.f38947n).m31935a();
        f42826n = new byte[Util.m32991f0(2, 2) * 1024];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static long m36191n0(long j3) {
        return ((long) Util.m32991f0(2, 2)) * ((j3 * 44100) / 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static long m36192o0(long j3) {
        return ((j3 / ((long) Util.m32991f0(2, 2))) * 1000000) / 44100;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return new SilenceMediaPeriod(this.f42827j);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public synchronized void mo35148U(MediaItem mediaItem) {
        this.f42828k = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        m35868h0(new SinglePeriodTimeline(this.f42827j, true, false, false, null, getMediaItem()));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public synchronized MediaItem getMediaItem() {
        return this.f42828k;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }
}
