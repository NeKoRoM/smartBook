package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.AbstractConcatenatedTimeline;
import androidx.media3.exoplayer.upstream.Allocator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
@Deprecated
public final class ConcatenatingMediaSource extends CompositeMediaSource<MediaSourceHolder> {

    /* JADX INFO: renamed from: y */
    private static final MediaItem f42523y = new MediaItem.Builder().m31944j(Uri.EMPTY).m31935a();

    /* JADX INFO: renamed from: m */
    private final List f42524m;

    /* JADX INFO: renamed from: n */
    private final Set f42525n;

    /* JADX INFO: renamed from: o */
    private Handler f42526o;

    /* JADX INFO: renamed from: p */
    private final List f42527p;

    /* JADX INFO: renamed from: q */
    private final IdentityHashMap f42528q;

    /* JADX INFO: renamed from: r */
    private final Map f42529r;

    /* JADX INFO: renamed from: s */
    private final Set f42530s;

    /* JADX INFO: renamed from: t */
    private final boolean f42531t;

    /* JADX INFO: renamed from: u */
    private final boolean f42532u;

    /* JADX INFO: renamed from: v */
    private boolean f42533v;

    /* JADX INFO: renamed from: w */
    private Set f42534w;

    /* JADX INFO: renamed from: x */
    private ShuffleOrder f42535x;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {

        /* JADX INFO: renamed from: k */
        private final int f42536k;

        /* JADX INFO: renamed from: l */
        private final int f42537l;

        /* JADX INFO: renamed from: m */
        private final int[] f42538m;

        /* JADX INFO: renamed from: n */
        private final int[] f42539n;

        /* JADX INFO: renamed from: o */
        private final Timeline[] f42540o;

        /* JADX INFO: renamed from: p */
        private final Object[] f42541p;

        /* JADX INFO: renamed from: q */
        private final HashMap f42542q;

        public ConcatenatedTimeline(Collection collection, ShuffleOrder shuffleOrder, boolean z2) {
            super(z2, shuffleOrder);
            int size = collection.size();
            this.f42538m = new int[size];
            this.f42539n = new int[size];
            this.f42540o = new Timeline[size];
            this.f42541p = new Object[size];
            this.f42542q = new HashMap();
            Iterator it = collection.iterator();
            int iMo32290t = 0;
            int iMo32286m = 0;
            int i3 = 0;
            while (it.hasNext()) {
                MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
                this.f42540o[i3] = mediaSourceHolder.f42545a.m35997G0();
                this.f42539n[i3] = iMo32290t;
                this.f42538m[i3] = iMo32286m;
                iMo32290t += this.f42540o[i3].mo32290t();
                iMo32286m += this.f42540o[i3].mo32286m();
                Object[] objArr = this.f42541p;
                Object obj = mediaSourceHolder.f42546b;
                objArr[i3] = obj;
                this.f42542q.put(obj, Integer.valueOf(i3));
                i3++;
            }
            this.f42536k = iMo32290t;
            this.f42537l = iMo32286m;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: B */
        protected Object mo33400B(int i3) {
            return this.f42541p[i3];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: D */
        protected int mo33401D(int i3) {
            return this.f42538m[i3];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: E */
        protected int mo33402E(int i3) {
            return this.f42539n[i3];
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: H */
        protected Timeline mo33403H(int i3) {
            return this.f42540o[i3];
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: m */
        public int mo32286m() {
            return this.f42537l;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: t */
        public int mo32290t() {
            return this.f42536k;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: w */
        protected int mo33404w(Object obj) {
            Integer num = (Integer) this.f42542q.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: x */
        protected int mo33405x(int i3) {
            return Util.m32993g(this.f42538m, i3 + 1, false, false);
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        /* JADX INFO: renamed from: y */
        protected int mo33406y(int i3) {
            return Util.m32993g(this.f42539n, i3 + 1, false, false);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class FakeMediaSource extends BaseMediaSource {
        private FakeMediaSource() {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        /* JADX INFO: renamed from: A */
        public void mo35145A(MediaPeriod mediaPeriod) {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        /* JADX INFO: renamed from: L */
        public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.BaseMediaSource
        /* JADX INFO: renamed from: g0 */
        protected void mo35149g0(TransferListener transferListener) {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        public MediaItem getMediaItem() {
            return ConcatenatingMediaSource.f42523y;
        }

        @Override // androidx.media3.exoplayer.source.BaseMediaSource
        /* JADX INFO: renamed from: i0 */
        protected void mo35150i0() {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource
        public void maybeThrowSourceInfoRefreshError() {
        }
    }

    private static final class HandlerAndRunnable {

        /* JADX INFO: renamed from: a */
        private final Handler f42543a;

        /* JADX INFO: renamed from: b */
        private final Runnable f42544b;

        /* JADX INFO: renamed from: a */
        public void m35923a() {
            this.f42543a.post(this.f42544b);
        }
    }

    static final class MediaSourceHolder {

        /* JADX INFO: renamed from: a */
        public final MaskingMediaSource f42545a;

        /* JADX INFO: renamed from: d */
        public int f42548d;

        /* JADX INFO: renamed from: e */
        public int f42549e;

        /* JADX INFO: renamed from: f */
        public boolean f42550f;

        /* JADX INFO: renamed from: c */
        public final List f42547c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f42546b = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z2) {
            this.f42545a = new MaskingMediaSource(mediaSource, z2);
        }

        /* JADX INFO: renamed from: a */
        public void m35924a(int i3, int i4) {
            this.f42548d = i3;
            this.f42549e = i4;
            this.f42550f = false;
            this.f42547c.clear();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class MessageData<T> {

        /* JADX INFO: renamed from: a */
        public final int f42551a;

        /* JADX INFO: renamed from: b */
        public final Object f42552b;

        /* JADX INFO: renamed from: c */
        public final HandlerAndRunnable f42553c;
    }

    /* JADX INFO: renamed from: A0 */
    private void m35900A0(MediaSourceHolder mediaSourceHolder) {
        this.f42530s.add(mediaSourceHolder);
        m35890l0(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: B0 */
    private static Object m35901B0(Object obj) {
        return AbstractConcatenatedTimeline.m33399z(obj);
    }

    /* JADX INFO: renamed from: D0 */
    private static Object m35902D0(Object obj) {
        return AbstractConcatenatedTimeline.m33395A(obj);
    }

    /* JADX INFO: renamed from: E0 */
    private static Object m35903E0(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m33396C(mediaSourceHolder.f42546b, obj);
    }

    /* JADX INFO: renamed from: F0 */
    private Handler m35904F0() {
        return (Handler) Assertions.m32644e(this.f42526o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public boolean m35905H0(Message message) {
        int i3 = message.what;
        if (i3 == 0) {
            MessageData messageData = (MessageData) Util.m32999i(message.obj);
            this.f42535x = this.f42535x.cloneAndInsert(messageData.f42551a, ((Collection) messageData.f42552b).size());
            m35916w0(messageData.f42551a, (Collection) messageData.f42552b);
            m35910N0(messageData.f42553c);
        } else if (i3 == 1) {
            MessageData messageData2 = (MessageData) Util.m32999i(message.obj);
            int i4 = messageData2.f42551a;
            int iIntValue = ((Integer) messageData2.f42552b).intValue();
            if (i4 == 0 && iIntValue == this.f42535x.getLength()) {
                this.f42535x = this.f42535x.cloneAndClear();
            } else {
                this.f42535x = this.f42535x.mo36185a(i4, iIntValue);
            }
            for (int i5 = iIntValue - 1; i5 >= i4; i5--) {
                m35908L0(i5);
            }
            m35910N0(messageData2.f42553c);
        } else if (i3 == 2) {
            MessageData messageData3 = (MessageData) Util.m32999i(message.obj);
            ShuffleOrder shuffleOrder = this.f42535x;
            int i6 = messageData3.f42551a;
            ShuffleOrder shuffleOrderMo36185a = shuffleOrder.mo36185a(i6, i6 + 1);
            this.f42535x = shuffleOrderMo36185a;
            this.f42535x = shuffleOrderMo36185a.cloneAndInsert(((Integer) messageData3.f42552b).intValue(), 1);
            m35907J0(messageData3.f42551a, ((Integer) messageData3.f42552b).intValue());
            m35910N0(messageData3.f42553c);
        } else if (i3 == 3) {
            MessageData messageData4 = (MessageData) Util.m32999i(message.obj);
            this.f42535x = (ShuffleOrder) messageData4.f42552b;
            m35910N0(messageData4.f42553c);
        } else if (i3 == 4) {
            m35912P0();
        } else {
            if (i3 != 5) {
                throw new IllegalStateException();
            }
            m35919z0((Set) Util.m32999i(message.obj));
        }
        return true;
    }

    /* JADX INFO: renamed from: I0 */
    private void m35906I0(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f42550f && mediaSourceHolder.f42547c.isEmpty()) {
            this.f42530s.remove(mediaSourceHolder);
            m35896s0(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: J0 */
    private void m35907J0(int i3, int i4) {
        int iMin = Math.min(i3, i4);
        int iMax = Math.max(i3, i4);
        int iMo32290t = ((MediaSourceHolder) this.f42527p.get(iMin)).f42549e;
        List list = this.f42527p;
        list.add(i4, (MediaSourceHolder) list.remove(i3));
        while (iMin <= iMax) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f42527p.get(iMin);
            mediaSourceHolder.f42548d = iMin;
            mediaSourceHolder.f42549e = iMo32290t;
            iMo32290t += mediaSourceHolder.f42545a.m35997G0().mo32290t();
            iMin++;
        }
    }

    /* JADX INFO: renamed from: L0 */
    private void m35908L0(int i3) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f42527p.remove(i3);
        this.f42529r.remove(mediaSourceHolder.f42546b);
        m35917x0(i3, -1, -mediaSourceHolder.f42545a.m35997G0().mo32290t());
        mediaSourceHolder.f42550f = true;
        m35906I0(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: M0 */
    private void m35909M0() {
        m35910N0(null);
    }

    /* JADX INFO: renamed from: N0 */
    private void m35910N0(HandlerAndRunnable handlerAndRunnable) {
        if (!this.f42533v) {
            m35904F0().obtainMessage(4).sendToTarget();
            this.f42533v = true;
        }
        if (handlerAndRunnable != null) {
            this.f42534w.add(handlerAndRunnable);
        }
    }

    /* JADX INFO: renamed from: O0 */
    private void m35911O0(MediaSourceHolder mediaSourceHolder, Timeline timeline) {
        if (mediaSourceHolder.f42548d + 1 < this.f42527p.size()) {
            int iMo32290t = timeline.mo32290t() - (((MediaSourceHolder) this.f42527p.get(mediaSourceHolder.f42548d + 1)).f42549e - mediaSourceHolder.f42549e);
            if (iMo32290t != 0) {
                m35917x0(mediaSourceHolder.f42548d + 1, 0, iMo32290t);
            }
        }
        m35909M0();
    }

    /* JADX INFO: renamed from: P0 */
    private void m35912P0() {
        this.f42533v = false;
        Set set = this.f42534w;
        this.f42534w = new HashSet();
        m35868h0(new ConcatenatedTimeline(this.f42527p, this.f42535x, this.f42531t));
        m35904F0().obtainMessage(5, set).sendToTarget();
    }

    /* JADX INFO: renamed from: v0 */
    private void m35915v0(int i3, MediaSourceHolder mediaSourceHolder) {
        if (i3 > 0) {
            MediaSourceHolder mediaSourceHolder2 = (MediaSourceHolder) this.f42527p.get(i3 - 1);
            mediaSourceHolder.m35924a(i3, mediaSourceHolder2.f42549e + mediaSourceHolder2.f42545a.m35997G0().mo32290t());
        } else {
            mediaSourceHolder.m35924a(i3, 0);
        }
        m35917x0(i3, 1, mediaSourceHolder.f42545a.m35997G0().mo32290t());
        this.f42527p.add(i3, mediaSourceHolder);
        this.f42529r.put(mediaSourceHolder.f42546b, mediaSourceHolder);
        m35895r0(mediaSourceHolder, mediaSourceHolder.f42545a);
        if (m35867f0() && this.f42528q.isEmpty()) {
            this.f42530s.add(mediaSourceHolder);
        } else {
            m35889k0(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m35916w0(int i3, Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m35915v0(i3, (MediaSourceHolder) it.next());
            i3++;
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m35917x0(int i3, int i4, int i5) {
        while (i3 < this.f42527p.size()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f42527p.get(i3);
            mediaSourceHolder.f42548d += i4;
            mediaSourceHolder.f42549e += i5;
            i3++;
        }
    }

    /* JADX INFO: renamed from: y0 */
    private void m35918y0() {
        Iterator it = this.f42530s.iterator();
        while (it.hasNext()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
            if (mediaSourceHolder.f42547c.isEmpty()) {
                m35889k0(mediaSourceHolder);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    private synchronized void m35919z0(Set set) {
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((HandlerAndRunnable) it.next()).m35923a();
            }
            this.f42525n.removeAll(set);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m32644e((MediaSourceHolder) this.f42528q.remove(mediaPeriod));
        mediaSourceHolder.f42545a.mo35145A(mediaPeriod);
        mediaSourceHolder.f42547c.remove(((MaskingMediaPeriod) mediaPeriod).f42620b);
        if (!this.f42528q.isEmpty()) {
            m35918y0();
        }
        m35906I0(mediaSourceHolder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo35891m0(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i3 = 0; i3 < mediaSourceHolder.f42547c.size(); i3++) {
            if (((MediaSource.MediaPeriodId) mediaSourceHolder.f42547c.get(i3)).f42657d == mediaPeriodId.f42657d) {
                return mediaPeriodId.m36006a(m35903E0(mediaSourceHolder, mediaPeriodId.f42654a));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public int mo35893o0(MediaSourceHolder mediaSourceHolder, int i3) {
        return i3 + mediaSourceHolder.f42549e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public void m35888p0(MediaSourceHolder mediaSourceHolder, MediaSource mediaSource, Timeline timeline) {
        m35911O0(mediaSourceHolder, timeline);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        Object objM35902D0 = m35902D0(mediaPeriodId.f42654a);
        MediaSource.MediaPeriodId mediaPeriodIdM36006a = mediaPeriodId.m36006a(m35901B0(mediaPeriodId.f42654a));
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f42529r.get(objM35902D0);
        if (mediaSourceHolder == null) {
            mediaSourceHolder = new MediaSourceHolder(new FakeMediaSource(), this.f42532u);
            mediaSourceHolder.f42550f = true;
            m35895r0(mediaSourceHolder, mediaSourceHolder.f42545a);
        }
        m35900A0(mediaSourceHolder);
        mediaSourceHolder.f42547c.add(mediaPeriodIdM36006a);
        MaskingMediaPeriod maskingMediaPeriodMo35147L = mediaSourceHolder.f42545a.mo35147L(mediaPeriodIdM36006a, allocator, j3);
        this.f42528q.put(maskingMediaPeriodMo35147L, mediaSourceHolder);
        m35918y0();
        return maskingMediaPeriodMo35147L;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: c0 */
    protected void mo35864c0() {
        super.mo35864c0();
        this.f42530s.clear();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: d0 */
    protected void mo35865d0() {
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected synchronized void mo35149g0(TransferListener transferListener) {
        try {
            super.mo35149g0(transferListener);
            this.f42526o = new Handler(new Handler.Callback() { // from class: androidx.media3.exoplayer.source.b
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f42973b.m35905H0(message);
                }
            });
            if (this.f42524m.isEmpty()) {
                m35912P0();
            } else {
                this.f42535x = this.f42535x.cloneAndInsert(0, this.f42524m.size());
                m35916w0(0, this.f42524m);
                m35909M0();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public MediaItem getMediaItem() {
        return f42523y;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected synchronized void mo35150i0() {
        try {
            super.mo35150i0();
            this.f42527p.clear();
            this.f42530s.clear();
            this.f42529r.clear();
            this.f42535x = this.f42535x.cloneAndClear();
            Handler handler = this.f42526o;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f42526o = null;
            }
            this.f42533v = false;
            this.f42534w.clear();
            m35919z0(this.f42525n);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: l */
    public synchronized Timeline mo35869l() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new ConcatenatedTimeline(this.f42524m, this.f42535x.getLength() != this.f42524m.size() ? this.f42535x.cloneAndClear().cloneAndInsert(0, this.f42524m.size()) : this.f42535x, this.f42531t);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: s */
    public boolean mo35870s() {
        return false;
    }
}
