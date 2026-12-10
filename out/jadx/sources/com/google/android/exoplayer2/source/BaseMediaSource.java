package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public abstract class BaseMediaSource implements MediaSource {

    /* JADX INFO: renamed from: b */
    private final ArrayList f76879b = new ArrayList(1);

    /* JADX INFO: renamed from: c */
    private final HashSet f76880c = new HashSet(1);

    /* JADX INFO: renamed from: d */
    private final MediaSourceEventListener.EventDispatcher f76881d = new MediaSourceEventListener.EventDispatcher();

    /* JADX INFO: renamed from: f */
    private final DrmSessionEventListener.EventDispatcher f76882f = new DrmSessionEventListener.EventDispatcher();

    /* JADX INFO: renamed from: g */
    private Looper f76883g;

    /* JADX INFO: renamed from: h */
    private Timeline f76884h;

    /* JADX INFO: renamed from: i */
    private PlayerId f76885i;

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: J */
    public final void mo70647J(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        Assertions.m73586e(handler);
        Assertions.m73586e(mediaSourceEventListener);
        this.f76881d.m70827g(handler, mediaSourceEventListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: K */
    public final void mo70648K(MediaSource.MediaSourceCaller mediaSourceCaller, TransferListener transferListener, PlayerId playerId) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f76883g;
        Assertions.m73582a(looper == null || looper == looperMyLooper);
        this.f76885i = playerId;
        Timeline timeline = this.f76884h;
        this.f76879b.add(mediaSourceCaller);
        if (this.f76883g == null) {
            this.f76883g = looperMyLooper;
            this.f76880c.add(mediaSourceCaller);
            mo70661f0(transferListener);
        } else if (timeline != null) {
            mo70649O(mediaSourceCaller);
            mediaSourceCaller.mo67964y(this, timeline);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: O */
    public final void mo70649O(MediaSource.MediaSourceCaller mediaSourceCaller) {
        Assertions.m73586e(this.f76883g);
        boolean zIsEmpty = this.f76880c.isEmpty();
        this.f76880c.add(mediaSourceCaller);
        if (zIsEmpty) {
            mo70658c0();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: S */
    public final void mo70650S(MediaSource.MediaSourceCaller mediaSourceCaller) {
        boolean zIsEmpty = this.f76880c.isEmpty();
        this.f76880c.remove(mediaSourceCaller);
        if (zIsEmpty || !this.f76880c.isEmpty()) {
            return;
        }
        mo70657b0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: T */
    public final void mo70651T(Handler handler, DrmSessionEventListener drmSessionEventListener) {
        Assertions.m73586e(handler);
        Assertions.m73586e(drmSessionEventListener);
        this.f76882f.m69201g(handler, drmSessionEventListener);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: U */
    public final void mo70652U(DrmSessionEventListener drmSessionEventListener) {
        this.f76882f.m69208t(drmSessionEventListener);
    }

    /* JADX INFO: renamed from: X */
    protected final DrmSessionEventListener.EventDispatcher m70653X(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f76882f.m69209u(i3, mediaPeriodId);
    }

    /* JADX INFO: renamed from: Y */
    protected final DrmSessionEventListener.EventDispatcher m70654Y(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f76882f.m69209u(0, mediaPeriodId);
    }

    /* JADX INFO: renamed from: Z */
    protected final MediaSourceEventListener.EventDispatcher m70655Z(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f76881d.m70826E(i3, mediaPeriodId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a0 */
    public final MediaSourceEventListener.EventDispatcher m70656a0(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f76881d.m70826E(0, mediaPeriodId);
    }

    /* JADX INFO: renamed from: b0 */
    protected void mo70657b0() {
    }

    /* JADX INFO: renamed from: c0 */
    protected void mo70658c0() {
    }

    /* JADX INFO: renamed from: d0 */
    protected final PlayerId m70659d0() {
        return (PlayerId) Assertions.m73590i(this.f76885i);
    }

    /* JADX INFO: renamed from: e0 */
    protected final boolean m70660e0() {
        return !this.f76880c.isEmpty();
    }

    /* JADX INFO: renamed from: f0 */
    protected abstract void mo70661f0(TransferListener transferListener);

    /* JADX INFO: renamed from: g0 */
    protected final void m70662g0(Timeline timeline) {
        this.f76884h = timeline;
        Iterator it = this.f76879b.iterator();
        while (it.hasNext()) {
            ((MediaSource.MediaSourceCaller) it.next()).mo67964y(this, timeline);
        }
    }

    /* JADX INFO: renamed from: h0 */
    protected abstract void mo70663h0();

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: l */
    public /* synthetic */ Timeline mo70664l() {
        return AbstractC10083k.m71772a(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: s */
    public /* synthetic */ boolean mo70665s() {
        return AbstractC10083k.m71773b(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: u */
    public final void mo70666u(MediaSource.MediaSourceCaller mediaSourceCaller) {
        this.f76879b.remove(mediaSourceCaller);
        if (!this.f76879b.isEmpty()) {
            mo70650S(mediaSourceCaller);
            return;
        }
        this.f76883g = null;
        this.f76884h = null;
        this.f76885i = null;
        this.f76880c.clear();
        mo70663h0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: v */
    public final void mo70667v(MediaSourceEventListener mediaSourceEventListener) {
        this.f76881d.m70823B(mediaSourceEventListener);
    }
}
