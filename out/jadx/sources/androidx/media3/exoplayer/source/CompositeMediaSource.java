package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.AbstractC2785j;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* JADX INFO: renamed from: j */
    private final HashMap f42512j = new HashMap();

    /* JADX INFO: renamed from: k */
    private Handler f42513k;

    /* JADX INFO: renamed from: l */
    private TransferListener f42514l;

    /* JADX INFO: loaded from: classes2.dex */
    private final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {

        /* JADX INFO: renamed from: b */
        private final Object f42515b;

        /* JADX INFO: renamed from: c */
        private MediaSourceEventListener.EventDispatcher f42516c;

        /* JADX INFO: renamed from: d */
        private DrmSessionEventListener.EventDispatcher f42517d;

        public ForwardingEventListener(Object obj) {
            this.f42516c = CompositeMediaSource.this.m35863b0(null);
            this.f42517d = CompositeMediaSource.this.m35861Z(null);
            this.f42515b = obj;
        }

        /* JADX INFO: renamed from: l */
        private boolean m35897l(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodIdMo35891m0;
            if (mediaPeriodId != null) {
                mediaPeriodIdMo35891m0 = CompositeMediaSource.this.mo35891m0(this.f42515b, mediaPeriodId);
                if (mediaPeriodIdMo35891m0 == null) {
                    return false;
                }
            } else {
                mediaPeriodIdMo35891m0 = null;
            }
            int iMo35893o0 = CompositeMediaSource.this.mo35893o0(this.f42515b, i3);
            MediaSourceEventListener.EventDispatcher eventDispatcher = this.f42516c;
            if (eventDispatcher.f42659a != iMo35893o0 || !Util.m32981c(eventDispatcher.f42660b, mediaPeriodIdMo35891m0)) {
                this.f42516c = CompositeMediaSource.this.m35862a0(iMo35893o0, mediaPeriodIdMo35891m0);
            }
            DrmSessionEventListener.EventDispatcher eventDispatcher2 = this.f42517d;
            if (eventDispatcher2.f41608a == iMo35893o0 && Util.m32981c(eventDispatcher2.f41609b, mediaPeriodIdMo35891m0)) {
                return true;
            }
            this.f42517d = CompositeMediaSource.this.m35860Y(iMo35893o0, mediaPeriodIdMo35891m0);
            return true;
        }

        /* JADX INFO: renamed from: r */
        private MediaLoadData m35898r(MediaLoadData mediaLoadData, MediaSource.MediaPeriodId mediaPeriodId) {
            long jMo35892n0 = CompositeMediaSource.this.mo35892n0(this.f42515b, mediaLoadData.f42646f, mediaPeriodId);
            long jMo35892n1 = CompositeMediaSource.this.mo35892n0(this.f42515b, mediaLoadData.f42647g, mediaPeriodId);
            return (jMo35892n0 == mediaLoadData.f42646f && jMo35892n1 == mediaLoadData.f42647g) ? mediaLoadData : new MediaLoadData(mediaLoadData.f42641a, mediaLoadData.f42642b, mediaLoadData.f42643c, mediaLoadData.f42644d, mediaLoadData.f42645e, jMo35892n0, jMo35892n1);
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: B */
        public void mo33965B(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42516c.m36031r(loadEventInfo, m35898r(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: D */
        public void mo33966D(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42516c.m36028i(m35898r(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: F */
        public void mo33967F(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42517d.m34985m();
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: H */
        public void mo33968H(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42516c.m36024D(m35898r(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: K */
        public void mo33969K(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42516c.m36021A(loadEventInfo, m35898r(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: M */
        public void mo33970M(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42517d.m34983k(i4);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: N */
        public /* synthetic */ void mo33971N(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC2785j.m35035a(this, i3, mediaPeriodId);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: Q */
        public void mo33972Q(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42517d.m34981i();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: R */
        public void mo33973R(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42517d.m34984l(exc);
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: V */
        public void mo33974V(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42516c.m36034u(loadEventInfo, m35898r(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: W */
        public void mo33975W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42517d.m34982j();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: u */
        public void mo33976u(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42517d.m34980h();
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: z */
        public void mo33977z(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
            if (m35897l(i3, mediaPeriodId)) {
                this.f42516c.m36037x(loadEventInfo, m35898r(mediaLoadData, mediaPeriodId), iOException, z2);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class MediaSourceAndListener<T> {

        /* JADX INFO: renamed from: a */
        public final MediaSource f42519a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaSourceCaller f42520b;

        /* JADX INFO: renamed from: c */
        public final ForwardingEventListener f42521c;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.f42519a = mediaSource;
            this.f42520b = mediaSourceCaller;
            this.f42521c = forwardingEventListener;
        }
    }

    protected CompositeMediaSource() {
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: c0 */
    protected void mo35864c0() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f42512j.values()) {
            mediaSourceAndListener.f42519a.mo35859X(mediaSourceAndListener.f42520b);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: d0 */
    protected void mo35865d0() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f42512j.values()) {
            mediaSourceAndListener.f42519a.mo35858T(mediaSourceAndListener.f42520b);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        this.f42514l = transferListener;
        this.f42513k = Util.m33032v();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f42512j.values()) {
            mediaSourceAndListener.f42519a.mo35854E(mediaSourceAndListener.f42520b);
            mediaSourceAndListener.f42519a.mo35855I(mediaSourceAndListener.f42521c);
            mediaSourceAndListener.f42519a.mo35856O(mediaSourceAndListener.f42521c);
        }
        this.f42512j.clear();
    }

    /* JADX INFO: renamed from: k0 */
    protected final void m35889k0(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m32644e((MediaSourceAndListener) this.f42512j.get(obj));
        mediaSourceAndListener.f42519a.mo35859X(mediaSourceAndListener.f42520b);
    }

    /* JADX INFO: renamed from: l0 */
    protected final void m35890l0(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m32644e((MediaSourceAndListener) this.f42512j.get(obj));
        mediaSourceAndListener.f42519a.mo35858T(mediaSourceAndListener.f42520b);
    }

    /* JADX INFO: renamed from: m0 */
    protected MediaSource.MediaPeriodId mo35891m0(Object obj, MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        Iterator it = this.f42512j.values().iterator();
        while (it.hasNext()) {
            ((MediaSourceAndListener) it.next()).f42519a.maybeThrowSourceInfoRefreshError();
        }
    }

    /* JADX INFO: renamed from: n0 */
    protected long mo35892n0(Object obj, long j3, MediaSource.MediaPeriodId mediaPeriodId) {
        return j3;
    }

    /* JADX INFO: renamed from: o0 */
    protected int mo35893o0(Object obj, int i3) {
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public abstract void m35888p0(Object obj, MediaSource mediaSource, Timeline timeline);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r0 */
    public final void m35895r0(final Object obj, MediaSource mediaSource) {
        Assertions.m32640a(!this.f42512j.containsKey(obj));
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: androidx.media3.exoplayer.source.a
            @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
            /* JADX INFO: renamed from: P */
            public final void mo33985P(MediaSource mediaSource2, Timeline timeline) {
                this.f42903b.m35888p0(obj, mediaSource2, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(obj);
        this.f42512j.put(obj, new MediaSourceAndListener(mediaSource, mediaSourceCaller, forwardingEventListener));
        mediaSource.mo35871t((Handler) Assertions.m32644e(this.f42513k), forwardingEventListener);
        mediaSource.mo35872y((Handler) Assertions.m32644e(this.f42513k), forwardingEventListener);
        mediaSource.mo35857S(mediaSourceCaller, this.f42514l, m35866e0());
        if (m35867f0()) {
            return;
        }
        mediaSource.mo35859X(mediaSourceCaller);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s0 */
    public final void m35896s0(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m32644e((MediaSourceAndListener) this.f42512j.remove(obj));
        mediaSourceAndListener.f42519a.mo35854E(mediaSourceAndListener.f42520b);
        mediaSourceAndListener.f42519a.mo35855I(mediaSourceAndListener.f42521c);
        mediaSourceAndListener.f42519a.mo35856O(mediaSourceAndListener.f42521c);
    }
}
