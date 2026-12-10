package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.android.gms.games.GamesStatusCodes;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class ImageRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: A */
    private int f42088A;

    /* JADX INFO: renamed from: B */
    private Format f42089B;

    /* JADX INFO: renamed from: C */
    private ImageDecoder f42090C;

    /* JADX INFO: renamed from: D */
    private DecoderInputBuffer f42091D;

    /* JADX INFO: renamed from: E */
    private ImageOutputBuffer f42092E;

    /* JADX INFO: renamed from: t */
    private final ImageDecoder.Factory f42093t;

    /* JADX INFO: renamed from: u */
    private final ImageOutput f42094u;

    /* JADX INFO: renamed from: v */
    private final DecoderInputBuffer f42095v;

    /* JADX INFO: renamed from: w */
    private final LongArrayQueue f42096w;

    /* JADX INFO: renamed from: x */
    private boolean f42097x;

    /* JADX INFO: renamed from: y */
    private boolean f42098y;

    /* JADX INFO: renamed from: z */
    private int f42099z;

    /* JADX INFO: renamed from: M */
    private boolean m35380M(Format format) {
        int iMo35374a = this.f42093t.mo35374a(format);
        return iMo35374a == AbstractC2909r1.m35802c(4) || iMo35374a == AbstractC2909r1.m35802c(3);
    }

    /* JADX INFO: renamed from: N */
    private boolean m35381N(long j3, long j4) throws ExoPlaybackException {
        if (this.f42092E == null) {
            Assertions.m32648i(this.f42090C);
            ImageOutputBuffer imageOutputBufferDequeueOutputBuffer = this.f42090C.dequeueOutputBuffer();
            this.f42092E = imageOutputBufferDequeueOutputBuffer;
            if (imageOutputBufferDequeueOutputBuffer == null) {
                return false;
            }
        }
        if (this.f42088A == 0 && getState() != 2) {
            return false;
        }
        if (!((ImageOutputBuffer) Assertions.m32644e(this.f42092E)).m33355h()) {
            Assertions.m32648i(this.f42092E);
            if (!m35385R(j3, j4)) {
                return false;
            }
            this.f42088A = 3;
            return true;
        }
        this.f42096w.m32781f();
        if (this.f42099z == 3) {
            m35386S();
            Assertions.m32648i(this.f42089B);
            m35383P();
        } else {
            ((ImageOutputBuffer) Assertions.m32644e(this.f42092E)).mo33372m();
            this.f42092E = null;
            if (this.f42096w.m32780e()) {
                this.f42098y = true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    private boolean m35382O() {
        FormatHolder formatHolderM33456t = m33456t();
        ImageDecoder imageDecoder = this.f42090C;
        if (imageDecoder == null || this.f42099z == 3 || this.f42097x) {
            return false;
        }
        if (this.f42091D == null) {
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) imageDecoder.dequeueInputBuffer();
            this.f42091D = decoderInputBuffer;
            if (decoderInputBuffer == null) {
                return false;
            }
        }
        if (this.f42099z == 2) {
            Assertions.m32648i(this.f42091D);
            this.f42091D.m33359l(4);
            ((ImageDecoder) Assertions.m32644e(this.f42090C)).m35377b(this.f42091D);
            this.f42091D = null;
            this.f42099z = 3;
            return false;
        }
        int iM33441J = m33441J(formatHolderM33456t, this.f42091D, 0);
        if (iM33441J == -5) {
            this.f42089B = (Format) Assertions.m32644e(formatHolderM33456t.f40669b);
            this.f42099z = 2;
            return true;
        }
        if (iM33441J != -4) {
            if (iM33441J == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f42091D.m33369p();
        ((ImageDecoder) Assertions.m32644e(this.f42090C)).m35377b(this.f42091D);
        if (!this.f42091D.m33355h()) {
            this.f42091D = null;
            return true;
        }
        this.f42097x = true;
        this.f42091D = null;
        return false;
    }

    /* JADX INFO: renamed from: P */
    private void m35383P() throws ExoPlaybackException {
        if (!m35380M(this.f42089B)) {
            throw m33452p(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.f42089B, 4005);
        }
        ImageDecoder imageDecoder = this.f42090C;
        if (imageDecoder != null) {
            imageDecoder.release();
        }
        this.f42090C = this.f42093t.mo35375b();
    }

    /* JADX INFO: renamed from: Q */
    private void m35384Q(int i3) {
        this.f42088A = Math.min(this.f42088A, i3);
    }

    /* JADX INFO: renamed from: R */
    private boolean m35385R(long j3, long j4) {
        Bitmap bitmap = (Bitmap) Assertions.m32645f(this.f42092E.f42087g, "Non-EOS buffer came back from the decoder without bitmap.");
        long j5 = this.f42092E.f40333c;
        if (j3 < j5) {
            return false;
        }
        this.f42094u.m35379b(j5 - this.f42096w.m32779d(), bitmap);
        ((ImageOutputBuffer) Assertions.m32644e(this.f42092E)).mo33372m();
        this.f42092E = null;
        return true;
    }

    /* JADX INFO: renamed from: S */
    private void m35386S() {
        this.f42091D = null;
        ImageOutputBuffer imageOutputBuffer = this.f42092E;
        if (imageOutputBuffer != null) {
            imageOutputBuffer.mo33372m();
        }
        this.f42092E = null;
        this.f42099z = 0;
        ImageDecoder imageDecoder = this.f42090C;
        if (imageDecoder != null) {
            imageDecoder.release();
            this.f42090C = null;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: A */
    protected void mo33432A(boolean z2, boolean z3) {
        this.f42088A = z3 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) {
        m35384Q(1);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: C */
    protected void mo33434C() {
        this.f42096w.m32778b();
        m35386S();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: E */
    protected void mo33436E() {
        this.f42096w.m32778b();
        m35386S();
        m35384Q(1);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: H */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        super.mo33439H(formatArr, j3, j4, mediaPeriodId);
        this.f42096w.m32777a(j4);
        this.f42097x = false;
        this.f42098y = false;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo33987a(Format format) {
        return this.f42093t.mo35374a(format);
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return this.f42098y;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        int i3 = this.f42088A;
        return i3 == 3 || (i3 == 0 && this.f42092E != null);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        if (this.f42098y) {
            return;
        }
        Assertions.m32646g(!this.f42096w.m32780e());
        if (this.f42089B == null) {
            FormatHolder formatHolderM33456t = m33456t();
            this.f42095v.mo33350b();
            int iM33441J = m33441J(formatHolderM33456t, this.f42095v, 2);
            if (iM33441J != -5) {
                if (iM33441J == -4) {
                    Assertions.m32646g(this.f42095v.m33355h());
                    this.f42097x = true;
                    this.f42098y = true;
                    return;
                }
                return;
            }
            this.f42089B = (Format) Assertions.m32644e(formatHolderM33456t.f40669b);
            m35383P();
        }
        try {
            TraceUtil.m32914a("drainAndFeedDecoder");
            while (m35381N(j3, j4)) {
            }
            while (m35382O()) {
            }
            TraceUtil.m32916c();
        } catch (ImageDecoderException e3) {
            throw m33452p(e3, null, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f42096w.m32778b();
        this.f42089B = null;
        m35386S();
        this.f42094u.m35378a();
    }
}
