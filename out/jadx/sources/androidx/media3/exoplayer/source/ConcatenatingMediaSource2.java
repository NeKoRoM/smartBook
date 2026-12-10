package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.Allocator;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class ConcatenatingMediaSource2 extends CompositeMediaSource<Integer> {

    /* JADX INFO: renamed from: m */
    private final ImmutableList f42554m;

    /* JADX INFO: renamed from: n */
    private final IdentityHashMap f42555n;

    /* JADX INFO: renamed from: o */
    private Handler f42556o;

    /* JADX INFO: renamed from: p */
    private boolean f42557p;

    /* JADX INFO: renamed from: q */
    private MediaItem f42558q;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Builder {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ConcatenatedTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final MediaItem f42559h;

        /* JADX INFO: renamed from: i */
        private final ImmutableList f42560i;

        /* JADX INFO: renamed from: j */
        private final ImmutableList f42561j;

        /* JADX INFO: renamed from: k */
        private final ImmutableList f42562k;

        /* JADX INFO: renamed from: l */
        private final boolean f42563l;

        /* JADX INFO: renamed from: m */
        private final boolean f42564m;

        /* JADX INFO: renamed from: n */
        private final long f42565n;

        /* JADX INFO: renamed from: o */
        private final long f42566o;

        /* JADX INFO: renamed from: p */
        private final Object f42567p;

        public ConcatenatedTimeline(MediaItem mediaItem, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, boolean z2, boolean z3, long j3, long j4, Object obj) {
            this.f42559h = mediaItem;
            this.f42560i = immutableList;
            this.f42561j = immutableList2;
            this.f42562k = immutableList3;
            this.f42563l = z2;
            this.f42564m = z3;
            this.f42565n = j3;
            this.f42566o = j4;
            this.f42567p = obj;
        }

        /* JADX INFO: renamed from: w */
        private int m35944w(int i3) {
            return Util.m32990f(this.f42561j, Integer.valueOf(i3 + 1), false, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: x */
        private long m35945x(Timeline.Period period, int i3) {
            if (period.f39478f == C16907C.TIME_UNSET) {
                return C16907C.TIME_UNSET;
            }
            return (i3 == this.f42562k.size() + (-1) ? this.f42565n : ((Long) this.f42562k.get(i3 + 1)).longValue()) - ((Long) this.f42562k.get(i3)).longValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: f */
        public int mo32281f(Object obj) {
            if (!(obj instanceof Pair) || !(((Pair) obj).first instanceof Integer)) {
                return -1;
            }
            int iM35938y0 = ConcatenatingMediaSource2.m35938y0(obj);
            int iMo32281f = ((Timeline) this.f42560i.get(iM35938y0)).mo32281f(ConcatenatingMediaSource2.m35925A0(obj));
            if (iMo32281f == -1) {
                return -1;
            }
            return ((Integer) this.f42561j.get(iM35938y0)).intValue() + iMo32281f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
            int iM35944w = m35944w(i3);
            ((Timeline) this.f42560i.get(iM35944w)).mo32284k(i3 - ((Integer) this.f42561j.get(iM35944w)).intValue(), period, z2);
            period.f39477d = 0;
            period.f39479g = ((Long) this.f42562k.get(i3)).longValue();
            period.f39478f = m35945x(period, i3);
            if (z2) {
                period.f39476c = ConcatenatingMediaSource2.m35927E0(iM35944w, Assertions.m32644e(period.f39476c));
            }
            return period;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: l */
        public Timeline.Period mo32285l(Object obj, Timeline.Period period) {
            int iM35938y0 = ConcatenatingMediaSource2.m35938y0(obj);
            Object objM35925A0 = ConcatenatingMediaSource2.m35925A0(obj);
            Timeline timeline = (Timeline) this.f42560i.get(iM35938y0);
            int iIntValue = ((Integer) this.f42561j.get(iM35938y0)).intValue() + timeline.mo32281f(objM35925A0);
            timeline.mo32285l(objM35925A0, period);
            period.f39477d = 0;
            period.f39479g = ((Long) this.f42562k.get(iIntValue)).longValue();
            period.f39478f = m35945x(period, iIntValue);
            period.f39476c = obj;
            return period;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: m */
        public int mo32286m() {
            return this.f42562k.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo32288q(int i3) {
            int iM35944w = m35944w(i3);
            return ConcatenatingMediaSource2.m35927E0(iM35944w, ((Timeline) this.f42560i.get(iM35944w)).mo32288q(i3 - ((Integer) this.f42561j.get(iM35944w)).intValue()));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
            return window.m32396i(Timeline.Window.f39496t, this.f42559h, this.f42567p, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, this.f42563l, this.f42564m, null, this.f42566o, this.f42565n, 0, mo32286m() - 1, -((Long) this.f42562k.get(0)).longValue());
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: t */
        public int mo32290t() {
            return 1;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class MediaSourceHolder {

        /* JADX INFO: renamed from: a */
        public final MaskingMediaSource f42568a;

        /* JADX INFO: renamed from: b */
        public final int f42569b;

        /* JADX INFO: renamed from: c */
        public final long f42570c;

        /* JADX INFO: renamed from: d */
        public final HashMap f42571d;

        /* JADX INFO: renamed from: e */
        public int f42572e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static Object m35925A0(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: B0 */
    private static long m35926B0(long j3, int i3, int i4) {
        return (j3 * ((long) i3)) + ((long) i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static Object m35927E0(int i3, Object obj) {
        return Pair.create(Integer.valueOf(i3), obj);
    }

    /* JADX INFO: renamed from: G0 */
    private static long m35928G0(long j3, int i3) {
        return j3 / ((long) i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public boolean m35929H0(Message message) {
        if (message.what != 0) {
            return true;
        }
        m35932L0();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I0 */
    private ConcatenatedTimeline m35930I0() {
        Timeline timeline;
        long j3;
        Timeline.Period period;
        boolean z2;
        ConcatenatingMediaSource2 concatenatingMediaSource2 = this;
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period2 = new Timeline.Period();
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        ImmutableList.Builder builderM80202o2 = ImmutableList.m80202o();
        ImmutableList.Builder builderM80202o3 = ImmutableList.m80202o();
        int size = concatenatingMediaSource2.f42554m.size();
        boolean z3 = true;
        int i3 = 0;
        boolean z4 = true;
        Object obj = null;
        int iMo32286m = 0;
        boolean z5 = false;
        boolean z6 = true;
        boolean z7 = false;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        while (i3 < size) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) concatenatingMediaSource2.f42554m.get(i3);
            Timeline timelineM35997G0 = mediaSourceHolder.f42568a.m35997G0();
            Assertions.m32641b(timelineM35997G0.m32362u() ^ z3, "Can't concatenate empty child Timeline.");
            builderM80202o.mo80186a(timelineM35997G0);
            builderM80202o2.mo80186a(Integer.valueOf(iMo32286m));
            iMo32286m += timelineM35997G0.mo32286m();
            int i4 = 0;
            while (i4 < timelineM35997G0.mo32290t()) {
                timelineM35997G0.m32361r(i4, window);
                if (!z5) {
                    obj = window.f39506f;
                    z5 = true;
                }
                boolean z8 = z4 && Util.m32981c(obj, window.f39506f);
                long j7 = window.f39516p;
                if (j7 == C16907C.TIME_UNSET) {
                    j7 = mediaSourceHolder.f42570c;
                    if (j7 == C16907C.TIME_UNSET) {
                        return null;
                    }
                }
                j4 += j7;
                if (mediaSourceHolder.f42569b == 0 && i4 == 0) {
                    j5 = window.f39515o;
                    j6 = -window.f39519s;
                }
                z6 &= window.f39510j || window.f39514n;
                z7 |= window.f39511k;
                int i5 = window.f39517q;
                while (i5 <= window.f39518r) {
                    builderM80202o3.mo80186a(Long.valueOf(j6));
                    timelineM35997G0.mo32284k(i5, period2, true);
                    int i6 = iMo32286m;
                    long j8 = period2.f39478f;
                    if (j8 == C16907C.TIME_UNSET) {
                        Assertions.m32641b(window.f39517q == window.f39518r, "Can't apply placeholder duration to multiple periods with unknown duration in a single window.");
                        j8 = window.f39519s + j7;
                    }
                    if (i5 != window.f39517q || ((mediaSourceHolder.f42569b == 0 && i4 == 0) || j8 == C16907C.TIME_UNSET)) {
                        timeline = timelineM35997G0;
                        j3 = 0;
                    } else {
                        Timeline timeline2 = timelineM35997G0;
                        j3 = -window.f39519s;
                        j8 += j3;
                        timeline = timeline2;
                    }
                    Object objM32644e = Assertions.m32644e(period2.f39476c);
                    Timeline.Window window2 = window;
                    if (mediaSourceHolder.f42572e == 0 || !mediaSourceHolder.f42571d.containsKey(objM32644e)) {
                        period = period2;
                    } else {
                        period = period2;
                        if (!((Long) mediaSourceHolder.f42571d.get(objM32644e)).equals(Long.valueOf(j3))) {
                            z2 = false;
                        }
                        Assertions.m32641b(z2, "Can't handle windows with changing offset in first period.");
                        mediaSourceHolder.f42571d.put(objM32644e, Long.valueOf(j3));
                        j6 += j8;
                        i5++;
                        iMo32286m = i6;
                        obj = obj;
                        timelineM35997G0 = timeline;
                        window = window2;
                        period2 = period;
                    }
                    z2 = true;
                    Assertions.m32641b(z2, "Can't handle windows with changing offset in first period.");
                    mediaSourceHolder.f42571d.put(objM32644e, Long.valueOf(j3));
                    j6 += j8;
                    i5++;
                    iMo32286m = i6;
                    obj = obj;
                    timelineM35997G0 = timeline;
                    window = window2;
                    period2 = period;
                }
                i4++;
                i3 = i3;
                z4 = z8;
                obj = obj;
            }
            i3++;
            z3 = true;
            concatenatingMediaSource2 = this;
        }
        return new ConcatenatedTimeline(getMediaItem(), builderM80202o.m80218m(), builderM80202o2.m80218m(), builderM80202o3.m80218m(), z6, z7, j4, j5, z4 ? obj : null);
    }

    /* JADX INFO: renamed from: K0 */
    private void m35931K0() {
        if (this.f42557p) {
            return;
        }
        ((Handler) Assertions.m32644e(this.f42556o)).obtainMessage(0).sendToTarget();
        this.f42557p = true;
    }

    /* JADX INFO: renamed from: L0 */
    private void m35932L0() {
        this.f42557p = false;
        ConcatenatedTimeline concatenatedTimelineM35930I0 = m35930I0();
        if (concatenatedTimelineM35930I0 != null) {
            m35868h0(concatenatedTimelineM35930I0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x0 */
    private void m35937x0() {
        for (int i3 = 0; i3 < this.f42554m.size(); i3++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f42554m.get(i3);
            if (mediaSourceHolder.f42572e == 0) {
                m35889k0(Integer.valueOf(mediaSourceHolder.f42569b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static int m35938y0(Object obj) {
        return ((Integer) ((Pair) obj).first).intValue();
    }

    /* JADX INFO: renamed from: z0 */
    private static int m35939z0(long j3, int i3) {
        return (int) (j3 % ((long) i3));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m32644e((MediaSourceHolder) this.f42555n.remove(mediaPeriod));
        mediaSourceHolder.f42568a.mo35145A(((TimeOffsetMediaPeriod) mediaPeriod).m36213a());
        mediaSourceHolder.f42572e--;
        if (this.f42555n.isEmpty()) {
            return;
        }
        m35937x0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo35891m0(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() != m35939z0(mediaPeriodId.f42657d, this.f42554m.size())) {
            return null;
        }
        return mediaPeriodId.m36006a(m35927E0(num.intValue(), mediaPeriodId.f42654a)).m36007b(m35928G0(mediaPeriodId.f42657d, this.f42554m.size()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public long mo35892n0(Integer num, long j3, MediaSource.MediaPeriodId mediaPeriodId) {
        Long l2;
        return (j3 == C16907C.TIME_UNSET || mediaPeriodId == null || mediaPeriodId.m36008c() || (l2 = (Long) ((MediaSourceHolder) this.f42554m.get(num.intValue())).f42571d.get(mediaPeriodId.f42654a)) == null) ? j3 : j3 + Util.m33016n1(l2.longValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public int mo35893o0(Integer num, int i3) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public void m35888p0(Integer num, MediaSource mediaSource, Timeline timeline) {
        m35931K0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f42554m.get(m35938y0(mediaPeriodId.f42654a));
        MediaSource.MediaPeriodId mediaPeriodIdM36007b = mediaPeriodId.m36006a(m35925A0(mediaPeriodId.f42654a)).m36007b(m35926B0(mediaPeriodId.f42657d, this.f42554m.size(), mediaSourceHolder.f42569b));
        m35890l0(Integer.valueOf(mediaSourceHolder.f42569b));
        mediaSourceHolder.f42572e++;
        long jLongValue = mediaPeriodId.m36008c() ? 0L : ((Long) Assertions.m32644e((Long) mediaSourceHolder.f42571d.get(mediaPeriodIdM36007b.f42654a))).longValue();
        TimeOffsetMediaPeriod timeOffsetMediaPeriod = new TimeOffsetMediaPeriod(mediaSourceHolder.f42568a.mo35147L(mediaPeriodIdM36007b, allocator, j3 - jLongValue), jLongValue);
        this.f42555n.put(timeOffsetMediaPeriod, mediaSourceHolder);
        m35937x0();
        return timeOffsetMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public synchronized void mo35148U(MediaItem mediaItem) {
        this.f42558q = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: d0 */
    protected void mo35865d0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        super.mo35149g0(transferListener);
        this.f42556o = new Handler(new Handler.Callback() { // from class: androidx.media3.exoplayer.source.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f42974b.m35929H0(message);
            }
        });
        for (int i3 = 0; i3 < this.f42554m.size(); i3++) {
            m35895r0(Integer.valueOf(i3), ((MediaSourceHolder) this.f42554m.get(i3)).f42568a);
        }
        m35931K0();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public synchronized MediaItem getMediaItem() {
        return this.f42558q;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        super.mo35150i0();
        Handler handler = this.f42556o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f42556o = null;
        }
        this.f42557p = false;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: l */
    public Timeline mo35869l() {
        return m35930I0();
    }
}
