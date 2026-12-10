package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public abstract class NoSampleRenderer implements Renderer, RendererCapabilities {

    /* JADX INFO: renamed from: b */
    private RendererConfiguration f73974b;

    /* JADX INFO: renamed from: c */
    private int f73975c;

    /* JADX INFO: renamed from: d */
    private SampleStream f73976d;

    /* JADX INFO: renamed from: f */
    private boolean f73977f;

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo67966a(Format format) {
        return AbstractC10020r1.m70603b(0);
    }

    /* JADX INFO: renamed from: b */
    protected void m67967b() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: c */
    public long mo67206c() {
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo67207d() {
        AbstractC10020r1.m70602a(this);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void disable() {
        Assertions.m73588g(this.f73975c == 1);
        this.f73975c = 0;
        this.f73976d = null;
        this.f73977f = false;
        m67967b();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo67208e(float f3, float f4) {
        AbstractC10016q1.m70601b(this, f3, f4);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: f */
    public final void mo67209f(Format[] formatArr, SampleStream sampleStream, long j3, long j4) {
        Assertions.m73588g(!this.f73977f);
        this.f73976d = sampleStream;
        m67970j(j4);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: g */
    public final void mo67210g(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j3, boolean z2, boolean z3, long j4, long j5) {
        Assertions.m73588g(this.f73975c == 0);
        this.f73974b = rendererConfiguration;
        this.f73975c = 1;
        m67968h(z2);
        mo67209f(formatArr, sampleStream, j4, j5);
        m67969i(j3, z2);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public MediaClock getMediaClock() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
        return this.f73975c;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final SampleStream getStream() {
        return this.f73976d;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
        return -2;
    }

    /* JADX INFO: renamed from: h */
    protected void m67968h(boolean z2) {
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean hasReadStreamToEnd() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    protected void m67969i(long j3, boolean z2) {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean isCurrentStreamFinal() {
        return this.f73977f;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    protected void m67970j(long j3) {
    }

    /* JADX INFO: renamed from: k */
    protected void m67971k() {
    }

    /* JADX INFO: renamed from: l */
    protected void m67972l() {
    }

    /* JADX INFO: renamed from: m */
    protected void m67973m() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void maybeThrowStreamError() {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public /* synthetic */ void release() {
        AbstractC10016q1.m70600a(this);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void reset() {
        Assertions.m73588g(this.f73975c == 0);
        m67971k();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void resetPosition(long j3) {
        this.f73977f = false;
        m67969i(j3, false);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setCurrentStreamFinal() {
        this.f73977f = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() {
        Assertions.m73588g(this.f73975c == 1);
        this.f73975c = 2;
        m67972l();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() {
        Assertions.m73588g(this.f73975c == 2);
        this.f73975c = 1;
        m67973m();
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }
}
