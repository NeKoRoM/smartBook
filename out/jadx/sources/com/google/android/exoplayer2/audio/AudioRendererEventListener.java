package com.google.android.exoplayer2.audio;

import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface AudioRendererEventListener {

    public static final class EventDispatcher {

        /* JADX INFO: renamed from: a */
        private final Handler f74651a;

        /* JADX INFO: renamed from: b */
        private final AudioRendererEventListener f74652b;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void m68713A(int i3, long j3, long j4) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67417i(i3, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void m68724r(Exception exc) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67412d(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public /* synthetic */ void m68725s(Exception exc) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67409a(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public /* synthetic */ void m68726t(String str, long j3, long j4) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).onAudioDecoderInitialized(str, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void m68727u(String str) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67411c(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void m68728v(DecoderCounters decoderCounters) {
            decoderCounters.m69060c();
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67422o(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void m68729w(DecoderCounters decoderCounters) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67419k(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void m68730x(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67428y(format);
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67418j(format, decoderReuseEvaluation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void m68731y(long j3) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).mo67414f(j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void m68732z(boolean z2) {
            ((AudioRendererEventListener) Util.m74036j(this.f74652b)).onSkipSilenceEnabledChanged(z2);
        }

        /* JADX INFO: renamed from: B */
        public void m68733B(final long j3) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74955b.m68731y(j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: C */
        public void m68734C(final boolean z2) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74970b.m68732z(z2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: D */
        public void m68735D(final int i3, final long j3, final long j4) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74966b.m68713A(i3, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m68736k(final Exception exc) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74953b.m68724r(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m68737l(final Exception exc) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74964b.m68725s(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m68738m(final String str, final long j3, final long j4) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74949b.m68726t(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m68739n(final String str) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74947b.m68727u(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m68740o(final DecoderCounters decoderCounters) {
            decoderCounters.m69060c();
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74959b.m68728v(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m68741p(final DecoderCounters decoderCounters) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74957b.m68729w(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m68742q(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f74651a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74961b.m68730x(format, decoderReuseEvaluation);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo67409a(Exception exc);

    /* JADX INFO: renamed from: c */
    void mo67411c(String str);

    /* JADX INFO: renamed from: d */
    void mo67412d(Exception exc);

    /* JADX INFO: renamed from: f */
    void mo67414f(long j3);

    /* JADX INFO: renamed from: i */
    void mo67417i(int i3, long j3, long j4);

    /* JADX INFO: renamed from: j */
    void mo67418j(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: k */
    void mo67419k(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: o */
    void mo67422o(DecoderCounters decoderCounters);

    void onAudioDecoderInitialized(String str, long j3, long j4);

    void onSkipSilenceEnabledChanged(boolean z2);

    /* JADX INFO: renamed from: y */
    void mo67428y(Format format);
}
