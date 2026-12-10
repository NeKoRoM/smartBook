package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface AnalyticsCollector extends Player.Listener, MediaSourceEventListener, BandwidthMeter.EventListener, DrmSessionEventListener {
    /* JADX INFO: renamed from: R */
    void mo68319R(List list, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: a */
    void mo68320a(Exception exc);

    /* JADX INFO: renamed from: b */
    void mo68321b(String str);

    /* JADX INFO: renamed from: c */
    void mo68322c(String str);

    /* JADX INFO: renamed from: d */
    void mo68323d(Exception exc);

    /* JADX INFO: renamed from: e */
    void mo68324e(long j3, int i3);

    /* JADX INFO: renamed from: f */
    void mo68325f(long j3);

    /* JADX INFO: renamed from: g */
    void mo68326g(Exception exc);

    /* JADX INFO: renamed from: h */
    void mo68327h(Object obj, long j3);

    /* JADX INFO: renamed from: i */
    void mo68328i(int i3, long j3, long j4);

    /* JADX INFO: renamed from: j */
    void mo68329j(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: k */
    void mo68330k(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: m */
    void mo68331m(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: n */
    void mo68332n(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: o */
    void mo68333o(DecoderCounters decoderCounters);

    void onAudioDecoderInitialized(String str, long j3, long j4);

    void onDroppedFrames(int i3, long j3);

    void onVideoDecoderInitialized(String str, long j3, long j4);

    /* JADX INFO: renamed from: p */
    void mo68334p(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: q */
    void mo68335q();

    /* JADX INFO: renamed from: w */
    void mo68336w(AnalyticsListener analyticsListener);
}
