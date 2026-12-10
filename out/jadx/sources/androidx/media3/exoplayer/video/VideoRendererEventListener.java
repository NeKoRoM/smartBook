package androidx.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface VideoRendererEventListener {

    public static final class EventDispatcher {

        /* JADX INFO: renamed from: a */
        private final Handler f43791a;

        /* JADX INFO: renamed from: b */
        private final VideoRendererEventListener f43792b;

        public EventDispatcher(Handler handler, VideoRendererEventListener videoRendererEventListener) {
            this.f43791a = videoRendererEventListener != null ? (Handler) Assertions.m32644e(handler) : null;
            this.f43792b = videoRendererEventListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public /* synthetic */ void m37072q(String str, long j3, long j4) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).onVideoDecoderInitialized(str, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void m37073r(String str) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33668b(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public /* synthetic */ void m37074s(DecoderCounters decoderCounters) {
            decoderCounters.m33465c();
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33686w(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public /* synthetic */ void m37075t(int i3, long j3) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).onDroppedFrames(i3, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void m37076u(DecoderCounters decoderCounters) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33679n(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void m37077v(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33665A(format);
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33685v(format, decoderReuseEvaluation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void m37078w(Object obj, long j3) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33674h(obj, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void m37079x(long j3, int i3) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33671e(j3, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void m37080y(Exception exc) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).mo33673g(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void m37081z(VideoSize videoSize) {
            ((VideoRendererEventListener) Util.m32999i(this.f43792b)).onVideoSizeChanged(videoSize);
        }

        /* JADX INFO: renamed from: A */
        public void m37082A(final Object obj) {
            if (this.f43791a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f43791a.post(new Runnable() { // from class: androidx.media3.exoplayer.video.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43807b.m37078w(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: B */
        public void m37083B(final long j3, final int i3) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43810b.m37079x(j3, i3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: C */
        public void m37084C(final Exception exc) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43813b.m37080y(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: D */
        public void m37085D(final VideoSize videoSize) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43802b.m37081z(videoSize);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m37086k(final String str, final long j3, final long j4) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43798b.m37072q(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m37087l(final String str) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43822b.m37073r(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m37088m(final DecoderCounters decoderCounters) {
            decoderCounters.m33465c();
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43820b.m37074s(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m37089n(final int i3, final long j3) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43804b.m37075t(i3, j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m37090o(final DecoderCounters decoderCounters) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43815b.m37076u(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m37091p(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f43791a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43817b.m37077v(format, decoderReuseEvaluation);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: A */
    void mo33665A(Format format);

    /* JADX INFO: renamed from: b */
    void mo33668b(String str);

    /* JADX INFO: renamed from: e */
    void mo33671e(long j3, int i3);

    /* JADX INFO: renamed from: g */
    void mo33673g(Exception exc);

    /* JADX INFO: renamed from: h */
    void mo33674h(Object obj, long j3);

    /* JADX INFO: renamed from: n */
    void mo33679n(DecoderCounters decoderCounters);

    void onDroppedFrames(int i3, long j3);

    void onVideoDecoderInitialized(String str, long j3, long j4);

    void onVideoSizeChanged(VideoSize videoSize);

    /* JADX INFO: renamed from: v */
    void mo33685v(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: w */
    void mo33686w(DecoderCounters decoderCounters);
}
