package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public abstract class BaseMediaSource implements MediaSource {

    /* JADX INFO: renamed from: b */
    private final ArrayList f42476b = new ArrayList(1);

    /* JADX INFO: renamed from: c */
    private final HashSet f42477c = new HashSet(1);

    /* JADX INFO: renamed from: d */
    private final MediaSourceEventListener.EventDispatcher f42478d = new MediaSourceEventListener.EventDispatcher();

    /* JADX INFO: renamed from: f */
    private final DrmSessionEventListener.EventDispatcher f42479f = new DrmSessionEventListener.EventDispatcher();

    /* JADX INFO: renamed from: g */
    private Looper f42480g;

    /* JADX INFO: renamed from: h */
    private Timeline f42481h;

    /* JADX INFO: renamed from: i */
    private PlayerId f42482i;

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: E */
    public final void mo35854E(MediaSource.MediaSourceCaller mediaSourceCaller) {
        this.f42476b.remove(mediaSourceCaller);
        if (!this.f42476b.isEmpty()) {
            mo35859X(mediaSourceCaller);
            return;
        }
        this.f42480g = null;
        this.f42481h = null;
        this.f42482i = null;
        this.f42477c.clear();
        mo35150i0();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: I */
    public final void mo35855I(MediaSourceEventListener mediaSourceEventListener) {
        this.f42478d.m36022B(mediaSourceEventListener);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: O */
    public final void mo35856O(DrmSessionEventListener drmSessionEventListener) {
        this.f42479f.m34986t(drmSessionEventListener);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: S */
    public final void mo35857S(MediaSource.MediaSourceCaller mediaSourceCaller, TransferListener transferListener, PlayerId playerId) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f42480g;
        Assertions.m32640a(looper == null || looper == looperMyLooper);
        this.f42482i = playerId;
        Timeline timeline = this.f42481h;
        this.f42476b.add(mediaSourceCaller);
        if (this.f42480g == null) {
            this.f42480g = looperMyLooper;
            this.f42477c.add(mediaSourceCaller);
            mo35149g0(transferListener);
        } else if (timeline != null) {
            mo35858T(mediaSourceCaller);
            mediaSourceCaller.mo33985P(this, timeline);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: T */
    public final void mo35858T(MediaSource.MediaSourceCaller mediaSourceCaller) {
        Assertions.m32644e(this.f42480g);
        boolean zIsEmpty = this.f42477c.isEmpty();
        this.f42477c.add(mediaSourceCaller);
        if (zIsEmpty) {
            mo35865d0();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public /* synthetic */ void mo35148U(MediaItem mediaItem) {
        AbstractC2973n.m36415c(this, mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: X */
    public final void mo35859X(MediaSource.MediaSourceCaller mediaSourceCaller) {
        boolean zIsEmpty = this.f42477c.isEmpty();
        this.f42477c.remove(mediaSourceCaller);
        if (zIsEmpty || !this.f42477c.isEmpty()) {
            return;
        }
        mo35864c0();
    }

    /* JADX INFO: renamed from: Y */
    protected final DrmSessionEventListener.EventDispatcher m35860Y(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f42479f.m34987u(i3, mediaPeriodId);
    }

    /* JADX INFO: renamed from: Z */
    protected final DrmSessionEventListener.EventDispatcher m35861Z(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f42479f.m34987u(0, mediaPeriodId);
    }

    /* JADX INFO: renamed from: a0 */
    protected final MediaSourceEventListener.EventDispatcher m35862a0(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f42478d.m36025E(i3, mediaPeriodId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b0 */
    public final MediaSourceEventListener.EventDispatcher m35863b0(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f42478d.m36025E(0, mediaPeriodId);
    }

    /* JADX INFO: renamed from: c0 */
    protected void mo35864c0() {
    }

    /* JADX INFO: renamed from: d0 */
    protected void mo35865d0() {
    }

    /* JADX INFO: renamed from: e0 */
    protected final PlayerId m35866e0() {
        return (PlayerId) Assertions.m32648i(this.f42482i);
    }

    /* JADX INFO: renamed from: f0 */
    protected final boolean m35867f0() {
        return !this.f42477c.isEmpty();
    }

    /* JADX INFO: renamed from: g0 */
    protected abstract void mo35149g0(TransferListener transferListener);

    /* JADX INFO: renamed from: h0 */
    protected final void m35868h0(Timeline timeline) {
        this.f42481h = timeline;
        Iterator it = this.f42476b.iterator();
        while (it.hasNext()) {
            ((MediaSource.MediaSourceCaller) it.next()).mo33985P(this, timeline);
        }
    }

    /* JADX INFO: renamed from: i0 */
    protected abstract void mo35150i0();

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: l */
    public /* synthetic */ Timeline mo35869l() {
        return AbstractC2973n.m36413a(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: s */
    public /* synthetic */ boolean mo35870s() {
        return AbstractC2973n.m36414b(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: t */
    public final void mo35871t(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        Assertions.m32644e(handler);
        Assertions.m32644e(mediaSourceEventListener);
        this.f42478d.m36026g(handler, mediaSourceEventListener);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: y */
    public final void mo35872y(Handler handler, DrmSessionEventListener drmSessionEventListener) {
        Assertions.m32644e(handler);
        Assertions.m32644e(drmSessionEventListener);
        this.f42479f.m34979g(handler, drmSessionEventListener);
    }
}
