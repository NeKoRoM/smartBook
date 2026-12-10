package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.AbstractConcatenatedTimeline;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class ConcatenatingMediaSource extends CompositeMediaSource<MediaSourceHolder> {

    /* JADX INFO: renamed from: y */
    private static final MediaItem f76926y = new MediaItem.Builder().m67664j(Uri.EMPTY).m67655a();

    /* JADX INFO: renamed from: m */
    private final List f76927m;

    /* JADX INFO: renamed from: n */
    private final Set f76928n;

    /* JADX INFO: renamed from: o */
    private Handler f76929o;

    /* JADX INFO: renamed from: p */
    private final List f76930p;

    /* JADX INFO: renamed from: q */
    private final IdentityHashMap f76931q;

    /* JADX INFO: renamed from: r */
    private final Map f76932r;

    /* JADX INFO: renamed from: s */
    private final Set f76933s;

    /* JADX INFO: renamed from: t */
    private final boolean f76934t;

    /* JADX INFO: renamed from: u */
    private final boolean f76935u;

    /* JADX INFO: renamed from: v */
    private boolean f76936v;

    /* JADX INFO: renamed from: w */
    private Set f76937w;

    /* JADX INFO: renamed from: x */
    private ShuffleOrder f76938x;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {

        /* JADX INFO: renamed from: k */
        private final int f76939k;

        /* JADX INFO: renamed from: l */
        private final int f76940l;

        /* JADX INFO: renamed from: m */
        private final int[] f76941m;

        /* JADX INFO: renamed from: n */
        private final int[] f76942n;

        /* JADX INFO: renamed from: o */
        private final Timeline[] f76943o;

        /* JADX INFO: renamed from: p */
        private final Object[] f76944p;

        /* JADX INFO: renamed from: q */
        private final HashMap f76945q;

        public ConcatenatedTimeline(Collection collection, ShuffleOrder shuffleOrder, boolean z2) {
            super(z2, shuffleOrder);
            int size = collection.size();
            this.f76941m = new int[size];
            this.f76942n = new int[size];
            this.f76943o = new Timeline[size];
            this.f76944p = new Object[size];
            this.f76945q = new HashMap();
            Iterator it = collection.iterator();
            int iMo68033t = 0;
            int iMo68032m = 0;
            int i3 = 0;
            while (it.hasNext()) {
                MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
                this.f76943o[i3] = mediaSourceHolder.f76948a.m70800F0();
                this.f76942n[i3] = iMo68033t;
                this.f76941m[i3] = iMo68032m;
                iMo68033t += this.f76943o[i3].mo68033t();
                iMo68032m += this.f76943o[i3].mo68032m();
                Object[] objArr = this.f76944p;
                Object obj = mediaSourceHolder.f76949b;
                objArr[i3] = obj;
                this.f76945q.put(obj, Integer.valueOf(i3));
                i3++;
            }
            this.f76939k = iMo68033t;
            this.f76940l = iMo68032m;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: B */
        protected Object mo67151B(int i3) {
            return this.f76944p[i3];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: D */
        protected int mo67152D(int i3) {
            return this.f76941m[i3];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: E */
        protected int mo67153E(int i3) {
            return this.f76942n[i3];
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: H */
        protected Timeline mo67154H(int i3) {
            return this.f76943o[i3];
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return this.f76940l;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return this.f76939k;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: w */
        protected int mo67164w(Object obj) {
            Integer num = (Integer) this.f76945q.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: x */
        protected int mo67165x(int i3) {
            return Util.m74030h(this.f76941m, i3 + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: y */
        protected int mo67166y(int i3) {
            return Util.m74030h(this.f76942n, i3 + 1, false, false);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class FakeMediaSource extends BaseMediaSource {
        private FakeMediaSource() {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        /* JADX INFO: renamed from: E */
        public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        /* JADX INFO: renamed from: N */
        public void mo70685N(MediaPeriod mediaPeriod) {
        }

        @Override // com.google.android.exoplayer2.source.BaseMediaSource
        /* JADX INFO: renamed from: f0 */
        protected void mo70661f0(TransferListener transferListener) {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        public MediaItem getMediaItem() {
            return ConcatenatingMediaSource.f76926y;
        }

        @Override // com.google.android.exoplayer2.source.BaseMediaSource
        /* JADX INFO: renamed from: h0 */
        protected void mo70663h0() {
        }

        @Override // com.google.android.exoplayer2.source.MediaSource
        public void maybeThrowSourceInfoRefreshError() {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class HandlerAndRunnable {

        /* JADX INFO: renamed from: a */
        private final Handler f76946a;

        /* JADX INFO: renamed from: b */
        private final Runnable f76947b;

        /* JADX INFO: renamed from: a */
        public void m70724a() {
            this.f76946a.post(this.f76947b);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class MediaSourceHolder {

        /* JADX INFO: renamed from: a */
        public final MaskingMediaSource f76948a;

        /* JADX INFO: renamed from: d */
        public int f76951d;

        /* JADX INFO: renamed from: e */
        public int f76952e;

        /* JADX INFO: renamed from: f */
        public boolean f76953f;

        /* JADX INFO: renamed from: c */
        public final List f76950c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f76949b = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z2) {
            this.f76948a = new MaskingMediaSource(mediaSource, z2);
        }

        /* JADX INFO: renamed from: a */
        public void m70725a(int i3, int i4) {
            this.f76951d = i3;
            this.f76952e = i4;
            this.f76953f = false;
            this.f76950c.clear();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class MessageData<T> {

        /* JADX INFO: renamed from: a */
        public final int f76954a;

        /* JADX INFO: renamed from: b */
        public final Object f76955b;

        /* JADX INFO: renamed from: c */
        public final HandlerAndRunnable f76956c;
    }

    /* JADX INFO: renamed from: A0 */
    private static Object m70701A0(Object obj) {
        return AbstractConcatenatedTimeline.m67150z(obj);
    }

    /* JADX INFO: renamed from: C0 */
    private static Object m70702C0(Object obj) {
        return AbstractConcatenatedTimeline.m67146A(obj);
    }

    /* JADX INFO: renamed from: D0 */
    private static Object m70703D0(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m67147C(mediaSourceHolder.f76949b, obj);
    }

    /* JADX INFO: renamed from: E0 */
    private Handler m70704E0() {
        return (Handler) Assertions.m73586e(this.f76929o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public boolean m70705G0(Message message) {
        int i3 = message.what;
        if (i3 == 0) {
            MessageData messageData = (MessageData) Util.m74036j(message.obj);
            this.f76938x = this.f76938x.cloneAndInsert(messageData.f76954a, ((Collection) messageData.f76955b).size());
            m70716v0(messageData.f76954a, (Collection) messageData.f76955b);
            m70710M0(messageData.f76956c);
        } else if (i3 == 1) {
            MessageData messageData2 = (MessageData) Util.m74036j(message.obj);
            int i4 = messageData2.f76954a;
            int iIntValue = ((Integer) messageData2.f76955b).intValue();
            if (i4 == 0 && iIntValue == this.f76938x.getLength()) {
                this.f76938x = this.f76938x.cloneAndClear();
            } else {
                this.f76938x = this.f76938x.mo70997a(i4, iIntValue);
            }
            for (int i5 = iIntValue - 1; i5 >= i4; i5--) {
                m70708K0(i5);
            }
            m70710M0(messageData2.f76956c);
        } else if (i3 == 2) {
            MessageData messageData3 = (MessageData) Util.m74036j(message.obj);
            ShuffleOrder shuffleOrder = this.f76938x;
            int i6 = messageData3.f76954a;
            ShuffleOrder shuffleOrderMo70997a = shuffleOrder.mo70997a(i6, i6 + 1);
            this.f76938x = shuffleOrderMo70997a;
            this.f76938x = shuffleOrderMo70997a.cloneAndInsert(((Integer) messageData3.f76955b).intValue(), 1);
            m70707I0(messageData3.f76954a, ((Integer) messageData3.f76955b).intValue());
            m70710M0(messageData3.f76956c);
        } else if (i3 == 3) {
            MessageData messageData4 = (MessageData) Util.m74036j(message.obj);
            this.f76938x = (ShuffleOrder) messageData4.f76955b;
            m70710M0(messageData4.f76956c);
        } else if (i3 == 4) {
            m70712O0();
        } else {
            if (i3 != 5) {
                throw new IllegalStateException();
            }
            m70719y0((Set) Util.m74036j(message.obj));
        }
        return true;
    }

    /* JADX INFO: renamed from: H0 */
    private void m70706H0(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f76953f && mediaSourceHolder.f76950c.isEmpty()) {
            this.f76933s.remove(mediaSourceHolder);
            m70697r0(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m70707I0(int i3, int i4) {
        int iMin = Math.min(i3, i4);
        int iMax = Math.max(i3, i4);
        int iMo68033t = ((MediaSourceHolder) this.f76930p.get(iMin)).f76952e;
        List list = this.f76930p;
        list.add(i4, (MediaSourceHolder) list.remove(i3));
        while (iMin <= iMax) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f76930p.get(iMin);
            mediaSourceHolder.f76951d = iMin;
            mediaSourceHolder.f76952e = iMo68033t;
            iMo68033t += mediaSourceHolder.f76948a.m70800F0().mo68033t();
            iMin++;
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m70708K0(int i3) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f76930p.remove(i3);
        this.f76932r.remove(mediaSourceHolder.f76949b);
        m70717w0(i3, -1, -mediaSourceHolder.f76948a.m70800F0().mo68033t());
        mediaSourceHolder.f76953f = true;
        m70706H0(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: L0 */
    private void m70709L0() {
        m70710M0(null);
    }

    /* JADX INFO: renamed from: M0 */
    private void m70710M0(HandlerAndRunnable handlerAndRunnable) {
        if (!this.f76936v) {
            m70704E0().obtainMessage(4).sendToTarget();
            this.f76936v = true;
        }
        if (handlerAndRunnable != null) {
            this.f76937w.add(handlerAndRunnable);
        }
    }

    /* JADX INFO: renamed from: N0 */
    private void m70711N0(MediaSourceHolder mediaSourceHolder, Timeline timeline) {
        if (mediaSourceHolder.f76951d + 1 < this.f76930p.size()) {
            int iMo68033t = timeline.mo68033t() - (((MediaSourceHolder) this.f76930p.get(mediaSourceHolder.f76951d + 1)).f76952e - mediaSourceHolder.f76952e);
            if (iMo68033t != 0) {
                m70717w0(mediaSourceHolder.f76951d + 1, 0, iMo68033t);
            }
        }
        m70709L0();
    }

    /* JADX INFO: renamed from: O0 */
    private void m70712O0() {
        this.f76936v = false;
        Set set = this.f76937w;
        this.f76937w = new HashSet();
        m70662g0(new ConcatenatedTimeline(this.f76930p, this.f76938x, this.f76934t));
        m70704E0().obtainMessage(5, set).sendToTarget();
    }

    /* JADX INFO: renamed from: u0 */
    private void m70715u0(int i3, MediaSourceHolder mediaSourceHolder) {
        if (i3 > 0) {
            MediaSourceHolder mediaSourceHolder2 = (MediaSourceHolder) this.f76930p.get(i3 - 1);
            mediaSourceHolder.m70725a(i3, mediaSourceHolder2.f76952e + mediaSourceHolder2.f76948a.m70800F0().mo68033t());
        } else {
            mediaSourceHolder.m70725a(i3, 0);
        }
        m70717w0(i3, 1, mediaSourceHolder.f76948a.m70800F0().mo68033t());
        this.f76930p.add(i3, mediaSourceHolder);
        this.f76932r.put(mediaSourceHolder.f76949b, mediaSourceHolder);
        m70696q0(mediaSourceHolder, mediaSourceHolder.f76948a);
        if (m70660e0() && this.f76931q.isEmpty()) {
            this.f76933s.add(mediaSourceHolder);
        } else {
            m70690j0(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m70716v0(int i3, Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m70715u0(i3, (MediaSourceHolder) it.next());
            i3++;
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m70717w0(int i3, int i4, int i5) {
        while (i3 < this.f76930p.size()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f76930p.get(i3);
            mediaSourceHolder.f76951d += i4;
            mediaSourceHolder.f76952e += i5;
            i3++;
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m70718x0() {
        Iterator it = this.f76933s.iterator();
        while (it.hasNext()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
            if (mediaSourceHolder.f76950c.isEmpty()) {
                m70690j0(mediaSourceHolder);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    private synchronized void m70719y0(Set set) {
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((HandlerAndRunnable) it.next()).m70724a();
            }
            this.f76928n.removeAll(set);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m70720z0(MediaSourceHolder mediaSourceHolder) {
        this.f76933s.add(mediaSourceHolder);
        m70691k0(mediaSourceHolder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo70692l0(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i3 = 0; i3 < mediaSourceHolder.f76950c.size(); i3++) {
            if (((MediaSource.MediaPeriodId) mediaSourceHolder.f76950c.get(i3)).f77058d == mediaPeriodId.f77058d) {
                return mediaPeriodId.m70808d(m70703D0(mediaSourceHolder, mediaPeriodId.f77055a));
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        Object objM70702C0 = m70702C0(mediaPeriodId.f77055a);
        MediaSource.MediaPeriodId mediaPeriodIdM70808d = mediaPeriodId.m70808d(m70701A0(mediaPeriodId.f77055a));
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f76932r.get(objM70702C0);
        if (mediaSourceHolder == null) {
            mediaSourceHolder = new MediaSourceHolder(new FakeMediaSource(), this.f76935u);
            mediaSourceHolder.f76953f = true;
            m70696q0(mediaSourceHolder, mediaSourceHolder.f76948a);
        }
        m70720z0(mediaSourceHolder);
        mediaSourceHolder.f76950c.add(mediaPeriodIdM70808d);
        MaskingMediaPeriod maskingMediaPeriodMo70684E = mediaSourceHolder.f76948a.mo70684E(mediaPeriodIdM70808d, allocator, j3);
        this.f76931q.put(maskingMediaPeriodMo70684E, mediaSourceHolder);
        m70718x0();
        return maskingMediaPeriodMo70684E;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public int mo70694n0(MediaSourceHolder mediaSourceHolder, int i3) {
        return i3 + mediaSourceHolder.f76952e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public void m70689o0(MediaSourceHolder mediaSourceHolder, MediaSource mediaSource, Timeline timeline) {
        m70711N0(mediaSourceHolder, timeline);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m73586e((MediaSourceHolder) this.f76931q.remove(mediaPeriod));
        mediaSourceHolder.f76948a.mo70685N(mediaPeriod);
        mediaSourceHolder.f76950c.remove(((MaskingMediaPeriod) mediaPeriod).f77022b);
        if (!this.f76931q.isEmpty()) {
            m70718x0();
        }
        m70706H0(mediaSourceHolder);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: b0 */
    protected void mo70657b0() {
        super.mo70657b0();
        this.f76933s.clear();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: c0 */
    protected void mo70658c0() {
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected synchronized void mo70661f0(TransferListener transferListener) {
        try {
            super.mo70661f0(transferListener);
            this.f76929o = new Handler(new Handler.Callback() { // from class: com.google.android.exoplayer2.source.b
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f77410b.m70705G0(message);
                }
            });
            if (this.f76927m.isEmpty()) {
                m70712O0();
            } else {
                this.f76938x = this.f76938x.cloneAndInsert(0, this.f76927m.size());
                m70716v0(0, this.f76927m);
                m70709L0();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return f76926y;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected synchronized void mo70663h0() {
        try {
            super.mo70663h0();
            this.f76930p.clear();
            this.f76933s.clear();
            this.f76932r.clear();
            this.f76938x = this.f76938x.cloneAndClear();
            Handler handler = this.f76929o;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f76929o = null;
            }
            this.f76936v = false;
            this.f76937w.clear();
            m70719y0(this.f76928n);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: l */
    public synchronized Timeline mo70664l() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new ConcatenatedTimeline(this.f76927m, this.f76938x.getLength() != this.f76927m.size() ? this.f76938x.cloneAndClear().cloneAndInsert(0, this.f76927m.size()) : this.f76938x, this.f76934t);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: s */
    public boolean mo70665s() {
        return false;
    }
}
