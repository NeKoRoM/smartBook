package com.google.android.exoplayer2.offline;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.audio.AbstractC9797b;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.AbstractC10197a;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.video.AbstractC10239c;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class DownloadHelper {

    /* JADX INFO: renamed from: a */
    public static final DefaultTrackSelector.Parameters f76715a = DefaultTrackSelector.Parameters.f79285v0.mo72690A().m72736s0(true).m72732o0(false).mo72715A();

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.DownloadHelper$1 */
    /* JADX INFO: loaded from: classes10.dex */
    class C99951 implements VideoRendererEventListener {
        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo67410b(String str) {
            AbstractC10239c.m74311e(this, str);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo67413e(long j3, int i3) {
            AbstractC10239c.m74314h(this, j3, i3);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo67415g(Exception exc) {
            AbstractC10239c.m74309c(this, exc);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo67416h(Object obj, long j3) {
            AbstractC10239c.m74308b(this, obj, j3);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void mo67420m(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            AbstractC10239c.m74316j(this, format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void mo67421n(DecoderCounters decoderCounters) {
            AbstractC10239c.m74312f(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onDroppedFrames(int i3, long j3) {
            AbstractC10239c.m74307a(this, i3, j3);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoDecoderInitialized(String str, long j3, long j4) {
            AbstractC10239c.m74310d(this, str, j3, j4);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            AbstractC10239c.m74317k(this, videoSize);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void mo67423p(DecoderCounters decoderCounters) {
            AbstractC10239c.m74313g(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void mo67427w(Format format) {
            AbstractC10239c.m74315i(this, format);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.DownloadHelper$2 */
    /* JADX INFO: loaded from: classes2.dex */
    class C99962 implements AudioRendererEventListener {
        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo67409a(Exception exc) {
            AbstractC9797b.m69020i(this, exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo67411c(String str) {
            AbstractC9797b.m69014c(this, str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo67412d(Exception exc) {
            AbstractC9797b.m69012a(this, exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo67414f(long j3) {
            AbstractC9797b.m69019h(this, j3);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo67417i(int i3, long j3, long j4) {
            AbstractC9797b.m69021j(this, i3, j3, j4);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo67418j(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            AbstractC9797b.m69018g(this, format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void mo67419k(DecoderCounters decoderCounters) {
            AbstractC9797b.m69016e(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void mo67422o(DecoderCounters decoderCounters) {
            AbstractC9797b.m69015d(this, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onAudioDecoderInitialized(String str, long j3, long j4) {
            AbstractC9797b.m69013b(this, str, j3, j4);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
            AbstractC9797b.m69022k(this, z2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void mo67428y(Format format) {
            AbstractC9797b.m69017f(this, format);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface Callback {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class DownloadTrackSelection extends BaseTrackSelection {

        private static final class Factory implements ExoTrackSelection.Factory {
            @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory
            /* JADX INFO: renamed from: a */
            public ExoTrackSelection[] mo70471a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
                ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
                for (int i3 = 0; i3 < definitionArr.length; i3++) {
                    ExoTrackSelection.Definition definition = definitionArr[i3];
                    exoTrackSelectionArr[i3] = definition == null ? null : new DownloadTrackSelection(definition.f79364a, definition.f79365b);
                }
                return exoTrackSelectionArr;
            }
        }

        public DownloadTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectedIndex() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public Object getSelectionData() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectionReason() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: h */
        public void mo70470h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class FakeBandwidthMeter implements BandwidthMeter {
        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        /* JADX INFO: renamed from: a */
        public /* synthetic */ long mo70472a() {
            return AbstractC10197a.m73407a(this);
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        /* JADX INFO: renamed from: d */
        public TransferListener mo70473d() {
            return null;
        }

        @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
        public long getBitrateEstimate() {
            return 0L;
        }
    }

    public static class LiveContentUnsupportedException extends IOException {
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class MediaPreparer implements MediaSource.MediaSourceCaller, MediaPeriod.Callback, Handler.Callback {

        /* JADX INFO: renamed from: b */
        private final MediaSource f76716b;

        /* JADX INFO: renamed from: c */
        private final Allocator f76717c;

        /* JADX INFO: renamed from: d */
        private final ArrayList f76718d;

        /* JADX INFO: renamed from: f */
        private final Handler f76719f;

        /* JADX INFO: renamed from: g */
        private final HandlerThread f76720g;

        /* JADX INFO: renamed from: h */
        private final Handler f76721h;

        /* JADX INFO: renamed from: i */
        public Timeline f76722i;

        /* JADX INFO: renamed from: j */
        public MediaPeriod[] f76723j;

        @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo67543e(MediaPeriod mediaPeriod) {
            if (this.f76718d.contains(mediaPeriod)) {
                this.f76721h.obtainMessage(2, mediaPeriod).sendToTarget();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: g */
        public void mo67545g(MediaPeriod mediaPeriod) {
            this.f76718d.remove(mediaPeriod);
            if (this.f76718d.isEmpty()) {
                this.f76721h.removeMessages(1);
                this.f76719f.sendEmptyMessage(0);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                this.f76716b.mo70648K(this, null, PlayerId.f74424b);
                this.f76721h.sendEmptyMessage(1);
                return true;
            }
            int i4 = 0;
            if (i3 == 1) {
                try {
                    if (this.f76723j == null) {
                        this.f76716b.maybeThrowSourceInfoRefreshError();
                    } else {
                        while (i4 < this.f76718d.size()) {
                            ((MediaPeriod) this.f76718d.get(i4)).maybeThrowPrepareError();
                            i4++;
                        }
                    }
                    this.f76721h.sendEmptyMessageDelayed(1, 100L);
                } catch (IOException e3) {
                    this.f76719f.obtainMessage(1, e3).sendToTarget();
                }
                return true;
            }
            if (i3 == 2) {
                MediaPeriod mediaPeriod = (MediaPeriod) message.obj;
                if (this.f76718d.contains(mediaPeriod)) {
                    mediaPeriod.continueLoading(0L);
                }
                return true;
            }
            if (i3 != 3) {
                return false;
            }
            MediaPeriod[] mediaPeriodArr = this.f76723j;
            if (mediaPeriodArr != null) {
                int length = mediaPeriodArr.length;
                while (i4 < length) {
                    this.f76716b.mo70685N(mediaPeriodArr[i4]);
                    i4++;
                }
            }
            this.f76716b.mo70666u(this);
            this.f76721h.removeCallbacksAndMessages(null);
            this.f76720g.quit();
            return true;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
        /* JADX INFO: renamed from: y */
        public void mo67964y(MediaSource mediaSource, Timeline timeline) {
            MediaPeriod[] mediaPeriodArr;
            if (this.f76722i != null) {
                return;
            }
            if (timeline.m68260r(0, new Timeline.Window()).m68294h()) {
                this.f76719f.obtainMessage(1, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.f76722i = timeline;
            this.f76723j = new MediaPeriod[timeline.mo68032m()];
            int i3 = 0;
            while (true) {
                mediaPeriodArr = this.f76723j;
                if (i3 >= mediaPeriodArr.length) {
                    break;
                }
                MediaPeriod mediaPeriodMo70684E = this.f76716b.mo70684E(new MediaSource.MediaPeriodId(timeline.mo67162q(i3)), this.f76717c, 0L);
                this.f76723j[i3] = mediaPeriodMo70684E;
                this.f76718d.add(mediaPeriodMo70684E);
                i3++;
            }
            for (MediaPeriod mediaPeriod : mediaPeriodArr) {
                mediaPeriod.mo70676f(this, 0L);
            }
        }
    }
}
