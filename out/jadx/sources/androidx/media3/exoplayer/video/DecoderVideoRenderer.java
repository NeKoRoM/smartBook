package androidx.media3.exoplayer.video;

import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.drm.AbstractC2784i;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public abstract class DecoderVideoRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: A */
    private Decoder f43645A;

    /* JADX INFO: renamed from: B */
    private DecoderInputBuffer f43646B;

    /* JADX INFO: renamed from: C */
    private VideoDecoderOutputBuffer f43647C;

    /* JADX INFO: renamed from: D */
    private int f43648D;

    /* JADX INFO: renamed from: E */
    private Object f43649E;

    /* JADX INFO: renamed from: F */
    private Surface f43650F;

    /* JADX INFO: renamed from: G */
    private VideoDecoderOutputBufferRenderer f43651G;

    /* JADX INFO: renamed from: H */
    private VideoFrameMetadataListener f43652H;

    /* JADX INFO: renamed from: I */
    private DrmSession f43653I;

    /* JADX INFO: renamed from: J */
    private DrmSession f43654J;

    /* JADX INFO: renamed from: K */
    private int f43655K;

    /* JADX INFO: renamed from: L */
    private boolean f43656L;

    /* JADX INFO: renamed from: M */
    private int f43657M;

    /* JADX INFO: renamed from: N */
    private long f43658N;

    /* JADX INFO: renamed from: O */
    private long f43659O;

    /* JADX INFO: renamed from: P */
    private boolean f43660P;

    /* JADX INFO: renamed from: Q */
    private boolean f43661Q;

    /* JADX INFO: renamed from: R */
    private boolean f43662R;

    /* JADX INFO: renamed from: S */
    private VideoSize f43663S;

    /* JADX INFO: renamed from: T */
    private long f43664T;

    /* JADX INFO: renamed from: U */
    private int f43665U;

    /* JADX INFO: renamed from: V */
    private int f43666V;

    /* JADX INFO: renamed from: W */
    private int f43667W;

    /* JADX INFO: renamed from: X */
    private long f43668X;

    /* JADX INFO: renamed from: Y */
    private long f43669Y;

    /* JADX INFO: renamed from: Z */
    protected DecoderCounters f43670Z;

    /* JADX INFO: renamed from: t */
    private final long f43671t;

    /* JADX INFO: renamed from: u */
    private final int f43672u;

    /* JADX INFO: renamed from: v */
    private final VideoRendererEventListener.EventDispatcher f43673v;

    /* JADX INFO: renamed from: w */
    private final TimedValueQueue f43674w;

    /* JADX INFO: renamed from: x */
    private final DecoderInputBuffer f43675x;

    /* JADX INFO: renamed from: y */
    private Format f43676y;

    /* JADX INFO: renamed from: z */
    private Format f43677z;

    /* JADX INFO: renamed from: O */
    private boolean m36909O(long j3, long j4) throws ExoPlaybackException {
        if (this.f43647C == null) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) ((Decoder) Assertions.m32644e(this.f43645A)).dequeueOutputBuffer();
            this.f43647C = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            DecoderCounters decoderCounters = this.f43670Z;
            int i3 = decoderCounters.f40402f;
            int i4 = videoDecoderOutputBuffer.f40334d;
            decoderCounters.f40402f = i3 + i4;
            this.f43667W -= i4;
        }
        if (!this.f43647C.m33355h()) {
            boolean zM36924j0 = m36924j0(j3, j4);
            if (zM36924j0) {
                m36935h0(((VideoDecoderOutputBuffer) Assertions.m32644e(this.f43647C)).f40333c);
                this.f43647C = null;
            }
            return zM36924j0;
        }
        if (this.f43655K == 2) {
            m36937k0();
            m36915X();
        } else {
            this.f43647C.mo33372m();
            this.f43647C = null;
            this.f43662R = true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    private boolean m36910Q() throws ExoPlaybackException {
        Decoder decoder = this.f43645A;
        if (decoder == null || this.f43655K == 2 || this.f43661Q) {
            return false;
        }
        if (this.f43646B == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) decoder.dequeueInputBuffer();
            this.f43646B = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        DecoderInputBuffer decoderInputBuffer2 = (DecoderInputBuffer) Assertions.m32644e(this.f43646B);
        if (this.f43655K == 1) {
            decoderInputBuffer2.m33359l(4);
            ((Decoder) Assertions.m32644e(this.f43645A)).queueInputBuffer(decoderInputBuffer2);
            this.f43646B = null;
            this.f43655K = 2;
            return false;
        }
        FormatHolder formatHolderM33456t = m33456t();
        int iM33441J = m33441J(formatHolderM33456t, decoderInputBuffer2, 0);
        if (iM33441J == -5) {
            m36934d0(formatHolderM33456t);
            return true;
        }
        if (iM33441J != -4) {
            if (iM33441J == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (decoderInputBuffer2.m33355h()) {
            this.f43661Q = true;
            ((Decoder) Assertions.m32644e(this.f43645A)).queueInputBuffer(decoderInputBuffer2);
            this.f43646B = null;
            return false;
        }
        if (this.f43660P) {
            this.f43674w.m32896a(decoderInputBuffer2.f40327h, (Format) Assertions.m32644e(this.f43676y));
            this.f43660P = false;
        }
        if (decoderInputBuffer2.f40327h < m33458v()) {
            decoderInputBuffer2.m33349a(Integer.MIN_VALUE);
        }
        decoderInputBuffer2.m33369p();
        decoderInputBuffer2.f40323c = this.f43676y;
        m36936i0(decoderInputBuffer2);
        ((Decoder) Assertions.m32644e(this.f43645A)).queueInputBuffer(decoderInputBuffer2);
        this.f43667W++;
        this.f43656L = true;
        this.f43670Z.f40399c++;
        this.f43646B = null;
        return true;
    }

    /* JADX INFO: renamed from: S */
    private boolean m36911S() {
        return this.f43648D != -1;
    }

    /* JADX INFO: renamed from: T */
    private static boolean m36912T(long j3) {
        return j3 < -30000;
    }

    /* JADX INFO: renamed from: U */
    private static boolean m36913U(long j3) {
        return j3 < -500000;
    }

    /* JADX INFO: renamed from: V */
    private void m36914V(int i3) {
        this.f43657M = Math.min(this.f43657M, i3);
    }

    /* JADX INFO: renamed from: X */
    private void m36915X() throws ExoPlaybackException {
        CryptoConfig cryptoConfig;
        if (this.f43645A != null) {
            return;
        }
        m36925n0(this.f43654J);
        DrmSession drmSession = this.f43653I;
        if (drmSession != null) {
            cryptoConfig = drmSession.getCryptoConfig();
            if (cryptoConfig == null && this.f43653I.getError() == null) {
                return;
            }
        } else {
            cryptoConfig = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Decoder decoderM36930N = m36930N((Format) Assertions.m32644e(this.f43676y), cryptoConfig);
            this.f43645A = decoderM36930N;
            decoderM36930N.mo33365a(m33458v());
            m36940o0(this.f43648D);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f43673v.m37086k(((Decoder) Assertions.m32644e(this.f43645A)).getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f43670Z.f40397a++;
        } catch (DecoderException e3) {
            Log.m32762d("DecoderVideoRenderer", "Video codec error", e3);
            this.f43673v.m37084C(e3);
            throw m33452p(e3, this.f43676y, 4001);
        } catch (OutOfMemoryError e4) {
            throw m33452p(e4, this.f43676y, 4001);
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m36916Y() {
        if (this.f43665U > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f43673v.m37089n(this.f43665U, jElapsedRealtime - this.f43664T);
            this.f43665U = 0;
            this.f43664T = jElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m36917Z() {
        if (this.f43657M != 3) {
            this.f43657M = 3;
            Object obj = this.f43649E;
            if (obj != null) {
                this.f43673v.m37082A(obj);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m36918a0(int i3, int i4) {
        VideoSize videoSize = this.f43663S;
        if (videoSize != null && videoSize.f39651b == i3 && videoSize.f39652c == i4) {
            return;
        }
        VideoSize videoSize2 = new VideoSize(i3, i4);
        this.f43663S = videoSize2;
        this.f43673v.m37085D(videoSize2);
    }

    /* JADX INFO: renamed from: b0 */
    private void m36919b0() {
        Object obj;
        if (this.f43657M != 3 || (obj = this.f43649E) == null) {
            return;
        }
        this.f43673v.m37082A(obj);
    }

    /* JADX INFO: renamed from: c0 */
    private void m36920c0() {
        VideoSize videoSize = this.f43663S;
        if (videoSize != null) {
            this.f43673v.m37085D(videoSize);
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m36921e0() {
        m36920c0();
        m36914V(1);
        if (getState() == 2) {
            m36926p0();
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m36922f0() {
        this.f43663S = null;
        m36914V(1);
    }

    /* JADX INFO: renamed from: g0 */
    private void m36923g0() {
        m36920c0();
        m36919b0();
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m36924j0(long j3, long j4) {
        if (this.f43658N == C16907C.TIME_UNSET) {
            this.f43658N = j3;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) Assertions.m32644e(this.f43647C);
        long j5 = videoDecoderOutputBuffer.f40333c;
        long j6 = j5 - j3;
        if (!m36911S()) {
            if (!m36912T(j6)) {
                return false;
            }
            m36945w0(videoDecoderOutputBuffer);
            return true;
        }
        Format format = (Format) this.f43674w.m32900j(j5);
        if (format != null) {
            this.f43677z = format;
        } else if (this.f43677z == null) {
            this.f43677z = (Format) this.f43674w.m32899i();
        }
        long j7 = j5 - this.f43669Y;
        if (m36928u0(j6)) {
            m36938l0(videoDecoderOutputBuffer, j7, (Format) Assertions.m32644e(this.f43677z));
            return true;
        }
        if (getState() != 2 || j3 == this.f43658N || (m36942s0(j6, j4) && m36933W(j3))) {
            return false;
        }
        if (m36943t0(j6, j4)) {
            m36931P(videoDecoderOutputBuffer);
            return true;
        }
        if (j6 < 30000) {
            m36938l0(videoDecoderOutputBuffer, j7, (Format) Assertions.m32644e(this.f43677z));
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: n0 */
    private void m36925n0(DrmSession drmSession) {
        AbstractC2784i.m35034a(this.f43653I, drmSession);
        this.f43653I = drmSession;
    }

    /* JADX INFO: renamed from: p0 */
    private void m36926p0() {
        this.f43659O = this.f43671t > 0 ? SystemClock.elapsedRealtime() + this.f43671t : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: r0 */
    private void m36927r0(DrmSession drmSession) {
        AbstractC2784i.m35034a(this.f43654J, drmSession);
        this.f43654J = drmSession;
    }

    /* JADX INFO: renamed from: u0 */
    private boolean m36928u0(long j3) {
        boolean z2 = getState() == 2;
        int i3 = this.f43657M;
        if (i3 == 0) {
            return z2;
        }
        if (i3 == 1) {
            return true;
        }
        if (i3 == 3) {
            return z2 && m36944v0(j3, Util.m32936G0(SystemClock.elapsedRealtime()) - this.f43668X);
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: A */
    protected void mo33432A(boolean z2, boolean z3) {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.f43670Z = decoderCounters;
        this.f43673v.m37090o(decoderCounters);
        this.f43657M = z3 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) throws ExoPlaybackException {
        this.f43661Q = false;
        this.f43662R = false;
        m36914V(1);
        this.f43658N = C16907C.TIME_UNSET;
        this.f43666V = 0;
        if (this.f43645A != null) {
            m36932R();
        }
        if (z2) {
            m36926p0();
        } else {
            this.f43659O = C16907C.TIME_UNSET;
        }
        this.f43674w.m32897c();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: F */
    protected void mo33437F() {
        this.f43665U = 0;
        this.f43664T = SystemClock.elapsedRealtime();
        this.f43668X = Util.m32936G0(SystemClock.elapsedRealtime());
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: G */
    protected void mo33438G() {
        this.f43659O = C16907C.TIME_UNSET;
        m36916Y();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: H */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f43669Y = j4;
        super.mo33439H(formatArr, j3, j4, mediaPeriodId);
    }

    /* JADX INFO: renamed from: M */
    protected DecoderReuseEvaluation m36929M(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: N */
    protected abstract Decoder m36930N(Format format, CryptoConfig cryptoConfig);

    /* JADX INFO: renamed from: P */
    protected void m36931P(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        m36946x0(0, 1);
        videoDecoderOutputBuffer.mo33372m();
    }

    /* JADX INFO: renamed from: R */
    protected void m36932R() throws ExoPlaybackException {
        this.f43667W = 0;
        if (this.f43655K != 0) {
            m36937k0();
            m36915X();
            return;
        }
        this.f43646B = null;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.f43647C;
        if (videoDecoderOutputBuffer != null) {
            videoDecoderOutputBuffer.mo33372m();
            this.f43647C = null;
        }
        Decoder decoder = (Decoder) Assertions.m32644e(this.f43645A);
        decoder.flush();
        decoder.mo33365a(m33458v());
        this.f43656L = false;
    }

    /* JADX INFO: renamed from: W */
    protected boolean m36933W(long j3) throws ExoPlaybackException {
        int iM33442L = m33442L(j3);
        if (iM33442L == 0) {
            return false;
        }
        this.f43670Z.f40406j++;
        m36946x0(iM33442L, this.f43667W);
        m36932R();
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    protected void m36934d0(FormatHolder formatHolder) throws ExoPlaybackException {
        this.f43660P = true;
        Format format = (Format) Assertions.m32644e(formatHolder.f40669b);
        m36927r0(formatHolder.f40668a);
        Format format2 = this.f43676y;
        this.f43676y = format;
        Decoder decoder = this.f43645A;
        if (decoder == null) {
            m36915X();
            this.f43673v.m37091p((Format) Assertions.m32644e(this.f43676y), null);
            return;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = this.f43654J != this.f43653I ? new DecoderReuseEvaluation(decoder.getName(), (Format) Assertions.m32644e(format2), format, 0, 128) : m36929M(decoder.getName(), (Format) Assertions.m32644e(format2), format);
        if (decoderReuseEvaluation.f40412d == 0) {
            if (this.f43656L) {
                this.f43655K = 1;
            } else {
                m36937k0();
                m36915X();
            }
        }
        this.f43673v.m37091p((Format) Assertions.m32644e(this.f43676y), decoderReuseEvaluation);
    }

    /* JADX INFO: renamed from: h0 */
    protected void m36935h0(long j3) {
        this.f43667W--;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 1) {
            m36941q0(obj);
        } else if (i3 == 7) {
            this.f43652H = (VideoFrameMetadataListener) obj;
        } else {
            super.handleMessage(i3, obj);
        }
    }

    /* JADX INFO: renamed from: i0 */
    protected void m36936i0(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return this.f43662R;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        if (this.f43676y != null && ((m33461y() || this.f43647C != null) && (this.f43657M == 3 || !m36911S()))) {
            this.f43659O = C16907C.TIME_UNSET;
            return true;
        }
        if (this.f43659O == C16907C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f43659O) {
            return true;
        }
        this.f43659O = C16907C.TIME_UNSET;
        return false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: j */
    public void mo33449j() {
        if (this.f43657M == 0) {
            this.f43657M = 1;
        }
    }

    /* JADX INFO: renamed from: k0 */
    protected void m36937k0() {
        this.f43646B = null;
        this.f43647C = null;
        this.f43655K = 0;
        this.f43656L = false;
        this.f43667W = 0;
        Decoder decoder = this.f43645A;
        if (decoder != null) {
            this.f43670Z.f40398b++;
            decoder.release();
            this.f43673v.m37087l(this.f43645A.getName());
            this.f43645A = null;
        }
        m36925n0(null);
    }

    /* JADX INFO: renamed from: l0 */
    protected void m36938l0(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j3, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f43652H;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo33690d(j3, m33454r().nanoTime(), format, null);
        }
        this.f43668X = Util.m32936G0(SystemClock.elapsedRealtime());
        int i3 = videoDecoderOutputBuffer.f40353g;
        boolean z2 = i3 == 1 && this.f43650F != null;
        boolean z3 = i3 == 0 && this.f43651G != null;
        if (!z3 && !z2) {
            m36931P(videoDecoderOutputBuffer);
            return;
        }
        m36918a0(videoDecoderOutputBuffer.f40354h, videoDecoderOutputBuffer.f40355i);
        if (z3) {
            ((VideoDecoderOutputBufferRenderer) Assertions.m32644e(this.f43651G)).setOutputBuffer(videoDecoderOutputBuffer);
        } else {
            m36939m0(videoDecoderOutputBuffer, (Surface) Assertions.m32644e(this.f43650F));
        }
        this.f43666V = 0;
        this.f43670Z.f40401e++;
        m36917Z();
    }

    /* JADX INFO: renamed from: m0 */
    protected abstract void m36939m0(VideoDecoderOutputBuffer videoDecoderOutputBuffer, Surface surface);

    /* JADX INFO: renamed from: o0 */
    protected abstract void m36940o0(int i3);

    /* JADX INFO: renamed from: q0 */
    protected final void m36941q0(Object obj) {
        if (obj instanceof Surface) {
            this.f43650F = (Surface) obj;
            this.f43651G = null;
            this.f43648D = 1;
        } else if (obj instanceof VideoDecoderOutputBufferRenderer) {
            this.f43650F = null;
            this.f43651G = (VideoDecoderOutputBufferRenderer) obj;
            this.f43648D = 0;
        } else {
            this.f43650F = null;
            this.f43651G = null;
            this.f43648D = -1;
            obj = null;
        }
        if (this.f43649E == obj) {
            if (obj != null) {
                m36923g0();
                return;
            }
            return;
        }
        this.f43649E = obj;
        if (obj == null) {
            m36922f0();
            return;
        }
        if (this.f43645A != null) {
            m36940o0(this.f43648D);
        }
        m36921e0();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        if (this.f43662R) {
            return;
        }
        if (this.f43676y == null) {
            FormatHolder formatHolderM33456t = m33456t();
            this.f43675x.mo33350b();
            int iM33441J = m33441J(formatHolderM33456t, this.f43675x, 2);
            if (iM33441J != -5) {
                if (iM33441J == -4) {
                    Assertions.m32646g(this.f43675x.m33355h());
                    this.f43661Q = true;
                    this.f43662R = true;
                    return;
                }
                return;
            }
            m36934d0(formatHolderM33456t);
        }
        m36915X();
        if (this.f43645A != null) {
            try {
                TraceUtil.m32914a("drainAndFeed");
                while (m36909O(j3, j4)) {
                }
                while (m36910Q()) {
                }
                TraceUtil.m32916c();
                this.f43670Z.m33465c();
            } catch (DecoderException e3) {
                Log.m32762d("DecoderVideoRenderer", "Video codec error", e3);
                this.f43673v.m37084C(e3);
                throw m33452p(e3, this.f43676y, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    protected boolean m36942s0(long j3, long j4) {
        return m36913U(j3);
    }

    /* JADX INFO: renamed from: t0 */
    protected boolean m36943t0(long j3, long j4) {
        return m36912T(j3);
    }

    /* JADX INFO: renamed from: v0 */
    protected boolean m36944v0(long j3, long j4) {
        return m36912T(j3) && j4 > 100000;
    }

    /* JADX INFO: renamed from: w0 */
    protected void m36945w0(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f43670Z.f40402f++;
        videoDecoderOutputBuffer.mo33372m();
    }

    /* JADX INFO: renamed from: x0 */
    protected void m36946x0(int i3, int i4) {
        DecoderCounters decoderCounters = this.f43670Z;
        decoderCounters.f40404h += i3;
        int i5 = i3 + i4;
        decoderCounters.f40403g += i5;
        this.f43665U += i5;
        int i6 = this.f43666V + i5;
        this.f43666V = i6;
        decoderCounters.f40405i = Math.max(i6, decoderCounters.f40405i);
        int i7 = this.f43672u;
        if (i7 <= 0 || this.f43665U < i7) {
            return;
        }
        m36916Y();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f43676y = null;
        this.f43663S = null;
        m36914V(0);
        try {
            m36927r0(null);
            m36937k0();
        } finally {
            this.f43673v.m37088m(this.f43670Z);
        }
    }
}
