package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public interface AudioRendererEventListener {

    public static final class EventDispatcher {

        /* JADX INFO: renamed from: a */
        private final Handler f41212a;

        /* JADX INFO: renamed from: b */
        private final AudioRendererEventListener f41213b;

        public EventDispatcher(Handler handler, AudioRendererEventListener audioRendererEventListener) {
            this.f41212a = audioRendererEventListener != null ? (Handler) Assertions.m32644e(handler) : null;
            this.f41213b = audioRendererEventListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void m34554A(String str) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33669c(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B */
        public /* synthetic */ void m34555B(DecoderCounters decoderCounters) {
            decoderCounters.m33465c();
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33681p(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C */
        public /* synthetic */ void m34556C(DecoderCounters decoderCounters) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33678m(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D */
        public /* synthetic */ void m34557D(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33687z(format);
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33680o(format, decoderReuseEvaluation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public /* synthetic */ void m34558E(long j3) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33672f(j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void m34559F(boolean z2) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).onSkipSilenceEnabledChanged(z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: G */
        public /* synthetic */ void m34560G(int i3, long j3, long j4) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33675i(i3, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void m34573v(Exception exc) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33670d(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void m34574w(Exception exc) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33667a(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void m34575x(AudioSink.AudioTrackConfig audioTrackConfig) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33676j(audioTrackConfig);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void m34576y(AudioSink.AudioTrackConfig audioTrackConfig) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).mo33677k(audioTrackConfig);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void m34577z(String str, long j3, long j4) {
            ((AudioRendererEventListener) Util.m32999i(this.f41213b)).onAudioDecoderInitialized(str, j3, j4);
        }

        /* JADX INFO: renamed from: H */
        public void m34578H(final long j3) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41510b.m34558E(j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: I */
        public void m34579I(final boolean z2) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41516b.m34559F(z2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: J */
        public void m34580J(final int i3, final long j3, final long j4) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41512b.m34560G(i3, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m34581m(final Exception exc) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41487b.m34573v(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m34582n(final Exception exc) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41489b.m34574w(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m34583o(final AudioSink.AudioTrackConfig audioTrackConfig) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41483b.m34575x(audioTrackConfig);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m34584p(final AudioSink.AudioTrackConfig audioTrackConfig) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41485b.m34576y(audioTrackConfig);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m34585q(final String str, final long j3, final long j4) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41500b.m34577z(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m34586r(final String str) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41506b.m34554A(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m34587s(final DecoderCounters decoderCounters) {
            decoderCounters.m33465c();
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41508b.m34555B(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m34588t(final DecoderCounters decoderCounters) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41481b.m34556C(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: u */
        public void m34589u(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f41212a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41496b.m34557D(format, decoderReuseEvaluation);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo33667a(Exception exc);

    /* JADX INFO: renamed from: c */
    void mo33669c(String str);

    /* JADX INFO: renamed from: d */
    void mo33670d(Exception exc);

    /* JADX INFO: renamed from: f */
    void mo33672f(long j3);

    /* JADX INFO: renamed from: i */
    void mo33675i(int i3, long j3, long j4);

    /* JADX INFO: renamed from: j */
    void mo33676j(AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: k */
    void mo33677k(AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: m */
    void mo33678m(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: o */
    void mo33680o(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    void onAudioDecoderInitialized(String str, long j3, long j4);

    void onSkipSilenceEnabledChanged(boolean z2);

    /* JADX INFO: renamed from: p */
    void mo33681p(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: z */
    void mo33687z(Format format);
}
