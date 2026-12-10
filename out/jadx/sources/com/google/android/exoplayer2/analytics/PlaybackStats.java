package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class PlaybackStats {

    /* JADX INFO: renamed from: O */
    public static final PlaybackStats f74366O = m68573a(new PlaybackStats[0]);

    /* JADX INFO: renamed from: A */
    public final int f74367A;

    /* JADX INFO: renamed from: B */
    public final long f74368B;

    /* JADX INFO: renamed from: C */
    public final int f74369C;

    /* JADX INFO: renamed from: D */
    public final long f74370D;

    /* JADX INFO: renamed from: E */
    public final long f74371E;

    /* JADX INFO: renamed from: F */
    public final long f74372F;

    /* JADX INFO: renamed from: G */
    public final long f74373G;

    /* JADX INFO: renamed from: H */
    public final long f74374H;

    /* JADX INFO: renamed from: I */
    public final int f74375I;

    /* JADX INFO: renamed from: J */
    public final int f74376J;

    /* JADX INFO: renamed from: K */
    public final int f74377K;

    /* JADX INFO: renamed from: L */
    public final List f74378L;

    /* JADX INFO: renamed from: M */
    public final List f74379M;

    /* JADX INFO: renamed from: N */
    private final long[] f74380N;

    /* JADX INFO: renamed from: a */
    public final int f74381a;

    /* JADX INFO: renamed from: b */
    public final List f74382b;

    /* JADX INFO: renamed from: c */
    public final List f74383c;

    /* JADX INFO: renamed from: d */
    public final long f74384d;

    /* JADX INFO: renamed from: e */
    public final int f74385e;

    /* JADX INFO: renamed from: f */
    public final int f74386f;

    /* JADX INFO: renamed from: g */
    public final int f74387g;

    /* JADX INFO: renamed from: h */
    public final int f74388h;

    /* JADX INFO: renamed from: i */
    public final long f74389i;

    /* JADX INFO: renamed from: j */
    public final int f74390j;

    /* JADX INFO: renamed from: k */
    public final int f74391k;

    /* JADX INFO: renamed from: l */
    public final int f74392l;

    /* JADX INFO: renamed from: m */
    public final int f74393m;

    /* JADX INFO: renamed from: n */
    public final int f74394n;

    /* JADX INFO: renamed from: o */
    public final long f74395o;

    /* JADX INFO: renamed from: p */
    public final int f74396p;

    /* JADX INFO: renamed from: q */
    public final List f74397q;

    /* JADX INFO: renamed from: r */
    public final List f74398r;

    /* JADX INFO: renamed from: s */
    public final long f74399s;

    /* JADX INFO: renamed from: t */
    public final long f74400t;

    /* JADX INFO: renamed from: u */
    public final long f74401u;

    /* JADX INFO: renamed from: v */
    public final long f74402v;

    /* JADX INFO: renamed from: w */
    public final long f74403w;

    /* JADX INFO: renamed from: x */
    public final long f74404x;

    /* JADX INFO: renamed from: y */
    public final int f74405y;

    /* JADX INFO: renamed from: z */
    public final int f74406z;

    /* JADX INFO: loaded from: classes.dex */
    public static final class EventTimeAndException {

        /* JADX INFO: renamed from: a */
        public final AnalyticsListener.EventTime f74407a;

        /* JADX INFO: renamed from: b */
        public final Exception f74408b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndException.class != obj.getClass()) {
                return false;
            }
            EventTimeAndException eventTimeAndException = (EventTimeAndException) obj;
            if (this.f74407a.equals(eventTimeAndException.f74407a)) {
                return this.f74408b.equals(eventTimeAndException.f74408b);
            }
            return false;
        }

        public int hashCode() {
            return (this.f74407a.hashCode() * 31) + this.f74408b.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class EventTimeAndFormat {

        /* JADX INFO: renamed from: a */
        public final AnalyticsListener.EventTime f74409a;

        /* JADX INFO: renamed from: b */
        public final Format f74410b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndFormat.class != obj.getClass()) {
                return false;
            }
            EventTimeAndFormat eventTimeAndFormat = (EventTimeAndFormat) obj;
            if (!this.f74409a.equals(eventTimeAndFormat.f74409a)) {
                return false;
            }
            Format format = this.f74410b;
            Format format2 = eventTimeAndFormat.f74410b;
            if (format != null) {
                return format.equals(format2);
            }
            return format2 == null;
        }

        public int hashCode() {
            int iHashCode = this.f74409a.hashCode() * 31;
            Format format = this.f74410b;
            return iHashCode + (format != null ? format.hashCode() : 0);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class EventTimeAndPlaybackState {

        /* JADX INFO: renamed from: a */
        public final AnalyticsListener.EventTime f74411a;

        /* JADX INFO: renamed from: b */
        public final int f74412b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndPlaybackState.class != obj.getClass()) {
                return false;
            }
            EventTimeAndPlaybackState eventTimeAndPlaybackState = (EventTimeAndPlaybackState) obj;
            if (this.f74412b != eventTimeAndPlaybackState.f74412b) {
                return false;
            }
            return this.f74411a.equals(eventTimeAndPlaybackState.f74411a);
        }

        public int hashCode() {
            return (this.f74411a.hashCode() * 31) + this.f74412b;
        }
    }

    PlaybackStats(int i3, long[] jArr, List list, List list2, long j3, int i4, int i5, int i6, int i7, long j4, int i8, int i9, int i10, int i11, int i12, long j5, int i13, List list3, List list4, long j6, long j7, long j8, long j9, long j10, long j11, int i14, int i15, int i16, long j12, int i17, long j13, long j14, long j15, long j16, long j17, int i18, int i19, int i20, List list5, List list6) {
        this.f74381a = i3;
        this.f74380N = jArr;
        this.f74382b = Collections.unmodifiableList(list);
        this.f74383c = Collections.unmodifiableList(list2);
        this.f74384d = j3;
        this.f74385e = i4;
        this.f74386f = i5;
        this.f74387g = i6;
        this.f74388h = i7;
        this.f74389i = j4;
        this.f74390j = i8;
        this.f74391k = i9;
        this.f74392l = i10;
        this.f74393m = i11;
        this.f74394n = i12;
        this.f74395o = j5;
        this.f74396p = i13;
        this.f74397q = Collections.unmodifiableList(list3);
        this.f74398r = Collections.unmodifiableList(list4);
        this.f74399s = j6;
        this.f74400t = j7;
        this.f74401u = j8;
        this.f74402v = j9;
        this.f74403w = j10;
        this.f74404x = j11;
        this.f74405y = i14;
        this.f74406z = i15;
        this.f74367A = i16;
        this.f74368B = j12;
        this.f74369C = i17;
        this.f74370D = j13;
        this.f74371E = j14;
        this.f74372F = j15;
        this.f74373G = j16;
        this.f74374H = j17;
        this.f74375I = i18;
        this.f74376J = i19;
        this.f74377K = i20;
        this.f74378L = Collections.unmodifiableList(list5);
        this.f74379M = Collections.unmodifiableList(list6);
    }

    /* JADX INFO: renamed from: a */
    public static PlaybackStats m68573a(PlaybackStats... playbackStatsArr) {
        int i3;
        int i4 = 16;
        long[] jArr = new long[16];
        int length = playbackStatsArr.length;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = -1;
        long jMax = C16907C.TIME_UNSET;
        long jMin = C16907C.TIME_UNSET;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        long j13 = C16907C.TIME_UNSET;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        long j14 = -1;
        int i20 = 0;
        long j15 = -1;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i5 < length) {
            PlaybackStats playbackStats = playbackStatsArr[i5];
            i6 += playbackStats.f74381a;
            for (int i24 = 0; i24 < i4; i24++) {
                jArr[i24] = jArr[i24] + playbackStats.f74380N[i24];
            }
            if (jMin == C16907C.TIME_UNSET) {
                jMin = playbackStats.f74384d;
                i3 = length;
            } else {
                i3 = length;
                long j16 = playbackStats.f74384d;
                if (j16 != C16907C.TIME_UNSET) {
                    jMin = Math.min(jMin, j16);
                }
            }
            i8 += playbackStats.f74385e;
            i9 += playbackStats.f74386f;
            i10 += playbackStats.f74387g;
            i11 += playbackStats.f74388h;
            if (j13 == C16907C.TIME_UNSET) {
                j13 = playbackStats.f74389i;
            } else {
                long j17 = playbackStats.f74389i;
                if (j17 != C16907C.TIME_UNSET) {
                    j13 += j17;
                }
            }
            i12 += playbackStats.f74390j;
            i13 += playbackStats.f74391k;
            i14 += playbackStats.f74392l;
            i15 += playbackStats.f74393m;
            i16 += playbackStats.f74394n;
            if (jMax == C16907C.TIME_UNSET) {
                jMax = playbackStats.f74395o;
            } else {
                long j18 = playbackStats.f74395o;
                if (j18 != C16907C.TIME_UNSET) {
                    jMax = Math.max(jMax, j18);
                }
            }
            i17 += playbackStats.f74396p;
            j3 += playbackStats.f74399s;
            j4 += playbackStats.f74400t;
            j5 += playbackStats.f74401u;
            j6 += playbackStats.f74402v;
            j7 += playbackStats.f74403w;
            j8 += playbackStats.f74404x;
            i18 += playbackStats.f74405y;
            i19 += playbackStats.f74406z;
            if (i7 == -1) {
                i7 = playbackStats.f74367A;
            } else {
                int i25 = playbackStats.f74367A;
                if (i25 != -1) {
                    i7 += i25;
                }
            }
            if (j14 == -1) {
                j14 = playbackStats.f74368B;
            } else {
                long j19 = playbackStats.f74368B;
                if (j19 != -1) {
                    j14 += j19;
                }
            }
            i20 += playbackStats.f74369C;
            if (j15 == -1) {
                j15 = playbackStats.f74370D;
            } else {
                long j20 = playbackStats.f74370D;
                if (j20 != -1) {
                    j15 += j20;
                }
            }
            j9 += playbackStats.f74371E;
            j10 += playbackStats.f74372F;
            j11 += playbackStats.f74373G;
            j12 += playbackStats.f74374H;
            i21 += playbackStats.f74375I;
            i22 += playbackStats.f74376J;
            i23 += playbackStats.f74377K;
            i5++;
            length = i3;
            i4 = 16;
        }
        return new PlaybackStats(i6, jArr, Collections.emptyList(), Collections.emptyList(), jMin, i8, i9, i10, i11, j13, i12, i13, i14, i15, i16, jMax, i17, Collections.emptyList(), Collections.emptyList(), j3, j4, j5, j6, j7, j8, i18, i19, i7, j14, i20, j15, j9, j10, j11, j12, i21, i22, i23, Collections.emptyList(), Collections.emptyList());
    }
}
