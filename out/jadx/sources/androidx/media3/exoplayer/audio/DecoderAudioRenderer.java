package androidx.media3.exoplayer.audio;

import android.os.SystemClock;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.MediaClock;
import androidx.media3.exoplayer.drm.AbstractC2784i;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.android.gms.games.GamesStatusCodes;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public abstract class DecoderAudioRenderer<T extends Decoder<DecoderInputBuffer, ? extends SimpleDecoderOutputBuffer, ? extends DecoderException>> extends BaseRenderer implements MediaClock {

    /* JADX INFO: renamed from: A */
    private boolean f41278A;

    /* JADX INFO: renamed from: B */
    private Decoder f41279B;

    /* JADX INFO: renamed from: C */
    private DecoderInputBuffer f41280C;

    /* JADX INFO: renamed from: D */
    private SimpleDecoderOutputBuffer f41281D;

    /* JADX INFO: renamed from: E */
    private DrmSession f41282E;

    /* JADX INFO: renamed from: F */
    private DrmSession f41283F;

    /* JADX INFO: renamed from: G */
    private int f41284G;

    /* JADX INFO: renamed from: H */
    private boolean f41285H;

    /* JADX INFO: renamed from: I */
    private boolean f41286I;

    /* JADX INFO: renamed from: J */
    private long f41287J;

    /* JADX INFO: renamed from: K */
    private boolean f41288K;

    /* JADX INFO: renamed from: L */
    private boolean f41289L;

    /* JADX INFO: renamed from: M */
    private boolean f41290M;

    /* JADX INFO: renamed from: N */
    private long f41291N;

    /* JADX INFO: renamed from: O */
    private final long[] f41292O;

    /* JADX INFO: renamed from: P */
    private int f41293P;

    /* JADX INFO: renamed from: t */
    private final AudioRendererEventListener.EventDispatcher f41294t;

    /* JADX INFO: renamed from: u */
    private final AudioSink f41295u;

    /* JADX INFO: renamed from: v */
    private final DecoderInputBuffer f41296v;

    /* JADX INFO: renamed from: w */
    private DecoderCounters f41297w;

    /* JADX INFO: renamed from: x */
    private Format f41298x;

    /* JADX INFO: renamed from: y */
    private int f41299y;

    /* JADX INFO: renamed from: z */
    private int f41300z;

    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m34669a(AudioSink audioSink, @Nullable Object obj) {
            audioSink.mo34593d(AbstractC2747r.m34859a(obj));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private final class AudioSinkListener implements AudioSink.Listener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ DecoderAudioRenderer f41301a;

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: a */
        public void mo34607a(Exception exc) {
            Log.m32762d("DecoderAudioRenderer", "Audio sink error", exc);
            this.f41301a.f41294t.m34582n(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: b */
        public void mo34608b(long j3) {
            this.f41301a.f41294t.m34578H(j3);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo34609c() {
            AbstractC2745q.m34855a(this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo34610d() {
            AbstractC2745q.m34857c(this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo34611e() {
            AbstractC2745q.m34856b(this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: j */
        public void mo34612j(AudioSink.AudioTrackConfig audioTrackConfig) {
            this.f41301a.f41294t.m34583o(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: k */
        public void mo34613k(AudioSink.AudioTrackConfig audioTrackConfig) {
            this.f41301a.f41294t.m34584p(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onPositionDiscontinuity() {
            this.f41301a.m34667W();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z2) {
            this.f41301a.f41294t.m34579I(z2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onUnderrun(int i3, long j3, long j4) {
            this.f41301a.f41294t.m34580J(i3, j3, j4);
        }
    }

    /* JADX INFO: renamed from: P */
    private boolean m34651P() throws ExoPlaybackException {
        if (this.f41281D == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.f41279B.dequeueOutputBuffer();
            this.f41281D = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i3 = simpleDecoderOutputBuffer.f40334d;
            if (i3 > 0) {
                this.f41297w.f40402f += i3;
                this.f41295u.handleDiscontinuity();
            }
            if (this.f41281D.m33356i()) {
                m34657Y();
            }
        }
        if (this.f41281D.m33355h()) {
            if (this.f41284G == 2) {
                m34658Z();
                m34654U();
                this.f41286I = true;
            } else {
                this.f41281D.mo33372m();
                this.f41281D = null;
                try {
                    m34656X();
                } catch (AudioSink.WriteException e3) {
                    throw m33453q(e3, e3.f41228d, e3.f41227c, IronSourceConstants.errorCode_isReadyException);
                }
            }
            return false;
        }
        if (this.f41286I) {
            this.f41295u.mo34600k(m34666T(this.f41279B).m31843b().m31892R(this.f41299y).m31893S(this.f41300z).m31902b0(this.f41298x.f38945l).m31897W(this.f41298x.f38936b).m31899Y(this.f41298x.f38937c).m31900Z(this.f41298x.f38938d).m31911k0(this.f41298x.f38939f).m31907g0(this.f41298x.f38940g).m31882H(), 0, m34665S(this.f41279B));
            this.f41286I = false;
        }
        AudioSink audioSink = this.f41295u;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.f41281D;
        if (!audioSink.mo34594e(simpleDecoderOutputBuffer2.f40352h, simpleDecoderOutputBuffer2.f40333c, 1)) {
            return false;
        }
        this.f41297w.f40401e++;
        this.f41281D.mo33372m();
        this.f41281D = null;
        return true;
    }

    /* JADX INFO: renamed from: Q */
    private boolean m34652Q() throws ExoPlaybackException {
        Decoder decoder = this.f41279B;
        if (decoder == null || this.f41284G == 2 || this.f41289L) {
            return false;
        }
        if (this.f41280C == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) decoder.dequeueInputBuffer();
            this.f41280C = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.f41284G == 1) {
            this.f41280C.m33359l(4);
            this.f41279B.queueInputBuffer(this.f41280C);
            this.f41280C = null;
            this.f41284G = 2;
            return false;
        }
        FormatHolder formatHolderM33456t = m33456t();
        int iM33441J = m33441J(formatHolderM33456t, this.f41280C, 0);
        if (iM33441J == -5) {
            m34655V(formatHolderM33456t);
            return true;
        }
        if (iM33441J != -4) {
            if (iM33441J == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (this.f41280C.m33355h()) {
            this.f41289L = true;
            this.f41279B.queueInputBuffer(this.f41280C);
            this.f41280C = null;
            return false;
        }
        if (!this.f41278A) {
            this.f41278A = true;
            this.f41280C.m33349a(134217728);
        }
        if (this.f41280C.f40327h < m33458v()) {
            this.f41280C.m33349a(Integer.MIN_VALUE);
        }
        this.f41280C.m33369p();
        DecoderInputBuffer decoderInputBuffer2 = this.f41280C;
        decoderInputBuffer2.f40323c = this.f41298x;
        this.f41279B.queueInputBuffer(decoderInputBuffer2);
        this.f41285H = true;
        this.f41297w.f40399c++;
        this.f41280C = null;
        return true;
    }

    /* JADX INFO: renamed from: R */
    private void m34653R() throws ExoPlaybackException {
        if (this.f41284G != 0) {
            m34658Z();
            m34654U();
            return;
        }
        this.f41280C = null;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.f41281D;
        if (simpleDecoderOutputBuffer != null) {
            simpleDecoderOutputBuffer.mo33372m();
            this.f41281D = null;
        }
        Decoder decoder = (Decoder) Assertions.m32644e(this.f41279B);
        decoder.flush();
        decoder.mo33365a(m33458v());
        this.f41285H = false;
    }

    /* JADX INFO: renamed from: U */
    private void m34654U() throws ExoPlaybackException {
        CryptoConfig cryptoConfig;
        if (this.f41279B != null) {
            return;
        }
        m34659a0(this.f41283F);
        DrmSession drmSession = this.f41282E;
        if (drmSession != null) {
            cryptoConfig = drmSession.getCryptoConfig();
            if (cryptoConfig == null && this.f41282E.getError() == null) {
                return;
            }
        } else {
            cryptoConfig = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            TraceUtil.m32914a("createAudioDecoder");
            Decoder decoderM34664O = m34664O(this.f41298x, cryptoConfig);
            this.f41279B = decoderM34664O;
            decoderM34664O.mo33365a(m33458v());
            TraceUtil.m32916c();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f41294t.m34585q(this.f41279B.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f41297w.f40397a++;
        } catch (DecoderException e3) {
            Log.m32762d("DecoderAudioRenderer", "Audio codec error", e3);
            this.f41294t.m34581m(e3);
            throw m33452p(e3, this.f41298x, 4001);
        } catch (OutOfMemoryError e4) {
            throw m33452p(e4, this.f41298x, 4001);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m34655V(FormatHolder formatHolder) throws ExoPlaybackException {
        Format format = (Format) Assertions.m32644e(formatHolder.f40669b);
        m34661c0(formatHolder.f40668a);
        Format format2 = this.f41298x;
        this.f41298x = format;
        this.f41299y = format.f38928D;
        this.f41300z = format.f38929E;
        Decoder decoder = this.f41279B;
        if (decoder == null) {
            m34654U();
            this.f41294t.m34589u(this.f41298x, null);
            return;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = this.f41283F != this.f41282E ? new DecoderReuseEvaluation(decoder.getName(), format2, format, 0, 128) : m34663N(decoder.getName(), format2, format);
        if (decoderReuseEvaluation.f40412d == 0) {
            if (this.f41285H) {
                this.f41284G = 1;
            } else {
                m34658Z();
                m34654U();
                this.f41286I = true;
            }
        }
        this.f41294t.m34589u(this.f41298x, decoderReuseEvaluation);
    }

    /* JADX INFO: renamed from: X */
    private void m34656X() {
        this.f41290M = true;
        this.f41295u.playToEndOfStream();
    }

    /* JADX INFO: renamed from: Y */
    private void m34657Y() {
        this.f41295u.handleDiscontinuity();
        if (this.f41293P != 0) {
            m34660b0(this.f41292O[0]);
            int i3 = this.f41293P - 1;
            this.f41293P = i3;
            long[] jArr = this.f41292O;
            System.arraycopy(jArr, 1, jArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m34658Z() {
        this.f41280C = null;
        this.f41281D = null;
        this.f41284G = 0;
        this.f41285H = false;
        Decoder decoder = this.f41279B;
        if (decoder != null) {
            this.f41297w.f40398b++;
            decoder.release();
            this.f41294t.m34586r(this.f41279B.getName());
            this.f41279B = null;
        }
        m34659a0(null);
    }

    /* JADX INFO: renamed from: a0 */
    private void m34659a0(DrmSession drmSession) {
        AbstractC2784i.m35034a(this.f41282E, drmSession);
        this.f41282E = drmSession;
    }

    /* JADX INFO: renamed from: b0 */
    private void m34660b0(long j3) {
        this.f41291N = j3;
        if (j3 != C16907C.TIME_UNSET) {
            this.f41295u.mo34595f(j3);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m34661c0(DrmSession drmSession) {
        AbstractC2784i.m35034a(this.f41283F, drmSession);
        this.f41283F = drmSession;
    }

    /* JADX INFO: renamed from: e0 */
    private void m34662e0() {
        long currentPositionUs = this.f41295u.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.f41288K) {
                currentPositionUs = Math.max(this.f41287J, currentPositionUs);
            }
            this.f41287J = currentPositionUs;
            this.f41288K = false;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: A */
    protected void mo33432A(boolean z2, boolean z3) {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.f41297w = decoderCounters;
        this.f41294t.m34588t(decoderCounters);
        if (m33455s().f40804b) {
            this.f41295u.mo34592c();
        } else {
            this.f41295u.disableTunneling();
        }
        this.f41295u.mo34606q(m33459w());
        this.f41295u.mo34603n(m33454r());
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) throws ExoPlaybackException {
        this.f41295u.flush();
        this.f41287J = j3;
        this.f41288K = true;
        this.f41289L = false;
        this.f41290M = false;
        if (this.f41279B != null) {
            m34653R();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: F */
    protected void mo33437F() {
        this.f41295u.play();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: G */
    protected void mo33438G() {
        m34662e0();
        this.f41295u.pause();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: H */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        super.mo33439H(formatArr, j3, j4, mediaPeriodId);
        this.f41278A = false;
        if (this.f41291N == C16907C.TIME_UNSET) {
            m34660b0(j4);
            return;
        }
        int i3 = this.f41293P;
        if (i3 == this.f41292O.length) {
            Log.m32767i("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + this.f41292O[this.f41293P - 1]);
        } else {
            this.f41293P = i3 + 1;
        }
        this.f41292O[this.f41293P - 1] = j4;
    }

    /* JADX INFO: renamed from: N */
    protected DecoderReuseEvaluation m34663N(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: O */
    protected abstract Decoder m34664O(Format format, CryptoConfig cryptoConfig);

    /* JADX INFO: renamed from: S */
    protected int[] m34665S(Decoder decoder) {
        return null;
    }

    /* JADX INFO: renamed from: T */
    protected abstract Format m34666T(Decoder decoder);

    /* JADX INFO: renamed from: W */
    protected void m34667W() {
        this.f41288K = true;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public final int mo33987a(Format format) {
        if (!MimeTypes.m32127o(format.f38947n)) {
            return AbstractC2909r1.m35802c(0);
        }
        int iM34668d0 = m34668d0(format);
        if (iM34668d0 <= 2) {
            return AbstractC2909r1.m35802c(iM34668d0);
        }
        return AbstractC2909r1.m35803d(iM34668d0, 8, Util.f39943a >= 21 ? 32 : 0);
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo33486b(PlaybackParameters playbackParameters) {
        this.f41295u.mo34591b(playbackParameters);
    }

    /* JADX INFO: renamed from: d0 */
    protected abstract int m34668d0(Format format);

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    public MediaClock getMediaClock() {
        return this;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.f41295u.getPlaybackParameters();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public long getPositionUs() {
        if (getState() == 2) {
            m34662e0();
        }
        return this.f41287J;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 2) {
            this.f41295u.setVolume(((Float) obj).floatValue());
            return;
        }
        if (i3 == 3) {
            this.f41295u.mo34597h((AudioAttributes) obj);
            return;
        }
        if (i3 == 6) {
            this.f41295u.mo34602m((AuxEffectInfo) obj);
            return;
        }
        if (i3 == 12) {
            if (Util.f39943a >= 23) {
                Api23.m34669a(this.f41295u, obj);
            }
        } else if (i3 == 9) {
            this.f41295u.mo34596g(((Boolean) obj).booleanValue());
        } else if (i3 != 10) {
            super.handleMessage(i3, obj);
        } else {
            this.f41295u.setAudioSessionId(((Integer) obj).intValue());
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return this.f41290M && this.f41295u.isEnded();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return this.f41295u.hasPendingData() || (this.f41298x != null && (m33461y() || this.f41281D != null));
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        if (this.f41290M) {
            try {
                this.f41295u.playToEndOfStream();
                return;
            } catch (AudioSink.WriteException e3) {
                throw m33453q(e3, e3.f41228d, e3.f41227c, IronSourceConstants.errorCode_isReadyException);
            }
        }
        if (this.f41298x == null) {
            FormatHolder formatHolderM33456t = m33456t();
            this.f41296v.mo33350b();
            int iM33441J = m33441J(formatHolderM33456t, this.f41296v, 2);
            if (iM33441J != -5) {
                if (iM33441J == -4) {
                    Assertions.m32646g(this.f41296v.m33355h());
                    this.f41289L = true;
                    try {
                        m34656X();
                        return;
                    } catch (AudioSink.WriteException e4) {
                        throw m33452p(e4, null, IronSourceConstants.errorCode_isReadyException);
                    }
                }
                return;
            }
            m34655V(formatHolderM33456t);
        }
        m34654U();
        if (this.f41279B != null) {
            try {
                TraceUtil.m32914a("drainAndFeed");
                while (m34651P()) {
                }
                while (m34652Q()) {
                }
                TraceUtil.m32916c();
                this.f41297w.m33465c();
            } catch (DecoderException e5) {
                Log.m32762d("DecoderAudioRenderer", "Audio codec error", e5);
                this.f41294t.m34581m(e5);
                throw m33452p(e5, this.f41298x, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
            } catch (AudioSink.ConfigurationException e6) {
                throw m33452p(e6, e6.f41220b, 5001);
            } catch (AudioSink.InitializationException e7) {
                throw m33453q(e7, e7.f41223d, e7.f41222c, 5001);
            } catch (AudioSink.WriteException e8) {
                throw m33453q(e8, e8.f41228d, e8.f41227c, IronSourceConstants.errorCode_isReadyException);
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f41298x = null;
        this.f41286I = true;
        m34660b0(C16907C.TIME_UNSET);
        try {
            m34661c0(null);
            m34658Z();
            this.f41295u.reset();
        } finally {
            this.f41294t.m34587s(this.f41297w);
        }
    }
}
