package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.AbstractC9845j;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* JADX INFO: renamed from: j */
    private final HashMap f76915j = new HashMap();

    /* JADX INFO: renamed from: k */
    private Handler f76916k;

    /* JADX INFO: renamed from: l */
    private TransferListener f76917l;

    /* JADX INFO: loaded from: classes13.dex */
    private final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {

        /* JADX INFO: renamed from: b */
        private final Object f76918b;

        /* JADX INFO: renamed from: c */
        private MediaSourceEventListener.EventDispatcher f76919c;

        /* JADX INFO: renamed from: d */
        private DrmSessionEventListener.EventDispatcher f76920d;

        public ForwardingEventListener(Object obj) {
            this.f76919c = CompositeMediaSource.this.m70656a0(null);
            this.f76920d = CompositeMediaSource.this.m70654Y(null);
            this.f76918b = obj;
        }

        /* JADX INFO: renamed from: l */
        private boolean m70698l(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodIdMo70692l0;
            if (mediaPeriodId != null) {
                mediaPeriodIdMo70692l0 = CompositeMediaSource.this.mo70692l0(this.f76918b, mediaPeriodId);
                if (mediaPeriodIdMo70692l0 == null) {
                    return false;
                }
            } else {
                mediaPeriodIdMo70692l0 = null;
            }
            int iMo70694n0 = CompositeMediaSource.this.mo70694n0(this.f76918b, i3);
            MediaSourceEventListener.EventDispatcher eventDispatcher = this.f76919c;
            if (eventDispatcher.f77060a != iMo70694n0 || !Util.m74015c(eventDispatcher.f77061b, mediaPeriodIdMo70692l0)) {
                this.f76919c = CompositeMediaSource.this.m70655Z(iMo70694n0, mediaPeriodIdMo70692l0);
            }
            DrmSessionEventListener.EventDispatcher eventDispatcher2 = this.f76920d;
            if (eventDispatcher2.f75160a == iMo70694n0 && Util.m74015c(eventDispatcher2.f75161b, mediaPeriodIdMo70692l0)) {
                return true;
            }
            this.f76920d = CompositeMediaSource.this.m70653X(iMo70694n0, mediaPeriodIdMo70692l0);
            return true;
        }

        /* JADX INFO: renamed from: r */
        private MediaLoadData m70699r(MediaLoadData mediaLoadData) {
            long jMo70693m0 = CompositeMediaSource.this.mo70693m0(this.f76918b, mediaLoadData.f77048f);
            long jMo70693m1 = CompositeMediaSource.this.mo70693m0(this.f76918b, mediaLoadData.f77049g);
            return (jMo70693m0 == mediaLoadData.f77048f && jMo70693m1 == mediaLoadData.f77049g) ? mediaLoadData : new MediaLoadData(mediaLoadData.f77043a, mediaLoadData.f77044b, mediaLoadData.f77045c, mediaLoadData.f77046d, mediaLoadData.f77047e, jMo70693m0, jMo70693m1);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: A */
        public void mo67944A(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76920d.m69205k(i4);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: B */
        public void mo67945B(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76919c.m70838x(loadEventInfo, m70699r(mediaLoadData), iOException, z2);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: C */
        public void mo67946C(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76920d.m69204j();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: D */
        public void mo67947D(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76919c.m70829i(m70699r(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: G */
        public void mo67948G(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76919c.m70822A(loadEventInfo, m70699r(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: L */
        public void mo67949L(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76920d.m69203i();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo67950M(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC9845j.m69255a(this, i3, mediaPeriodId);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: Q */
        public void mo67951Q(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76920d.m69206l(exc);
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: V */
        public void mo67952V(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76919c.m70835u(loadEventInfo, m70699r(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: W */
        public void mo67953W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76920d.m69207m();
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: t */
        public void mo67954t(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76919c.m70832r(loadEventInfo, m70699r(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: x */
        public void mo67955x(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76919c.m70825D(m70699r(mediaLoadData));
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: z */
        public void mo67956z(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m70698l(i3, mediaPeriodId)) {
                this.f76920d.m69202h();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class MediaSourceAndListener<T> {

        /* JADX INFO: renamed from: a */
        public final MediaSource f76922a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaSourceCaller f76923b;

        /* JADX INFO: renamed from: c */
        public final ForwardingEventListener f76924c;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.f76922a = mediaSource;
            this.f76923b = mediaSourceCaller;
            this.f76924c = forwardingEventListener;
        }
    }

    protected CompositeMediaSource() {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: b0 */
    protected void mo70657b0() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f76915j.values()) {
            mediaSourceAndListener.f76922a.mo70650S(mediaSourceAndListener.f76923b);
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: c0 */
    protected void mo70658c0() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f76915j.values()) {
            mediaSourceAndListener.f76922a.mo70649O(mediaSourceAndListener.f76923b);
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        this.f76917l = transferListener;
        this.f76916k = Util.m74062w();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f76915j.values()) {
            mediaSourceAndListener.f76922a.mo70666u(mediaSourceAndListener.f76923b);
            mediaSourceAndListener.f76922a.mo70667v(mediaSourceAndListener.f76924c);
            mediaSourceAndListener.f76922a.mo70652U(mediaSourceAndListener.f76924c);
        }
        this.f76915j.clear();
    }

    /* JADX INFO: renamed from: j0 */
    protected final void m70690j0(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m73586e((MediaSourceAndListener) this.f76915j.get(obj));
        mediaSourceAndListener.f76922a.mo70650S(mediaSourceAndListener.f76923b);
    }

    /* JADX INFO: renamed from: k0 */
    protected final void m70691k0(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m73586e((MediaSourceAndListener) this.f76915j.get(obj));
        mediaSourceAndListener.f76922a.mo70649O(mediaSourceAndListener.f76923b);
    }

    /* JADX INFO: renamed from: l0 */
    protected MediaSource.MediaPeriodId mo70692l0(Object obj, MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    /* JADX INFO: renamed from: m0 */
    protected long mo70693m0(Object obj, long j3) {
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        Iterator it = this.f76915j.values().iterator();
        while (it.hasNext()) {
            ((MediaSourceAndListener) it.next()).f76922a.maybeThrowSourceInfoRefreshError();
        }
    }

    /* JADX INFO: renamed from: n0 */
    protected int mo70694n0(Object obj, int i3) {
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public abstract void m70689o0(Object obj, MediaSource mediaSource, Timeline timeline);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q0 */
    public final void m70696q0(final Object obj, MediaSource mediaSource) {
        Assertions.m73582a(!this.f76915j.containsKey(obj));
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: com.google.android.exoplayer2.source.a
            @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
            /* JADX INFO: renamed from: y */
            public final void mo67964y(MediaSource mediaSource2, Timeline timeline) {
                this.f77310b.m70689o0(obj, mediaSource2, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(obj);
        this.f76915j.put(obj, new MediaSourceAndListener(mediaSource, mediaSourceCaller, forwardingEventListener));
        mediaSource.mo70647J((Handler) Assertions.m73586e(this.f76916k), forwardingEventListener);
        mediaSource.mo70651T((Handler) Assertions.m73586e(this.f76916k), forwardingEventListener);
        mediaSource.mo70648K(mediaSourceCaller, this.f76917l, m70659d0());
        if (m70660e0()) {
            return;
        }
        mediaSource.mo70650S(mediaSourceCaller);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r0 */
    public final void m70697r0(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m73586e((MediaSourceAndListener) this.f76915j.remove(obj));
        mediaSourceAndListener.f76922a.mo70666u(mediaSourceAndListener.f76923b);
        mediaSourceAndListener.f76922a.mo70667v(mediaSourceAndListener.f76924c);
        mediaSourceAndListener.f76922a.mo70652U(mediaSourceAndListener.f76924c);
    }
}
