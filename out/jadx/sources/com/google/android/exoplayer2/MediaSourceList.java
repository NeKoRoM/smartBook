package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.AbstractC9845j;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaPeriod;
import com.google.android.exoplayer2.source.MaskingMediaSource;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class MediaSourceList {

    /* JADX INFO: renamed from: a */
    private final PlayerId f73939a;

    /* JADX INFO: renamed from: b */
    private final List f73940b;

    /* JADX INFO: renamed from: c */
    private final IdentityHashMap f73941c;

    /* JADX INFO: renamed from: d */
    private final Map f73942d;

    /* JADX INFO: renamed from: e */
    private final MediaSourceListInfoRefreshListener f73943e;

    /* JADX INFO: renamed from: f */
    private final HashMap f73944f;

    /* JADX INFO: renamed from: g */
    private final Set f73945g;

    /* JADX INFO: renamed from: h */
    private final AnalyticsCollector f73946h;

    /* JADX INFO: renamed from: i */
    private final HandlerWrapper f73947i;

    /* JADX INFO: renamed from: j */
    private ShuffleOrder f73948j;

    /* JADX INFO: renamed from: k */
    private boolean f73949k;

    /* JADX INFO: renamed from: l */
    private TransferListener f73950l;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {

        /* JADX INFO: renamed from: b */
        private final MediaSourceHolder f73951b;

        public ForwardingEventListener(MediaSourceHolder mediaSourceHolder) {
            this.f73951b = mediaSourceHolder;
        }

        /* JADX INFO: renamed from: N */
        private Pair m67925N(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodId2 = null;
            if (mediaPeriodId != null) {
                MediaSource.MediaPeriodId mediaPeriodIdM67899n = MediaSourceList.m67899n(this.f73951b, mediaPeriodId);
                if (mediaPeriodIdM67899n == null) {
                    return null;
                }
                mediaPeriodId2 = mediaPeriodIdM67899n;
            }
            return Pair.create(Integer.valueOf(MediaSourceList.m67902s(this.f73951b, i3)), mediaPeriodId2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: O */
        public /* synthetic */ void m67926O(Pair pair, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f73946h.mo67947D(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: P */
        public /* synthetic */ void m67927P(Pair pair) {
            MediaSourceList.this.f73946h.mo67956z(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: S */
        public /* synthetic */ void m67928S(Pair pair) {
            MediaSourceList.this.f73946h.mo67949L(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void m67929T(Pair pair) {
            MediaSourceList.this.f73946h.mo67946C(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U */
        public /* synthetic */ void m67930U(Pair pair, int i3) {
            MediaSourceList.this.f73946h.mo67944A(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: X */
        public /* synthetic */ void m67931X(Pair pair, Exception exc) {
            MediaSourceList.this.f73946h.mo67951Q(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void m67932Y(Pair pair) {
            MediaSourceList.this.f73946h.mo67953W(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void m67933Z(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f73946h.mo67954t(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void m67934a0(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f73946h.mo67952V(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b0 */
        public /* synthetic */ void m67935b0(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
            MediaSourceList.this.f73946h.mo67945B(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData, iOException, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c0 */
        public /* synthetic */ void m67936c0(Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f73946h.mo67948G(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void m67937d0(Pair pair, MediaLoadData mediaLoadData) {
            MediaSourceList.this.f73946h.mo67955x(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) Assertions.m73586e((MediaSource.MediaPeriodId) pair.second), mediaLoadData);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: A */
        public void mo67944A(int i3, MediaSource.MediaPeriodId mediaPeriodId, final int i4) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f75218b.m67930U(pairM67925N, i4);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: B */
        public void mo67945B(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z2) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.g1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f76335b.m67935b0(pairM67925N, loadEventInfo, mediaLoadData, iOException, z2);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: C */
        public void mo67946C(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.i1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f76354b.m67929T(pairM67925N);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: D */
        public void mo67947D(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.a1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74300b.m67926O(pairM67925N, mediaLoadData);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: G */
        public void mo67948G(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.d1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74997b.m67936c0(pairM67925N, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: L */
        public void mo67949L(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80996b.m67928S(pairM67925N);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo67950M(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC9845j.m69255a(this, i3, mediaPeriodId);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: Q */
        public void mo67951Q(int i3, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.c1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74981b.m67931X(pairM67925N, exc);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: V */
        public void mo67952V(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f80988b.m67934a0(pairM67925N, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: W */
        public void mo67953W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.b1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f74976b.m67932Y(pairM67925N);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: t */
        public void mo67954t(int i3, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.f1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f76326b.m67933Z(pairM67925N, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        /* JADX INFO: renamed from: x */
        public void mo67955x(int i3, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f76346b.m67937d0(pairM67925N, mediaLoadData);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: z */
        public void mo67956z(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM67925N = m67925N(i3, mediaPeriodId);
            if (pairM67925N != null) {
                MediaSourceList.this.f73947i.post(new Runnable() { // from class: com.google.android.exoplayer2.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81002b.m67927P(pairM67925N);
                    }
                });
            }
        }
    }

    private static final class MediaSourceAndListener {

        /* JADX INFO: renamed from: a */
        public final MediaSource f73953a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaSourceCaller f73954b;

        /* JADX INFO: renamed from: c */
        public final ForwardingEventListener f73955c;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.f73953a = mediaSource;
            this.f73954b = mediaSourceCaller;
            this.f73955c = forwardingEventListener;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class MediaSourceHolder implements MediaSourceInfoHolder {

        /* JADX INFO: renamed from: a */
        public final MaskingMediaSource f73956a;

        /* JADX INFO: renamed from: b */
        public final Object f73957b;

        /* JADX INFO: renamed from: c */
        public final List f73958c;

        /* JADX INFO: renamed from: d */
        public int f73959d;

        /* JADX INFO: renamed from: e */
        public boolean f73960e;

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* JADX INFO: renamed from: a */
        public Object mo67432a() {
            return this.f73957b;
        }

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* JADX INFO: renamed from: b */
        public Timeline mo67433b() {
            return this.f73956a.m70800F0();
        }

        /* JADX INFO: renamed from: c */
        public void m67957c(int i3) {
            this.f73959d = i3;
            this.f73960e = false;
            this.f73958c.clear();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface MediaSourceListInfoRefreshListener {
        /* JADX INFO: renamed from: b */
        void mo67539b();
    }

    /* JADX INFO: renamed from: C */
    private void m67888C(int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f73940b.remove(i5);
            this.f73942d.remove(mediaSourceHolder.f73957b);
            m67894g(i5, -mediaSourceHolder.f73956a.m70800F0().mo68033t());
            mediaSourceHolder.f73960e = true;
            if (this.f73949k) {
                m67904v(mediaSourceHolder);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m67894g(int i3, int i4) {
        while (i3 < this.f73940b.size()) {
            ((MediaSourceHolder) this.f73940b.get(i3)).f73959d += i4;
            i3++;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m67895j(MediaSourceHolder mediaSourceHolder) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) this.f73944f.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f73953a.mo70650S(mediaSourceAndListener.f73954b);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m67896k() {
        Iterator it = this.f73945g.iterator();
        while (it.hasNext()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
            if (mediaSourceHolder.f73958c.isEmpty()) {
                m67895j(mediaSourceHolder);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m67897l(MediaSourceHolder mediaSourceHolder) {
        this.f73945g.add(mediaSourceHolder);
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) this.f73944f.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f73953a.mo70649O(mediaSourceAndListener.f73954b);
        }
    }

    /* JADX INFO: renamed from: m */
    private static Object m67898m(Object obj) {
        return AbstractConcatenatedTimeline.m67150z(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static MediaSource.MediaPeriodId m67899n(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i3 = 0; i3 < mediaSourceHolder.f73958c.size(); i3++) {
            if (((MediaSource.MediaPeriodId) mediaSourceHolder.f73958c.get(i3)).f77058d == mediaPeriodId.f77058d) {
                return mediaPeriodId.m70808d(m67901p(mediaSourceHolder, mediaPeriodId.f77055a));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private static Object m67900o(Object obj) {
        return AbstractConcatenatedTimeline.m67146A(obj);
    }

    /* JADX INFO: renamed from: p */
    private static Object m67901p(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m67147C(mediaSourceHolder.f73957b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static int m67902s(MediaSourceHolder mediaSourceHolder, int i3) {
        return i3 + mediaSourceHolder.f73959d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m67903u(MediaSource mediaSource, Timeline timeline) {
        this.f73943e.mo67539b();
    }

    /* JADX INFO: renamed from: v */
    private void m67904v(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f73960e && mediaSourceHolder.f73958c.isEmpty()) {
            MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m73586e((MediaSourceAndListener) this.f73944f.remove(mediaSourceHolder));
            mediaSourceAndListener.f73953a.mo70666u(mediaSourceAndListener.f73954b);
            mediaSourceAndListener.f73953a.mo70667v(mediaSourceAndListener.f73955c);
            mediaSourceAndListener.f73953a.mo70652U(mediaSourceAndListener.f73955c);
            this.f73945g.remove(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m67905y(MediaSourceHolder mediaSourceHolder) {
        MaskingMediaSource maskingMediaSource = mediaSourceHolder.f73956a;
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: com.google.android.exoplayer2.w0
            @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
            /* JADX INFO: renamed from: y */
            public final void mo67964y(MediaSource mediaSource, Timeline timeline) {
                this.f80984b.m67903u(mediaSource, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(mediaSourceHolder);
        this.f73944f.put(mediaSourceHolder, new MediaSourceAndListener(maskingMediaSource, mediaSourceCaller, forwardingEventListener));
        maskingMediaSource.mo70647J(Util.m74066y(), forwardingEventListener);
        maskingMediaSource.mo70651T(Util.m74066y(), forwardingEventListener);
        maskingMediaSource.mo70648K(mediaSourceCaller, this.f73950l, this.f73939a);
    }

    /* JADX INFO: renamed from: A */
    public void m67906A(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m73586e((MediaSourceHolder) this.f73941c.remove(mediaPeriod));
        mediaSourceHolder.f73956a.mo70685N(mediaPeriod);
        mediaSourceHolder.f73958c.remove(((MaskingMediaPeriod) mediaPeriod).f77022b);
        if (!this.f73941c.isEmpty()) {
            m67896k();
        }
        m67904v(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: B */
    public Timeline m67907B(int i3, int i4, ShuffleOrder shuffleOrder) {
        Assertions.m73582a(i3 >= 0 && i3 <= i4 && i4 <= m67914r());
        this.f73948j = shuffleOrder;
        m67888C(i3, i4);
        return m67912i();
    }

    /* JADX INFO: renamed from: D */
    public Timeline m67908D(List list, ShuffleOrder shuffleOrder) {
        m67888C(0, this.f73940b.size());
        return m67910f(this.f73940b.size(), list, shuffleOrder);
    }

    /* JADX INFO: renamed from: E */
    public Timeline m67909E(ShuffleOrder shuffleOrder) {
        int iM67914r = m67914r();
        if (shuffleOrder.getLength() != iM67914r) {
            shuffleOrder = shuffleOrder.cloneAndClear().cloneAndInsert(0, iM67914r);
        }
        this.f73948j = shuffleOrder;
        return m67912i();
    }

    /* JADX INFO: renamed from: f */
    public Timeline m67910f(int i3, List list, ShuffleOrder shuffleOrder) {
        if (!list.isEmpty()) {
            this.f73948j = shuffleOrder;
            for (int i4 = i3; i4 < list.size() + i3; i4++) {
                MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) list.get(i4 - i3);
                if (i4 > 0) {
                    MediaSourceHolder mediaSourceHolder2 = (MediaSourceHolder) this.f73940b.get(i4 - 1);
                    mediaSourceHolder.m67957c(mediaSourceHolder2.f73959d + mediaSourceHolder2.f73956a.m70800F0().mo68033t());
                } else {
                    mediaSourceHolder.m67957c(0);
                }
                m67894g(i4, mediaSourceHolder.f73956a.m70800F0().mo68033t());
                this.f73940b.add(i4, mediaSourceHolder);
                this.f73942d.put(mediaSourceHolder.f73957b, mediaSourceHolder);
                if (this.f73949k) {
                    m67905y(mediaSourceHolder);
                    if (this.f73941c.isEmpty()) {
                        this.f73945g.add(mediaSourceHolder);
                    } else {
                        m67895j(mediaSourceHolder);
                    }
                }
            }
        }
        return m67912i();
    }

    /* JADX INFO: renamed from: h */
    public MediaPeriod m67911h(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        Object objM67900o = m67900o(mediaPeriodId.f77055a);
        MediaSource.MediaPeriodId mediaPeriodIdM70808d = mediaPeriodId.m70808d(m67898m(mediaPeriodId.f77055a));
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m73586e((MediaSourceHolder) this.f73942d.get(objM67900o));
        m67897l(mediaSourceHolder);
        mediaSourceHolder.f73958c.add(mediaPeriodIdM70808d);
        MaskingMediaPeriod maskingMediaPeriodMo70684E = mediaSourceHolder.f73956a.mo70684E(mediaPeriodIdM70808d, allocator, j3);
        this.f73941c.put(maskingMediaPeriodMo70684E, mediaSourceHolder);
        m67896k();
        return maskingMediaPeriodMo70684E;
    }

    /* JADX INFO: renamed from: i */
    public Timeline m67912i() {
        if (this.f73940b.isEmpty()) {
            return Timeline.f74221b;
        }
        int iMo68033t = 0;
        for (int i3 = 0; i3 < this.f73940b.size(); i3++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f73940b.get(i3);
            mediaSourceHolder.f73959d = iMo68033t;
            iMo68033t += mediaSourceHolder.f73956a.m70800F0().mo68033t();
        }
        return new PlaylistTimeline(this.f73940b, this.f73948j);
    }

    /* JADX INFO: renamed from: q */
    public ShuffleOrder m67913q() {
        return this.f73948j;
    }

    /* JADX INFO: renamed from: r */
    public int m67914r() {
        return this.f73940b.size();
    }

    /* JADX INFO: renamed from: t */
    public boolean m67915t() {
        return this.f73949k;
    }

    /* JADX INFO: renamed from: w */
    public Timeline m67916w(int i3, int i4, int i5, ShuffleOrder shuffleOrder) {
        Assertions.m73582a(i3 >= 0 && i3 <= i4 && i4 <= m67914r() && i5 >= 0);
        this.f73948j = shuffleOrder;
        if (i3 == i4 || i3 == i5) {
            return m67912i();
        }
        int iMin = Math.min(i3, i5);
        int iMax = Math.max(((i4 - i3) + i5) - 1, i4 - 1);
        int iMo68033t = ((MediaSourceHolder) this.f73940b.get(iMin)).f73959d;
        Util.m73958A0(this.f73940b, i3, i4, i5);
        while (iMin <= iMax) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f73940b.get(iMin);
            mediaSourceHolder.f73959d = iMo68033t;
            iMo68033t += mediaSourceHolder.f73956a.m70800F0().mo68033t();
            iMin++;
        }
        return m67912i();
    }

    /* JADX INFO: renamed from: x */
    public void m67917x(TransferListener transferListener) {
        Assertions.m73588g(!this.f73949k);
        this.f73950l = transferListener;
        for (int i3 = 0; i3 < this.f73940b.size(); i3++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f73940b.get(i3);
            m67905y(mediaSourceHolder);
            this.f73945g.add(mediaSourceHolder);
        }
        this.f73949k = true;
    }

    /* JADX INFO: renamed from: z */
    public void m67918z() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f73944f.values()) {
            try {
                mediaSourceAndListener.f73953a.mo70666u(mediaSourceAndListener.f73954b);
            } catch (RuntimeException e3) {
                Log.m73737d("MediaSourceList", "Failed to release child source.", e3);
            }
            mediaSourceAndListener.f73953a.mo70667v(mediaSourceAndListener.f73955c);
            mediaSourceAndListener.f73953a.mo70652U(mediaSourceAndListener.f73955c);
        }
        this.f73944f.clear();
        this.f73945g.clear();
        this.f73949k = false;
    }
}
