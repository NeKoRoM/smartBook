package androidx.media3.exoplayer.analytics;

import android.os.Looper;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public interface AnalyticsCollector extends Player.Listener, MediaSourceEventListener, BandwidthMeter.EventListener, DrmSessionEventListener {
    /* JADX INFO: renamed from: C */
    void mo34053C(AnalyticsListener analyticsListener);

    /* JADX INFO: renamed from: G */
    void mo34054G(Player player, Looper looper);

    /* JADX INFO: renamed from: a */
    void mo34055a(Exception exc);

    /* JADX INFO: renamed from: b */
    void mo34056b(String str);

    /* JADX INFO: renamed from: c */
    void mo34057c(String str);

    /* JADX INFO: renamed from: d */
    void mo34058d(Exception exc);

    /* JADX INFO: renamed from: e */
    void mo34059e(long j3, int i3);

    /* JADX INFO: renamed from: f */
    void mo34060f(long j3);

    /* JADX INFO: renamed from: g */
    void mo34061g(Exception exc);

    /* JADX INFO: renamed from: h */
    void mo34062h(Object obj, long j3);

    /* JADX INFO: renamed from: i */
    void mo34063i(int i3, long j3, long j4);

    /* JADX INFO: renamed from: j */
    void mo34064j(AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: k */
    void mo34065k(AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: m */
    void mo34066m(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: n */
    void mo34067n(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: o */
    void mo34068o(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    void onAudioDecoderInitialized(String str, long j3, long j4);

    void onDroppedFrames(int i3, long j3);

    void onVideoDecoderInitialized(String str, long j3, long j4);

    /* JADX INFO: renamed from: p */
    void mo34069p(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: q */
    void mo34070q();

    void release();

    /* JADX INFO: renamed from: v */
    void mo34071v(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: w */
    void mo34072w(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: x */
    void mo34073x(List list, MediaSource.MediaPeriodId mediaPeriodId);
}
