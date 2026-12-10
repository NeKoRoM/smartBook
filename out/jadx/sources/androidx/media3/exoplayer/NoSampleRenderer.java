package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class NoSampleRenderer implements Renderer, RendererCapabilities {

    /* JADX INFO: renamed from: b */
    private RendererConfiguration f40748b;

    /* JADX INFO: renamed from: c */
    private int f40749c;

    /* JADX INFO: renamed from: d */
    private int f40750d;

    /* JADX INFO: renamed from: f */
    private SampleStream f40751f;

    /* JADX INFO: renamed from: g */
    private boolean f40752g;

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo33987a(Format format) {
        return AbstractC2909r1.m35802c(0);
    }

    /* JADX INFO: renamed from: b */
    protected void m33988b() {
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: c */
    public long mo33443c() {
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo33444d() {
        AbstractC2909r1.m35800a(this);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void disable() {
        Assertions.m32646g(this.f40750d == 1);
        this.f40750d = 0;
        this.f40751f = null;
        this.f40752g = false;
        m33988b();
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo33445e(float f3, float f4) {
        AbstractC2907q1.m35798c(this, f3, f4);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: f */
    public final void mo33446f(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j3, boolean z2, boolean z3, long j4, long j5, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m32646g(this.f40750d == 0);
        this.f40748b = rendererConfiguration;
        this.f40750d = 1;
        m33989h(z2);
        mo33447g(formatArr, sampleStream, j4, j5, mediaPeriodId);
        m33990m(j3, z2);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: g */
    public final void mo33447g(Format[] formatArr, SampleStream sampleStream, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m32646g(!this.f40752g);
        this.f40751f = sampleStream;
        m33991n(j4);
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
        return this.f40750d;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final SampleStream getStream() {
        return this.f40751f;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final int getTrackType() {
        return -2;
    }

    /* JADX INFO: renamed from: h */
    protected void m33989h(boolean z2) {
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean hasReadStreamToEnd() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: i */
    public final void mo33448i(int i3, PlayerId playerId, Clock clock) {
        this.f40749c = i3;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean isCurrentStreamFinal() {
        return this.f40752g;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo33449j() {
        AbstractC2907q1.m35796a(this);
    }

    @Override // androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: k */
    public void mo33450k(Timeline timeline) {
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void mo33451l(RendererCapabilities.Listener listener) {
        AbstractC2909r1.m35801b(this, listener);
    }

    /* JADX INFO: renamed from: m */
    protected void m33990m(long j3, boolean z2) {
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void maybeThrowStreamError() {
    }

    /* JADX INFO: renamed from: n */
    protected void m33991n(long j3) {
    }

    /* JADX INFO: renamed from: o */
    protected void m33992o() {
    }

    /* JADX INFO: renamed from: p */
    protected void m33993p() {
    }

    /* JADX INFO: renamed from: q */
    protected void m33994q() {
    }

    @Override // androidx.media3.exoplayer.Renderer
    public /* synthetic */ void release() {
        AbstractC2907q1.m35797b(this);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void reset() {
        Assertions.m32646g(this.f40750d == 0);
        m33992o();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void resetPosition(long j3) {
        this.f40752g = false;
        m33990m(j3, false);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void setCurrentStreamFinal() {
        this.f40752g = true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void start() {
        Assertions.m32646g(this.f40750d == 1);
        this.f40750d = 2;
        m33993p();
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void stop() {
        Assertions.m32646g(this.f40750d == 2);
        this.f40750d = 1;
        m33994q();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }
}
