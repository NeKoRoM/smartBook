package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.AbstractC2785j;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MaskingMediaPeriod;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.upstream.Allocator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
final class MediaSourceList {

    /* JADX INFO: renamed from: a */
    private final PlayerId f40713a;

    /* JADX INFO: renamed from: e */
    private final MediaSourceListInfoRefreshListener f40717e;

    /* JADX INFO: renamed from: h */
    private final AnalyticsCollector f40720h;

    /* JADX INFO: renamed from: i */
    private final HandlerWrapper f40721i;

    /* JADX INFO: renamed from: k */
    private boolean f40723k;

    /* JADX INFO: renamed from: l */
    private TransferListener f40724l;

    /* JADX INFO: renamed from: j */
    private ShuffleOrder f40722j = new ShuffleOrder.DefaultShuffleOrder(0);

    /* JADX INFO: renamed from: c */
    private final IdentityHashMap f40715c = new IdentityHashMap();

    /* JADX INFO: renamed from: d */
    private final Map f40716d = new HashMap();

    /* JADX INFO: renamed from: b */
    private final List f40714b = new ArrayList();

    /* JADX INFO: renamed from: f */
    private final HashMap f40718f = new HashMap();

    /* JADX INFO: renamed from: g */
    private final Set f40719g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {

        /* JADX INFO: renamed from: b */
        private final MediaSourceHolder f40725b;

        public ForwardingEventListener(MediaSourceHolder mediaSourceHolder) {
            this.f40725b = mediaSourceHolder;
        }

        /* JADX INFO: renamed from: S */
        private Pair m33947S(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodId2 = null;
            if (mediaPeriodId != null) {
                MediaSource.MediaPeriodId mediaPeriodIdM33919n = MediaSourceList.m33919n(this.f40725b, mediaPeriodId);
                if (mediaPeriodIdM33919n == null) {
                    return null;
                }
                mediaPeriodId2 = mediaPeriodIdM33919n;
            }
            return Pair.create(Integer.valueOf(MediaSourceList.m33922s(this.f40725b, i3)), mediaPeriodId2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void m33948T(Pair pair, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f40720h.mo33966D(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U */
        public /* synthetic */ void m33949U(Pair pair) {
            MediaSourceList.this.f40720h.mo33976u(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: X */
        public /* synthetic */ void m33950X(Pair pair) {
            MediaSourceList.this.f40720h.mo33972Q(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void m33951Y(Pair pair) {
            MediaSourceList.this.f40720h.mo33975W(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void m33952Z(Pair pair, int i3) {
            MediaSourceList.this.f40720h.mo33970M(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void m33953a0(Pair pair, Exception exc) {
            MediaSourceList.this.f40720h.mo33973R(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b0 */
        public /* synthetic */ void m33954b0(Pair pair) {
            MediaSourceList.this.f40720h.mo33967F(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c0 */
        public /* synthetic */ void m33955c0(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f40720h.mo33965B(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void m33956d0(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f40720h.mo33974V(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e0 */
        public /* synthetic */ void m33957e0(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
            MediaSourceList.this.f40720h.mo33977z(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData, iOException, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f0 */
        public /* synthetic */ void m33958f0(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f40720h.mo33969K(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g0 */
        public /* synthetic */ void m33959g0(Pair pair, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f40720h.mo33968H(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) Assertions.m32644e((MediaSource.MediaPeriodId) pair.second), mediaLoadData);
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: B */
        public void mo33965B(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41679b.m33955c0(pairM33947S, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: D */
        public void mo33966D(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.k1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42108b.m33948T(pairM33947S, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: F */
        public void mo33967F(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.l1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42113b.m33954b0(pairM33947S);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: H */
        public void mo33968H(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41667b.m33959g0(pairM33947S, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: K */
        public void mo33969K(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.j1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42103b.m33958f0(pairM33947S, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: M */
        public void mo33970M(int i3, MediaSource.MediaPeriodId mediaPeriodId, final int i4) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.n1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42295b.m33952Z(pairM33947S, i4);
                    }
                });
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
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.p1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42454b.m33950X(pairM33947S);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: R */
        public void mo33973R(int i3, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.i1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42080b.m33953a0(pairM33947S, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: V */
        public void mo33974V(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.m1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42118b.m33956d0(pairM33947S, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: W */
        public void mo33975W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.f1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41672b.m33951Y(pairM33947S);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: u */
        public void mo33976u(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.g1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41675b.m33949U(pairM33947S);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: z */
        public void mo33977z(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z2) {
            final Pair pairM33947S = m33947S(i3, mediaPeriodId);
            if (pairM33947S != null) {
                MediaSourceList.this.f40721i.post(new Runnable() { // from class: androidx.media3.exoplayer.o1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42300b.m33957e0(pairM33947S, loadEventInfo, mediaLoadData, iOException, z2);
                    }
                });
            }
        }
    }

    private static final class MediaSourceAndListener {

        /* JADX INFO: renamed from: a */
        public final MediaSource f40727a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaSourceCaller f40728b;

        /* JADX INFO: renamed from: c */
        public final ForwardingEventListener f40729c;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.f40727a = mediaSource;
            this.f40728b = mediaSourceCaller;
            this.f40729c = forwardingEventListener;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class MediaSourceHolder implements MediaSourceInfoHolder {

        /* JADX INFO: renamed from: a */
        public final MaskingMediaSource f40730a;

        /* JADX INFO: renamed from: d */
        public int f40733d;

        /* JADX INFO: renamed from: e */
        public boolean f40734e;

        /* JADX INFO: renamed from: c */
        public final List f40732c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f40731b = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z2) {
            this.f40730a = new MaskingMediaSource(mediaSource, z2);
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: a */
        public Object mo33691a() {
            return this.f40731b;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: b */
        public Timeline mo33692b() {
            return this.f40730a.m35997G0();
        }

        /* JADX INFO: renamed from: c */
        public void m33978c(int i3) {
            this.f40733d = i3;
            this.f40734e = false;
            this.f40732c.clear();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface MediaSourceListInfoRefreshListener {
        /* JADX INFO: renamed from: b */
        void mo33806b();
    }

    public MediaSourceList(MediaSourceListInfoRefreshListener mediaSourceListInfoRefreshListener, AnalyticsCollector analyticsCollector, HandlerWrapper handlerWrapper, PlayerId playerId) {
        this.f40713a = playerId;
        this.f40717e = mediaSourceListInfoRefreshListener;
        this.f40720h = analyticsCollector;
        this.f40721i = handlerWrapper;
    }

    /* JADX INFO: renamed from: C */
    private void m33908C(int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f40714b.remove(i5);
            this.f40716d.remove(mediaSourceHolder.f40731b);
            m33914g(i5, -mediaSourceHolder.f40730a.m35997G0().mo32290t());
            mediaSourceHolder.f40734e = true;
            if (this.f40723k) {
                m33924v(mediaSourceHolder);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33914g(int i3, int i4) {
        while (i3 < this.f40714b.size()) {
            ((MediaSourceHolder) this.f40714b.get(i3)).f40733d += i4;
            i3++;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m33915j(MediaSourceHolder mediaSourceHolder) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) this.f40718f.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f40727a.mo35859X(mediaSourceAndListener.f40728b);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m33916k() {
        Iterator it = this.f40719g.iterator();
        while (it.hasNext()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
            if (mediaSourceHolder.f40732c.isEmpty()) {
                m33915j(mediaSourceHolder);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m33917l(MediaSourceHolder mediaSourceHolder) {
        this.f40719g.add(mediaSourceHolder);
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) this.f40718f.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f40727a.mo35858T(mediaSourceAndListener.f40728b);
        }
    }

    /* JADX INFO: renamed from: m */
    private static Object m33918m(Object obj) {
        return AbstractConcatenatedTimeline.m33399z(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static MediaSource.MediaPeriodId m33919n(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i3 = 0; i3 < mediaSourceHolder.f40732c.size(); i3++) {
            if (((MediaSource.MediaPeriodId) mediaSourceHolder.f40732c.get(i3)).f42657d == mediaPeriodId.f42657d) {
                return mediaPeriodId.m36006a(m33921p(mediaSourceHolder, mediaPeriodId.f42654a));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private static Object m33920o(Object obj) {
        return AbstractConcatenatedTimeline.m33395A(obj);
    }

    /* JADX INFO: renamed from: p */
    private static Object m33921p(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m33396C(mediaSourceHolder.f40731b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static int m33922s(MediaSourceHolder mediaSourceHolder, int i3) {
        return i3 + mediaSourceHolder.f40733d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m33923u(MediaSource mediaSource, Timeline timeline) {
        this.f40717e.mo33806b();
    }

    /* JADX INFO: renamed from: v */
    private void m33924v(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f40734e && mediaSourceHolder.f40732c.isEmpty()) {
            MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m32644e((MediaSourceAndListener) this.f40718f.remove(mediaSourceHolder));
            mediaSourceAndListener.f40727a.mo35854E(mediaSourceAndListener.f40728b);
            mediaSourceAndListener.f40727a.mo35855I(mediaSourceAndListener.f40729c);
            mediaSourceAndListener.f40727a.mo35856O(mediaSourceAndListener.f40729c);
            this.f40719g.remove(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m33925y(MediaSourceHolder mediaSourceHolder) {
        MaskingMediaSource maskingMediaSource = mediaSourceHolder.f40730a;
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: androidx.media3.exoplayer.d1
            @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
            /* JADX INFO: renamed from: P */
            public final void mo33985P(MediaSource mediaSource, Timeline timeline) {
                this.f41526b.m33923u(mediaSource, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(mediaSourceHolder);
        this.f40718f.put(mediaSourceHolder, new MediaSourceAndListener(maskingMediaSource, mediaSourceCaller, forwardingEventListener));
        maskingMediaSource.mo35871t(Util.m33036x(), forwardingEventListener);
        maskingMediaSource.mo35872y(Util.m33036x(), forwardingEventListener);
        maskingMediaSource.mo35857S(mediaSourceCaller, this.f40724l, this.f40713a);
    }

    /* JADX INFO: renamed from: A */
    public void m33926A(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m32644e((MediaSourceHolder) this.f40715c.remove(mediaPeriod));
        mediaSourceHolder.f40730a.mo35145A(mediaPeriod);
        mediaSourceHolder.f40732c.remove(((MaskingMediaPeriod) mediaPeriod).f42620b);
        if (!this.f40715c.isEmpty()) {
            m33916k();
        }
        m33924v(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: B */
    public Timeline m33927B(int i3, int i4, ShuffleOrder shuffleOrder) {
        Assertions.m32640a(i3 >= 0 && i3 <= i4 && i4 <= m33935r());
        this.f40722j = shuffleOrder;
        m33908C(i3, i4);
        return m33933i();
    }

    /* JADX INFO: renamed from: D */
    public Timeline m33928D(List list, ShuffleOrder shuffleOrder) {
        m33908C(0, this.f40714b.size());
        return m33931f(this.f40714b.size(), list, shuffleOrder);
    }

    /* JADX INFO: renamed from: E */
    public Timeline m33929E(ShuffleOrder shuffleOrder) {
        int iM33935r = m33935r();
        if (shuffleOrder.getLength() != iM33935r) {
            shuffleOrder = shuffleOrder.cloneAndClear().cloneAndInsert(0, iM33935r);
        }
        this.f40722j = shuffleOrder;
        return m33933i();
    }

    /* JADX INFO: renamed from: F */
    public Timeline m33930F(int i3, int i4, List list) {
        Assertions.m32640a(i3 >= 0 && i3 <= i4 && i4 <= m33935r());
        Assertions.m32640a(list.size() == i4 - i3);
        for (int i5 = i3; i5 < i4; i5++) {
            ((MediaSourceHolder) this.f40714b.get(i5)).f40730a.mo35148U((MediaItem) list.get(i5 - i3));
        }
        return m33933i();
    }

    /* JADX INFO: renamed from: f */
    public Timeline m33931f(int i3, List list, ShuffleOrder shuffleOrder) {
        if (!list.isEmpty()) {
            this.f40722j = shuffleOrder;
            for (int i4 = i3; i4 < list.size() + i3; i4++) {
                MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) list.get(i4 - i3);
                if (i4 > 0) {
                    MediaSourceHolder mediaSourceHolder2 = (MediaSourceHolder) this.f40714b.get(i4 - 1);
                    mediaSourceHolder.m33978c(mediaSourceHolder2.f40733d + mediaSourceHolder2.f40730a.m35997G0().mo32290t());
                } else {
                    mediaSourceHolder.m33978c(0);
                }
                m33914g(i4, mediaSourceHolder.f40730a.m35997G0().mo32290t());
                this.f40714b.add(i4, mediaSourceHolder);
                this.f40716d.put(mediaSourceHolder.f40731b, mediaSourceHolder);
                if (this.f40723k) {
                    m33925y(mediaSourceHolder);
                    if (this.f40715c.isEmpty()) {
                        this.f40719g.add(mediaSourceHolder);
                    } else {
                        m33915j(mediaSourceHolder);
                    }
                }
            }
        }
        return m33933i();
    }

    /* JADX INFO: renamed from: h */
    public MediaPeriod m33932h(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        Object objM33920o = m33920o(mediaPeriodId.f42654a);
        MediaSource.MediaPeriodId mediaPeriodIdM36006a = mediaPeriodId.m36006a(m33918m(mediaPeriodId.f42654a));
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m32644e((MediaSourceHolder) this.f40716d.get(objM33920o));
        m33917l(mediaSourceHolder);
        mediaSourceHolder.f40732c.add(mediaPeriodIdM36006a);
        MaskingMediaPeriod maskingMediaPeriodMo35147L = mediaSourceHolder.f40730a.mo35147L(mediaPeriodIdM36006a, allocator, j3);
        this.f40715c.put(maskingMediaPeriodMo35147L, mediaSourceHolder);
        m33916k();
        return maskingMediaPeriodMo35147L;
    }

    /* JADX INFO: renamed from: i */
    public Timeline m33933i() {
        if (this.f40714b.isEmpty()) {
            return Timeline.f39464b;
        }
        int iMo32290t = 0;
        for (int i3 = 0; i3 < this.f40714b.size(); i3++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f40714b.get(i3);
            mediaSourceHolder.f40733d = iMo32290t;
            iMo32290t += mediaSourceHolder.f40730a.m35997G0().mo32290t();
        }
        return new PlaylistTimeline(this.f40714b, this.f40722j);
    }

    /* JADX INFO: renamed from: q */
    public ShuffleOrder m33934q() {
        return this.f40722j;
    }

    /* JADX INFO: renamed from: r */
    public int m33935r() {
        return this.f40714b.size();
    }

    /* JADX INFO: renamed from: t */
    public boolean m33936t() {
        return this.f40723k;
    }

    /* JADX INFO: renamed from: w */
    public Timeline m33937w(int i3, int i4, int i5, ShuffleOrder shuffleOrder) {
        Assertions.m32640a(i3 >= 0 && i3 <= i4 && i4 <= m33935r() && i5 >= 0);
        this.f40722j = shuffleOrder;
        if (i3 == i4 || i3 == i5) {
            return m33933i();
        }
        int iMin = Math.min(i3, i5);
        int iMax = Math.max(((i4 - i3) + i5) - 1, i4 - 1);
        int iMo32290t = ((MediaSourceHolder) this.f40714b.get(iMin)).f40733d;
        Util.m32934F0(this.f40714b, i3, i4, i5);
        while (iMin <= iMax) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f40714b.get(iMin);
            mediaSourceHolder.f40733d = iMo32290t;
            iMo32290t += mediaSourceHolder.f40730a.m35997G0().mo32290t();
            iMin++;
        }
        return m33933i();
    }

    /* JADX INFO: renamed from: x */
    public void m33938x(TransferListener transferListener) {
        Assertions.m32646g(!this.f40723k);
        this.f40724l = transferListener;
        for (int i3 = 0; i3 < this.f40714b.size(); i3++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f40714b.get(i3);
            m33925y(mediaSourceHolder);
            this.f40719g.add(mediaSourceHolder);
        }
        this.f40723k = true;
    }

    /* JADX INFO: renamed from: z */
    public void m33939z() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f40718f.values()) {
            try {
                mediaSourceAndListener.f40727a.mo35854E(mediaSourceAndListener.f40728b);
            } catch (RuntimeException e3) {
                Log.m32762d("MediaSourceList", "Failed to release child source.", e3);
            }
            mediaSourceAndListener.f40727a.mo35855I(mediaSourceAndListener.f40729c);
            mediaSourceAndListener.f40727a.mo35856O(mediaSourceAndListener.f40729c);
        }
        this.f40718f.clear();
        this.f40719g.clear();
        this.f40723k = false;
    }
}
