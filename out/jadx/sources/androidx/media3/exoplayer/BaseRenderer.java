package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public abstract class BaseRenderer implements Renderer, RendererCapabilities {

    /* JADX INFO: renamed from: c */
    private final int f40381c;

    /* JADX INFO: renamed from: f */
    private RendererConfiguration f40383f;

    /* JADX INFO: renamed from: g */
    private int f40384g;

    /* JADX INFO: renamed from: h */
    private PlayerId f40385h;

    /* JADX INFO: renamed from: i */
    private Clock f40386i;

    /* JADX INFO: renamed from: j */
    private int f40387j;

    /* JADX INFO: renamed from: k */
    private SampleStream f40388k;

    /* JADX INFO: renamed from: l */
    private Format[] f40389l;

    /* JADX INFO: renamed from: m */
    private long f40390m;

    /* JADX INFO: renamed from: n */
    private long f40391n;

    /* JADX INFO: renamed from: p */
    private boolean f40393p;

    /* JADX INFO: renamed from: q */
    private boolean f40394q;

    /* JADX INFO: renamed from: s */
    private RendererCapabilities.Listener f40396s;

    /* JADX INFO: renamed from: b */
    private final Object f40380b = new Object();

    /* JADX INFO: renamed from: d */
    private final FormatHolder f40382d = new FormatHolder();

    /* JADX INFO: renamed from: o */
    private long f40392o = Long.MIN_VALUE;

    /* JADX INFO: renamed from: r */
    private Timeline f40395r = Timeline.f39464b;

    public BaseRenderer(int i3) {
        this.f40381c = i3;
    }

    /* JADX INFO: renamed from: K */
    private void m33431K(long j3, boolean z2) {
        this.f40393p = false;
        this.f40391n = j3;
        this.f40392o = j3;
        mo33433B(j3, z2);
    }

    /* JADX INFO: renamed from: A */
    protected void mo33432A(boolean z2, boolean z3) {
    }

    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) {
    }

    /* JADX INFO: renamed from: C */
    protected void mo33434C() {
    }

    /* JADX INFO: renamed from: D */
    protected final void m33435D() {
        RendererCapabilities.Listener listener;
        synchronized (this.f40380b) {
            listener = this.f40396s;
        }
        if (listener != null) {
            listener.mo34028a(this);
        }
    }

    /* JADX INFO: renamed from: E */
    protected void mo33436E() {
    }

    /* JADX INFO: renamed from: F */
    protected void mo33437F() {
    }

    /* JADX INFO: renamed from: G */
    protected void mo33438G() {
    }

    /* JADX INFO: renamed from: H */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
    }

    /* JADX INFO: renamed from: I */
    protected void m33440I(Timeline timeline) {
    }

    /* JADX INFO: renamed from: J */
    protected final int m33441J(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
        int iMo35160a = ((SampleStream) Assertions.m32644e(this.f40388k)).mo35160a(formatHolder, decoderInputBuffer, i3);
        if (iMo35160a == -4) {
            if (decoderInputBuffer.m33355h()) {
                this.f40392o = Long.MIN_VALUE;
                return this.f40393p ? -4 : -3;
            }
            long j3 = decoderInputBuffer.f40327h + this.f40390m;
            decoderInputBuffer.f40327h = j3;
            this.f40392o = Math.max(this.f40392o, j3);
        } else if (iMo35160a == -5) {
            Format format = (Format) Assertions.m32644e(formatHolder.f40669b);
            if (format.f38951r != Long.MAX_VALUE) {
                formatHolder.f40669b = format.m31843b().m31913m0(format.f38951r + this.f40390m).m31882H();
            }
        }
        return iMo35160a;
    }

    /* JADX INFO: renamed from: L */
    protected int m33442L(long j3) {
        return ((SampleStream) Assertions.m32644e(this.f40388k)).skipData(j3 - this.f40390m);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: c */
    public final long mo33443c() {
        return this.f40392o;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: d */
    public final void mo33444d() {
        synchronized (this.f40380b) {
            this.f40396s = null;
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void disable() {
        Assertions.m32646g(this.f40387j == 1);
        this.f40382d.m33831a();
        this.f40387j = 0;
        this.f40388k = null;
        this.f40389l = null;
        this.f40393p = false;
        mo33462z();
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo33445e(float f3, float f4) {
        AbstractC2907q1.m35798c(this, f3, f4);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: f */
    public final void mo33446f(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j3, boolean z2, boolean z3, long j4, long j5, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m32646g(this.f40387j == 0);
        this.f40383f = rendererConfiguration;
        this.f40387j = 1;
        mo33432A(z2, z3);
        mo33447g(formatArr, sampleStream, j4, j5, mediaPeriodId);
        m33431K(j4, z2);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: g */
    public final void mo33447g(Format[] formatArr, SampleStream sampleStream, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m32646g(!this.f40393p);
        this.f40388k = sampleStream;
        if (this.f40392o == Long.MIN_VALUE) {
            this.f40392o = j3;
        }
        this.f40389l = formatArr;
        this.f40390m = j4;
        mo33439H(formatArr, j3, j4, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final RendererCapabilities getCapabilities() {
        return this;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public MediaClock getMediaClock() {
        return null;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final int getState() {
        return this.f40387j;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final SampleStream getStream() {
        return this.f40388k;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final int getTrackType() {
        return this.f40381c;
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean hasReadStreamToEnd() {
        return this.f40392o == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: i */
    public final void mo33448i(int i3, PlayerId playerId, Clock clock) {
        this.f40384g = i3;
        this.f40385h = playerId;
        this.f40386i = clock;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean isCurrentStreamFinal() {
        return this.f40393p;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo33449j() {
        AbstractC2907q1.m35796a(this);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: k */
    public final void mo33450k(Timeline timeline) {
        if (Util.m32981c(this.f40395r, timeline)) {
            return;
        }
        this.f40395r = timeline;
        m33440I(timeline);
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: l */
    public final void mo33451l(RendererCapabilities.Listener listener) {
        synchronized (this.f40380b) {
            this.f40396s = listener;
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void maybeThrowStreamError() {
        ((SampleStream) Assertions.m32644e(this.f40388k)).maybeThrowError();
    }

    /* JADX INFO: renamed from: p */
    protected final ExoPlaybackException m33452p(Throwable th, Format format, int i3) {
        return m33453q(th, format, false, i3);
    }

    /* JADX INFO: renamed from: q */
    protected final ExoPlaybackException m33453q(Throwable th, Format format, boolean z2, int i3) {
        int i4;
        if (format == null || this.f40394q) {
            i4 = 4;
        } else {
            this.f40394q = true;
            try {
                int iM35810k = AbstractC2909r1.m35810k(mo33987a(format));
                this.f40394q = false;
                i4 = iM35810k;
            } catch (ExoPlaybackException unused) {
                this.f40394q = false;
                i4 = 4;
            } catch (Throwable th2) {
                this.f40394q = false;
                throw th2;
            }
        }
        return ExoPlaybackException.m33502i(th, getName(), m33457u(), format, i4, z2, i3);
    }

    /* JADX INFO: renamed from: r */
    protected final Clock m33454r() {
        return (Clock) Assertions.m32644e(this.f40386i);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void release() {
        Assertions.m32646g(this.f40387j == 0);
        mo33434C();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void reset() {
        Assertions.m32646g(this.f40387j == 0);
        this.f40382d.m33831a();
        mo33436E();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void resetPosition(long j3) {
        m33431K(j3, false);
    }

    /* JADX INFO: renamed from: s */
    protected final RendererConfiguration m33455s() {
        return (RendererConfiguration) Assertions.m32644e(this.f40383f);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void setCurrentStreamFinal() {
        this.f40393p = true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void start() {
        Assertions.m32646g(this.f40387j == 1);
        this.f40387j = 2;
        mo33437F();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void stop() {
        Assertions.m32646g(this.f40387j == 2);
        this.f40387j = 1;
        mo33438G();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }

    /* JADX INFO: renamed from: t */
    protected final FormatHolder m33456t() {
        this.f40382d.m33831a();
        return this.f40382d;
    }

    /* JADX INFO: renamed from: u */
    protected final int m33457u() {
        return this.f40384g;
    }

    /* JADX INFO: renamed from: v */
    protected final long m33458v() {
        return this.f40391n;
    }

    /* JADX INFO: renamed from: w */
    protected final PlayerId m33459w() {
        return (PlayerId) Assertions.m32644e(this.f40385h);
    }

    /* JADX INFO: renamed from: x */
    protected final Format[] m33460x() {
        return (Format[]) Assertions.m32644e(this.f40389l);
    }

    /* JADX INFO: renamed from: y */
    protected final boolean m33461y() {
        return hasReadStreamToEnd() ? this.f40393p : ((SampleStream) Assertions.m32644e(this.f40388k)).isReady();
    }

    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
    }
}
