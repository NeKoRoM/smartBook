package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class ConcatenatingMediaSource2 extends CompositeMediaSource<Integer> {

    /* JADX INFO: renamed from: m */
    private final MediaItem f76957m;

    /* JADX INFO: renamed from: n */
    private final ImmutableList f76958n;

    /* JADX INFO: renamed from: o */
    private final IdentityHashMap f76959o;

    /* JADX INFO: renamed from: p */
    private Handler f76960p;

    /* JADX INFO: renamed from: q */
    private boolean f76961q;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ConcatenatedTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final MediaItem f76962h;

        /* JADX INFO: renamed from: i */
        private final ImmutableList f76963i;

        /* JADX INFO: renamed from: j */
        private final ImmutableList f76964j;

        /* JADX INFO: renamed from: k */
        private final ImmutableList f76965k;

        /* JADX INFO: renamed from: l */
        private final boolean f76966l;

        /* JADX INFO: renamed from: m */
        private final boolean f76967m;

        /* JADX INFO: renamed from: n */
        private final long f76968n;

        /* JADX INFO: renamed from: o */
        private final long f76969o;

        /* JADX INFO: renamed from: p */
        private final Object f76970p;

        public ConcatenatedTimeline(MediaItem mediaItem, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, boolean z2, boolean z3, long j3, long j4, Object obj) {
            this.f76962h = mediaItem;
            this.f76963i = immutableList;
            this.f76964j = immutableList2;
            this.f76965k = immutableList3;
            this.f76966l = z2;
            this.f76967m = z3;
            this.f76968n = j3;
            this.f76969o = j4;
            this.f76970p = obj;
        }

        /* JADX INFO: renamed from: w */
        private int m70744w(int i3) {
            return Util.m74027g(this.f76964j, Integer.valueOf(i3 + 1), false, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: f */
        public final int mo67156f(Object obj) {
            if (!(obj instanceof Pair) || !(((Pair) obj).first instanceof Integer)) {
                return -1;
            }
            int iM70738x0 = ConcatenatingMediaSource2.m70738x0(obj);
            int iMo67156f = ((Timeline) this.f76963i.get(iM70738x0)).mo67156f(ConcatenatingMediaSource2.m70740z0(obj));
            if (iMo67156f == -1) {
                return -1;
            }
            return ((Integer) this.f76964j.get(iM70738x0)).intValue() + iMo67156f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public final Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            int iM70744w = m70744w(i3);
            ((Timeline) this.f76963i.get(iM70744w)).mo67159k(i3 - ((Integer) this.f76964j.get(iM70744w)).intValue(), period, z2);
            period.f74234d = 0;
            period.f74236g = ((Long) this.f76965k.get(i3)).longValue();
            if (z2) {
                period.f74233c = ConcatenatingMediaSource2.m70727C0(iM70744w, Assertions.m73586e(period.f74233c));
            }
            return period;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: l */
        public final Timeline.Period mo67160l(Object obj, Timeline.Period period) {
            int iM70738x0 = ConcatenatingMediaSource2.m70738x0(obj);
            Object objM70740z0 = ConcatenatingMediaSource2.m70740z0(obj);
            Timeline timeline = (Timeline) this.f76963i.get(iM70738x0);
            int iIntValue = ((Integer) this.f76964j.get(iM70738x0)).intValue() + timeline.mo67156f(objM70740z0);
            timeline.mo67160l(objM70740z0, period);
            period.f74234d = 0;
            period.f74236g = ((Long) this.f76965k.get(iIntValue)).longValue();
            period.f74233c = obj;
            return period;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return this.f76965k.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: q */
        public final Object mo67162q(int i3) {
            int iM70744w = m70744w(i3);
            return ConcatenatingMediaSource2.m70727C0(iM70744w, ((Timeline) this.f76963i.get(iM70744w)).mo67162q(i3 - ((Integer) this.f76964j.get(iM70744w)).intValue()));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public final Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            return window.m68295i(Timeline.Window.f74253t, this.f76962h, this.f76970p, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, this.f76966l, this.f76967m, null, this.f76969o, this.f76968n, 0, mo68032m() - 1, -((Long) this.f76965k.get(0)).longValue());
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return 1;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class MediaSourceHolder {

        /* JADX INFO: renamed from: a */
        public final MaskingMediaSource f76971a;

        /* JADX INFO: renamed from: b */
        public final int f76972b;

        /* JADX INFO: renamed from: c */
        public final long f76973c;

        /* JADX INFO: renamed from: d */
        public int f76974d;
    }

    /* JADX INFO: renamed from: A0 */
    private static long m70726A0(long j3, int i3, int i4) {
        return (j3 * ((long) i3)) + ((long) i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static Object m70727C0(int i3, Object obj) {
        return Pair.create(Integer.valueOf(i3), obj);
    }

    /* JADX INFO: renamed from: E0 */
    private static long m70728E0(long j3, int i3) {
        return j3 / ((long) i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public boolean m70729F0(Message message) {
        if (message.what != 0) {
            return true;
        }
        m70732J0();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G0 */
    private ConcatenatedTimeline m70730G0() {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        ImmutableList.Builder builderM80202o2 = ImmutableList.m80202o();
        ImmutableList.Builder builderM80202o3 = ImmutableList.m80202o();
        boolean z2 = true;
        int i3 = 0;
        boolean z3 = true;
        Object obj = null;
        int iMo68032m = 0;
        long j3 = 0;
        boolean z4 = true;
        boolean z5 = false;
        long j4 = 0;
        long j5 = 0;
        boolean z6 = false;
        while (i3 < this.f76958n.size()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f76958n.get(i3);
            Timeline timelineM70800F0 = mediaSourceHolder.f76971a.m70800F0();
            Assertions.m73583b(timelineM70800F0.m68261u() ^ z2, "Can't concatenate empty child Timeline.");
            builderM80202o.mo80186a(timelineM70800F0);
            builderM80202o2.mo80186a(Integer.valueOf(iMo68032m));
            iMo68032m += timelineM70800F0.mo68032m();
            int i4 = 0;
            while (i4 < timelineM70800F0.mo68033t()) {
                timelineM70800F0.m68260r(i4, window);
                if (!z6) {
                    obj = window.f74263f;
                    z6 = true;
                }
                z3 = z3 && Util.m74015c(obj, window.f74263f);
                long j6 = window.f74273p;
                if (j6 == C16907C.TIME_UNSET) {
                    j6 = mediaSourceHolder.f76973c;
                    if (j6 == C16907C.TIME_UNSET) {
                        return null;
                    }
                }
                j4 += j6;
                if (mediaSourceHolder.f76972b == 0 && i4 == 0) {
                    j5 = window.f74272o;
                    j3 = -window.f74276s;
                } else {
                    Assertions.m73583b(window.f74276s == 0, "Can't concatenate windows. A window has a non-zero offset in a period.");
                }
                z4 &= window.f74267j || window.f74271n;
                z5 |= window.f74268k;
                i4++;
                i3 = i3;
            }
            int i5 = i3;
            int iMo68032m2 = timelineM70800F0.mo68032m();
            int i6 = 0;
            while (i6 < iMo68032m2) {
                builderM80202o3.mo80186a(Long.valueOf(j3));
                timelineM70800F0.m68257j(i6, period);
                long j7 = period.f74235f;
                if (j7 == C16907C.TIME_UNSET) {
                    Assertions.m73583b(iMo68032m2 == 1, "Can't concatenate multiple periods with unknown duration in one window.");
                    long j8 = window.f74273p;
                    if (j8 == C16907C.TIME_UNSET) {
                        j8 = mediaSourceHolder.f76973c;
                    }
                    j7 = j8 + window.f74276s;
                }
                j3 += j7;
                i6++;
                builderM80202o = builderM80202o;
                period = period;
            }
            i3 = i5 + 1;
            z2 = true;
        }
        return new ConcatenatedTimeline(this.f76957m, builderM80202o.m80218m(), builderM80202o2.m80218m(), builderM80202o3.m80218m(), z4, z5, j4, j5, z3 ? obj : null);
    }

    /* JADX INFO: renamed from: I0 */
    private void m70731I0() {
        if (this.f76961q) {
            return;
        }
        ((Handler) Assertions.m73586e(this.f76960p)).obtainMessage(0).sendToTarget();
        this.f76961q = true;
    }

    /* JADX INFO: renamed from: J0 */
    private void m70732J0() {
        this.f76961q = false;
        ConcatenatedTimeline concatenatedTimelineM70730G0 = m70730G0();
        if (concatenatedTimelineM70730G0 != null) {
            m70662g0(concatenatedTimelineM70730G0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w0 */
    private void m70737w0() {
        for (int i3 = 0; i3 < this.f76958n.size(); i3++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f76958n.get(i3);
            if (mediaSourceHolder.f76974d == 0) {
                m70690j0(Integer.valueOf(mediaSourceHolder.f76972b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static int m70738x0(Object obj) {
        return ((Integer) ((Pair) obj).first).intValue();
    }

    /* JADX INFO: renamed from: y0 */
    private static int m70739y0(long j3, int i3) {
        return (int) (j3 % ((long) i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static Object m70740z0(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo70692l0(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() != m70739y0(mediaPeriodId.f77058d, this.f76958n.size())) {
            return null;
        }
        return mediaPeriodId.m70808d(m70727C0(num.intValue(), mediaPeriodId.f77055a)).m70809e(m70728E0(mediaPeriodId.f77058d, this.f76958n.size()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public int mo70694n0(Integer num, int i3) {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f76958n.get(m70738x0(mediaPeriodId.f77055a));
        MediaSource.MediaPeriodId mediaPeriodIdM70809e = mediaPeriodId.m70808d(m70740z0(mediaPeriodId.f77055a)).m70809e(m70726A0(mediaPeriodId.f77058d, this.f76958n.size(), mediaSourceHolder.f76972b));
        m70691k0(Integer.valueOf(mediaSourceHolder.f76972b));
        mediaSourceHolder.f76974d++;
        MaskingMediaPeriod maskingMediaPeriodMo70684E = mediaSourceHolder.f76971a.mo70684E(mediaPeriodIdM70809e, allocator, j3);
        this.f76959o.put(maskingMediaPeriodMo70684E, mediaSourceHolder);
        m70737w0();
        return maskingMediaPeriodMo70684E;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public void m70689o0(Integer num, MediaSource mediaSource, Timeline timeline) {
        m70731I0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m73586e((MediaSourceHolder) this.f76959o.remove(mediaPeriod));
        mediaSourceHolder.f76971a.mo70685N(mediaPeriod);
        mediaSourceHolder.f76974d--;
        if (this.f76959o.isEmpty()) {
            return;
        }
        m70737w0();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: c0 */
    protected void mo70658c0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        super.mo70661f0(transferListener);
        this.f76960p = new Handler(new Handler.Callback() { // from class: com.google.android.exoplayer2.source.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f77411b.m70729F0(message);
            }
        });
        for (int i3 = 0; i3 < this.f76958n.size(); i3++) {
            m70696q0(Integer.valueOf(i3), ((MediaSourceHolder) this.f76958n.get(i3)).f76971a);
        }
        m70731I0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f76957m;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        super.mo70663h0();
        Handler handler = this.f76960p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f76960p = null;
        }
        this.f76961q = false;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: l */
    public Timeline mo70664l() {
        return m70730G0();
    }
}
