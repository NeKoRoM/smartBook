package com.google.android.exoplayer2.video;

import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.decoder.Decoder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.decoder.VideoDecoderOutputBuffer;
import com.google.android.exoplayer2.drm.AbstractC9844i;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class DecoderVideoRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: A */
    private VideoDecoderOutputBuffer f80671A;

    /* JADX INFO: renamed from: B */
    private int f80672B;

    /* JADX INFO: renamed from: C */
    private Object f80673C;

    /* JADX INFO: renamed from: D */
    private Surface f80674D;

    /* JADX INFO: renamed from: E */
    private VideoDecoderOutputBufferRenderer f80675E;

    /* JADX INFO: renamed from: F */
    private VideoFrameMetadataListener f80676F;

    /* JADX INFO: renamed from: G */
    private DrmSession f80677G;

    /* JADX INFO: renamed from: H */
    private DrmSession f80678H;

    /* JADX INFO: renamed from: I */
    private int f80679I;

    /* JADX INFO: renamed from: J */
    private boolean f80680J;

    /* JADX INFO: renamed from: K */
    private boolean f80681K;

    /* JADX INFO: renamed from: L */
    private boolean f80682L;

    /* JADX INFO: renamed from: M */
    private boolean f80683M;

    /* JADX INFO: renamed from: N */
    private long f80684N;

    /* JADX INFO: renamed from: O */
    private long f80685O;

    /* JADX INFO: renamed from: P */
    private boolean f80686P;

    /* JADX INFO: renamed from: Q */
    private boolean f80687Q;

    /* JADX INFO: renamed from: R */
    private boolean f80688R;

    /* JADX INFO: renamed from: S */
    private VideoSize f80689S;

    /* JADX INFO: renamed from: T */
    private long f80690T;

    /* JADX INFO: renamed from: U */
    private int f80691U;

    /* JADX INFO: renamed from: V */
    private int f80692V;

    /* JADX INFO: renamed from: W */
    private int f80693W;

    /* JADX INFO: renamed from: X */
    private long f80694X;

    /* JADX INFO: renamed from: Y */
    private long f80695Y;

    /* JADX INFO: renamed from: Z */
    protected DecoderCounters f80696Z;

    /* JADX INFO: renamed from: r */
    private final long f80697r;

    /* JADX INFO: renamed from: s */
    private final int f80698s;

    /* JADX INFO: renamed from: t */
    private final VideoRendererEventListener.EventDispatcher f80699t;

    /* JADX INFO: renamed from: u */
    private final TimedValueQueue f80700u;

    /* JADX INFO: renamed from: v */
    private final DecoderInputBuffer f80701v;

    /* JADX INFO: renamed from: w */
    private Format f80702w;

    /* JADX INFO: renamed from: x */
    private Format f80703x;

    /* JADX INFO: renamed from: y */
    private Decoder f80704y;

    /* JADX INFO: renamed from: z */
    private DecoderInputBuffer f80705z;

    /* JADX INFO: renamed from: C */
    private void m74107C() {
        this.f80681K = false;
    }

    /* JADX INFO: renamed from: D */
    private void m74108D() {
        this.f80689S = null;
    }

    /* JADX INFO: renamed from: F */
    private boolean m74109F(long j3, long j4) throws ExoPlaybackException {
        if (this.f80671A == null) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) this.f80704y.dequeueOutputBuffer();
            this.f80671A = videoDecoderOutputBuffer;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            DecoderCounters decoderCounters = this.f80696Z;
            int i3 = decoderCounters.f75023f;
            int i4 = videoDecoderOutputBuffer.f75041d;
            decoderCounters.f75023f = i3 + i4;
            this.f80693W -= i4;
        }
        if (!this.f80671A.m69048h()) {
            boolean zM74123Z = m74123Z(j3, j4);
            if (zM74123Z) {
                m74133X(this.f80671A.f75040c);
                this.f80671A = null;
            }
            return zM74123Z;
        }
        if (this.f80679I == 2) {
            m74135a0();
            m74114N();
        } else {
            this.f80671A.mo69066m();
            this.f80671A = null;
            this.f80688R = true;
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    private boolean m74110H() throws ExoPlaybackException {
        Decoder decoder = this.f80704y;
        if (decoder == null || this.f80679I == 2 || this.f80687Q) {
            return false;
        }
        if (this.f80705z == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) decoder.dequeueInputBuffer();
            this.f80705z = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.f80679I == 1) {
            this.f80705z.m69052l(4);
            this.f80704y.queueInputBuffer(this.f80705z);
            this.f80705z = null;
            this.f80679I = 2;
            return false;
        }
        FormatHolder formatHolderM67214k = m67214k();
        int iM67228y = m67228y(formatHolderM67214k, this.f80705z, 0);
        if (iM67228y == -5) {
            m74132T(formatHolderM67214k);
            return true;
        }
        if (iM67228y != -4) {
            if (iM67228y == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        if (this.f80705z.m69048h()) {
            this.f80687Q = true;
            this.f80704y.queueInputBuffer(this.f80705z);
            this.f80705z = null;
            return false;
        }
        if (this.f80686P) {
            this.f80700u.m73931a(this.f80705z.f75034h, this.f80702w);
            this.f80686P = false;
        }
        this.f80705z.m69063p();
        DecoderInputBuffer decoderInputBuffer2 = this.f80705z;
        decoderInputBuffer2.f75030c = this.f80702w;
        m74134Y(decoderInputBuffer2);
        this.f80704y.queueInputBuffer(this.f80705z);
        this.f80693W++;
        this.f80680J = true;
        this.f80696Z.f75020c++;
        this.f80705z = null;
        return true;
    }

    /* JADX INFO: renamed from: J */
    private boolean m74111J() {
        return this.f80672B != -1;
    }

    /* JADX INFO: renamed from: K */
    private static boolean m74112K(long j3) {
        return j3 < -30000;
    }

    /* JADX INFO: renamed from: L */
    private static boolean m74113L(long j3) {
        return j3 < -500000;
    }

    /* JADX INFO: renamed from: N */
    private void m74114N() throws ExoPlaybackException {
        CryptoConfig cryptoConfig;
        if (this.f80704y != null) {
            return;
        }
        m74124d0(this.f80678H);
        DrmSession drmSession = this.f80677G;
        if (drmSession != null) {
            cryptoConfig = drmSession.getCryptoConfig();
            if (cryptoConfig == null && this.f80677G.getError() == null) {
                return;
            }
        } else {
            cryptoConfig = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f80704y = m74128E(this.f80702w, cryptoConfig);
            m74138e0(this.f80672B);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f80699t.m74299k(this.f80704y.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f80696Z.f75018a++;
        } catch (DecoderException e3) {
            Log.m73737d("DecoderVideoRenderer", "Video codec error", e3);
            this.f80699t.m74297C(e3);
            throw m67211h(e3, this.f80702w, 4001);
        } catch (OutOfMemoryError e4) {
            throw m67211h(e4, this.f80702w, 4001);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m74115O() {
        if (this.f80691U > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f80699t.m74302n(this.f80691U, jElapsedRealtime - this.f80690T);
            this.f80691U = 0;
            this.f80690T = jElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: P */
    private void m74116P() {
        this.f80683M = true;
        if (this.f80681K) {
            return;
        }
        this.f80681K = true;
        this.f80699t.m74295A(this.f80673C);
    }

    /* JADX INFO: renamed from: Q */
    private void m74117Q(int i3, int i4) {
        VideoSize videoSize = this.f80689S;
        if (videoSize != null && videoSize.f80862b == i3 && videoSize.f80863c == i4) {
            return;
        }
        VideoSize videoSize2 = new VideoSize(i3, i4);
        this.f80689S = videoSize2;
        this.f80699t.m74298D(videoSize2);
    }

    /* JADX INFO: renamed from: R */
    private void m74118R() {
        if (this.f80681K) {
            this.f80699t.m74295A(this.f80673C);
        }
    }

    /* JADX INFO: renamed from: S */
    private void m74119S() {
        VideoSize videoSize = this.f80689S;
        if (videoSize != null) {
            this.f80699t.m74298D(videoSize);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m74120U() {
        m74119S();
        m74107C();
        if (getState() == 2) {
            m74125f0();
        }
    }

    /* JADX INFO: renamed from: V */
    private void m74121V() {
        m74108D();
        m74107C();
    }

    /* JADX INFO: renamed from: W */
    private void m74122W() {
        m74119S();
        m74118R();
    }

    /* JADX INFO: renamed from: Z */
    private boolean m74123Z(long j3, long j4) {
        if (this.f80684N == C16907C.TIME_UNSET) {
            this.f80684N = j3;
        }
        long j5 = this.f80671A.f75040c - j3;
        if (!m74111J()) {
            if (!m74112K(j5)) {
                return false;
            }
            m74143l0(this.f80671A);
            return true;
        }
        long j6 = this.f80671A.f75040c - this.f80695Y;
        Format format = (Format) this.f80700u.m73935j(j6);
        if (format != null) {
            this.f80703x = format;
        }
        long jM73960B0 = Util.m73960B0(SystemClock.elapsedRealtime()) - this.f80694X;
        boolean z2 = getState() == 2;
        if (this.f80683M ? this.f80681K : !z2 && !this.f80682L) {
            if (!z2 || !m74142k0(j5, jM73960B0)) {
                if (!z2 || j3 == this.f80684N || (m74140i0(j5, j4) && m74131M(j3))) {
                    return false;
                }
                if (m74141j0(j5, j4)) {
                    m74129G(this.f80671A);
                    return true;
                }
                if (j5 < 30000) {
                    m74136b0(this.f80671A, j6, this.f80703x);
                    return true;
                }
                return false;
            }
        }
        m74136b0(this.f80671A, j6, this.f80703x);
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    private void m74124d0(DrmSession drmSession) {
        AbstractC9844i.m69254a(this.f80677G, drmSession);
        this.f80677G = drmSession;
    }

    /* JADX INFO: renamed from: f0 */
    private void m74125f0() {
        this.f80685O = this.f80697r > 0 ? SystemClock.elapsedRealtime() + this.f80697r : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: h0 */
    private void m74126h0(DrmSession drmSession) {
        AbstractC9844i.m69254a(this.f80678H, drmSession);
        this.f80678H = drmSession;
    }

    /* JADX INFO: renamed from: B */
    protected DecoderReuseEvaluation m74127B(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: E */
    protected abstract Decoder m74128E(Format format, CryptoConfig cryptoConfig);

    /* JADX INFO: renamed from: G */
    protected void m74129G(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        m74144m0(0, 1);
        videoDecoderOutputBuffer.mo69066m();
    }

    /* JADX INFO: renamed from: I */
    protected void m74130I() throws ExoPlaybackException {
        this.f80693W = 0;
        if (this.f80679I != 0) {
            m74135a0();
            m74114N();
            return;
        }
        this.f80705z = null;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.f80671A;
        if (videoDecoderOutputBuffer != null) {
            videoDecoderOutputBuffer.mo69066m();
            this.f80671A = null;
        }
        this.f80704y.flush();
        this.f80680J = false;
    }

    /* JADX INFO: renamed from: M */
    protected boolean m74131M(long j3) throws ExoPlaybackException {
        int iM67205A = m67205A(j3);
        if (iM67205A == 0) {
            return false;
        }
        this.f80696Z.f75027j++;
        m74144m0(iM67205A, this.f80693W);
        m74130I();
        return true;
    }

    /* JADX INFO: renamed from: T */
    protected void m74132T(FormatHolder formatHolder) throws ExoPlaybackException {
        this.f80686P = true;
        Format format = (Format) Assertions.m73586e(formatHolder.f73643b);
        m74126h0(formatHolder.f73642a);
        Format format2 = this.f80702w;
        this.f80702w = format;
        Decoder decoder = this.f80704y;
        if (decoder == null) {
            m74114N();
            this.f80699t.m74304p(this.f80702w, null);
            return;
        }
        DecoderReuseEvaluation decoderReuseEvaluation = this.f80678H != this.f80677G ? new DecoderReuseEvaluation(decoder.getName(), format2, format, 0, 128) : m74127B(decoder.getName(), format2, format);
        if (decoderReuseEvaluation.f75045d == 0) {
            if (this.f80680J) {
                this.f80679I = 1;
            } else {
                m74135a0();
                m74114N();
            }
        }
        this.f80699t.m74304p(this.f80702w, decoderReuseEvaluation);
    }

    /* JADX INFO: renamed from: X */
    protected void m74133X(long j3) {
        this.f80693W--;
    }

    /* JADX INFO: renamed from: Y */
    protected void m74134Y(DecoderInputBuffer decoderInputBuffer) {
    }

    /* JADX INFO: renamed from: a0 */
    protected void m74135a0() {
        this.f80705z = null;
        this.f80671A = null;
        this.f80679I = 0;
        this.f80680J = false;
        this.f80693W = 0;
        Decoder decoder = this.f80704y;
        if (decoder != null) {
            this.f80696Z.f75019b++;
            decoder.release();
            this.f80699t.m74300l(this.f80704y.getName());
            this.f80704y = null;
        }
        m74124d0(null);
    }

    /* JADX INFO: renamed from: b0 */
    protected void m74136b0(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j3, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f80676F;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo67431d(j3, System.nanoTime(), format, null);
        }
        this.f80694X = Util.m73960B0(SystemClock.elapsedRealtime());
        int i3 = videoDecoderOutputBuffer.f75063f;
        boolean z2 = i3 == 1 && this.f80674D != null;
        boolean z3 = i3 == 0 && this.f80675E != null;
        if (!z3 && !z2) {
            m74129G(videoDecoderOutputBuffer);
            return;
        }
        m74117Q(videoDecoderOutputBuffer.f75064g, videoDecoderOutputBuffer.f75065h);
        if (z3) {
            this.f80675E.setOutputBuffer(videoDecoderOutputBuffer);
        } else {
            m74137c0(videoDecoderOutputBuffer, this.f80674D);
        }
        this.f80692V = 0;
        this.f80696Z.f75022e++;
        m74116P();
    }

    /* JADX INFO: renamed from: c0 */
    protected abstract void m74137c0(VideoDecoderOutputBuffer videoDecoderOutputBuffer, Surface surface);

    /* JADX INFO: renamed from: e0 */
    protected abstract void m74138e0(int i3);

    /* JADX INFO: renamed from: g0 */
    protected final void m74139g0(Object obj) {
        if (obj instanceof Surface) {
            this.f80674D = (Surface) obj;
            this.f80675E = null;
            this.f80672B = 1;
        } else if (obj instanceof VideoDecoderOutputBufferRenderer) {
            this.f80674D = null;
            this.f80675E = (VideoDecoderOutputBufferRenderer) obj;
            this.f80672B = 0;
        } else {
            this.f80674D = null;
            this.f80675E = null;
            this.f80672B = -1;
            obj = null;
        }
        if (this.f80673C == obj) {
            if (obj != null) {
                m74122W();
                return;
            }
            return;
        }
        this.f80673C = obj;
        if (obj == null) {
            m74121V();
            return;
        }
        if (this.f80704y != null) {
            m74138e0(this.f80672B);
        }
        m74120U();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
        if (i3 == 1) {
            m74139g0(obj);
        } else if (i3 == 7) {
            this.f80676F = (VideoFrameMetadataListener) obj;
        } else {
            super.handleMessage(i3, obj);
        }
    }

    /* JADX INFO: renamed from: i0 */
    protected boolean m74140i0(long j3, long j4) {
        return m74113L(j3);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f80688R;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        if (this.f80702w != null && ((m67218o() || this.f80671A != null) && (this.f80681K || !m74111J()))) {
            this.f80685O = C16907C.TIME_UNSET;
            return true;
        }
        if (this.f80685O == C16907C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f80685O) {
            return true;
        }
        this.f80685O = C16907C.TIME_UNSET;
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    protected boolean m74141j0(long j3, long j4) {
        return m74112K(j3);
    }

    /* JADX INFO: renamed from: k0 */
    protected boolean m74142k0(long j3, long j4) {
        return m74112K(j3) && j4 > 100000;
    }

    /* JADX INFO: renamed from: l0 */
    protected void m74143l0(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f80696Z.f75023f++;
        videoDecoderOutputBuffer.mo69066m();
    }

    /* JADX INFO: renamed from: m0 */
    protected void m74144m0(int i3, int i4) {
        DecoderCounters decoderCounters = this.f80696Z;
        decoderCounters.f75025h += i3;
        int i5 = i3 + i4;
        decoderCounters.f75024g += i5;
        this.f80691U += i5;
        int i6 = this.f80692V + i5;
        this.f80692V = i6;
        decoderCounters.f75026i = Math.max(i6, decoderCounters.f75026i);
        int i7 = this.f80698s;
        if (i7 <= 0 || this.f80691U < i7) {
            return;
        }
        m74115O();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        this.f80702w = null;
        m74108D();
        m74107C();
        try {
            m74126h0(null);
            m74135a0();
        } finally {
            this.f80699t.m74301m(this.f80696Z);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: q */
    protected void mo67220q(boolean z2, boolean z3) {
        DecoderCounters decoderCounters = new DecoderCounters();
        this.f80696Z = decoderCounters;
        this.f80699t.m74303o(decoderCounters);
        this.f80682L = z3;
        this.f80683M = false;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) throws ExoPlaybackException {
        this.f80687Q = false;
        this.f80688R = false;
        m74107C();
        this.f80684N = C16907C.TIME_UNSET;
        this.f80692V = 0;
        if (this.f80704y != null) {
            m74130I();
        }
        if (z2) {
            m74125f0();
        } else {
            this.f80685O = C16907C.TIME_UNSET;
        }
        this.f80700u.m73932c();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        if (this.f80688R) {
            return;
        }
        if (this.f80702w == null) {
            FormatHolder formatHolderM67214k = m67214k();
            this.f80701v.mo69043b();
            int iM67228y = m67228y(formatHolderM67214k, this.f80701v, 2);
            if (iM67228y != -5) {
                if (iM67228y == -4) {
                    Assertions.m73588g(this.f80701v.m69048h());
                    this.f80687Q = true;
                    this.f80688R = true;
                    return;
                }
                return;
            }
            m74132T(formatHolderM67214k);
        }
        m74114N();
        if (this.f80704y != null) {
            try {
                TraceUtil.m73948a("drainAndFeed");
                while (m74109F(j3, j4)) {
                }
                while (m74110H()) {
                }
                TraceUtil.m73950c();
                this.f80696Z.m69060c();
            } catch (DecoderException e3) {
                Log.m73737d("DecoderVideoRenderer", "Video codec error", e3);
                this.f80699t.m74297C(e3);
                throw m67211h(e3, this.f80702w, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: v */
    protected void mo67225v() {
        this.f80691U = 0;
        this.f80690T = SystemClock.elapsedRealtime();
        this.f80694X = Util.m73960B0(SystemClock.elapsedRealtime());
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: w */
    protected void mo67226w() {
        this.f80685O = C16907C.TIME_UNSET;
        m74115O();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: x */
    protected void mo67227x(Format[] formatArr, long j3, long j4) {
        this.f80695Y = j4;
        super.mo67227x(formatArr, j3, j4);
    }
}
