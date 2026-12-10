package com.google.android.exoplayer2;

import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public abstract class BaseRenderer implements Renderer, RendererCapabilities {

    /* JADX INFO: renamed from: b */
    private final Object f73325b;

    /* JADX INFO: renamed from: c */
    private final int f73326c;

    /* JADX INFO: renamed from: d */
    private final FormatHolder f73327d;

    /* JADX INFO: renamed from: f */
    private RendererConfiguration f73328f;

    /* JADX INFO: renamed from: g */
    private int f73329g;

    /* JADX INFO: renamed from: h */
    private PlayerId f73330h;

    /* JADX INFO: renamed from: i */
    private int f73331i;

    /* JADX INFO: renamed from: j */
    private SampleStream f73332j;

    /* JADX INFO: renamed from: k */
    private Format[] f73333k;

    /* JADX INFO: renamed from: l */
    private long f73334l;

    /* JADX INFO: renamed from: m */
    private long f73335m;

    /* JADX INFO: renamed from: n */
    private long f73336n;

    /* JADX INFO: renamed from: o */
    private boolean f73337o;

    /* JADX INFO: renamed from: p */
    private boolean f73338p;

    /* JADX INFO: renamed from: q */
    private RendererCapabilities.Listener f73339q;

    /* JADX INFO: renamed from: z */
    private void m67204z(long j3, boolean z2) {
        this.f73337o = false;
        this.f73335m = j3;
        this.f73336n = j3;
        mo67221r(j3, z2);
    }

    /* JADX INFO: renamed from: A */
    protected int m67205A(long j3) {
        return ((SampleStream) Assertions.m73586e(this.f73332j)).skipData(j3 - this.f73334l);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: c */
    public final long mo67206c() {
        return this.f73336n;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: d */
    public final void mo67207d() {
        synchronized (this.f73325b) {
            this.f73339q = null;
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void disable() {
        Assertions.m73588g(this.f73331i == 1);
        this.f73327d.m67642a();
        this.f73331i = 0;
        this.f73332j = null;
        this.f73333k = null;
        this.f73337o = false;
        mo67219p();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo67208e(float f3, float f4) {
        AbstractC10016q1.m70601b(this, f3, f4);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: f */
    public final void mo67209f(Format[] formatArr, SampleStream sampleStream, long j3, long j4) {
        Assertions.m73588g(!this.f73337o);
        this.f73332j = sampleStream;
        if (this.f73336n == Long.MIN_VALUE) {
            this.f73336n = j3;
        }
        this.f73333k = formatArr;
        this.f73334l = j4;
        mo67227x(formatArr, j3, j4);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: g */
    public final void mo67210g(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j3, boolean z2, boolean z3, long j4, long j5) {
        Assertions.m73588g(this.f73331i == 0);
        this.f73328f = rendererConfiguration;
        this.f73331i = 1;
        mo67220q(z2, z3);
        mo67209f(formatArr, sampleStream, j4, j5);
        m67204z(j3, z2);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public MediaClock getMediaClock() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
        return this.f73331i;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final SampleStream getStream() {
        return this.f73332j;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
        return this.f73326c;
    }

    /* JADX INFO: renamed from: h */
    protected final ExoPlaybackException m67211h(Throwable th, Format format, int i3) {
        return m67212i(th, format, false, i3);
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean hasReadStreamToEnd() {
        return this.f73336n == Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: i */
    protected final ExoPlaybackException m67212i(Throwable th, Format format, boolean z2, int i3) {
        int i4;
        if (format == null || this.f73338p) {
            i4 = 4;
        } else {
            this.f73338p = true;
            try {
                int iM70608g = AbstractC10020r1.m70608g(mo67966a(format));
                this.f73338p = false;
                i4 = iM70608g;
            } catch (ExoPlaybackException unused) {
                this.f73338p = false;
                i4 = 4;
            } catch (Throwable th2) {
                this.f73338p = false;
                throw th2;
            }
        }
        return ExoPlaybackException.m67265i(th, getName(), m67215l(), format, i4, z2, i3);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean isCurrentStreamFinal() {
        return this.f73337o;
    }

    /* JADX INFO: renamed from: j */
    protected final RendererConfiguration m67213j() {
        return (RendererConfiguration) Assertions.m73586e(this.f73328f);
    }

    /* JADX INFO: renamed from: k */
    protected final FormatHolder m67214k() {
        this.f73327d.m67642a();
        return this.f73327d;
    }

    /* JADX INFO: renamed from: l */
    protected final int m67215l() {
        return this.f73329g;
    }

    /* JADX INFO: renamed from: m */
    protected final PlayerId m67216m() {
        return (PlayerId) Assertions.m73586e(this.f73330h);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void maybeThrowStreamError() {
        ((SampleStream) Assertions.m73586e(this.f73332j)).maybeThrowError();
    }

    /* JADX INFO: renamed from: n */
    protected final Format[] m67217n() {
        return (Format[]) Assertions.m73586e(this.f73333k);
    }

    /* JADX INFO: renamed from: o */
    protected final boolean m67218o() {
        return hasReadStreamToEnd() ? this.f73337o : ((SampleStream) Assertions.m73586e(this.f73332j)).isReady();
    }

    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
    }

    /* JADX INFO: renamed from: q */
    protected void mo67220q(boolean z2, boolean z3) {
    }

    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void release() {
        Assertions.m73588g(this.f73331i == 0);
        mo67222s();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void reset() {
        Assertions.m73588g(this.f73331i == 0);
        this.f73327d.m67642a();
        mo67224u();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void resetPosition(long j3) {
        m67204z(j3, false);
    }

    /* JADX INFO: renamed from: s */
    protected void mo67222s() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setCurrentStreamFinal() {
        this.f73337o = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() {
        Assertions.m73588g(this.f73331i == 1);
        this.f73331i = 2;
        mo67225v();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() {
        Assertions.m73588g(this.f73331i == 2);
        this.f73331i = 1;
        mo67226w();
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }

    /* JADX INFO: renamed from: t */
    protected final void m67223t() {
        RendererCapabilities.Listener listener;
        synchronized (this.f73325b) {
            listener = this.f73339q;
        }
        if (listener != null) {
            listener.mo68036a(this);
        }
    }

    /* JADX INFO: renamed from: u */
    protected void mo67224u() {
    }

    /* JADX INFO: renamed from: v */
    protected void mo67225v() {
    }

    /* JADX INFO: renamed from: w */
    protected void mo67226w() {
    }

    /* JADX INFO: renamed from: x */
    protected void mo67227x(Format[] formatArr, long j3, long j4) {
    }

    /* JADX INFO: renamed from: y */
    protected final int m67228y(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
        int iMo70681a = ((SampleStream) Assertions.m73586e(this.f73332j)).mo70681a(formatHolder, decoderInputBuffer, i3);
        if (iMo70681a == -4) {
            if (decoderInputBuffer.m69048h()) {
                this.f73336n = Long.MIN_VALUE;
                return this.f73337o ? -4 : -3;
            }
            long j3 = decoderInputBuffer.f75034h + this.f73334l;
            decoderInputBuffer.f75034h = j3;
            this.f73336n = Math.max(this.f73336n, j3);
        } else if (iMo70681a == -5) {
            Format format = (Format) Assertions.m73586e(formatHolder.f73643b);
            if (format.f73601r != Long.MAX_VALUE) {
                formatHolder.f73643b = format.m67570b().m67638k0(format.f73601r + this.f73334l).m67608G();
            }
        }
        return iMo70681a;
    }
}
