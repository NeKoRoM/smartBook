package androidx.media3.common;

import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public abstract class SimpleBasePlayer extends BasePlayer {

    /* JADX INFO: renamed from: b */
    private final ListenerSet f39332b;

    /* JADX INFO: renamed from: c */
    private final Looper f39333c;

    /* JADX INFO: renamed from: d */
    private final HandlerWrapper f39334d;

    /* JADX INFO: renamed from: e */
    private final HashSet f39335e;

    /* JADX INFO: renamed from: f */
    private final Timeline.Period f39336f;

    /* JADX INFO: renamed from: g */
    private State f39337g;

    /* JADX INFO: renamed from: h */
    private boolean f39338h;

    /* JADX INFO: loaded from: classes11.dex */
    protected static final class MediaItemData {

        /* JADX INFO: renamed from: a */
        public final Object f39339a;

        /* JADX INFO: renamed from: b */
        public final Tracks f39340b;

        /* JADX INFO: renamed from: c */
        public final MediaItem f39341c;

        /* JADX INFO: renamed from: d */
        public final MediaMetadata f39342d;

        /* JADX INFO: renamed from: e */
        public final Object f39343e;

        /* JADX INFO: renamed from: f */
        public final MediaItem.LiveConfiguration f39344f;

        /* JADX INFO: renamed from: g */
        public final long f39345g;

        /* JADX INFO: renamed from: h */
        public final long f39346h;

        /* JADX INFO: renamed from: i */
        public final long f39347i;

        /* JADX INFO: renamed from: j */
        public final boolean f39348j;

        /* JADX INFO: renamed from: k */
        public final boolean f39349k;

        /* JADX INFO: renamed from: l */
        public final long f39350l;

        /* JADX INFO: renamed from: m */
        public final long f39351m;

        /* JADX INFO: renamed from: n */
        public final long f39352n;

        /* JADX INFO: renamed from: o */
        public final boolean f39353o;

        /* JADX INFO: renamed from: p */
        public final ImmutableList f39354p;

        /* JADX INFO: renamed from: q */
        private final long[] f39355q;

        /* JADX INFO: renamed from: r */
        private final MediaMetadata f39356r;

        public static final class Builder {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public Timeline.Period m32276e(int i3, int i4, Timeline.Period period) {
            if (this.f39354p.isEmpty()) {
                Object obj = this.f39339a;
                period.m32387x(obj, obj, i3, this.f39352n + this.f39351m, 0L, AdPlaybackState.f38783i, this.f39353o);
            } else {
                PeriodData periodData = (PeriodData) this.f39354p.get(i4);
                Object obj2 = periodData.f39357a;
                period.m32387x(obj2, Pair.create(this.f39339a, obj2), i3, periodData.f39358b, this.f39355q[i4], periodData.f39359c, periodData.f39360d);
            }
            return period;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public Object m32277f(int i3) {
            if (this.f39354p.isEmpty()) {
                return this.f39339a;
            }
            return Pair.create(this.f39339a, ((PeriodData) this.f39354p.get(i3)).f39357a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public Timeline.Window m32278g(int i3, Timeline.Window window) {
            window.m32396i(this.f39339a, this.f39341c, this.f39343e, this.f39345g, this.f39346h, this.f39347i, this.f39348j, this.f39349k, this.f39344f, this.f39350l, this.f39351m, i3, (i3 + (this.f39354p.isEmpty() ? 1 : this.f39354p.size())) - 1, this.f39352n);
            window.f39514n = this.f39353o;
            return window;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaItemData)) {
                return false;
            }
            MediaItemData mediaItemData = (MediaItemData) obj;
            return this.f39339a.equals(mediaItemData.f39339a) && this.f39340b.equals(mediaItemData.f39340b) && this.f39341c.equals(mediaItemData.f39341c) && Util.m32981c(this.f39342d, mediaItemData.f39342d) && Util.m32981c(this.f39343e, mediaItemData.f39343e) && Util.m32981c(this.f39344f, mediaItemData.f39344f) && this.f39345g == mediaItemData.f39345g && this.f39346h == mediaItemData.f39346h && this.f39347i == mediaItemData.f39347i && this.f39348j == mediaItemData.f39348j && this.f39349k == mediaItemData.f39349k && this.f39350l == mediaItemData.f39350l && this.f39351m == mediaItemData.f39351m && this.f39352n == mediaItemData.f39352n && this.f39353o == mediaItemData.f39353o && this.f39354p.equals(mediaItemData.f39354p);
        }

        public int hashCode() {
            int iHashCode = (((((217 + this.f39339a.hashCode()) * 31) + this.f39340b.hashCode()) * 31) + this.f39341c.hashCode()) * 31;
            MediaMetadata mediaMetadata = this.f39342d;
            int iHashCode2 = (iHashCode + (mediaMetadata == null ? 0 : mediaMetadata.hashCode())) * 31;
            Object obj = this.f39343e;
            int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.f39344f;
            int iHashCode4 = (iHashCode3 + (liveConfiguration != null ? liveConfiguration.hashCode() : 0)) * 31;
            long j3 = this.f39345g;
            int i3 = (iHashCode4 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f39346h;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f39347i;
            int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f39348j ? 1 : 0)) * 31) + (this.f39349k ? 1 : 0)) * 31;
            long j6 = this.f39350l;
            int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f39351m;
            int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
            long j8 = this.f39352n;
            return ((((i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f39353o ? 1 : 0)) * 31) + this.f39354p.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class PeriodData {

        /* JADX INFO: renamed from: a */
        public final Object f39357a;

        /* JADX INFO: renamed from: b */
        public final long f39358b;

        /* JADX INFO: renamed from: c */
        public final AdPlaybackState f39359c;

        /* JADX INFO: renamed from: d */
        public final boolean f39360d;

        public static final class Builder {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PeriodData)) {
                return false;
            }
            PeriodData periodData = (PeriodData) obj;
            return this.f39357a.equals(periodData.f39357a) && this.f39358b == periodData.f39358b && this.f39359c.equals(periodData.f39359c) && this.f39360d == periodData.f39360d;
        }

        public int hashCode() {
            int iHashCode = (217 + this.f39357a.hashCode()) * 31;
            long j3 = this.f39358b;
            return ((((iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f39359c.hashCode()) * 31) + (this.f39360d ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class PlaceholderUid {
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class PlaylistTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final ImmutableList f39361h;

        /* JADX INFO: renamed from: i */
        private final int[] f39362i;

        /* JADX INFO: renamed from: j */
        private final int[] f39363j;

        /* JADX INFO: renamed from: k */
        private final HashMap f39364k;

        /* JADX WARN: Multi-variable type inference failed */
        public PlaylistTimeline(ImmutableList immutableList) {
            int size = immutableList.size();
            this.f39361h = immutableList;
            this.f39362i = new int[size];
            int iM32279w = 0;
            for (int i3 = 0; i3 < size; i3++) {
                MediaItemData mediaItemData = (MediaItemData) immutableList.get(i3);
                this.f39362i[i3] = iM32279w;
                iM32279w += m32279w(mediaItemData);
            }
            this.f39363j = new int[iM32279w];
            this.f39364k = new HashMap();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                MediaItemData mediaItemData2 = (MediaItemData) immutableList.get(i5);
                for (int i6 = 0; i6 < m32279w(mediaItemData2); i6++) {
                    this.f39364k.put(mediaItemData2.m32277f(i6), Integer.valueOf(i4));
                    this.f39363j[i4] = i5;
                    i4++;
                }
            }
        }

        /* JADX INFO: renamed from: w */
        private static int m32279w(MediaItemData mediaItemData) {
            if (mediaItemData.f39354p.isEmpty()) {
                return 1;
            }
            return mediaItemData.f39354p.size();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: e */
        public int mo32280e(boolean z2) {
            return super.mo32280e(z2);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: f */
        public int mo32281f(Object obj) {
            Integer num = (Integer) this.f39364k.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: g */
        public int mo32282g(boolean z2) {
            return super.mo32282g(z2);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: i */
        public int mo32283i(int i3, int i4, boolean z2) {
            return super.mo32283i(i3, i4, z2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
            int i4 = this.f39363j[i3];
            return ((MediaItemData) this.f39361h.get(i4)).m32276e(i4, i3 - this.f39362i[i4], period);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: l */
        public Timeline.Period mo32285l(Object obj, Timeline.Period period) {
            return mo32284k(((Integer) Assertions.m32644e((Integer) this.f39364k.get(obj))).intValue(), period, true);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: m */
        public int mo32286m() {
            return this.f39363j.length;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: p */
        public int mo32287p(int i3, int i4, boolean z2) {
            return super.mo32287p(i3, i4, z2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo32288q(int i3) {
            int i4 = this.f39363j[i3];
            return ((MediaItemData) this.f39361h.get(i4)).m32277f(i3 - this.f39362i[i4]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
            return ((MediaItemData) this.f39361h.get(i3)).m32278g(this.f39362i[i3], window);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: t */
        public int mo32290t() {
            return this.f39361h.size();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    protected interface PositionSupplier {

        /* JADX INFO: renamed from: a */
        public static final PositionSupplier f39365a = AbstractC2507s1.m32610a(0);

        long get();
    }

    /* JADX INFO: loaded from: classes4.dex */
    protected static final class State {

        /* JADX INFO: renamed from: A */
        public final MediaMetadata f39366A;

        /* JADX INFO: renamed from: B */
        public final int f39367B;

        /* JADX INFO: renamed from: C */
        public final int f39368C;

        /* JADX INFO: renamed from: D */
        public final int f39369D;

        /* JADX INFO: renamed from: E */
        public final PositionSupplier f39370E;

        /* JADX INFO: renamed from: F */
        public final PositionSupplier f39371F;

        /* JADX INFO: renamed from: G */
        public final PositionSupplier f39372G;

        /* JADX INFO: renamed from: H */
        public final PositionSupplier f39373H;

        /* JADX INFO: renamed from: I */
        public final PositionSupplier f39374I;

        /* JADX INFO: renamed from: J */
        public final boolean f39375J;

        /* JADX INFO: renamed from: K */
        public final int f39376K;

        /* JADX INFO: renamed from: L */
        public final long f39377L;

        /* JADX INFO: renamed from: a */
        public final Player.Commands f39378a;

        /* JADX INFO: renamed from: b */
        public final boolean f39379b;

        /* JADX INFO: renamed from: c */
        public final int f39380c;

        /* JADX INFO: renamed from: d */
        public final int f39381d;

        /* JADX INFO: renamed from: e */
        public final int f39382e;

        /* JADX INFO: renamed from: f */
        public final PlaybackException f39383f;

        /* JADX INFO: renamed from: g */
        public final int f39384g;

        /* JADX INFO: renamed from: h */
        public final boolean f39385h;

        /* JADX INFO: renamed from: i */
        public final boolean f39386i;

        /* JADX INFO: renamed from: j */
        public final long f39387j;

        /* JADX INFO: renamed from: k */
        public final long f39388k;

        /* JADX INFO: renamed from: l */
        public final long f39389l;

        /* JADX INFO: renamed from: m */
        public final PlaybackParameters f39390m;

        /* JADX INFO: renamed from: n */
        public final TrackSelectionParameters f39391n;

        /* JADX INFO: renamed from: o */
        public final AudioAttributes f39392o;

        /* JADX INFO: renamed from: p */
        public final float f39393p;

        /* JADX INFO: renamed from: q */
        public final VideoSize f39394q;

        /* JADX INFO: renamed from: r */
        public final CueGroup f39395r;

        /* JADX INFO: renamed from: s */
        public final DeviceInfo f39396s;

        /* JADX INFO: renamed from: t */
        public final int f39397t;

        /* JADX INFO: renamed from: u */
        public final boolean f39398u;

        /* JADX INFO: renamed from: v */
        public final Size f39399v;

        /* JADX INFO: renamed from: w */
        public final boolean f39400w;

        /* JADX INFO: renamed from: x */
        public final Metadata f39401x;

        /* JADX INFO: renamed from: y */
        public final ImmutableList f39402y;

        /* JADX INFO: renamed from: z */
        public final Timeline f39403z;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder {

            /* JADX INFO: renamed from: A */
            private MediaMetadata f39404A;

            /* JADX INFO: renamed from: B */
            private int f39405B;

            /* JADX INFO: renamed from: C */
            private int f39406C;

            /* JADX INFO: renamed from: D */
            private int f39407D;

            /* JADX INFO: renamed from: E */
            private Long f39408E;

            /* JADX INFO: renamed from: F */
            private PositionSupplier f39409F;

            /* JADX INFO: renamed from: G */
            private Long f39410G;

            /* JADX INFO: renamed from: H */
            private PositionSupplier f39411H;

            /* JADX INFO: renamed from: I */
            private PositionSupplier f39412I;

            /* JADX INFO: renamed from: J */
            private PositionSupplier f39413J;

            /* JADX INFO: renamed from: K */
            private PositionSupplier f39414K;

            /* JADX INFO: renamed from: L */
            private boolean f39415L;

            /* JADX INFO: renamed from: M */
            private int f39416M;

            /* JADX INFO: renamed from: N */
            private long f39417N;

            /* JADX INFO: renamed from: a */
            private Player.Commands f39418a;

            /* JADX INFO: renamed from: b */
            private boolean f39419b;

            /* JADX INFO: renamed from: c */
            private int f39420c;

            /* JADX INFO: renamed from: d */
            private int f39421d;

            /* JADX INFO: renamed from: e */
            private int f39422e;

            /* JADX INFO: renamed from: f */
            private PlaybackException f39423f;

            /* JADX INFO: renamed from: g */
            private int f39424g;

            /* JADX INFO: renamed from: h */
            private boolean f39425h;

            /* JADX INFO: renamed from: i */
            private boolean f39426i;

            /* JADX INFO: renamed from: j */
            private long f39427j;

            /* JADX INFO: renamed from: k */
            private long f39428k;

            /* JADX INFO: renamed from: l */
            private long f39429l;

            /* JADX INFO: renamed from: m */
            private PlaybackParameters f39430m;

            /* JADX INFO: renamed from: n */
            private TrackSelectionParameters f39431n;

            /* JADX INFO: renamed from: o */
            private AudioAttributes f39432o;

            /* JADX INFO: renamed from: p */
            private float f39433p;

            /* JADX INFO: renamed from: q */
            private VideoSize f39434q;

            /* JADX INFO: renamed from: r */
            private CueGroup f39435r;

            /* JADX INFO: renamed from: s */
            private DeviceInfo f39436s;

            /* JADX INFO: renamed from: t */
            private int f39437t;

            /* JADX INFO: renamed from: u */
            private boolean f39438u;

            /* JADX INFO: renamed from: v */
            private Size f39439v;

            /* JADX INFO: renamed from: w */
            private boolean f39440w;

            /* JADX INFO: renamed from: x */
            private Metadata f39441x;

            /* JADX INFO: renamed from: y */
            private ImmutableList f39442y;

            /* JADX INFO: renamed from: z */
            private Timeline f39443z;

            private Builder(State state) {
                this.f39418a = state.f39378a;
                this.f39419b = state.f39379b;
                this.f39420c = state.f39380c;
                this.f39421d = state.f39381d;
                this.f39422e = state.f39382e;
                this.f39423f = state.f39383f;
                this.f39424g = state.f39384g;
                this.f39425h = state.f39385h;
                this.f39426i = state.f39386i;
                this.f39427j = state.f39387j;
                this.f39428k = state.f39388k;
                this.f39429l = state.f39389l;
                this.f39430m = state.f39390m;
                this.f39431n = state.f39391n;
                this.f39432o = state.f39392o;
                this.f39433p = state.f39393p;
                this.f39434q = state.f39394q;
                this.f39435r = state.f39395r;
                this.f39436s = state.f39396s;
                this.f39437t = state.f39397t;
                this.f39438u = state.f39398u;
                this.f39439v = state.f39399v;
                this.f39440w = state.f39400w;
                this.f39441x = state.f39401x;
                this.f39442y = state.f39402y;
                this.f39443z = state.f39403z;
                this.f39404A = state.f39366A;
                this.f39405B = state.f39367B;
                this.f39406C = state.f39368C;
                this.f39407D = state.f39369D;
                this.f39408E = null;
                this.f39409F = state.f39370E;
                this.f39410G = null;
                this.f39411H = state.f39371F;
                this.f39412I = state.f39372G;
                this.f39413J = state.f39373H;
                this.f39414K = state.f39374I;
                this.f39415L = state.f39375J;
                this.f39416M = state.f39376K;
                this.f39417N = state.f39377L;
            }

            /* JADX INFO: renamed from: O */
            public State m32332O() {
                return new State(this);
            }

            /* JADX INFO: renamed from: P */
            public Builder m32333P() {
                this.f39415L = false;
                return this;
            }

            /* JADX INFO: renamed from: Q */
            public Builder m32334Q(PositionSupplier positionSupplier) {
                this.f39412I = positionSupplier;
                return this;
            }

            /* JADX INFO: renamed from: R */
            public Builder m32335R(long j3) {
                this.f39408E = Long.valueOf(j3);
                return this;
            }

            /* JADX INFO: renamed from: S */
            public Builder m32336S(int i3, int i4) {
                Assertions.m32640a((i3 == -1) == (i4 == -1));
                this.f39406C = i3;
                this.f39407D = i4;
                return this;
            }

            /* JADX INFO: renamed from: T */
            public Builder m32337T(int i3) {
                this.f39405B = i3;
                return this;
            }

            /* JADX INFO: renamed from: U */
            public Builder m32338U(boolean z2) {
                this.f39426i = z2;
                return this;
            }

            /* JADX INFO: renamed from: V */
            public Builder m32339V(boolean z2) {
                this.f39440w = z2;
                return this;
            }

            /* JADX INFO: renamed from: W */
            public Builder m32340W(boolean z2, int i3) {
                this.f39419b = z2;
                this.f39420c = i3;
                return this;
            }

            /* JADX INFO: renamed from: X */
            public Builder m32341X(int i3) {
                this.f39421d = i3;
                return this;
            }

            /* JADX INFO: renamed from: Y */
            public Builder m32342Y(List list) {
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    Assertions.m32641b(hashSet.add(((MediaItemData) list.get(i3)).f39339a), "Duplicate MediaItemData UID in playlist");
                }
                this.f39442y = ImmutableList.m80205u(list);
                this.f39443z = new PlaylistTimeline(this.f39442y);
                return this;
            }

            /* JADX INFO: renamed from: Z */
            public Builder m32343Z(PositionSupplier positionSupplier) {
                this.f39414K = positionSupplier;
                return this;
            }

            /* JADX INFO: renamed from: a0 */
            public Builder m32344a0(float f3) {
                Assertions.m32640a(f3 >= 0.0f && f3 <= 1.0f);
                this.f39433p = f3;
                return this;
            }
        }

        private State(Builder builder) {
            int i3;
            if (builder.f39443z.m32362u()) {
                Assertions.m32641b(builder.f39421d == 1 || builder.f39421d == 4, "Empty playlist only allowed in STATE_IDLE or STATE_ENDED");
                Assertions.m32641b(builder.f39406C == -1 && builder.f39407D == -1, "Ads not allowed if playlist is empty");
            } else {
                int i4 = builder.f39405B;
                if (i4 == -1) {
                    i3 = 0;
                } else {
                    Assertions.m32641b(builder.f39405B < builder.f39443z.mo32290t(), "currentMediaItemIndex must be less than playlist.size()");
                    i3 = i4;
                }
                if (builder.f39406C != -1) {
                    Timeline.Period period = new Timeline.Period();
                    builder.f39443z.m32358j(SimpleBasePlayer.m32245m0(builder.f39443z, i3, builder.f39408E != null ? builder.f39408E.longValue() : builder.f39409F.get(), new Timeline.Window(), period), period);
                    Assertions.m32641b(builder.f39406C < period.m32369f(), "PeriodData has less ad groups than adGroupIndex");
                    int iM32367d = period.m32367d(builder.f39406C);
                    if (iM32367d != -1) {
                        Assertions.m32641b(builder.f39407D < iM32367d, "Ad group has less ads than adIndexInGroupIndex");
                    }
                }
            }
            if (builder.f39423f != null) {
                Assertions.m32641b(builder.f39421d == 1, "Player error only allowed in STATE_IDLE");
            }
            if (builder.f39421d == 1 || builder.f39421d == 4) {
                Assertions.m32641b(!builder.f39426i, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
            }
            PositionSupplier positionSupplierM32611b = builder.f39408E != null ? (builder.f39406C == -1 && builder.f39419b && builder.f39421d == 3 && builder.f39422e == 0 && builder.f39408E.longValue() != C16907C.TIME_UNSET) ? AbstractC2507s1.m32611b(builder.f39408E.longValue(), builder.f39430m.f39299b) : AbstractC2507s1.m32610a(builder.f39408E.longValue()) : builder.f39409F;
            PositionSupplier positionSupplierM32611b2 = builder.f39410G != null ? (builder.f39406C != -1 && builder.f39419b && builder.f39421d == 3 && builder.f39422e == 0) ? AbstractC2507s1.m32611b(builder.f39410G.longValue(), 1.0f) : AbstractC2507s1.m32610a(builder.f39410G.longValue()) : builder.f39411H;
            this.f39378a = builder.f39418a;
            this.f39379b = builder.f39419b;
            this.f39380c = builder.f39420c;
            this.f39381d = builder.f39421d;
            this.f39382e = builder.f39422e;
            this.f39383f = builder.f39423f;
            this.f39384g = builder.f39424g;
            this.f39385h = builder.f39425h;
            this.f39386i = builder.f39426i;
            this.f39387j = builder.f39427j;
            this.f39388k = builder.f39428k;
            this.f39389l = builder.f39429l;
            this.f39390m = builder.f39430m;
            this.f39391n = builder.f39431n;
            this.f39392o = builder.f39432o;
            this.f39393p = builder.f39433p;
            this.f39394q = builder.f39434q;
            this.f39395r = builder.f39435r;
            this.f39396s = builder.f39436s;
            this.f39397t = builder.f39437t;
            this.f39398u = builder.f39438u;
            this.f39399v = builder.f39439v;
            this.f39400w = builder.f39440w;
            this.f39401x = builder.f39441x;
            this.f39402y = builder.f39442y;
            this.f39403z = builder.f39443z;
            this.f39366A = builder.f39404A;
            this.f39367B = builder.f39405B;
            this.f39368C = builder.f39406C;
            this.f39369D = builder.f39407D;
            this.f39370E = positionSupplierM32611b;
            this.f39371F = positionSupplierM32611b2;
            this.f39372G = builder.f39412I;
            this.f39373H = builder.f39413J;
            this.f39374I = builder.f39414K;
            this.f39375J = builder.f39415L;
            this.f39376K = builder.f39416M;
            this.f39377L = builder.f39417N;
        }

        /* JADX INFO: renamed from: a */
        public Builder m32291a() {
            return new Builder();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return this.f39379b == state.f39379b && this.f39380c == state.f39380c && this.f39378a.equals(state.f39378a) && this.f39381d == state.f39381d && this.f39382e == state.f39382e && Util.m32981c(this.f39383f, state.f39383f) && this.f39384g == state.f39384g && this.f39385h == state.f39385h && this.f39386i == state.f39386i && this.f39387j == state.f39387j && this.f39388k == state.f39388k && this.f39389l == state.f39389l && this.f39390m.equals(state.f39390m) && this.f39391n.equals(state.f39391n) && this.f39392o.equals(state.f39392o) && this.f39393p == state.f39393p && this.f39394q.equals(state.f39394q) && this.f39395r.equals(state.f39395r) && this.f39396s.equals(state.f39396s) && this.f39397t == state.f39397t && this.f39398u == state.f39398u && this.f39399v.equals(state.f39399v) && this.f39400w == state.f39400w && this.f39401x.equals(state.f39401x) && this.f39402y.equals(state.f39402y) && this.f39366A.equals(state.f39366A) && this.f39367B == state.f39367B && this.f39368C == state.f39368C && this.f39369D == state.f39369D && this.f39370E.equals(state.f39370E) && this.f39371F.equals(state.f39371F) && this.f39372G.equals(state.f39372G) && this.f39373H.equals(state.f39373H) && this.f39374I.equals(state.f39374I) && this.f39375J == state.f39375J && this.f39376K == state.f39376K && this.f39377L == state.f39377L;
        }

        public int hashCode() {
            int iHashCode = (((((((((217 + this.f39378a.hashCode()) * 31) + (this.f39379b ? 1 : 0)) * 31) + this.f39380c) * 31) + this.f39381d) * 31) + this.f39382e) * 31;
            PlaybackException playbackException = this.f39383f;
            int iHashCode2 = (((((((iHashCode + (playbackException == null ? 0 : playbackException.hashCode())) * 31) + this.f39384g) * 31) + (this.f39385h ? 1 : 0)) * 31) + (this.f39386i ? 1 : 0)) * 31;
            long j3 = this.f39387j;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f39388k;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f39389l;
            int iHashCode3 = (((((((((((((((((((((((((((((((((((((((((((((((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f39390m.hashCode()) * 31) + this.f39391n.hashCode()) * 31) + this.f39392o.hashCode()) * 31) + Float.floatToRawIntBits(this.f39393p)) * 31) + this.f39394q.hashCode()) * 31) + this.f39395r.hashCode()) * 31) + this.f39396s.hashCode()) * 31) + this.f39397t) * 31) + (this.f39398u ? 1 : 0)) * 31) + this.f39399v.hashCode()) * 31) + (this.f39400w ? 1 : 0)) * 31) + this.f39401x.hashCode()) * 31) + this.f39402y.hashCode()) * 31) + this.f39366A.hashCode()) * 31) + this.f39367B) * 31) + this.f39368C) * 31) + this.f39369D) * 31) + this.f39370E.hashCode()) * 31) + this.f39371F.hashCode()) * 31) + this.f39372G.hashCode()) * 31) + this.f39373H.hashCode()) * 31) + this.f39374I.hashCode()) * 31) + (this.f39375J ? 1 : 0)) * 31) + this.f39376K) * 31;
            long j6 = this.f39377L;
            return iHashCode3 + ((int) (j6 ^ (j6 >>> 32)));
        }
    }

    /* JADX INFO: renamed from: A0 */
    private static boolean m32170A0(State state) {
        return state.f39379b && state.f39381d == 3 && state.f39382e == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public /* synthetic */ State m32172B0(State state, int i3, int i4) {
        ArrayList arrayList = new ArrayList(state.f39402y);
        Util.m32956Q0(arrayList, i3, i4);
        return m32257t0(state, arrayList, this.f39336f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static /* synthetic */ State m32174C0(State state, int i3, long j3) {
        return m32259u0(state, state.f39402y, i3, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static /* synthetic */ State m32176D0(State state, boolean z2) {
        return state.m32291a().m32340W(z2, 1).m32332O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ State m32178E0(State state, float f3) {
        return state.m32291a().m32344a0(f3).m32332O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ void m32180F0(State state, int i3, Player.Listener listener) {
        listener.onTimelineChanged(state.f39403z, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static /* synthetic */ void m32182G0(int i3, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i3);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m32186I0(State state, Player.Listener listener) {
        listener.onPlayerErrorChanged(state.f39383f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public static /* synthetic */ void m32188J0(State state, Player.Listener listener) {
        listener.onPlayerError((PlaybackException) Util.m32999i(state.f39383f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static /* synthetic */ void m32190K0(State state, Player.Listener listener) {
        listener.onTrackSelectionParametersChanged(state.f39391n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static /* synthetic */ void m32196N0(State state, Player.Listener listener) {
        listener.onLoadingChanged(state.f39386i);
        listener.onIsLoadingChanged(state.f39386i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static /* synthetic */ void m32198O0(State state, Player.Listener listener) {
        listener.onPlayerStateChanged(state.f39379b, state.f39381d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ void m32200P0(State state, Player.Listener listener) {
        listener.onPlaybackStateChanged(state.f39381d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public static /* synthetic */ void m32202Q0(State state, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(state.f39379b, state.f39380c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static /* synthetic */ void m32204R0(State state, Player.Listener listener) {
        listener.onPlaybackSuppressionReasonChanged(state.f39382e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static /* synthetic */ void m32206S0(State state, Player.Listener listener) {
        listener.onIsPlayingChanged(m32170A0(state));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ void m32208T0(State state, Player.Listener listener) {
        listener.onPlaybackParametersChanged(state.f39390m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ void m32210U0(State state, Player.Listener listener) {
        listener.onRepeatModeChanged(state.f39384g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public static /* synthetic */ void m32212V0(State state, Player.Listener listener) {
        listener.onShuffleModeEnabledChanged(state.f39385h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static /* synthetic */ void m32214W0(State state, Player.Listener listener) {
        listener.onSeekBackIncrementChanged(state.f39387j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static /* synthetic */ void m32216X0(State state, Player.Listener listener) {
        listener.onSeekForwardIncrementChanged(state.f39388k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ void m32218Y0(State state, Player.Listener listener) {
        listener.onMaxSeekToPreviousPositionChanged(state.f39389l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ void m32220Z0(State state, Player.Listener listener) {
        listener.onAudioAttributesChanged(state.f39392o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ void m32222a1(State state, Player.Listener listener) {
        listener.onVideoSizeChanged(state.f39394q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static /* synthetic */ void m32224b1(State state, Player.Listener listener) {
        listener.onDeviceInfoChanged(state.f39396s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    private static State m32225c0(State.Builder builder, State state, long j3, List list, int i3, long j4, boolean z2) {
        long jM32254r0 = m32254r0(j3, state);
        boolean z3 = false;
        if (!list.isEmpty() && (i3 == -1 || i3 >= list.size())) {
            j4 = -9223372036854775807L;
            i3 = 0;
        }
        if (!list.isEmpty() && j4 == C16907C.TIME_UNSET) {
            j4 = Util.m33016n1(((MediaItemData) list.get(i3)).f39350l);
        }
        boolean z4 = state.f39402y.isEmpty() || list.isEmpty();
        if (!z4 && !((MediaItemData) state.f39402y.get(m32231f0(state))).f39339a.equals(((MediaItemData) list.get(i3)).f39339a)) {
            z3 = true;
        }
        if (z4 || z3 || j4 < jM32254r0) {
            builder.m32337T(i3).m32336S(-1, -1).m32335R(j4).m32334Q(AbstractC2507s1.m32610a(j4)).m32343Z(PositionSupplier.f39365a);
        } else if (j4 == jM32254r0) {
            builder.m32337T(i3);
            if (state.f39368C == -1 || !z2) {
                builder.m32336S(-1, -1).m32343Z(AbstractC2507s1.m32610a(m32227d0(state) - jM32254r0));
            } else {
                builder.m32343Z(AbstractC2507s1.m32610a(state.f39373H.get() - state.f39371F.get()));
            }
        } else {
            builder.m32337T(i3).m32336S(-1, -1).m32335R(j4).m32334Q(AbstractC2507s1.m32610a(Math.max(m32227d0(state), j4))).m32343Z(AbstractC2507s1.m32610a(Math.max(0L, state.f39374I.get() - (j4 - jM32254r0))));
        }
        return builder.m32332O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static /* synthetic */ void m32226c1(State state, Player.Listener listener) {
        listener.onPlaylistMetadataChanged(state.f39366A);
    }

    /* JADX INFO: renamed from: d0 */
    private static long m32227d0(State state) {
        return m32254r0(state.f39372G.get(), state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static /* synthetic */ void m32228d1(State state, Player.Listener listener) {
        listener.onSurfaceSizeChanged(state.f39399v.m32883b(), state.f39399v.m32882a());
    }

    /* JADX INFO: renamed from: e0 */
    private static long m32229e0(State state) {
        return m32254r0(state.f39370E.get(), state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static /* synthetic */ void m32230e1(State state, Player.Listener listener) {
        listener.onVolumeChanged(state.f39393p);
    }

    /* JADX INFO: renamed from: f0 */
    private static int m32231f0(State state) {
        int i3 = state.f39367B;
        if (i3 != -1) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static /* synthetic */ void m32232f1(State state, Player.Listener listener) {
        listener.onDeviceVolumeChanged(state.f39397t, state.f39398u);
    }

    /* JADX INFO: renamed from: g0 */
    private static int m32233g0(State state, Timeline.Window window, Timeline.Period period) {
        int iM32231f0 = m32231f0(state);
        return state.f39403z.m32362u() ? iM32231f0 : m32245m0(state.f39403z, iM32231f0, m32229e0(state), window, period);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static /* synthetic */ void m32234g1(State state, Player.Listener listener) {
        listener.onCues(state.f39395r.f39826b);
        listener.onCues(state.f39395r);
    }

    /* JADX INFO: renamed from: h0 */
    private static long m32235h0(State state, Object obj, Timeline.Period period) {
        return state.f39368C != -1 ? state.f39371F.get() : m32229e0(state) - state.f39403z.mo32285l(obj, period).m32380q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ void m32236h1(State state, Player.Listener listener) {
        listener.onMetadata(state.f39401x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i0 */
    private static Tracks m32237i0(State state) {
        return state.f39402y.isEmpty() ? Tracks.f39630c : ((MediaItemData) state.f39402y.get(m32231f0(state))).f39340b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ void m32238i1(State state, Player.Listener listener) {
        listener.onAvailableCommandsChanged(state.f39378a);
    }

    /* JADX INFO: renamed from: j0 */
    private static int m32239j0(List list, Timeline timeline, int i3, Timeline.Period period) {
        if (list.isEmpty()) {
            if (i3 < timeline.mo32290t()) {
                return i3;
            }
            return -1;
        }
        Object objM32277f = ((MediaItemData) list.get(i3)).m32277f(0);
        if (timeline.mo32281f(objM32277f) == -1) {
            return -1;
        }
        return timeline.mo32285l(objM32277f, period).f39477d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public /* synthetic */ void m32240j1(ListenableFuture listenableFuture) {
        Util.m32999i(this.f39337g);
        this.f39335e.remove(listenableFuture);
        if (!this.f39335e.isEmpty() || this.f39338h) {
            return;
        }
        m32246m1(m32267s0(), false, false);
    }

    /* JADX INFO: renamed from: k0 */
    private static int m32241k0(State state, State state2, int i3, boolean z2, Timeline.Window window) {
        Timeline timeline = state.f39403z;
        Timeline timeline2 = state2.f39403z;
        if (timeline2.m32362u() && timeline.m32362u()) {
            return -1;
        }
        if (timeline2.m32362u() != timeline.m32362u()) {
            return 3;
        }
        Object obj = state.f39403z.m32361r(m32231f0(state), window).f39503b;
        Object obj2 = state2.f39403z.m32361r(m32231f0(state2), window).f39503b;
        if ((obj instanceof PlaceholderUid) && !(obj2 instanceof PlaceholderUid)) {
            return -1;
        }
        if (!obj.equals(obj2)) {
            if (i3 == 0) {
                return 1;
            }
            return i3 == 1 ? 2 : 3;
        }
        if (i3 != 0 || m32229e0(state) <= m32229e0(state2)) {
            return (i3 == 1 && z2) ? 2 : -1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m32242k1(Runnable runnable) {
        if (this.f39334d.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f39334d.post(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l0 */
    private static MediaMetadata m32243l0(State state) {
        return state.f39402y.isEmpty() ? MediaMetadata.f39171K : ((MediaItemData) state.f39402y.get(m32231f0(state))).f39356r;
    }

    /* JADX INFO: renamed from: l1 */
    private boolean m32244l1(int i3) {
        return !this.f39338h && this.f39337g.f39378a.m32152c(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static int m32245m0(Timeline timeline, int i3, long j3, Timeline.Window window, Timeline.Period period) {
        return timeline.mo32281f(timeline.m32359n(window, period, i3, Util.m32936G0(j3)).first);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m1 */
    private void m32246m1(final State state, boolean z2, boolean z3) {
        State state2 = this.f39337g;
        this.f39337g = state;
        if (state.f39375J || state.f39400w) {
            this.f39337g = state.m32291a().m32333P().m32339V(false).m32332O();
        }
        boolean z4 = state2.f39379b != state.f39379b;
        boolean z5 = state2.f39381d != state.f39381d;
        Tracks tracksM32237i0 = m32237i0(state2);
        final Tracks tracksM32237i1 = m32237i0(state);
        MediaMetadata mediaMetadataM32243l0 = m32243l0(state2);
        final MediaMetadata mediaMetadataM32243l1 = m32243l0(state);
        final int iM32250p0 = m32250p0(state2, state, z2, this.f38834a, this.f39336f);
        boolean zEquals = state2.f39403z.equals(state.f39403z);
        final int iM32241k0 = m32241k0(state2, state, iM32250p0, z3, this.f38834a);
        if (!zEquals) {
            final int iM32261v0 = m32261v0(state2.f39402y, state.f39402y);
            this.f39332b.m32751i(0, new ListenerSet.Event() { // from class: androidx.media3.common.m1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32180F0(state, iM32261v0, (Player.Listener) obj);
                }
            });
        }
        if (iM32250p0 != -1) {
            final Player.PositionInfo positionInfoM32252q0 = m32252q0(state2, false, this.f38834a, this.f39336f);
            final Player.PositionInfo positionInfoM32252q1 = m32252q0(state, state.f39375J, this.f38834a, this.f39336f);
            this.f39332b.m32751i(11, new ListenerSet.Event() { // from class: androidx.media3.common.n0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32182G0(iM32250p0, positionInfoM32252q0, positionInfoM32252q1, (Player.Listener) obj);
                }
            });
        }
        if (iM32241k0 != -1) {
            final MediaItem mediaItem = state.f39403z.m32362u() ? null : ((MediaItemData) state.f39402y.get(m32231f0(state))).f39341c;
            this.f39332b.m32751i(1, new ListenerSet.Event() { // from class: androidx.media3.common.z0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaItemTransition(mediaItem, iM32241k0);
                }
            });
        }
        if (!Util.m32981c(state2.f39383f, state.f39383f)) {
            this.f39332b.m32751i(10, new ListenerSet.Event() { // from class: androidx.media3.common.c1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32186I0(state, (Player.Listener) obj);
                }
            });
            if (state.f39383f != null) {
                this.f39332b.m32751i(10, new ListenerSet.Event() { // from class: androidx.media3.common.d1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        SimpleBasePlayer.m32188J0(state, (Player.Listener) obj);
                    }
                });
            }
        }
        if (!state2.f39391n.equals(state.f39391n)) {
            this.f39332b.m32751i(19, new ListenerSet.Event() { // from class: androidx.media3.common.e1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32190K0(state, (Player.Listener) obj);
                }
            });
        }
        if (!tracksM32237i0.equals(tracksM32237i1)) {
            this.f39332b.m32751i(2, new ListenerSet.Event() { // from class: androidx.media3.common.f1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onTracksChanged(tracksM32237i1);
                }
            });
        }
        if (!mediaMetadataM32243l0.equals(mediaMetadataM32243l1)) {
            this.f39332b.m32751i(14, new ListenerSet.Event() { // from class: androidx.media3.common.g1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaMetadataChanged(mediaMetadataM32243l1);
                }
            });
        }
        if (state2.f39386i != state.f39386i) {
            this.f39332b.m32751i(3, new ListenerSet.Event() { // from class: androidx.media3.common.h1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32196N0(state, (Player.Listener) obj);
                }
            });
        }
        if (z4 || z5) {
            this.f39332b.m32751i(-1, new ListenerSet.Event() { // from class: androidx.media3.common.i1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32198O0(state, (Player.Listener) obj);
                }
            });
        }
        if (z5) {
            this.f39332b.m32751i(4, new ListenerSet.Event() { // from class: androidx.media3.common.n1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32200P0(state, (Player.Listener) obj);
                }
            });
        }
        if (z4 || state2.f39380c != state.f39380c) {
            this.f39332b.m32751i(5, new ListenerSet.Event() { // from class: androidx.media3.common.o1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32202Q0(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39382e != state.f39382e) {
            this.f39332b.m32751i(6, new ListenerSet.Event() { // from class: androidx.media3.common.p1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32204R0(state, (Player.Listener) obj);
                }
            });
        }
        if (m32170A0(state2) != m32170A0(state)) {
            this.f39332b.m32751i(7, new ListenerSet.Event() { // from class: androidx.media3.common.g0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32206S0(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39390m.equals(state.f39390m)) {
            this.f39332b.m32751i(12, new ListenerSet.Event() { // from class: androidx.media3.common.h0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32208T0(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39384g != state.f39384g) {
            this.f39332b.m32751i(8, new ListenerSet.Event() { // from class: androidx.media3.common.i0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32210U0(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39385h != state.f39385h) {
            this.f39332b.m32751i(9, new ListenerSet.Event() { // from class: androidx.media3.common.j0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32212V0(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39387j != state.f39387j) {
            this.f39332b.m32751i(16, new ListenerSet.Event() { // from class: androidx.media3.common.k0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32214W0(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39388k != state.f39388k) {
            this.f39332b.m32751i(17, new ListenerSet.Event() { // from class: androidx.media3.common.l0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32216X0(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39389l != state.f39389l) {
            this.f39332b.m32751i(18, new ListenerSet.Event() { // from class: androidx.media3.common.m0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32218Y0(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39392o.equals(state.f39392o)) {
            this.f39332b.m32751i(20, new ListenerSet.Event() { // from class: androidx.media3.common.o0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32220Z0(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39394q.equals(state.f39394q)) {
            this.f39332b.m32751i(25, new ListenerSet.Event() { // from class: androidx.media3.common.p0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32222a1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39396s.equals(state.f39396s)) {
            this.f39332b.m32751i(29, new ListenerSet.Event() { // from class: androidx.media3.common.r0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32224b1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39366A.equals(state.f39366A)) {
            this.f39332b.m32751i(15, new ListenerSet.Event() { // from class: androidx.media3.common.s0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32226c1(state, (Player.Listener) obj);
                }
            });
        }
        if (state.f39400w) {
            this.f39332b.m32751i(26, new C2509t0());
        }
        if (!state2.f39399v.equals(state.f39399v)) {
            this.f39332b.m32751i(24, new ListenerSet.Event() { // from class: androidx.media3.common.u0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32228d1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39393p != state.f39393p) {
            this.f39332b.m32751i(22, new ListenerSet.Event() { // from class: androidx.media3.common.v0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32230e1(state, (Player.Listener) obj);
                }
            });
        }
        if (state2.f39397t != state.f39397t || state2.f39398u != state.f39398u) {
            this.f39332b.m32751i(30, new ListenerSet.Event() { // from class: androidx.media3.common.w0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32232f1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39395r.equals(state.f39395r)) {
            this.f39332b.m32751i(27, new ListenerSet.Event() { // from class: androidx.media3.common.x0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32234g1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39401x.equals(state.f39401x) && state.f39401x.f39274c != C16907C.TIME_UNSET) {
            this.f39332b.m32751i(28, new ListenerSet.Event() { // from class: androidx.media3.common.y0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32236h1(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f39378a.equals(state.f39378a)) {
            this.f39332b.m32751i(13, new ListenerSet.Event() { // from class: androidx.media3.common.a1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m32238i1(state, (Player.Listener) obj);
                }
            });
        }
        this.f39332b.m32750f();
    }

    /* JADX INFO: renamed from: n0 */
    private static long m32247n0(State state, Object obj, Timeline.Period period) {
        state.f39403z.mo32285l(obj, period);
        int i3 = state.f39368C;
        return Util.m33016n1(i3 == -1 ? period.f39478f : period.m32368e(i3, state.f39369D));
    }

    /* JADX INFO: renamed from: n1 */
    private void m32248n1(ListenableFuture listenableFuture, Supplier supplier) {
        m32249o1(listenableFuture, supplier, false, false);
    }

    /* JADX INFO: renamed from: o1 */
    private void m32249o1(final ListenableFuture listenableFuture, Supplier supplier, boolean z2, boolean z3) {
        if (listenableFuture.isDone() && this.f39335e.isEmpty()) {
            m32246m1(m32267s0(), z2, z3);
            return;
        }
        this.f39335e.add(listenableFuture);
        m32246m1(m32266o0((State) supplier.get()), z2, z3);
        listenableFuture.addListener(new Runnable() { // from class: androidx.media3.common.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f39746b.m32240j1(listenableFuture);
            }
        }, new Executor() { // from class: androidx.media3.common.l1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f39749b.m32242k1(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    private static int m32250p0(State state, State state2, boolean z2, Timeline.Window window, Timeline.Period period) {
        if (state2.f39375J) {
            return state2.f39376K;
        }
        if (z2) {
            return 1;
        }
        if (state.f39402y.isEmpty()) {
            return -1;
        }
        if (state2.f39402y.isEmpty()) {
            return 4;
        }
        Object objMo32288q = state.f39403z.mo32288q(m32233g0(state, window, period));
        Object objMo32288q2 = state2.f39403z.mo32288q(m32233g0(state2, window, period));
        if ((objMo32288q instanceof PlaceholderUid) && !(objMo32288q2 instanceof PlaceholderUid)) {
            return -1;
        }
        if (objMo32288q2.equals(objMo32288q) && state.f39368C == state2.f39368C && state.f39369D == state2.f39369D) {
            long jM32235h0 = m32235h0(state, objMo32288q, period);
            if (Math.abs(jM32235h0 - m32235h0(state2, objMo32288q2, period)) < 1000) {
                return -1;
            }
            long jM32247n0 = m32247n0(state, objMo32288q, period);
            return (jM32247n0 == C16907C.TIME_UNSET || jM32235h0 < jM32247n0) ? 5 : 0;
        }
        if (state2.f39403z.mo32281f(objMo32288q) == -1) {
            return 4;
        }
        long jM32235h1 = m32235h0(state, objMo32288q, period);
        long jM32247n1 = m32247n0(state, objMo32288q, period);
        return (jM32247n1 == C16907C.TIME_UNSET || jM32235h1 < jM32247n1) ? 3 : 0;
    }

    /* JADX INFO: renamed from: p1 */
    private void m32251p1() {
        if (Thread.currentThread() != this.f39333c.getThread()) {
            throw new IllegalStateException(Util.m32927C("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.f39333c.getThread().getName()));
        }
        if (this.f39337g == null) {
            this.f39337g = m32267s0();
        }
    }

    /* JADX INFO: renamed from: q0 */
    private static Player.PositionInfo m32252q0(State state, boolean z2, Timeline.Window window, Timeline.Period period) {
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i3;
        long j3;
        long jM32229e0;
        int iM32231f0 = m32231f0(state);
        if (state.f39403z.m32362u()) {
            obj = null;
            mediaItem = null;
            obj2 = null;
            i3 = -1;
        } else {
            int iM32233g0 = m32233g0(state, window, period);
            Object obj3 = state.f39403z.mo32284k(iM32233g0, period, true).f39476c;
            Object obj4 = state.f39403z.m32361r(iM32231f0, window).f39503b;
            i3 = iM32233g0;
            mediaItem = window.f39505d;
            obj = obj4;
            obj2 = obj3;
        }
        if (z2) {
            j3 = state.f39377L;
            jM32229e0 = state.f39368C == -1 ? j3 : m32229e0(state);
        } else {
            long jM32229e1 = m32229e0(state);
            j3 = state.f39368C != -1 ? state.f39371F.get() : jM32229e1;
            jM32229e0 = jM32229e1;
        }
        return new Player.PositionInfo(obj, iM32231f0, mediaItem, obj2, i3, j3, jM32229e0, state.f39368C, state.f39369D);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r0 */
    private static long m32254r0(long j3, State state) {
        if (j3 != C16907C.TIME_UNSET) {
            return j3;
        }
        if (state.f39402y.isEmpty()) {
            return 0L;
        }
        return Util.m33016n1(((MediaItemData) state.f39402y.get(m32231f0(state))).f39350l);
    }

    /* JADX INFO: renamed from: t0 */
    private static State m32257t0(State state, List list, Timeline.Period period) {
        State.Builder builderM32291a = state.m32291a();
        builderM32291a.m32342Y(list);
        Timeline timeline = builderM32291a.f39443z;
        long j3 = state.f39370E.get();
        int iM32231f0 = m32231f0(state);
        int iM32239j0 = m32239j0(state.f39402y, timeline, iM32231f0, period);
        long j4 = iM32239j0 == -1 ? C16907C.TIME_UNSET : j3;
        for (int i3 = iM32231f0 + 1; iM32239j0 == -1 && i3 < state.f39402y.size(); i3++) {
            iM32239j0 = m32239j0(state.f39402y, timeline, i3, period);
        }
        if (state.f39381d != 1 && iM32239j0 == -1) {
            builderM32291a.m32341X(4).m32338U(false);
        }
        return m32225c0(builderM32291a, state, j3, list, iM32239j0, j4, true);
    }

    /* JADX INFO: renamed from: u0 */
    private static State m32259u0(State state, List list, int i3, long j3) {
        State.Builder builderM32291a = state.m32291a();
        builderM32291a.m32342Y(list);
        if (state.f39381d != 1) {
            if (list.isEmpty() || (i3 != -1 && i3 >= list.size())) {
                builderM32291a.m32341X(4).m32338U(false);
            } else {
                builderM32291a.m32341X(2);
            }
        }
        return m32225c0(builderM32291a, state, state.f39370E.get(), list, i3, j3, false);
    }

    /* JADX INFO: renamed from: v0 */
    private static int m32261v0(List list, List list2) {
        if (list.size() != list2.size()) {
            return 0;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= list.size()) {
                return 1;
            }
            Object obj = ((MediaItemData) list.get(i3)).f39339a;
            Object obj2 = ((MediaItemData) list2.get(i3)).f39339a;
            boolean z2 = (obj instanceof PlaceholderUid) && !(obj2 instanceof PlaceholderUid);
            if (!obj.equals(obj2) && !z2) {
                return 0;
            }
            i3++;
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: a */
    public final void mo32148a(final int i3, int i4) {
        final int iMin;
        m32251p1();
        Assertions.m32640a(i3 >= 0 && i4 >= i3);
        final State state = this.f39337g;
        int size = state.f39402y.size();
        if (!m32244l1(20) || size == 0 || i3 >= size || i3 == (iMin = Math.min(i4, size))) {
            return;
        }
        m32248n1(m32268w0(i3, iMin), new Supplier() { // from class: androidx.media3.common.j1
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return this.f39741b.m32172B0(state, i3, iMin);
            }
        });
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: c */
    public final PlaybackException mo31917c() {
        m32251p1();
        return this.f39337g.f39383f;
    }

    @Override // androidx.media3.common.Player
    public final long getContentPosition() {
        m32251p1();
        return m32229e0(this.f39337g);
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdGroupIndex() {
        m32251p1();
        return this.f39337g.f39368C;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdIndexInAdGroup() {
        m32251p1();
        return this.f39337g.f39369D;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentMediaItemIndex() {
        m32251p1();
        return m32231f0(this.f39337g);
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentPeriodIndex() {
        m32251p1();
        return m32233g0(this.f39337g, this.f38834a, this.f39336f);
    }

    @Override // androidx.media3.common.Player
    public final long getCurrentPosition() {
        m32251p1();
        return isPlayingAd() ? this.f39337g.f39371F.get() : getContentPosition();
    }

    @Override // androidx.media3.common.Player
    public final Timeline getCurrentTimeline() {
        m32251p1();
        return this.f39337g.f39403z;
    }

    @Override // androidx.media3.common.Player
    public final Tracks getCurrentTracks() {
        m32251p1();
        return m32237i0(this.f39337g);
    }

    @Override // androidx.media3.common.Player
    public final long getDuration() {
        m32251p1();
        if (!isPlayingAd()) {
            return mo31776d();
        }
        this.f39337g.f39403z.m32358j(getCurrentPeriodIndex(), this.f39336f);
        Timeline.Period period = this.f39336f;
        State state = this.f39337g;
        return Util.m33016n1(period.m32368e(state.f39368C, state.f39369D));
    }

    @Override // androidx.media3.common.Player
    public final boolean getPlayWhenReady() {
        m32251p1();
        return this.f39337g.f39379b;
    }

    @Override // androidx.media3.common.Player
    public final PlaybackParameters getPlaybackParameters() {
        m32251p1();
        return this.f39337g.f39390m;
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackState() {
        m32251p1();
        return this.f39337g.f39381d;
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackSuppressionReason() {
        m32251p1();
        return this.f39337g.f39382e;
    }

    @Override // androidx.media3.common.Player
    public final int getRepeatMode() {
        m32251p1();
        return this.f39337g.f39384g;
    }

    @Override // androidx.media3.common.Player
    public final boolean getShuffleModeEnabled() {
        m32251p1();
        return this.f39337g.f39385h;
    }

    @Override // androidx.media3.common.Player
    public final long getTotalBufferedDuration() {
        m32251p1();
        return this.f39337g.f39374I.get();
    }

    @Override // androidx.media3.common.Player
    public final float getVolume() {
        m32251p1();
        return this.f39337g.f39393p;
    }

    @Override // androidx.media3.common.Player
    public final boolean isPlayingAd() {
        m32251p1();
        return this.f39337g.f39368C != -1;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: k */
    public final void mo31918k(Player.Listener listener) {
        m32251p1();
        this.f39332b.m32753k(listener);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: l */
    public final void mo31919l(Player.Listener listener) {
        this.f39332b.m32747c((Player.Listener) Assertions.m32644e(listener));
    }

    /* JADX INFO: renamed from: o0 */
    protected State m32266o0(State state) {
        return state;
    }

    @Override // androidx.media3.common.BasePlayer
    /* JADX INFO: renamed from: p */
    public final void mo31779p(final int i3, final long j3, int i4, boolean z2) {
        m32251p1();
        Assertions.m32640a(i3 >= 0);
        final State state = this.f39337g;
        if (!m32244l1(i4) || isPlayingAd()) {
            return;
        }
        if (state.f39402y.isEmpty() || i3 < state.f39402y.size()) {
            m32249o1(m32269x0(i3, j3, i4), new Supplier() { // from class: androidx.media3.common.b1
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m32174C0(state, i3, j3);
                }
            }, true, z2);
        }
    }

    /* JADX INFO: renamed from: s0 */
    protected abstract State m32267s0();

    @Override // androidx.media3.common.Player
    public final void setPlayWhenReady(final boolean z2) {
        m32251p1();
        final State state = this.f39337g;
        if (m32244l1(1)) {
            m32248n1(m32270y0(z2), new Supplier() { // from class: androidx.media3.common.f0
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m32176D0(state, z2);
                }
            });
        }
    }

    @Override // androidx.media3.common.Player
    public final void setVolume(final float f3) {
        m32251p1();
        final State state = this.f39337g;
        if (m32244l1(24)) {
            m32248n1(m32271z0(f3), new Supplier() { // from class: androidx.media3.common.q0
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return SimpleBasePlayer.m32178E0(state, f3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w0 */
    protected ListenableFuture m32268w0(int i3, int i4) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    /* JADX INFO: renamed from: x0 */
    protected ListenableFuture m32269x0(int i3, long j3, int i4) {
        throw new IllegalStateException("Missing implementation to handle one of the COMMAND_SEEK_*");
    }

    /* JADX INFO: renamed from: y0 */
    protected ListenableFuture m32270y0(boolean z2) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PLAY_PAUSE");
    }

    /* JADX INFO: renamed from: z0 */
    protected ListenableFuture m32271z0(float f3) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VOLUME");
    }
}
