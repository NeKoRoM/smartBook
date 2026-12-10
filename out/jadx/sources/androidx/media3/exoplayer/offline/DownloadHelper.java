package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AbstractC2717c;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.BaseTrackSelection;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.AbstractC3025a;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.video.AbstractC3049i;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DownloadHelper {

    /* JADX INFO: renamed from: a */
    public static final DefaultTrackSelector.Parameters f42325a = DefaultTrackSelector.Parameters.f43226B0.m36550L().m36593v0(true).m36589r0(false).mo32479B();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.DownloadHelper$1 */
    /* JADX INFO: loaded from: classes9.dex */
    class C28891 implements VideoRendererEventListener {
        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void mo33665A(Format format) {
            AbstractC3049i.m37104i(this, format);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo33668b(String str) {
            AbstractC3049i.m37100e(this, str);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo33671e(long j3, int i3) {
            AbstractC3049i.m37103h(this, j3, i3);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo33673g(Exception exc) {
            AbstractC3049i.m37098c(this, exc);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo33674h(Object obj, long j3) {
            AbstractC3049i.m37097b(this, obj, j3);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void mo33679n(DecoderCounters decoderCounters) {
            AbstractC3049i.m37102g(this, decoderCounters);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public /* synthetic */ void onDroppedFrames(int i3, long j3) {
            AbstractC3049i.m37096a(this, i3, j3);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public /* synthetic */ void onVideoDecoderInitialized(String str, long j3, long j4) {
            AbstractC3049i.m37099d(this, str, j3, j4);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            AbstractC3049i.m37106k(this, videoSize);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void mo33685v(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            AbstractC3049i.m37105j(this, format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void mo33686w(DecoderCounters decoderCounters) {
            AbstractC3049i.m37101f(this, decoderCounters);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.DownloadHelper$2 */
    /* JADX INFO: loaded from: classes8.dex */
    class C28902 implements AudioRendererEventListener {
        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo33667a(Exception exc) {
            AbstractC2717c.m34837i(this, exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo33669c(String str) {
            AbstractC2717c.m34831c(this, str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo33670d(Exception exc) {
            AbstractC2717c.m34829a(this, exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo33672f(long j3) {
            AbstractC2717c.m34836h(this, j3);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo33675i(int i3, long j3, long j4) {
            AbstractC2717c.m34840l(this, i3, j3, j4);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo33676j(AudioSink.AudioTrackConfig audioTrackConfig) {
            AbstractC2717c.m34838j(this, audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void mo33677k(AudioSink.AudioTrackConfig audioTrackConfig) {
            AbstractC2717c.m34839k(this, audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void mo33678m(DecoderCounters decoderCounters) {
            AbstractC2717c.m34833e(this, decoderCounters);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void mo33680o(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            AbstractC2717c.m34835g(this, format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public /* synthetic */ void onAudioDecoderInitialized(String str, long j3, long j4) {
            AbstractC2717c.m34830b(this, str, j3, j4);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
            AbstractC2717c.m34841m(this, z2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void mo33681p(DecoderCounters decoderCounters) {
            AbstractC2717c.m34832d(this, decoderCounters);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void mo33687z(Format format) {
            AbstractC2717c.m34834f(this, format);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface Callback {
    }

    private static final class DownloadTrackSelection extends BaseTrackSelection {

        /* JADX INFO: loaded from: classes2.dex */
        private static final class Factory implements ExoTrackSelection.Factory {
            @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
            /* JADX INFO: renamed from: a */
            public ExoTrackSelection[] mo35670a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
                ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
                for (int i3 = 0; i3 < definitionArr.length; i3++) {
                    ExoTrackSelection.Definition definition = definitionArr[i3];
                    exoTrackSelectionArr[i3] = definition == null ? null : new DownloadTrackSelection(definition.f43324a, definition.f43325b);
                }
                return exoTrackSelectionArr;
            }
        }

        public DownloadTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int getSelectedIndex() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public Object getSelectionData() {
            return null;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int getSelectionReason() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: h */
        public void mo35099h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class FakeBandwidthMeter implements BandwidthMeter {
        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        /* JADX INFO: renamed from: a */
        public /* synthetic */ long mo35671a() {
            return AbstractC3025a.m36815a(this);
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        /* JADX INFO: renamed from: b */
        public void mo35672b(BandwidthMeter.EventListener eventListener) {
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        /* JADX INFO: renamed from: c */
        public void mo35673c(Handler handler, BandwidthMeter.EventListener eventListener) {
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        /* JADX INFO: renamed from: d */
        public TransferListener mo35674d() {
            return null;
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        public long getBitrateEstimate() {
            return 0L;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class LiveContentUnsupportedException extends IOException {
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class MediaPreparer implements MediaSource.MediaSourceCaller, MediaPeriod.Callback, Handler.Callback {

        /* JADX INFO: renamed from: b */
        private final MediaSource f42326b;

        /* JADX INFO: renamed from: c */
        private final Allocator f42327c;

        /* JADX INFO: renamed from: d */
        private final ArrayList f42328d;

        /* JADX INFO: renamed from: f */
        private final Handler f42329f;

        /* JADX INFO: renamed from: g */
        private final HandlerThread f42330g;

        /* JADX INFO: renamed from: h */
        private final Handler f42331h;

        /* JADX INFO: renamed from: i */
        public Timeline f42332i;

        /* JADX INFO: renamed from: j */
        public MediaPeriod[] f42333j;

        @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
        /* JADX INFO: renamed from: P */
        public void mo33985P(MediaSource mediaSource, Timeline timeline) {
            MediaPeriod[] mediaPeriodArr;
            if (this.f42332i != null) {
                return;
            }
            if (timeline.m32361r(0, new Timeline.Window()).m32395h()) {
                this.f42329f.obtainMessage(1, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.f42332i = timeline;
            this.f42333j = new MediaPeriod[timeline.mo32286m()];
            int i3 = 0;
            while (true) {
                mediaPeriodArr = this.f42333j;
                if (i3 >= mediaPeriodArr.length) {
                    break;
                }
                MediaPeriod mediaPeriodMo35147L = this.f42326b.mo35147L(new MediaSource.MediaPeriodId(timeline.mo32288q(i3)), this.f42327c, 0L);
                this.f42333j[i3] = mediaPeriodMo35147L;
                this.f42328d.add(mediaPeriodMo35147L);
                i3++;
            }
            for (MediaPeriod mediaPeriod : mediaPeriodArr) {
                mediaPeriod.mo35133f(this, 0L);
            }
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo33809h(MediaPeriod mediaPeriod) {
            if (this.f42328d.contains(mediaPeriod)) {
                this.f42331h.obtainMessage(2, mediaPeriod).sendToTarget();
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: g */
        public void mo33808g(MediaPeriod mediaPeriod) {
            this.f42328d.remove(mediaPeriod);
            if (this.f42328d.isEmpty()) {
                this.f42331h.removeMessages(1);
                this.f42329f.sendEmptyMessage(0);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                this.f42326b.mo35857S(this, null, PlayerId.f41025b);
                this.f42331h.sendEmptyMessage(1);
                return true;
            }
            int i4 = 0;
            if (i3 == 1) {
                try {
                    if (this.f42333j == null) {
                        this.f42326b.maybeThrowSourceInfoRefreshError();
                    } else {
                        while (i4 < this.f42328d.size()) {
                            ((MediaPeriod) this.f42328d.get(i4)).maybeThrowPrepareError();
                            i4++;
                        }
                    }
                    this.f42331h.sendEmptyMessageDelayed(1, 100L);
                } catch (IOException e3) {
                    this.f42329f.obtainMessage(1, e3).sendToTarget();
                }
                return true;
            }
            if (i3 == 2) {
                MediaPeriod mediaPeriod = (MediaPeriod) message.obj;
                if (this.f42328d.contains(mediaPeriod)) {
                    mediaPeriod.mo35129b(new LoadingInfo.Builder().m33839f(0L).m33837d());
                }
                return true;
            }
            if (i3 != 3) {
                return false;
            }
            MediaPeriod[] mediaPeriodArr = this.f42333j;
            if (mediaPeriodArr != null) {
                int length = mediaPeriodArr.length;
                while (i4 < length) {
                    this.f42326b.mo35145A(mediaPeriodArr[i4]);
                    i4++;
                }
            }
            this.f42326b.mo35854E(this);
            this.f42331h.removeCallbacksAndMessages(null);
            this.f42330g.quit();
            return true;
        }
    }
}
