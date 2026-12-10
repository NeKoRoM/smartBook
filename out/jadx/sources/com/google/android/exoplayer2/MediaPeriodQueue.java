package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class MediaPeriodQueue {

    /* JADX INFO: renamed from: a */
    private final Timeline.Period f73926a;

    /* JADX INFO: renamed from: b */
    private final Timeline.Window f73927b;

    /* JADX INFO: renamed from: c */
    private final AnalyticsCollector f73928c;

    /* JADX INFO: renamed from: d */
    private final HandlerWrapper f73929d;

    /* JADX INFO: renamed from: e */
    private long f73930e;

    /* JADX INFO: renamed from: f */
    private int f73931f;

    /* JADX INFO: renamed from: g */
    private boolean f73932g;

    /* JADX INFO: renamed from: h */
    private MediaPeriodHolder f73933h;

    /* JADX INFO: renamed from: i */
    private MediaPeriodHolder f73934i;

    /* JADX INFO: renamed from: j */
    private MediaPeriodHolder f73935j;

    /* JADX INFO: renamed from: k */
    private int f73936k;

    /* JADX INFO: renamed from: l */
    private Object f73937l;

    /* JADX INFO: renamed from: m */
    private long f73938m;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void m67850A(ImmutableList.Builder builder, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f73928c.mo68319R(builder.m80218m(), mediaPeriodId);
    }

    /* JADX INFO: renamed from: B */
    private void m67851B() {
        final ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (MediaPeriodHolder mediaPeriodHolderM67833j = this.f73933h; mediaPeriodHolderM67833j != null; mediaPeriodHolderM67833j = mediaPeriodHolderM67833j.m67833j()) {
            builderM80202o.mo80186a(mediaPeriodHolderM67833j.f73907f.f73917a);
        }
        MediaPeriodHolder mediaPeriodHolder = this.f73934i;
        final MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolder == null ? null : mediaPeriodHolder.f73907f.f73917a;
        this.f73929d.post(new Runnable() { // from class: com.google.android.exoplayer2.v0
            @Override // java.lang.Runnable
            public final void run() {
                this.f80639b.m67850A(builderM80202o, mediaPeriodId);
            }
        });
    }

    /* JADX INFO: renamed from: E */
    private static MediaSource.MediaPeriodId m67852E(Timeline timeline, Object obj, long j3, long j4, Timeline.Window window, Timeline.Period period) {
        timeline.mo67160l(obj, period);
        timeline.m68260r(period.f74234d, window);
        Object objM73586e = obj;
        for (int iMo67156f = timeline.mo67156f(obj); m67870z(period) && iMo67156f <= window.f74275r; iMo67156f++) {
            timeline.mo67159k(iMo67156f, period, true);
            objM73586e = Assertions.m73586e(period.f74233c);
        }
        timeline.mo67160l(objM73586e, period);
        int iM68270h = period.m68270h(j3);
        return iM68270h == -1 ? new MediaSource.MediaPeriodId(objM73586e, j4, period.m68269g(j3)) : new MediaSource.MediaPeriodId(objM73586e, iM68270h, period.m68277o(iM68270h), j4);
    }

    /* JADX INFO: renamed from: G */
    private long m67853G(Timeline timeline, Object obj) {
        int iMo67156f;
        int i3 = timeline.mo67160l(obj, this.f73926a).f74234d;
        Object obj2 = this.f73937l;
        if (obj2 != null && (iMo67156f = timeline.mo67156f(obj2)) != -1 && timeline.m68257j(iMo67156f, this.f73926a).f74234d == i3) {
            return this.f73938m;
        }
        for (MediaPeriodHolder mediaPeriodHolderM67833j = this.f73933h; mediaPeriodHolderM67833j != null; mediaPeriodHolderM67833j = mediaPeriodHolderM67833j.m67833j()) {
            if (mediaPeriodHolderM67833j.f73903b.equals(obj)) {
                return mediaPeriodHolderM67833j.f73907f.f73917a.f77058d;
            }
        }
        for (MediaPeriodHolder mediaPeriodHolderM67833j2 = this.f73933h; mediaPeriodHolderM67833j2 != null; mediaPeriodHolderM67833j2 = mediaPeriodHolderM67833j2.m67833j()) {
            int iMo67156f2 = timeline.mo67156f(mediaPeriodHolderM67833j2.f73903b);
            if (iMo67156f2 != -1 && timeline.m68257j(iMo67156f2, this.f73926a).f74234d == i3) {
                return mediaPeriodHolderM67833j2.f73907f.f73917a.f77058d;
            }
        }
        long j3 = this.f73930e;
        this.f73930e = 1 + j3;
        if (this.f73933h == null) {
            this.f73937l = obj;
            this.f73938m = j3;
        }
        return j3;
    }

    /* JADX INFO: renamed from: I */
    private boolean m67854I(Timeline timeline) {
        MediaPeriodHolder mediaPeriodHolderM67833j = this.f73933h;
        if (mediaPeriodHolderM67833j == null) {
            return true;
        }
        int iMo67156f = timeline.mo67156f(mediaPeriodHolderM67833j.f73903b);
        while (true) {
            iMo67156f = timeline.m68256h(iMo67156f, this.f73926a, this.f73927b, this.f73931f, this.f73932g);
            while (mediaPeriodHolderM67833j.m67833j() != null && !mediaPeriodHolderM67833j.f73907f.f73923g) {
                mediaPeriodHolderM67833j = mediaPeriodHolderM67833j.m67833j();
            }
            MediaPeriodHolder mediaPeriodHolderM67833j2 = mediaPeriodHolderM67833j.m67833j();
            if (iMo67156f == -1 || mediaPeriodHolderM67833j2 == null || timeline.mo67156f(mediaPeriodHolderM67833j2.f73903b) != iMo67156f) {
                break;
            }
            mediaPeriodHolderM67833j = mediaPeriodHolderM67833j2;
        }
        boolean zM67872D = m67872D(mediaPeriodHolderM67833j);
        mediaPeriodHolderM67833j.f73907f = m67886t(timeline, mediaPeriodHolderM67833j.f73907f);
        return !zM67872D;
    }

    /* JADX INFO: renamed from: d */
    private boolean m67856d(long j3, long j4) {
        return j3 == C16907C.TIME_UNSET || j3 == j4;
    }

    /* JADX INFO: renamed from: e */
    private boolean m67857e(MediaPeriodInfo mediaPeriodInfo, MediaPeriodInfo mediaPeriodInfo2) {
        return mediaPeriodInfo.f73918b == mediaPeriodInfo2.f73918b && mediaPeriodInfo.f73917a.equals(mediaPeriodInfo2.f73917a);
    }

    /* JADX INFO: renamed from: h */
    private MediaPeriodInfo m67858h(PlaybackInfo playbackInfo) {
        return m67862m(playbackInfo.f73992a, playbackInfo.f73993b, playbackInfo.f73994c, playbackInfo.f74009r);
    }

    /* JADX INFO: renamed from: i */
    private MediaPeriodInfo m67859i(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j3) {
        long j4;
        long j5;
        Object obj;
        long j6;
        long j7;
        long j8;
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f73907f;
        int iM68256h = timeline.m68256h(timeline.mo67156f(mediaPeriodInfo.f73917a.f77055a), this.f73926a, this.f73927b, this.f73931f, this.f73932g);
        if (iM68256h == -1) {
            return null;
        }
        int i3 = timeline.mo67159k(iM68256h, this.f73926a, true).f74234d;
        Object objM73586e = Assertions.m73586e(this.f73926a.f74233c);
        long j9 = mediaPeriodInfo.f73917a.f77058d;
        if (timeline.m68260r(i3, this.f73927b).f74274q == iM68256h) {
            Pair pairM68259o = timeline.m68259o(this.f73927b, this.f73926a, i3, C16907C.TIME_UNSET, Math.max(0L, j3));
            if (pairM68259o == null) {
                return null;
            }
            Object obj2 = pairM68259o.first;
            long jLongValue = ((Long) pairM68259o.second).longValue();
            MediaPeriodHolder mediaPeriodHolderM67833j = mediaPeriodHolder.m67833j();
            if (mediaPeriodHolderM67833j == null || !mediaPeriodHolderM67833j.f73903b.equals(obj2)) {
                j8 = this.f73930e;
                this.f73930e = 1 + j8;
            } else {
                j8 = mediaPeriodHolderM67833j.f73907f.f73917a.f77058d;
            }
            j4 = j8;
            j5 = -9223372036854775807L;
            obj = obj2;
            j6 = jLongValue;
        } else {
            j4 = j9;
            j5 = 0;
            obj = objM73586e;
            j6 = 0;
        }
        MediaSource.MediaPeriodId mediaPeriodIdM67852E = m67852E(timeline, obj, j6, j4, this.f73927b, this.f73926a);
        if (j5 == C16907C.TIME_UNSET || mediaPeriodInfo.f73919c == C16907C.TIME_UNSET) {
            j7 = j6;
        } else {
            boolean zM67866u = m67866u(mediaPeriodInfo.f73917a.f77055a, timeline);
            if (mediaPeriodIdM67852E.m70807c() && zM67866u) {
                j5 = mediaPeriodInfo.f73919c;
            } else if (zM67866u) {
                j7 = mediaPeriodInfo.f73919c;
            }
            j7 = j6;
        }
        return m67862m(timeline, mediaPeriodIdM67852E, j5, j7);
    }

    /* JADX INFO: renamed from: j */
    private MediaPeriodInfo m67860j(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j3) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f73907f;
        long jM67835l = (mediaPeriodHolder.m67835l() + mediaPeriodInfo.f73921e) - j3;
        return mediaPeriodInfo.f73923g ? m67859i(timeline, mediaPeriodHolder, jM67835l) : m67861k(timeline, mediaPeriodHolder, jM67835l);
    }

    /* JADX INFO: renamed from: k */
    private MediaPeriodInfo m67861k(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j3) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f73907f;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f73917a;
        timeline.mo67160l(mediaPeriodId.f77055a, this.f73926a);
        if (!mediaPeriodId.m70807c()) {
            int i3 = mediaPeriodId.f77059e;
            if (i3 != -1 && this.f73926a.m68283u(i3)) {
                return m67859i(timeline, mediaPeriodHolder, j3);
            }
            int iM68277o = this.f73926a.m68277o(mediaPeriodId.f77059e);
            boolean z2 = this.f73926a.m68284v(mediaPeriodId.f77059e) && this.f73926a.m68273k(mediaPeriodId.f77059e, iM68277o) == 3;
            if (iM68277o == this.f73926a.m68266d(mediaPeriodId.f77059e) || z2) {
                return m67864o(timeline, mediaPeriodId.f77055a, m67865p(timeline, mediaPeriodId.f77055a, mediaPeriodId.f77059e), mediaPeriodInfo.f73921e, mediaPeriodId.f77058d);
            }
            return m67863n(timeline, mediaPeriodId.f77055a, mediaPeriodId.f77059e, iM68277o, mediaPeriodInfo.f73921e, mediaPeriodId.f77058d);
        }
        int i4 = mediaPeriodId.f77056b;
        int iM68266d = this.f73926a.m68266d(i4);
        if (iM68266d == -1) {
            return null;
        }
        int iM68278p = this.f73926a.m68278p(i4, mediaPeriodId.f77057c);
        if (iM68278p < iM68266d) {
            return m67863n(timeline, mediaPeriodId.f77055a, i4, iM68278p, mediaPeriodInfo.f73919c, mediaPeriodId.f77058d);
        }
        long jLongValue = mediaPeriodInfo.f73919c;
        if (jLongValue == C16907C.TIME_UNSET) {
            Timeline.Window window = this.f73927b;
            Timeline.Period period = this.f73926a;
            Pair pairM68259o = timeline.m68259o(window, period, period.f74234d, C16907C.TIME_UNSET, Math.max(0L, j3));
            if (pairM68259o == null) {
                return null;
            }
            jLongValue = ((Long) pairM68259o.second).longValue();
        }
        return m67864o(timeline, mediaPeriodId.f77055a, Math.max(m67865p(timeline, mediaPeriodId.f77055a, mediaPeriodId.f77056b), jLongValue), mediaPeriodInfo.f73919c, mediaPeriodId.f77058d);
    }

    /* JADX INFO: renamed from: m */
    private MediaPeriodInfo m67862m(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3, long j4) {
        timeline.mo67160l(mediaPeriodId.f77055a, this.f73926a);
        return mediaPeriodId.m70807c() ? m67863n(timeline, mediaPeriodId.f77055a, mediaPeriodId.f77056b, mediaPeriodId.f77057c, j3, mediaPeriodId.f77058d) : m67864o(timeline, mediaPeriodId.f77055a, j4, j3, mediaPeriodId.f77058d);
    }

    /* JADX INFO: renamed from: n */
    private MediaPeriodInfo m67863n(Timeline timeline, Object obj, int i3, int i4, long j3, long j4) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, i3, i4, j4);
        long jM68267e = timeline.mo67160l(mediaPeriodId.f77055a, this.f73926a).m68267e(mediaPeriodId.f77056b, mediaPeriodId.f77057c);
        long jM68272j = i4 == this.f73926a.m68277o(i3) ? this.f73926a.m68272j() : 0L;
        return new MediaPeriodInfo(mediaPeriodId, (jM68267e == C16907C.TIME_UNSET || jM68272j < jM68267e) ? jM68272j : Math.max(0L, jM68267e - 1), j3, C16907C.TIME_UNSET, jM68267e, this.f73926a.m68284v(mediaPeriodId.f77056b), false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9  */
    /* JADX INFO: renamed from: o */
    private MediaPeriodInfo m67864o(Timeline timeline, Object obj, long j3, long j4, long j5) {
        boolean z2;
        long j6;
        long jM68271i;
        long j7;
        long jMax = j3;
        timeline.mo67160l(obj, this.f73926a);
        int iM68269g = this.f73926a.m68269g(jMax);
        boolean z3 = iM68269g != -1 && this.f73926a.m68283u(iM68269g);
        if (iM68269g == -1) {
            if (this.f73926a.m68268f() > 0) {
                Timeline.Period period = this.f73926a;
                z2 = period.m68284v(period.m68281s());
            }
        } else {
            if (this.f73926a.m68284v(iM68269g)) {
                long jM68271i2 = this.f73926a.m68271i(iM68269g);
                Timeline.Period period2 = this.f73926a;
                if (jM68271i2 == period2.f74235f && period2.m68282t(iM68269g)) {
                    iM68269g = -1;
                }
            }
        }
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, j5, iM68269g);
        boolean zM67867v = m67867v(mediaPeriodId);
        boolean zM67869x = m67869x(timeline, mediaPeriodId);
        boolean zM67868w = m67868w(timeline, mediaPeriodId, zM67867v);
        boolean z4 = (iM68269g == -1 || !this.f73926a.m68284v(iM68269g) || z3) ? false : true;
        if (iM68269g == -1 || z3) {
            if (z2) {
                jM68271i = this.f73926a.f74235f;
            } else {
                j6 = -9223372036854775807L;
            }
            if (j6 != C16907C.TIME_UNSET || j6 == Long.MIN_VALUE) {
                j7 = this.f73926a.f74235f;
            } else {
                j7 = j6;
            }
            if (j7 != C16907C.TIME_UNSET && jMax >= j7) {
                jMax = Math.max(0L, j7 - ((long) ((zM67868w && z2) ? 0 : 1)));
            }
            return new MediaPeriodInfo(mediaPeriodId, jMax, j4, j6, j7, z4, zM67867v, zM67869x, zM67868w);
        }
        jM68271i = this.f73926a.m68271i(iM68269g);
        j6 = jM68271i;
        if (j6 != C16907C.TIME_UNSET) {
            j7 = this.f73926a.f74235f;
        } else {
            j7 = this.f73926a.f74235f;
        }
        if (j7 != C16907C.TIME_UNSET) {
            jMax = Math.max(0L, j7 - ((long) ((zM67868w && z2) ? 0 : 1)));
        }
        return new MediaPeriodInfo(mediaPeriodId, jMax, j4, j6, j7, z4, zM67867v, zM67869x, zM67868w);
    }

    /* JADX INFO: renamed from: p */
    private long m67865p(Timeline timeline, Object obj, int i3) {
        timeline.mo67160l(obj, this.f73926a);
        long jM68271i = this.f73926a.m68271i(i3);
        return jM68271i == Long.MIN_VALUE ? this.f73926a.f74235f : jM68271i + this.f73926a.m68274l(i3);
    }

    /* JADX INFO: renamed from: u */
    private boolean m67866u(Object obj, Timeline timeline) {
        int iM68268f = timeline.mo67160l(obj, this.f73926a).m68268f();
        int iM68281s = this.f73926a.m68281s();
        return iM68268f > 0 && this.f73926a.m68284v(iM68281s) && (iM68268f > 1 || this.f73926a.m68271i(iM68281s) != Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: v */
    private boolean m67867v(MediaSource.MediaPeriodId mediaPeriodId) {
        return !mediaPeriodId.m70807c() && mediaPeriodId.f77059e == -1;
    }

    /* JADX INFO: renamed from: w */
    private boolean m67868w(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, boolean z2) {
        int iMo67156f = timeline.mo67156f(mediaPeriodId.f77055a);
        return !timeline.m68260r(timeline.m68257j(iMo67156f, this.f73926a).f74234d, this.f73927b).f74268k && timeline.m68262v(iMo67156f, this.f73926a, this.f73927b, this.f73931f, this.f73932g) && z2;
    }

    /* JADX INFO: renamed from: x */
    private boolean m67869x(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (m67867v(mediaPeriodId)) {
            return timeline.m68260r(timeline.mo67160l(mediaPeriodId.f77055a, this.f73926a).f74234d, this.f73927b).f74275r == timeline.mo67156f(mediaPeriodId.f77055a);
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private static boolean m67870z(Timeline.Period period) {
        int iM68268f = period.m68268f();
        if (iM68268f == 0) {
            return false;
        }
        if ((iM68268f == 1 && period.m68283u(0)) || !period.m68284v(period.m68281s())) {
            return false;
        }
        long jM68274l = 0;
        if (period.m68270h(0L) != -1) {
            return false;
        }
        if (period.f74235f == 0) {
            return true;
        }
        int i3 = iM68268f - (period.m68283u(iM68268f + (-1)) ? 2 : 1);
        for (int i4 = 0; i4 <= i3; i4++) {
            jM68274l += period.m68274l(i4);
        }
        return period.f74235f <= jM68274l;
    }

    /* JADX INFO: renamed from: C */
    public void m67871C(long j3) {
        MediaPeriodHolder mediaPeriodHolder = this.f73935j;
        if (mediaPeriodHolder != null) {
            mediaPeriodHolder.m67841s(j3);
        }
    }

    /* JADX INFO: renamed from: D */
    public boolean m67872D(MediaPeriodHolder mediaPeriodHolder) {
        boolean z2 = false;
        Assertions.m73588g(mediaPeriodHolder != null);
        if (mediaPeriodHolder.equals(this.f73935j)) {
            return false;
        }
        this.f73935j = mediaPeriodHolder;
        while (mediaPeriodHolder.m67833j() != null) {
            mediaPeriodHolder = mediaPeriodHolder.m67833j();
            if (mediaPeriodHolder == this.f73934i) {
                this.f73934i = this.f73933h;
                z2 = true;
            }
            mediaPeriodHolder.m67842t();
            this.f73936k--;
        }
        this.f73935j.m67844w(null);
        m67851B();
        return z2;
    }

    /* JADX INFO: renamed from: F */
    public MediaSource.MediaPeriodId m67873F(Timeline timeline, Object obj, long j3) {
        long jM67853G = m67853G(timeline, obj);
        timeline.mo67160l(obj, this.f73926a);
        timeline.m68260r(this.f73926a.f74234d, this.f73927b);
        boolean z2 = false;
        for (int iMo67156f = timeline.mo67156f(obj); iMo67156f >= this.f73927b.f74274q; iMo67156f--) {
            timeline.mo67159k(iMo67156f, this.f73926a, true);
            boolean z3 = this.f73926a.m68268f() > 0;
            z2 |= z3;
            Timeline.Period period = this.f73926a;
            if (period.m68270h(period.f74235f) != -1) {
                obj = Assertions.m73586e(this.f73926a.f74233c);
            }
            if (z2 && (!z3 || this.f73926a.f74235f != 0)) {
                break;
            }
        }
        return m67852E(timeline, obj, j3, jM67853G, this.f73927b, this.f73926a);
    }

    /* JADX INFO: renamed from: H */
    public boolean m67874H() {
        MediaPeriodHolder mediaPeriodHolder = this.f73935j;
        return mediaPeriodHolder == null || (!mediaPeriodHolder.f73907f.f73925i && mediaPeriodHolder.m67840q() && this.f73935j.f73907f.f73921e != C16907C.TIME_UNSET && this.f73936k < 100);
    }

    /* JADX INFO: renamed from: J */
    public boolean m67875J(Timeline timeline, long j3, long j4) {
        MediaPeriodInfo mediaPeriodInfoM67886t;
        MediaPeriodHolder mediaPeriodHolderM67833j = this.f73933h;
        MediaPeriodHolder mediaPeriodHolder = null;
        while (mediaPeriodHolderM67833j != null) {
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderM67833j.f73907f;
            if (mediaPeriodHolder != null) {
                MediaPeriodInfo mediaPeriodInfoM67860j = m67860j(timeline, mediaPeriodHolder, j3);
                if (mediaPeriodInfoM67860j != null && m67857e(mediaPeriodInfo, mediaPeriodInfoM67860j)) {
                    mediaPeriodInfoM67886t = mediaPeriodInfoM67860j;
                }
                return !m67872D(mediaPeriodHolder);
            }
            mediaPeriodInfoM67886t = m67886t(timeline, mediaPeriodInfo);
            mediaPeriodHolderM67833j.f73907f = mediaPeriodInfoM67886t.m67848a(mediaPeriodInfo.f73919c);
            if (!m67856d(mediaPeriodInfo.f73921e, mediaPeriodInfoM67886t.f73921e)) {
                mediaPeriodHolderM67833j.m67828A();
                long j5 = mediaPeriodInfoM67886t.f73921e;
                return (m67872D(mediaPeriodHolderM67833j) || (mediaPeriodHolderM67833j == this.f73934i && !mediaPeriodHolderM67833j.f73907f.f73922f && ((j4 > Long.MIN_VALUE ? 1 : (j4 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j4 > ((j5 > C16907C.TIME_UNSET ? 1 : (j5 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolderM67833j.m67847z(j5)) ? 1 : (j4 == ((j5 > C16907C.TIME_UNSET ? 1 : (j5 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolderM67833j.m67847z(j5)) ? 0 : -1)) >= 0))) ? false : true;
            }
            mediaPeriodHolder = mediaPeriodHolderM67833j;
            mediaPeriodHolderM67833j = mediaPeriodHolderM67833j.m67833j();
        }
        return true;
    }

    /* JADX INFO: renamed from: K */
    public boolean m67876K(Timeline timeline, int i3) {
        this.f73931f = i3;
        return m67854I(timeline);
    }

    /* JADX INFO: renamed from: L */
    public boolean m67877L(Timeline timeline, boolean z2) {
        this.f73932g = z2;
        return m67854I(timeline);
    }

    /* JADX INFO: renamed from: b */
    public MediaPeriodHolder m67878b() {
        MediaPeriodHolder mediaPeriodHolder = this.f73933h;
        if (mediaPeriodHolder == null) {
            return null;
        }
        if (mediaPeriodHolder == this.f73934i) {
            this.f73934i = mediaPeriodHolder.m67833j();
        }
        this.f73933h.m67842t();
        int i3 = this.f73936k - 1;
        this.f73936k = i3;
        if (i3 == 0) {
            this.f73935j = null;
            MediaPeriodHolder mediaPeriodHolder2 = this.f73933h;
            this.f73937l = mediaPeriodHolder2.f73903b;
            this.f73938m = mediaPeriodHolder2.f73907f.f73917a.f77058d;
        }
        this.f73933h = this.f73933h.m67833j();
        m67851B();
        return this.f73933h;
    }

    /* JADX INFO: renamed from: c */
    public MediaPeriodHolder m67879c() {
        MediaPeriodHolder mediaPeriodHolder = this.f73934i;
        Assertions.m73588g((mediaPeriodHolder == null || mediaPeriodHolder.m67833j() == null) ? false : true);
        this.f73934i = this.f73934i.m67833j();
        m67851B();
        return this.f73934i;
    }

    /* JADX INFO: renamed from: f */
    public void m67880f() {
        if (this.f73936k == 0) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM67833j = (MediaPeriodHolder) Assertions.m73590i(this.f73933h);
        this.f73937l = mediaPeriodHolderM67833j.f73903b;
        this.f73938m = mediaPeriodHolderM67833j.f73907f.f73917a.f77058d;
        while (mediaPeriodHolderM67833j != null) {
            mediaPeriodHolderM67833j.m67842t();
            mediaPeriodHolderM67833j = mediaPeriodHolderM67833j.m67833j();
        }
        this.f73933h = null;
        this.f73935j = null;
        this.f73934i = null;
        this.f73936k = 0;
        m67851B();
    }

    /* JADX INFO: renamed from: g */
    public MediaPeriodHolder m67881g(RendererCapabilities[] rendererCapabilitiesArr, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        MediaPeriodHolder mediaPeriodHolder = this.f73935j;
        MediaPeriodHolder mediaPeriodHolder2 = new MediaPeriodHolder(rendererCapabilitiesArr, mediaPeriodHolder == null ? 1000000000000L : (mediaPeriodHolder.m67835l() + this.f73935j.f73907f.f73921e) - mediaPeriodInfo.f73918b, trackSelector, allocator, mediaSourceList, mediaPeriodInfo, trackSelectorResult);
        MediaPeriodHolder mediaPeriodHolder3 = this.f73935j;
        if (mediaPeriodHolder3 != null) {
            mediaPeriodHolder3.m67844w(mediaPeriodHolder2);
        } else {
            this.f73933h = mediaPeriodHolder2;
            this.f73934i = mediaPeriodHolder2;
        }
        this.f73937l = null;
        this.f73935j = mediaPeriodHolder2;
        this.f73936k++;
        m67851B();
        return mediaPeriodHolder2;
    }

    /* JADX INFO: renamed from: l */
    public MediaPeriodHolder m67882l() {
        return this.f73935j;
    }

    /* JADX INFO: renamed from: q */
    public MediaPeriodInfo m67883q(long j3, PlaybackInfo playbackInfo) {
        MediaPeriodHolder mediaPeriodHolder = this.f73935j;
        return mediaPeriodHolder == null ? m67858h(playbackInfo) : m67860j(playbackInfo.f73992a, mediaPeriodHolder, j3);
    }

    /* JADX INFO: renamed from: r */
    public MediaPeriodHolder m67884r() {
        return this.f73933h;
    }

    /* JADX INFO: renamed from: s */
    public MediaPeriodHolder m67885s() {
        return this.f73934i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX INFO: renamed from: t */
    public MediaPeriodInfo m67886t(Timeline timeline, MediaPeriodInfo mediaPeriodInfo) {
        long jM68276n;
        long j3;
        int i3;
        boolean zM68284v;
        int i4;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f73917a;
        boolean zM67867v = m67867v(mediaPeriodId);
        boolean zM67869x = m67869x(timeline, mediaPeriodId);
        boolean zM67868w = m67868w(timeline, mediaPeriodId, zM67867v);
        timeline.mo67160l(mediaPeriodInfo.f73917a.f77055a, this.f73926a);
        long jM68271i = (mediaPeriodId.m70807c() || (i4 = mediaPeriodId.f77059e) == -1) ? -9223372036854775807L : this.f73926a.m68271i(i4);
        if (!mediaPeriodId.m70807c()) {
            if (jM68271i == C16907C.TIME_UNSET || jM68271i == Long.MIN_VALUE) {
                jM68276n = this.f73926a.m68276n();
            } else {
                j3 = jM68271i;
            }
            if (mediaPeriodId.m70807c()) {
                zM68284v = this.f73926a.m68284v(mediaPeriodId.f77056b);
            } else {
                i3 = mediaPeriodId.f77059e;
                if (i3 == -1 && this.f73926a.m68284v(i3)) {
                    zM68284v = true;
                } else {
                    zM68284v = false;
                }
            }
            return new MediaPeriodInfo(mediaPeriodId, mediaPeriodInfo.f73918b, mediaPeriodInfo.f73919c, jM68271i, j3, zM68284v, zM67867v, zM67869x, zM67868w);
        }
        jM68276n = this.f73926a.m68267e(mediaPeriodId.f77056b, mediaPeriodId.f77057c);
        j3 = jM68276n;
        if (mediaPeriodId.m70807c()) {
            zM68284v = this.f73926a.m68284v(mediaPeriodId.f77056b);
        } else {
            i3 = mediaPeriodId.f77059e;
            if (i3 == -1) {
                zM68284v = false;
            } else {
                zM68284v = false;
            }
        }
        return new MediaPeriodInfo(mediaPeriodId, mediaPeriodInfo.f73918b, mediaPeriodInfo.f73919c, jM68271i, j3, zM68284v, zM67867v, zM67869x, zM67868w);
    }

    /* JADX INFO: renamed from: y */
    public boolean m67887y(MediaPeriod mediaPeriod) {
        MediaPeriodHolder mediaPeriodHolder = this.f73935j;
        return mediaPeriodHolder != null && mediaPeriodHolder.f73902a == mediaPeriod;
    }
}
