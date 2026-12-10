package com.google.android.exoplayer2.audio;

import android.os.SystemClock;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.AbstractC2747r;
import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.decoder.Decoder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.decoder.SimpleDecoderOutputBuffer;
import com.google.android.exoplayer2.drm.AbstractC9844i;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.games.GamesStatusCodes;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class DecoderAudioRenderer<T extends Decoder<DecoderInputBuffer, ? extends SimpleDecoderOutputBuffer, ? extends DecoderException>> extends BaseRenderer implements MediaClock {

    /* JADX INFO: renamed from: A */
    private Decoder f74722A;

    /* JADX INFO: renamed from: B */
    private DecoderInputBuffer f74723B;

    /* JADX INFO: renamed from: C */
    private SimpleDecoderOutputBuffer f74724C;

    /* JADX INFO: renamed from: D */
    private DrmSession f74725D;

    /* JADX INFO: renamed from: E */
    private DrmSession f74726E;

    /* JADX INFO: renamed from: F */
    private int f74727F;

    /* JADX INFO: renamed from: G */
    private boolean f74728G;

    /* JADX INFO: renamed from: H */
    private boolean f74729H;

    /* JADX INFO: renamed from: I */
    private long f74730I;

    /* JADX INFO: renamed from: J */
    private boolean f74731J;

    /* JADX INFO: renamed from: K */
    private boolean f74732K;

    /* JADX INFO: renamed from: L */
    private boolean f74733L;

    /* JADX INFO: renamed from: M */
    private boolean f74734M;

    /* JADX INFO: renamed from: N */
    private long f74735N;

    /* JADX INFO: renamed from: O */
    private final long[] f74736O;

    /* JADX INFO: renamed from: P */
    private int f74737P;

    /* JADX INFO: renamed from: r */
    private final AudioRendererEventListener.EventDispatcher f74738r;

    /* JADX INFO: renamed from: s */
    private final AudioSink f74739s;

    /* JADX INFO: renamed from: t */
    private final DecoderInputBuffer f74740t;

    /* JADX INFO: renamed from: u */
    private DecoderCounters f74741u;

    /* JADX INFO: renamed from: v */
    private Format f74742v;

    /* JADX INFO: renamed from: w */
    private int f74743w;

    /* JADX INFO: renamed from: x */
    private int f74744x;

    /* JADX INFO: renamed from: y */
    private boolean f74745y;

    /* JADX INFO: renamed from: z */
    private boolean f74746z;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m68824a(AudioSink audioSink, @Nullable Object obj) {
            audioSink.mo68746d(AbstractC2747r.m34859a(obj));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private final class AudioSinkListener implements AudioSink.Listener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ DecoderAudioRenderer f74747a;

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: a */
        public void mo68756a(Exception exc) {
            Log.m73737d("DecoderAudioRenderer", "Audio sink error", exc);
            this.f74747a.f74738r.m68737l(exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: b */
        public void mo68757b(long j3) {
            this.f74747a.f74738r.m68733B(j3);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo68758c() {
            AbstractC9809n.m69025a(this);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo68759d() {
            AbstractC9809n.m69027c(this);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo68760e() {
            AbstractC9809n.m69026b(this);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onPositionDiscontinuity() {
            this.f74747a.m68821K();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z2) {
            this.f74747a.f74738r.m68734C(z2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onUnderrun(int i3, long j3, long j4) {
            this.f74747a.f74738r.m68735D(i3, j3, j4);
        }
    }

    /* JADX INFO: renamed from: E */
    private boolean m68806E() throws ExoPlaybackException {
        if (this.f74724C == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.f74722A.dequeueOutputBuffer();
            this.f74724C = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i3 = simpleDecoderOutputBuffer.f75041d;
            if (i3 > 0) {
                this.f74741u.f75023f += i3;
                this.f74739s.handleDiscontinuity();
            }
            if (this.f74724C.m69049i()) {
                m68812N();
            }
        }
        if (this.f74724C.m69048h()) {
            if (this.f74727F == 2) {
                m68813O();
                m68809I();
                this.f74729H = true;
            } else {
                this.f74724C.mo69066m();
                this.f74724C = null;
                try {
                    m68811M();
                } catch (AudioSink.WriteException e3) {
                    throw m67212i(e3, e3.f74661d, e3.f74660c, IronSourceConstants.errorCode_isReadyException);
                }
            }
            return false;
        }
        if (this.f74729H) {
            this.f74739s.mo68755m(m68820H(this.f74722A).m67570b().m67617P(this.f74743w).m67618Q(this.f74744x).m67608G(), 0, null);
            this.f74729H = false;
        }
        AudioSink audioSink = this.f74739s;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.f74724C;
        if (!audioSink.mo68747e(simpleDecoderOutputBuffer2.f75062g, simpleDecoderOutputBuffer2.f75040c, 1)) {
            return false;
        }
        this.f74741u.f75022e++;
        this.f74724C.mo69066m();
        this.f74724C = null;
        return true;
    }

    /* JADX INFO: renamed from: F */
    private boolean m68807F() throws ExoPlaybackException {
        Decoder decoder = this.f74722A;
        if (decoder == null || this.f74727F == 2 || this.f74733L) {
            return false;
        }
        if (this.f74723B == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) decoder.dequeueInputBuffer();
            this.f74723B = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.f74727F == 1) {
            this.f74723B.m69052l(4);
            this.f74722A.queueInputBuffer(this.f74723B);
            this.f74723B = null;
            this.f74727F = 2;
            return false;
        }
        FormatHolder formatHolderM67214k = m67214k();
        int iM67228y = m67228y(formatHolderM67214k, this.f74723B, 0);
        if (iM67228y == -5) {
            m68810J(formatHolderM67214k);
            return true;
        }
        if (iM67228y != -4) {
            if (iM67228y == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (this.f74723B.m69048h()) {
            this.f74733L = true;
            this.f74722A.queueInputBuffer(this.f74723B);
            this.f74723B = null;
            return false;
        }
        if (!this.f74746z) {
            this.f74746z = true;
            this.f74723B.m69042a(134217728);
        }
        this.f74723B.m69063p();
        DecoderInputBuffer decoderInputBuffer2 = this.f74723B;
        decoderInputBuffer2.f75030c = this.f74742v;
        m68822L(decoderInputBuffer2);
        this.f74722A.queueInputBuffer(this.f74723B);
        this.f74728G = true;
        this.f74741u.f75020c++;
        this.f74723B = null;
        return true;
    }

    /* JADX INFO: renamed from: G */
    private void m68808G() throws ExoPlaybackException {
        if (this.f74727F != 0) {
            m68813O();
            m68809I();
            return;
        }
        this.f74723B = null;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.f74724C;
        if (simpleDecoderOutputBuffer != null) {
            simpleDecoderOutputBuffer.mo69066m();
            this.f74724C = null;
        }
        this.f74722A.flush();
        this.f74728G = false;
    }

    /* JADX INFO: renamed from: I */
    private void m68809I() throws ExoPlaybackException {
        CryptoConfig cryptoConfig;
        if (this.f74722A != null) {
            return;
        }
        m68814P(this.f74726E);
        DrmSession drmSession = this.f74725D;
        if (drmSession != null) {
            cryptoConfig = drmSession.getCryptoConfig();
            if (cryptoConfig == null && this.f74725D.getError() == null) {
                return;
            }
        } else {
            cryptoConfig = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            TraceUtil.m73948a("createAudioDecoder");
            this.f74722A = m68819D(this.f74742v, cryptoConfig);
            TraceUtil.m73950c();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f74738r.m68738m(this.f74722A.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f74741u.f75018a++;
        } catch (DecoderException e3) {
            Log.m73737d("DecoderAudioRenderer", "Audio codec error", e3);
            this.f74738r.m68736k(e3);
            throw m67211h(e3, this.f74742v, 4001);
        } catch (OutOfMemoryError e4) {
            throw m67211h(e4, this.f74742v, 4001);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m68810J(FormatHolder formatHolder) throws ExoPlaybackException {
        Format format = (Format) Assertions.m73586e(formatHolder.f73643b);
        m68816R(formatHolder.f73642a);
        Format format2 = this.f74742v;
        this.f74742v = format;
        this.f74743w = format.f73579D;
        this.f74744x = format.f73580E;
        Decoder decoder = this.f74722A;
        if (decoder == null) {
            m68809I();
            this.f74738r.m68742q(this.f74742v, null);
            return;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = this.f74726E != this.f74725D ? new DecoderReuseEvaluation(decoder.getName(), format2, format, 0, 128) : m68818C(decoder.getName(), format2, format);
        if (decoderReuseEvaluation.f75045d == 0) {
            if (this.f74728G) {
                this.f74727F = 1;
            } else {
                m68813O();
                m68809I();
                this.f74729H = true;
            }
        }
        this.f74738r.m68742q(this.f74742v, decoderReuseEvaluation);
    }

    /* JADX INFO: renamed from: M */
    private void m68811M() {
        this.f74734M = true;
        this.f74739s.playToEndOfStream();
    }

    /* JADX INFO: renamed from: N */
    private void m68812N() {
        this.f74739s.handleDiscontinuity();
        if (this.f74737P != 0) {
            m68815Q(this.f74736O[0]);
            int i3 = this.f74737P - 1;
            this.f74737P = i3;
            long[] jArr = this.f74736O;
            System.arraycopy(jArr, 1, jArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m68813O() {
        this.f74723B = null;
        this.f74724C = null;
        this.f74727F = 0;
        this.f74728G = false;
        Decoder decoder = this.f74722A;
        if (decoder != null) {
            this.f74741u.f75019b++;
            decoder.release();
            this.f74738r.m68739n(this.f74722A.getName());
            this.f74722A = null;
        }
        m68814P(null);
    }

    /* JADX INFO: renamed from: P */
    private void m68814P(DrmSession drmSession) {
        AbstractC9844i.m69254a(this.f74725D, drmSession);
        this.f74725D = drmSession;
    }

    /* JADX INFO: renamed from: Q */
    private void m68815Q(long j3) {
        this.f74735N = j3;
        if (j3 != C16907C.TIME_UNSET) {
            this.f74739s.mo68748f(j3);
        }
    }

    /* JADX INFO: renamed from: R */
    private void m68816R(DrmSession drmSession) {
        AbstractC9844i.m69254a(this.f74726E, drmSession);
        this.f74726E = drmSession;
    }

    /* JADX INFO: renamed from: T */
    private void m68817T() {
        long currentPositionUs = this.f74739s.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.f74732K) {
                currentPositionUs = Math.max(this.f74730I, currentPositionUs);
            }
            this.f74730I = currentPositionUs;
            this.f74732K = false;
        }
    }

    /* JADX INFO: renamed from: C */
    protected DecoderReuseEvaluation m68818C(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: D */
    protected abstract Decoder m68819D(Format format, CryptoConfig cryptoConfig);

    /* JADX INFO: renamed from: H */
    protected abstract Format m68820H(Decoder decoder);

    /* JADX INFO: renamed from: K */
    protected void m68821K() {
        this.f74732K = true;
    }

    /* JADX INFO: renamed from: L */
    protected void m68822L(DecoderInputBuffer decoderInputBuffer) {
        if (!this.f74731J || decoderInputBuffer.m69047g()) {
            return;
        }
        if (Math.abs(decoderInputBuffer.f75034h - this.f74730I) > 500000) {
            this.f74730I = decoderInputBuffer.f75034h;
        }
        this.f74731J = false;
    }

    /* JADX INFO: renamed from: S */
    protected abstract int m68823S(Format format);

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public final int mo67966a(Format format) {
        if (!MimeTypes.m73778o(format.f73597n)) {
            return AbstractC10020r1.m70603b(0);
        }
        int iM68823S = m68823S(format);
        if (iM68823S <= 2) {
            return AbstractC10020r1.m70603b(iM68823S);
        }
        return AbstractC10020r1.m70604c(iM68823S, 8, Util.f80617a >= 21 ? 32 : 0);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* JADX INFO: renamed from: b */
    public void mo67248b(PlaybackParameters playbackParameters) {
        this.f74739s.mo68744b(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public MediaClock getMediaClock() {
        return this;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.f74739s.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
        if (getState() == 2) {
            m68817T();
        }
        return this.f74730I;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 2) {
            this.f74739s.setVolume(((Float) obj).floatValue());
            return;
        }
        if (i3 == 3) {
            this.f74739s.mo68750h((AudioAttributes) obj);
            return;
        }
        if (i3 == 6) {
            this.f74739s.mo68754l((AuxEffectInfo) obj);
            return;
        }
        if (i3 == 12) {
            if (Util.f80617a >= 23) {
                Api23.m68824a(this.f74739s, obj);
            }
        } else if (i3 == 9) {
            this.f74739s.mo68749g(((Boolean) obj).booleanValue());
        } else if (i3 != 10) {
            super.handleMessage(i3, obj);
        } else {
            this.f74739s.setAudioSessionId(((Integer) obj).intValue());
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f74734M && this.f74739s.isEnded();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return this.f74739s.hasPendingData() || (this.f74742v != null && (m67218o() || this.f74724C != null));
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        this.f74742v = null;
        this.f74729H = true;
        m68815Q(C16907C.TIME_UNSET);
        try {
            m68816R(null);
            m68813O();
            this.f74739s.reset();
        } finally {
            this.f74738r.m68740o(this.f74741u);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: q */
    protected void mo67220q(boolean z2, boolean z3) {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.f74741u = decoderCounters;
        this.f74738r.m68741p(decoderCounters);
        if (m67213j().f74082a) {
            this.f74739s.mo68745c();
        } else {
            this.f74739s.disableTunneling();
        }
        this.f74739s.mo68751i(m67216m());
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) throws ExoPlaybackException {
        if (this.f74745y) {
            this.f74739s.mo68752j();
        } else {
            this.f74739s.flush();
        }
        this.f74730I = j3;
        this.f74731J = true;
        this.f74732K = true;
        this.f74733L = false;
        this.f74734M = false;
        if (this.f74722A != null) {
            m68808G();
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        if (this.f74734M) {
            try {
                this.f74739s.playToEndOfStream();
                return;
            } catch (AudioSink.WriteException e3) {
                throw m67212i(e3, e3.f74661d, e3.f74660c, IronSourceConstants.errorCode_isReadyException);
            }
        }
        if (this.f74742v == null) {
            FormatHolder formatHolderM67214k = m67214k();
            this.f74740t.mo69043b();
            int iM67228y = m67228y(formatHolderM67214k, this.f74740t, 2);
            if (iM67228y != -5) {
                if (iM67228y == -4) {
                    Assertions.m73588g(this.f74740t.m69048h());
                    this.f74733L = true;
                    try {
                        m68811M();
                        return;
                    } catch (AudioSink.WriteException e4) {
                        throw m67211h(e4, null, IronSourceConstants.errorCode_isReadyException);
                    }
                }
                return;
            }
            m68810J(formatHolderM67214k);
        }
        m68809I();
        if (this.f74722A != null) {
            try {
                TraceUtil.m73948a("drainAndFeed");
                while (m68806E()) {
                }
                while (m68807F()) {
                }
                TraceUtil.m73950c();
                this.f74741u.m69060c();
            } catch (AudioSink.ConfigurationException e5) {
                throw m67211h(e5, e5.f74653b, 5001);
            } catch (AudioSink.InitializationException e6) {
                throw m67212i(e6, e6.f74656d, e6.f74655c, 5001);
            } catch (AudioSink.WriteException e7) {
                throw m67212i(e7, e7.f74661d, e7.f74660c, IronSourceConstants.errorCode_isReadyException);
            } catch (DecoderException e8) {
                Log.m73737d("DecoderAudioRenderer", "Audio codec error", e8);
                this.f74738r.m68736k(e8);
                throw m67211h(e8, this.f74742v, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: v */
    protected void mo67225v() {
        this.f74739s.play();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: w */
    protected void mo67226w() {
        m68817T();
        this.f74739s.pause();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: x */
    protected void mo67227x(Format[] formatArr, long j3, long j4) {
        super.mo67227x(formatArr, j3, j4);
        this.f74746z = false;
        if (this.f74735N == C16907C.TIME_UNSET) {
            m68815Q(j4);
            return;
        }
        int i3 = this.f74737P;
        if (i3 == this.f74736O.length) {
            Log.m73742i("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + this.f74736O[this.f74737P - 1]);
        } else {
            this.f74737P = i3 + 1;
        }
        this.f74736O[this.f74737P - 1] = j4;
    }
}
