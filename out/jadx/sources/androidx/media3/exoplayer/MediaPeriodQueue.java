package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.Allocator;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
final class MediaPeriodQueue {

    /* JADX INFO: renamed from: a */
    private final Timeline.Period f40700a = new Timeline.Period();

    /* JADX INFO: renamed from: b */
    private final Timeline.Window f40701b = new Timeline.Window();

    /* JADX INFO: renamed from: c */
    private final AnalyticsCollector f40702c;

    /* JADX INFO: renamed from: d */
    private final HandlerWrapper f40703d;

    /* JADX INFO: renamed from: e */
    private long f40704e;

    /* JADX INFO: renamed from: f */
    private int f40705f;

    /* JADX INFO: renamed from: g */
    private boolean f40706g;

    /* JADX INFO: renamed from: h */
    private MediaPeriodHolder f40707h;

    /* JADX INFO: renamed from: i */
    private MediaPeriodHolder f40708i;

    /* JADX INFO: renamed from: j */
    private MediaPeriodHolder f40709j;

    /* JADX INFO: renamed from: k */
    private int f40710k;

    /* JADX INFO: renamed from: l */
    private Object f40711l;

    /* JADX INFO: renamed from: m */
    private long f40712m;

    public MediaPeriodQueue(AnalyticsCollector analyticsCollector, HandlerWrapper handlerWrapper) {
        this.f40702c = analyticsCollector;
        this.f40703d = handlerWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void m33870A(ImmutableList.Builder builder, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f40702c.mo34073x(builder.m80218m(), mediaPeriodId);
    }

    /* JADX INFO: renamed from: B */
    private void m33871B() {
        final ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (MediaPeriodHolder mediaPeriodHolderM33853j = this.f40707h; mediaPeriodHolderM33853j != null; mediaPeriodHolderM33853j = mediaPeriodHolderM33853j.m33853j()) {
            builderM80202o.mo80186a(mediaPeriodHolderM33853j.f40681f.f40691a);
        }
        MediaPeriodHolder mediaPeriodHolder = this.f40708i;
        final MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolder == null ? null : mediaPeriodHolder.f40681f.f40691a;
        this.f40703d.post(new Runnable() { // from class: androidx.media3.exoplayer.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f41522b.m33870A(builderM80202o, mediaPeriodId);
            }
        });
    }

    /* JADX INFO: renamed from: E */
    private static MediaSource.MediaPeriodId m33872E(Timeline timeline, Object obj, long j3, long j4, Timeline.Window window, Timeline.Period period) {
        timeline.mo32285l(obj, period);
        timeline.m32361r(period.f39477d, window);
        Object objM32644e = obj;
        for (int iMo32281f = timeline.mo32281f(obj); m33890z(period) && iMo32281f <= window.f39518r; iMo32281f++) {
            timeline.mo32284k(iMo32281f, period, true);
            objM32644e = Assertions.m32644e(period.f39476c);
        }
        timeline.mo32285l(objM32644e, period);
        int iM32371h = period.m32371h(j3);
        return iM32371h == -1 ? new MediaSource.MediaPeriodId(objM32644e, j4, period.m32370g(j3)) : new MediaSource.MediaPeriodId(objM32644e, iM32371h, period.m32378o(iM32371h), j4);
    }

    /* JADX INFO: renamed from: G */
    private long m33873G(Timeline timeline, Object obj) {
        int iMo32281f;
        int i3 = timeline.mo32285l(obj, this.f40700a).f39477d;
        Object obj2 = this.f40711l;
        if (obj2 != null && (iMo32281f = timeline.mo32281f(obj2)) != -1 && timeline.m32358j(iMo32281f, this.f40700a).f39477d == i3) {
            return this.f40712m;
        }
        for (MediaPeriodHolder mediaPeriodHolderM33853j = this.f40707h; mediaPeriodHolderM33853j != null; mediaPeriodHolderM33853j = mediaPeriodHolderM33853j.m33853j()) {
            if (mediaPeriodHolderM33853j.f40677b.equals(obj)) {
                return mediaPeriodHolderM33853j.f40681f.f40691a.f42657d;
            }
        }
        for (MediaPeriodHolder mediaPeriodHolderM33853j2 = this.f40707h; mediaPeriodHolderM33853j2 != null; mediaPeriodHolderM33853j2 = mediaPeriodHolderM33853j2.m33853j()) {
            int iMo32281f2 = timeline.mo32281f(mediaPeriodHolderM33853j2.f40677b);
            if (iMo32281f2 != -1 && timeline.m32358j(iMo32281f2, this.f40700a).f39477d == i3) {
                return mediaPeriodHolderM33853j2.f40681f.f40691a.f42657d;
            }
        }
        long j3 = this.f40704e;
        this.f40704e = 1 + j3;
        if (this.f40707h == null) {
            this.f40711l = obj;
            this.f40712m = j3;
        }
        return j3;
    }

    /* JADX INFO: renamed from: I */
    private boolean m33874I(Timeline timeline) {
        MediaPeriodHolder mediaPeriodHolderM33853j = this.f40707h;
        if (mediaPeriodHolderM33853j == null) {
            return true;
        }
        int iMo32281f = timeline.mo32281f(mediaPeriodHolderM33853j.f40677b);
        while (true) {
            iMo32281f = timeline.m32357h(iMo32281f, this.f40700a, this.f40701b, this.f40705f, this.f40706g);
            while (((MediaPeriodHolder) Assertions.m32644e(mediaPeriodHolderM33853j)).m33853j() != null && !mediaPeriodHolderM33853j.f40681f.f40697g) {
                mediaPeriodHolderM33853j = mediaPeriodHolderM33853j.m33853j();
            }
            MediaPeriodHolder mediaPeriodHolderM33853j2 = mediaPeriodHolderM33853j.m33853j();
            if (iMo32281f == -1 || mediaPeriodHolderM33853j2 == null || timeline.mo32281f(mediaPeriodHolderM33853j2.f40677b) != iMo32281f) {
                break;
            }
            mediaPeriodHolderM33853j = mediaPeriodHolderM33853j2;
        }
        boolean zM33892D = m33892D(mediaPeriodHolderM33853j);
        mediaPeriodHolderM33853j.f40681f = m33906t(timeline, mediaPeriodHolderM33853j.f40681f);
        return !zM33892D;
    }

    /* JADX INFO: renamed from: d */
    private boolean m33876d(long j3, long j4) {
        return j3 == C16907C.TIME_UNSET || j3 == j4;
    }

    /* JADX INFO: renamed from: e */
    private boolean m33877e(MediaPeriodInfo mediaPeriodInfo, MediaPeriodInfo mediaPeriodInfo2) {
        return mediaPeriodInfo.f40692b == mediaPeriodInfo2.f40692b && mediaPeriodInfo.f40691a.equals(mediaPeriodInfo2.f40691a);
    }

    /* JADX INFO: renamed from: h */
    private MediaPeriodInfo m33878h(PlaybackInfo playbackInfo) {
        return m33882m(playbackInfo.f40754a, playbackInfo.f40755b, playbackInfo.f40756c, playbackInfo.f40771r);
    }

    /* JADX INFO: renamed from: i */
    private MediaPeriodInfo m33879i(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j3) {
        long j4;
        long j5;
        Object obj;
        long j6;
        long j7;
        long j8;
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f40681f;
        int iM32357h = timeline.m32357h(timeline.mo32281f(mediaPeriodInfo.f40691a.f42654a), this.f40700a, this.f40701b, this.f40705f, this.f40706g);
        if (iM32357h == -1) {
            return null;
        }
        int i3 = timeline.mo32284k(iM32357h, this.f40700a, true).f39477d;
        Object objM32644e = Assertions.m32644e(this.f40700a.f39476c);
        long j9 = mediaPeriodInfo.f40691a.f42657d;
        if (timeline.m32361r(i3, this.f40701b).f39517q == iM32357h) {
            Pair pairM32360o = timeline.m32360o(this.f40701b, this.f40700a, i3, C16907C.TIME_UNSET, Math.max(0L, j3));
            if (pairM32360o == null) {
                return null;
            }
            Object obj2 = pairM32360o.first;
            long jLongValue = ((Long) pairM32360o.second).longValue();
            MediaPeriodHolder mediaPeriodHolderM33853j = mediaPeriodHolder.m33853j();
            if (mediaPeriodHolderM33853j == null || !mediaPeriodHolderM33853j.f40677b.equals(obj2)) {
                j8 = this.f40704e;
                this.f40704e = 1 + j8;
            } else {
                j8 = mediaPeriodHolderM33853j.f40681f.f40691a.f42657d;
            }
            j4 = j8;
            j5 = -9223372036854775807L;
            obj = obj2;
            j6 = jLongValue;
        } else {
            j4 = j9;
            j5 = 0;
            obj = objM32644e;
            j6 = 0;
        }
        MediaSource.MediaPeriodId mediaPeriodIdM33872E = m33872E(timeline, obj, j6, j4, this.f40701b, this.f40700a);
        if (j5 == C16907C.TIME_UNSET || mediaPeriodInfo.f40693c == C16907C.TIME_UNSET) {
            j7 = j6;
        } else {
            boolean zM33886u = m33886u(mediaPeriodInfo.f40691a.f42654a, timeline);
            if (mediaPeriodIdM33872E.m36008c() && zM33886u) {
                j5 = mediaPeriodInfo.f40693c;
            } else if (zM33886u) {
                j7 = mediaPeriodInfo.f40693c;
            }
            j7 = j6;
        }
        return m33882m(timeline, mediaPeriodIdM33872E, j5, j7);
    }

    /* JADX INFO: renamed from: j */
    private MediaPeriodInfo m33880j(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j3) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f40681f;
        long jM33855l = (mediaPeriodHolder.m33855l() + mediaPeriodInfo.f40695e) - j3;
        return mediaPeriodInfo.f40697g ? m33879i(timeline, mediaPeriodHolder, jM33855l) : m33881k(timeline, mediaPeriodHolder, jM33855l);
    }

    /* JADX INFO: renamed from: k */
    private MediaPeriodInfo m33881k(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j3) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f40681f;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f40691a;
        timeline.mo32285l(mediaPeriodId.f42654a, this.f40700a);
        if (!mediaPeriodId.m36008c()) {
            int i3 = mediaPeriodId.f42658e;
            if (i3 != -1 && this.f40700a.m32384u(i3)) {
                return m33879i(timeline, mediaPeriodHolder, j3);
            }
            int iM32378o = this.f40700a.m32378o(mediaPeriodId.f42658e);
            boolean z2 = this.f40700a.m32385v(mediaPeriodId.f42658e) && this.f40700a.m32374k(mediaPeriodId.f42658e, iM32378o) == 3;
            if (iM32378o == this.f40700a.m32367d(mediaPeriodId.f42658e) || z2) {
                return m33884o(timeline, mediaPeriodId.f42654a, m33885p(timeline, mediaPeriodId.f42654a, mediaPeriodId.f42658e), mediaPeriodInfo.f40695e, mediaPeriodId.f42657d);
            }
            return m33883n(timeline, mediaPeriodId.f42654a, mediaPeriodId.f42658e, iM32378o, mediaPeriodInfo.f40695e, mediaPeriodId.f42657d);
        }
        int i4 = mediaPeriodId.f42655b;
        int iM32367d = this.f40700a.m32367d(i4);
        if (iM32367d == -1) {
            return null;
        }
        int iM32379p = this.f40700a.m32379p(i4, mediaPeriodId.f42656c);
        if (iM32379p < iM32367d) {
            return m33883n(timeline, mediaPeriodId.f42654a, i4, iM32379p, mediaPeriodInfo.f40693c, mediaPeriodId.f42657d);
        }
        long jLongValue = mediaPeriodInfo.f40693c;
        if (jLongValue == C16907C.TIME_UNSET) {
            Timeline.Window window = this.f40701b;
            Timeline.Period period = this.f40700a;
            Pair pairM32360o = timeline.m32360o(window, period, period.f39477d, C16907C.TIME_UNSET, Math.max(0L, j3));
            if (pairM32360o == null) {
                return null;
            }
            jLongValue = ((Long) pairM32360o.second).longValue();
        }
        return m33884o(timeline, mediaPeriodId.f42654a, Math.max(m33885p(timeline, mediaPeriodId.f42654a, mediaPeriodId.f42655b), jLongValue), mediaPeriodInfo.f40693c, mediaPeriodId.f42657d);
    }

    /* JADX INFO: renamed from: m */
    private MediaPeriodInfo m33882m(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4) {
        timeline.mo32285l(mediaPeriodId.f42654a, this.f40700a);
        return mediaPeriodId.m36008c() ? m33883n(timeline, mediaPeriodId.f42654a, mediaPeriodId.f42655b, mediaPeriodId.f42656c, j3, mediaPeriodId.f42657d) : m33884o(timeline, mediaPeriodId.f42654a, j4, j3, mediaPeriodId.f42657d);
    }

    /* JADX INFO: renamed from: n */
    private MediaPeriodInfo m33883n(Timeline timeline, Object obj, int i3, int i4, long j3, long j4) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, i3, i4, j4);
        long jM32368e = timeline.mo32285l(mediaPeriodId.f42654a, this.f40700a).m32368e(mediaPeriodId.f42655b, mediaPeriodId.f42656c);
        long jM32373j = i4 == this.f40700a.m32378o(i3) ? this.f40700a.m32373j() : 0L;
        return new MediaPeriodInfo(mediaPeriodId, (jM32368e == C16907C.TIME_UNSET || jM32373j < jM32368e) ? jM32373j : Math.max(0L, jM32368e - 1), j3, C16907C.TIME_UNSET, jM32368e, this.f40700a.m32385v(mediaPeriodId.f42655b), false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9  */
    /* JADX INFO: renamed from: o */
    private MediaPeriodInfo m33884o(Timeline timeline, Object obj, long j3, long j4, long j5) {
        boolean z2;
        long j6;
        long jM32372i;
        long j7;
        long jMax = j3;
        timeline.mo32285l(obj, this.f40700a);
        int iM32370g = this.f40700a.m32370g(jMax);
        boolean z3 = iM32370g != -1 && this.f40700a.m32384u(iM32370g);
        if (iM32370g == -1) {
            if (this.f40700a.m32369f() > 0) {
                Timeline.Period period = this.f40700a;
                z2 = period.m32385v(period.m32382s());
            }
        } else {
            if (this.f40700a.m32385v(iM32370g)) {
                long jM32372i2 = this.f40700a.m32372i(iM32370g);
                Timeline.Period period2 = this.f40700a;
                if (jM32372i2 == period2.f39478f && period2.m32383t(iM32370g)) {
                    iM32370g = -1;
                }
            }
        }
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, j5, iM32370g);
        boolean zM33887v = m33887v(mediaPeriodId);
        boolean zM33889x = m33889x(timeline, mediaPeriodId);
        boolean zM33888w = m33888w(timeline, mediaPeriodId, zM33887v);
        boolean z4 = (iM32370g == -1 || !this.f40700a.m32385v(iM32370g) || z3) ? false : true;
        if (iM32370g == -1 || z3) {
            if (z2) {
                jM32372i = this.f40700a.f39478f;
            } else {
                j6 = -9223372036854775807L;
            }
            if (j6 != C16907C.TIME_UNSET || j6 == Long.MIN_VALUE) {
                j7 = this.f40700a.f39478f;
            } else {
                j7 = j6;
            }
            if (j7 != C16907C.TIME_UNSET && jMax >= j7) {
                jMax = Math.max(0L, j7 - ((long) ((zM33888w && z2) ? 0 : 1)));
            }
            return new MediaPeriodInfo(mediaPeriodId, jMax, j4, j6, j7, z4, zM33887v, zM33889x, zM33888w);
        }
        jM32372i = this.f40700a.m32372i(iM32370g);
        j6 = jM32372i;
        if (j6 != C16907C.TIME_UNSET) {
            j7 = this.f40700a.f39478f;
        } else {
            j7 = this.f40700a.f39478f;
        }
        if (j7 != C16907C.TIME_UNSET) {
            jMax = Math.max(0L, j7 - ((long) ((zM33888w && z2) ? 0 : 1)));
        }
        return new MediaPeriodInfo(mediaPeriodId, jMax, j4, j6, j7, z4, zM33887v, zM33889x, zM33888w);
    }

    /* JADX INFO: renamed from: p */
    private long m33885p(Timeline timeline, Object obj, int i3) {
        timeline.mo32285l(obj, this.f40700a);
        long jM32372i = this.f40700a.m32372i(i3);
        return jM32372i == Long.MIN_VALUE ? this.f40700a.f39478f : jM32372i + this.f40700a.m32375l(i3);
    }

    /* JADX INFO: renamed from: u */
    private boolean m33886u(Object obj, Timeline timeline) {
        int iM32369f = timeline.mo32285l(obj, this.f40700a).m32369f();
        int iM32382s = this.f40700a.m32382s();
        return iM32369f > 0 && this.f40700a.m32385v(iM32382s) && (iM32369f > 1 || this.f40700a.m32372i(iM32382s) != Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: v */
    private boolean m33887v(MediaSource.MediaPeriodId mediaPeriodId) {
        return !mediaPeriodId.m36008c() && mediaPeriodId.f42658e == -1;
    }

    /* JADX INFO: renamed from: w */
    private boolean m33888w(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, boolean z2) {
        int iMo32281f = timeline.mo32281f(mediaPeriodId.f42654a);
        return !timeline.m32361r(timeline.m32358j(iMo32281f, this.f40700a).f39477d, this.f40701b).f39511k && timeline.m32363v(iMo32281f, this.f40700a, this.f40701b, this.f40705f, this.f40706g) && z2;
    }

    /* JADX INFO: renamed from: x */
    private boolean m33889x(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (m33887v(mediaPeriodId)) {
            return timeline.m32361r(timeline.mo32285l(mediaPeriodId.f42654a, this.f40700a).f39477d, this.f40701b).f39518r == timeline.mo32281f(mediaPeriodId.f42654a);
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private static boolean m33890z(Timeline.Period period) {
        int iM32369f = period.m32369f();
        if (iM32369f == 0) {
            return false;
        }
        if ((iM32369f == 1 && period.m32384u(0)) || !period.m32385v(period.m32382s())) {
            return false;
        }
        long jM32375l = 0;
        if (period.m32371h(0L) != -1) {
            return false;
        }
        if (period.f39478f == 0) {
            return true;
        }
        int i3 = iM32369f - (period.m32384u(iM32369f + (-1)) ? 2 : 1);
        for (int i4 = 0; i4 <= i3; i4++) {
            jM32375l += period.m32375l(i4);
        }
        return period.f39478f <= jM32375l;
    }

    /* JADX INFO: renamed from: C */
    public void m33891C(long j3) {
        MediaPeriodHolder mediaPeriodHolder = this.f40709j;
        if (mediaPeriodHolder != null) {
            mediaPeriodHolder.m33861s(j3);
        }
    }

    /* JADX INFO: renamed from: D */
    public boolean m33892D(MediaPeriodHolder mediaPeriodHolder) {
        Assertions.m32648i(mediaPeriodHolder);
        boolean z2 = false;
        if (mediaPeriodHolder.equals(this.f40709j)) {
            return false;
        }
        this.f40709j = mediaPeriodHolder;
        while (mediaPeriodHolder.m33853j() != null) {
            mediaPeriodHolder = (MediaPeriodHolder) Assertions.m32644e(mediaPeriodHolder.m33853j());
            if (mediaPeriodHolder == this.f40708i) {
                this.f40708i = this.f40707h;
                z2 = true;
            }
            mediaPeriodHolder.m33862t();
            this.f40710k--;
        }
        ((MediaPeriodHolder) Assertions.m32644e(this.f40709j)).m33864w(null);
        m33871B();
        return z2;
    }

    /* JADX INFO: renamed from: F */
    public MediaSource.MediaPeriodId m33893F(Timeline timeline, Object obj, long j3) {
        long jM33873G = m33873G(timeline, obj);
        timeline.mo32285l(obj, this.f40700a);
        timeline.m32361r(this.f40700a.f39477d, this.f40701b);
        boolean z2 = false;
        for (int iMo32281f = timeline.mo32281f(obj); iMo32281f >= this.f40701b.f39517q; iMo32281f--) {
            timeline.mo32284k(iMo32281f, this.f40700a, true);
            boolean z3 = this.f40700a.m32369f() > 0;
            z2 |= z3;
            Timeline.Period period = this.f40700a;
            if (period.m32371h(period.f39478f) != -1) {
                obj = Assertions.m32644e(this.f40700a.f39476c);
            }
            if (z2 && (!z3 || this.f40700a.f39478f != 0)) {
                break;
            }
        }
        return m33872E(timeline, obj, j3, jM33873G, this.f40701b, this.f40700a);
    }

    /* JADX INFO: renamed from: H */
    public boolean m33894H() {
        MediaPeriodHolder mediaPeriodHolder = this.f40709j;
        return mediaPeriodHolder == null || (!mediaPeriodHolder.f40681f.f40699i && mediaPeriodHolder.m33860q() && this.f40709j.f40681f.f40695e != C16907C.TIME_UNSET && this.f40710k < 100);
    }

    /* JADX INFO: renamed from: J */
    public boolean m33895J(Timeline timeline, long j3, long j4) {
        MediaPeriodInfo mediaPeriodInfoM33906t;
        MediaPeriodHolder mediaPeriodHolderM33853j = this.f40707h;
        MediaPeriodHolder mediaPeriodHolder = null;
        while (mediaPeriodHolderM33853j != null) {
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderM33853j.f40681f;
            if (mediaPeriodHolder != null) {
                MediaPeriodInfo mediaPeriodInfoM33880j = m33880j(timeline, mediaPeriodHolder, j3);
                if (mediaPeriodInfoM33880j != null && m33877e(mediaPeriodInfo, mediaPeriodInfoM33880j)) {
                    mediaPeriodInfoM33906t = mediaPeriodInfoM33880j;
                }
                return !m33892D(mediaPeriodHolder);
            }
            mediaPeriodInfoM33906t = m33906t(timeline, mediaPeriodInfo);
            mediaPeriodHolderM33853j.f40681f = mediaPeriodInfoM33906t.m33868a(mediaPeriodInfo.f40693c);
            if (!m33876d(mediaPeriodInfo.f40695e, mediaPeriodInfoM33906t.f40695e)) {
                mediaPeriodHolderM33853j.m33848A();
                long j5 = mediaPeriodInfoM33906t.f40695e;
                return (m33892D(mediaPeriodHolderM33853j) || (mediaPeriodHolderM33853j == this.f40708i && !mediaPeriodHolderM33853j.f40681f.f40696f && ((j4 > Long.MIN_VALUE ? 1 : (j4 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j4 > ((j5 > C16907C.TIME_UNSET ? 1 : (j5 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolderM33853j.m33867z(j5)) ? 1 : (j4 == ((j5 > C16907C.TIME_UNSET ? 1 : (j5 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolderM33853j.m33867z(j5)) ? 0 : -1)) >= 0))) ? false : true;
            }
            mediaPeriodHolder = mediaPeriodHolderM33853j;
            mediaPeriodHolderM33853j = mediaPeriodHolderM33853j.m33853j();
        }
        return true;
    }

    /* JADX INFO: renamed from: K */
    public boolean m33896K(Timeline timeline, int i3) {
        this.f40705f = i3;
        return m33874I(timeline);
    }

    /* JADX INFO: renamed from: L */
    public boolean m33897L(Timeline timeline, boolean z2) {
        this.f40706g = z2;
        return m33874I(timeline);
    }

    /* JADX INFO: renamed from: b */
    public MediaPeriodHolder m33898b() {
        MediaPeriodHolder mediaPeriodHolder = this.f40707h;
        if (mediaPeriodHolder == null) {
            return null;
        }
        if (mediaPeriodHolder == this.f40708i) {
            this.f40708i = mediaPeriodHolder.m33853j();
        }
        this.f40707h.m33862t();
        int i3 = this.f40710k - 1;
        this.f40710k = i3;
        if (i3 == 0) {
            this.f40709j = null;
            MediaPeriodHolder mediaPeriodHolder2 = this.f40707h;
            this.f40711l = mediaPeriodHolder2.f40677b;
            this.f40712m = mediaPeriodHolder2.f40681f.f40691a.f42657d;
        }
        this.f40707h = this.f40707h.m33853j();
        m33871B();
        return this.f40707h;
    }

    /* JADX INFO: renamed from: c */
    public MediaPeriodHolder m33899c() {
        this.f40708i = ((MediaPeriodHolder) Assertions.m32648i(this.f40708i)).m33853j();
        m33871B();
        return (MediaPeriodHolder) Assertions.m32648i(this.f40708i);
    }

    /* JADX INFO: renamed from: f */
    public void m33900f() {
        if (this.f40710k == 0) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM33853j = (MediaPeriodHolder) Assertions.m32648i(this.f40707h);
        this.f40711l = mediaPeriodHolderM33853j.f40677b;
        this.f40712m = mediaPeriodHolderM33853j.f40681f.f40691a.f42657d;
        while (mediaPeriodHolderM33853j != null) {
            mediaPeriodHolderM33853j.m33862t();
            mediaPeriodHolderM33853j = mediaPeriodHolderM33853j.m33853j();
        }
        this.f40707h = null;
        this.f40709j = null;
        this.f40708i = null;
        this.f40710k = 0;
        m33871B();
    }

    /* JADX INFO: renamed from: g */
    public MediaPeriodHolder m33901g(RendererCapabilities[] rendererCapabilitiesArr, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        MediaPeriodHolder mediaPeriodHolder = this.f40709j;
        MediaPeriodHolder mediaPeriodHolder2 = new MediaPeriodHolder(rendererCapabilitiesArr, mediaPeriodHolder == null ? 1000000000000L : (mediaPeriodHolder.m33855l() + this.f40709j.f40681f.f40695e) - mediaPeriodInfo.f40692b, trackSelector, allocator, mediaSourceList, mediaPeriodInfo, trackSelectorResult);
        MediaPeriodHolder mediaPeriodHolder3 = this.f40709j;
        if (mediaPeriodHolder3 != null) {
            mediaPeriodHolder3.m33864w(mediaPeriodHolder2);
        } else {
            this.f40707h = mediaPeriodHolder2;
            this.f40708i = mediaPeriodHolder2;
        }
        this.f40711l = null;
        this.f40709j = mediaPeriodHolder2;
        this.f40710k++;
        m33871B();
        return mediaPeriodHolder2;
    }

    /* JADX INFO: renamed from: l */
    public MediaPeriodHolder m33902l() {
        return this.f40709j;
    }

    /* JADX INFO: renamed from: q */
    public MediaPeriodInfo m33903q(long j3, PlaybackInfo playbackInfo) {
        MediaPeriodHolder mediaPeriodHolder = this.f40709j;
        return mediaPeriodHolder == null ? m33878h(playbackInfo) : m33880j(playbackInfo.f40754a, mediaPeriodHolder, j3);
    }

    /* JADX INFO: renamed from: r */
    public MediaPeriodHolder m33904r() {
        return this.f40707h;
    }

    /* JADX INFO: renamed from: s */
    public MediaPeriodHolder m33905s() {
        return this.f40708i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX INFO: renamed from: t */
    public MediaPeriodInfo m33906t(Timeline timeline, MediaPeriodInfo mediaPeriodInfo) {
        long jM32377n;
        long j3;
        int i3;
        boolean zM32385v;
        int i4;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f40691a;
        boolean zM33887v = m33887v(mediaPeriodId);
        boolean zM33889x = m33889x(timeline, mediaPeriodId);
        boolean zM33888w = m33888w(timeline, mediaPeriodId, zM33887v);
        timeline.mo32285l(mediaPeriodInfo.f40691a.f42654a, this.f40700a);
        long jM32372i = (mediaPeriodId.m36008c() || (i4 = mediaPeriodId.f42658e) == -1) ? -9223372036854775807L : this.f40700a.m32372i(i4);
        if (!mediaPeriodId.m36008c()) {
            if (jM32372i == C16907C.TIME_UNSET || jM32372i == Long.MIN_VALUE) {
                jM32377n = this.f40700a.m32377n();
            } else {
                j3 = jM32372i;
            }
            if (mediaPeriodId.m36008c()) {
                zM32385v = this.f40700a.m32385v(mediaPeriodId.f42655b);
            } else {
                i3 = mediaPeriodId.f42658e;
                if (i3 == -1 && this.f40700a.m32385v(i3)) {
                    zM32385v = true;
                } else {
                    zM32385v = false;
                }
            }
            return new MediaPeriodInfo(mediaPeriodId, mediaPeriodInfo.f40692b, mediaPeriodInfo.f40693c, jM32372i, j3, zM32385v, zM33887v, zM33889x, zM33888w);
        }
        jM32377n = this.f40700a.m32368e(mediaPeriodId.f42655b, mediaPeriodId.f42656c);
        j3 = jM32377n;
        if (mediaPeriodId.m36008c()) {
            zM32385v = this.f40700a.m32385v(mediaPeriodId.f42655b);
        } else {
            i3 = mediaPeriodId.f42658e;
            if (i3 == -1) {
                zM32385v = false;
            } else {
                zM32385v = false;
            }
        }
        return new MediaPeriodInfo(mediaPeriodId, mediaPeriodInfo.f40692b, mediaPeriodInfo.f40693c, jM32372i, j3, zM32385v, zM33887v, zM33889x, zM33888w);
    }

    /* JADX INFO: renamed from: y */
    public boolean m33907y(MediaPeriod mediaPeriod) {
        MediaPeriodHolder mediaPeriodHolder = this.f40709j;
        return mediaPeriodHolder != null && mediaPeriodHolder.f40676a == mediaPeriod;
    }
}
