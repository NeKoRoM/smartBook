package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class PlaybackStats {

    /* JADX INFO: renamed from: O */
    public static final PlaybackStats f40915O = m34374a(new PlaybackStats[0]);

    /* JADX INFO: renamed from: A */
    public final int f40916A;

    /* JADX INFO: renamed from: B */
    public final long f40917B;

    /* JADX INFO: renamed from: C */
    public final int f40918C;

    /* JADX INFO: renamed from: D */
    public final long f40919D;

    /* JADX INFO: renamed from: E */
    public final long f40920E;

    /* JADX INFO: renamed from: F */
    public final long f40921F;

    /* JADX INFO: renamed from: G */
    public final long f40922G;

    /* JADX INFO: renamed from: H */
    public final long f40923H;

    /* JADX INFO: renamed from: I */
    public final int f40924I;

    /* JADX INFO: renamed from: J */
    public final int f40925J;

    /* JADX INFO: renamed from: K */
    public final int f40926K;

    /* JADX INFO: renamed from: L */
    public final List f40927L;

    /* JADX INFO: renamed from: M */
    public final List f40928M;

    /* JADX INFO: renamed from: N */
    private final long[] f40929N;

    /* JADX INFO: renamed from: a */
    public final int f40930a;

    /* JADX INFO: renamed from: b */
    public final List f40931b;

    /* JADX INFO: renamed from: c */
    public final List f40932c;

    /* JADX INFO: renamed from: d */
    public final long f40933d;

    /* JADX INFO: renamed from: e */
    public final int f40934e;

    /* JADX INFO: renamed from: f */
    public final int f40935f;

    /* JADX INFO: renamed from: g */
    public final int f40936g;

    /* JADX INFO: renamed from: h */
    public final int f40937h;

    /* JADX INFO: renamed from: i */
    public final long f40938i;

    /* JADX INFO: renamed from: j */
    public final int f40939j;

    /* JADX INFO: renamed from: k */
    public final int f40940k;

    /* JADX INFO: renamed from: l */
    public final int f40941l;

    /* JADX INFO: renamed from: m */
    public final int f40942m;

    /* JADX INFO: renamed from: n */
    public final int f40943n;

    /* JADX INFO: renamed from: o */
    public final long f40944o;

    /* JADX INFO: renamed from: p */
    public final int f40945p;

    /* JADX INFO: renamed from: q */
    public final List f40946q;

    /* JADX INFO: renamed from: r */
    public final List f40947r;

    /* JADX INFO: renamed from: s */
    public final long f40948s;

    /* JADX INFO: renamed from: t */
    public final long f40949t;

    /* JADX INFO: renamed from: u */
    public final long f40950u;

    /* JADX INFO: renamed from: v */
    public final long f40951v;

    /* JADX INFO: renamed from: w */
    public final long f40952w;

    /* JADX INFO: renamed from: x */
    public final long f40953x;

    /* JADX INFO: renamed from: y */
    public final int f40954y;

    /* JADX INFO: renamed from: z */
    public final int f40955z;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class EventTimeAndException {

        /* JADX INFO: renamed from: a */
        public final AnalyticsListener.EventTime f40956a;

        /* JADX INFO: renamed from: b */
        public final Exception f40957b;

        public EventTimeAndException(AnalyticsListener.EventTime eventTime, Exception exc) {
            this.f40956a = eventTime;
            this.f40957b = exc;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndException.class != obj.getClass()) {
                return false;
            }
            EventTimeAndException eventTimeAndException = (EventTimeAndException) obj;
            if (this.f40956a.equals(eventTimeAndException.f40956a)) {
                return this.f40957b.equals(eventTimeAndException.f40957b);
            }
            return false;
        }

        public int hashCode() {
            return (this.f40956a.hashCode() * 31) + this.f40957b.hashCode();
        }
    }

    public static final class EventTimeAndFormat {

        /* JADX INFO: renamed from: a */
        public final AnalyticsListener.EventTime f40958a;

        /* JADX INFO: renamed from: b */
        public final Format f40959b;

        public EventTimeAndFormat(AnalyticsListener.EventTime eventTime, Format format) {
            this.f40958a = eventTime;
            this.f40959b = format;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndFormat.class != obj.getClass()) {
                return false;
            }
            EventTimeAndFormat eventTimeAndFormat = (EventTimeAndFormat) obj;
            if (!this.f40958a.equals(eventTimeAndFormat.f40958a)) {
                return false;
            }
            Format format = this.f40959b;
            Format format2 = eventTimeAndFormat.f40959b;
            if (format != null) {
                return format.equals(format2);
            }
            return format2 == null;
        }

        public int hashCode() {
            int iHashCode = this.f40958a.hashCode() * 31;
            Format format = this.f40959b;
            return iHashCode + (format != null ? format.hashCode() : 0);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class EventTimeAndPlaybackState {

        /* JADX INFO: renamed from: a */
        public final AnalyticsListener.EventTime f40960a;

        /* JADX INFO: renamed from: b */
        public final int f40961b;

        public EventTimeAndPlaybackState(AnalyticsListener.EventTime eventTime, int i3) {
            this.f40960a = eventTime;
            this.f40961b = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndPlaybackState.class != obj.getClass()) {
                return false;
            }
            EventTimeAndPlaybackState eventTimeAndPlaybackState = (EventTimeAndPlaybackState) obj;
            if (this.f40961b != eventTimeAndPlaybackState.f40961b) {
                return false;
            }
            return this.f40960a.equals(eventTimeAndPlaybackState.f40960a);
        }

        public int hashCode() {
            return (this.f40960a.hashCode() * 31) + this.f40961b;
        }
    }

    PlaybackStats(int i3, long[] jArr, List list, List list2, long j3, int i4, int i5, int i6, int i7, long j4, int i8, int i9, int i10, int i11, int i12, long j5, int i13, List list3, List list4, long j6, long j7, long j8, long j9, long j10, long j11, int i14, int i15, int i16, long j12, int i17, long j13, long j14, long j15, long j16, long j17, int i18, int i19, int i20, List list5, List list6) {
        this.f40930a = i3;
        this.f40929N = jArr;
        this.f40931b = Collections.unmodifiableList(list);
        this.f40932c = Collections.unmodifiableList(list2);
        this.f40933d = j3;
        this.f40934e = i4;
        this.f40935f = i5;
        this.f40936g = i6;
        this.f40937h = i7;
        this.f40938i = j4;
        this.f40939j = i8;
        this.f40940k = i9;
        this.f40941l = i10;
        this.f40942m = i11;
        this.f40943n = i12;
        this.f40944o = j5;
        this.f40945p = i13;
        this.f40946q = Collections.unmodifiableList(list3);
        this.f40947r = Collections.unmodifiableList(list4);
        this.f40948s = j6;
        this.f40949t = j7;
        this.f40950u = j8;
        this.f40951v = j9;
        this.f40952w = j10;
        this.f40953x = j11;
        this.f40954y = i14;
        this.f40955z = i15;
        this.f40916A = i16;
        this.f40917B = j12;
        this.f40918C = i17;
        this.f40919D = j13;
        this.f40920E = j14;
        this.f40921F = j15;
        this.f40922G = j16;
        this.f40923H = j17;
        this.f40924I = i18;
        this.f40925J = i19;
        this.f40926K = i20;
        this.f40927L = Collections.unmodifiableList(list5);
        this.f40928M = Collections.unmodifiableList(list6);
    }

    /* JADX INFO: renamed from: a */
    public static PlaybackStats m34374a(PlaybackStats... playbackStatsArr) {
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
            i6 += playbackStats.f40930a;
            for (int i24 = 0; i24 < i4; i24++) {
                jArr[i24] = jArr[i24] + playbackStats.f40929N[i24];
            }
            if (jMin == C16907C.TIME_UNSET) {
                jMin = playbackStats.f40933d;
                i3 = length;
            } else {
                i3 = length;
                long j16 = playbackStats.f40933d;
                if (j16 != C16907C.TIME_UNSET) {
                    jMin = Math.min(jMin, j16);
                }
            }
            i8 += playbackStats.f40934e;
            i9 += playbackStats.f40935f;
            i10 += playbackStats.f40936g;
            i11 += playbackStats.f40937h;
            if (j13 == C16907C.TIME_UNSET) {
                j13 = playbackStats.f40938i;
            } else {
                long j17 = playbackStats.f40938i;
                if (j17 != C16907C.TIME_UNSET) {
                    j13 += j17;
                }
            }
            i12 += playbackStats.f40939j;
            i13 += playbackStats.f40940k;
            i14 += playbackStats.f40941l;
            i15 += playbackStats.f40942m;
            i16 += playbackStats.f40943n;
            if (jMax == C16907C.TIME_UNSET) {
                jMax = playbackStats.f40944o;
            } else {
                long j18 = playbackStats.f40944o;
                if (j18 != C16907C.TIME_UNSET) {
                    jMax = Math.max(jMax, j18);
                }
            }
            i17 += playbackStats.f40945p;
            j3 += playbackStats.f40948s;
            j4 += playbackStats.f40949t;
            j5 += playbackStats.f40950u;
            j6 += playbackStats.f40951v;
            j7 += playbackStats.f40952w;
            j8 += playbackStats.f40953x;
            i18 += playbackStats.f40954y;
            i19 += playbackStats.f40955z;
            if (i7 == -1) {
                i7 = playbackStats.f40916A;
            } else {
                int i25 = playbackStats.f40916A;
                if (i25 != -1) {
                    i7 += i25;
                }
            }
            if (j14 == -1) {
                j14 = playbackStats.f40917B;
            } else {
                long j19 = playbackStats.f40917B;
                if (j19 != -1) {
                    j14 += j19;
                }
            }
            i20 += playbackStats.f40918C;
            if (j15 == -1) {
                j15 = playbackStats.f40919D;
            } else {
                long j20 = playbackStats.f40919D;
                if (j20 != -1) {
                    j15 += j20;
                }
            }
            j9 += playbackStats.f40920E;
            j10 += playbackStats.f40921F;
            j11 += playbackStats.f40922G;
            j12 += playbackStats.f40923H;
            i21 += playbackStats.f40924I;
            i22 += playbackStats.f40925J;
            i23 += playbackStats.f40926K;
            i5++;
            length = i3;
            i4 = 16;
        }
        return new PlaybackStats(i6, jArr, Collections.emptyList(), Collections.emptyList(), jMin, i8, i9, i10, i11, j13, i12, i13, i14, i15, i16, jMax, i17, Collections.emptyList(), Collections.emptyList(), j3, j4, j5, j6, j7, j8, i18, i19, i7, j14, i20, j15, j9, j10, j11, j12, i21, i22, i23, Collections.emptyList(), Collections.emptyList());
    }
}
