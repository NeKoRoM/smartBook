package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface VideoRendererEventListener {

    /* JADX INFO: loaded from: classes13.dex */
    public static final class EventDispatcher {

        /* JADX INFO: renamed from: a */
        private final Handler f80854a;

        /* JADX INFO: renamed from: b */
        private final VideoRendererEventListener f80855b;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public /* synthetic */ void m74285q(String str, long j3, long j4) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).onVideoDecoderInitialized(str, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void m74286r(String str) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67410b(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public /* synthetic */ void m74287s(DecoderCounters decoderCounters) {
            decoderCounters.m69060c();
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67421n(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public /* synthetic */ void m74288t(int i3, long j3) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).onDroppedFrames(i3, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void m74289u(DecoderCounters decoderCounters) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67423p(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void m74290v(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67427w(format);
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67420m(format, decoderReuseEvaluation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void m74291w(Object obj, long j3) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67416h(obj, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void m74292x(long j3, int i3) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67413e(j3, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void m74293y(Exception exc) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).mo67415g(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void m74294z(VideoSize videoSize) {
            ((VideoRendererEventListener) Util.m74036j(this.f80855b)).onVideoSizeChanged(videoSize);
        }

        /* JADX INFO: renamed from: A */
        public void m74295A(final Object obj) {
            if (this.f80854a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f80854a.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80872b.m74291w(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: B */
        public void m74296B(final long j3, final int i3) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80890b.m74292x(j3, i3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: C */
        public void m74297C(final Exception exc) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80879b.m74293y(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: D */
        public void m74298D(final VideoSize videoSize) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80867b.m74294z(videoSize);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m74299k(final String str, final long j3, final long j4) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80881b.m74285q(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m74300l(final String str) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80875b.m74286r(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m74301m(final DecoderCounters decoderCounters) {
            decoderCounters.m69060c();
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80877b.m74287s(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m74302n(final int i3, final long j3) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80869b.m74288t(i3, j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m74303o(final DecoderCounters decoderCounters) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80885b.m74289u(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m74304p(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f80854a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80887b.m74290v(format, decoderReuseEvaluation);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void mo67410b(String str);

    /* JADX INFO: renamed from: e */
    void mo67413e(long j3, int i3);

    /* JADX INFO: renamed from: g */
    void mo67415g(Exception exc);

    /* JADX INFO: renamed from: h */
    void mo67416h(Object obj, long j3);

    /* JADX INFO: renamed from: m */
    void mo67420m(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: n */
    void mo67421n(DecoderCounters decoderCounters);

    void onDroppedFrames(int i3, long j3);

    void onVideoDecoderInitialized(String str, long j3, long j4);

    void onVideoSizeChanged(VideoSize videoSize);

    /* JADX INFO: renamed from: p */
    void mo67423p(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: w */
    void mo67427w(Format format);
}
