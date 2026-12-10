package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Timeline implements Bundleable {

    /* JADX INFO: renamed from: b */
    public static final Timeline f39464b = new Timeline() { // from class: androidx.media3.common.Timeline.1
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: f */
        public int mo32281f(Object obj) {
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Period mo32284k(int i3, Period period, boolean z2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: m */
        public int mo32286m() {
            return 0;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo32288q(int i3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Window mo32289s(int i3, Window window, long j3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: t */
        public int mo32290t() {
            return 0;
        }
    };

    /* JADX INFO: renamed from: c */
    private static final String f39465c = Util.m33029t0(0);

    /* JADX INFO: renamed from: d */
    private static final String f39466d = Util.m33029t0(1);

    /* JADX INFO: renamed from: f */
    private static final String f39467f = Util.m33029t0(2);

    /* JADX INFO: renamed from: g */
    public static final Bundleable.Creator f39468g = new Bundleable.Creator() { // from class: androidx.media3.common.v1
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Timeline.m32354b(bundle);
        }
    };

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Period implements Bundleable {

        /* JADX INFO: renamed from: j */
        private static final String f39469j = Util.m33029t0(0);

        /* JADX INFO: renamed from: k */
        private static final String f39470k = Util.m33029t0(1);

        /* JADX INFO: renamed from: l */
        private static final String f39471l = Util.m33029t0(2);

        /* JADX INFO: renamed from: m */
        private static final String f39472m = Util.m33029t0(3);

        /* JADX INFO: renamed from: n */
        private static final String f39473n = Util.m33029t0(4);

        /* JADX INFO: renamed from: o */
        public static final Bundleable.Creator f39474o = new Bundleable.Creator() { // from class: androidx.media3.common.w1
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Timeline.Period.m32366c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public Object f39475b;

        /* JADX INFO: renamed from: c */
        public Object f39476c;

        /* JADX INFO: renamed from: d */
        public int f39477d;

        /* JADX INFO: renamed from: f */
        public long f39478f;

        /* JADX INFO: renamed from: g */
        public long f39479g;

        /* JADX INFO: renamed from: h */
        public boolean f39480h;

        /* JADX INFO: renamed from: i */
        private AdPlaybackState f39481i = AdPlaybackState.f38783i;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Period m32366c(Bundle bundle) {
            int i3 = bundle.getInt(f39469j, 0);
            long j3 = bundle.getLong(f39470k, C16907C.TIME_UNSET);
            long j4 = bundle.getLong(f39471l, 0L);
            boolean z2 = bundle.getBoolean(f39472m, false);
            Bundle bundle2 = bundle.getBundle(f39473n);
            AdPlaybackState adPlaybackState = bundle2 != null ? (AdPlaybackState) AdPlaybackState.f38789o.fromBundle(bundle2) : AdPlaybackState.f38783i;
            Period period = new Period();
            period.m32387x(null, null, i3, j3, j4, adPlaybackState, z2);
            return period;
        }

        /* JADX INFO: renamed from: d */
        public int m32367d(int i3) {
            return this.f39481i.m31735d(i3).f38806c;
        }

        /* JADX INFO: renamed from: e */
        public long m32368e(int i3, int i4) {
            AdPlaybackState.AdGroup adGroupM31735d = this.f39481i.m31735d(i3);
            return adGroupM31735d.f38806c != -1 ? adGroupM31735d.f38810h[i4] : C16907C.TIME_UNSET;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Period.class.equals(obj.getClass())) {
                return false;
            }
            Period period = (Period) obj;
            return Util.m32981c(this.f39475b, period.f39475b) && Util.m32981c(this.f39476c, period.f39476c) && this.f39477d == period.f39477d && this.f39478f == period.f39478f && this.f39479g == period.f39479g && this.f39480h == period.f39480h && Util.m32981c(this.f39481i, period.f39481i);
        }

        /* JADX INFO: renamed from: f */
        public int m32369f() {
            return this.f39481i.f38791c;
        }

        /* JADX INFO: renamed from: g */
        public int m32370g(long j3) {
            return this.f39481i.m31736e(j3, this.f39478f);
        }

        /* JADX INFO: renamed from: h */
        public int m32371h(long j3) {
            return this.f39481i.m31737f(j3, this.f39478f);
        }

        public int hashCode() {
            Object obj = this.f39475b;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f39476c;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f39477d) * 31;
            long j3 = this.f39478f;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f39479g;
            return ((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f39480h ? 1 : 0)) * 31) + this.f39481i.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public long m32372i(int i3) {
            return this.f39481i.m31735d(i3).f38805b;
        }

        /* JADX INFO: renamed from: j */
        public long m32373j() {
            return this.f39481i.f38792d;
        }

        /* JADX INFO: renamed from: k */
        public int m32374k(int i3, int i4) {
            AdPlaybackState.AdGroup adGroupM31735d = this.f39481i.m31735d(i3);
            if (adGroupM31735d.f38806c != -1) {
                return adGroupM31735d.f38809g[i4];
            }
            return 0;
        }

        /* JADX INFO: renamed from: l */
        public long m32375l(int i3) {
            return this.f39481i.m31735d(i3).f38811i;
        }

        /* JADX INFO: renamed from: m */
        public long m32376m() {
            return Util.m33016n1(this.f39478f);
        }

        /* JADX INFO: renamed from: n */
        public long m32377n() {
            return this.f39478f;
        }

        /* JADX INFO: renamed from: o */
        public int m32378o(int i3) {
            return this.f39481i.m31735d(i3).m31754f();
        }

        /* JADX INFO: renamed from: p */
        public int m32379p(int i3, int i4) {
            return this.f39481i.m31735d(i3).m31755g(i4);
        }

        /* JADX INFO: renamed from: q */
        public long m32380q() {
            return Util.m33016n1(this.f39479g);
        }

        /* JADX INFO: renamed from: r */
        public long m32381r() {
            return this.f39479g;
        }

        /* JADX INFO: renamed from: s */
        public int m32382s() {
            return this.f39481i.f38794g;
        }

        /* JADX INFO: renamed from: t */
        public boolean m32383t(int i3) {
            return !this.f39481i.m31735d(i3).m31756h();
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            int i3 = this.f39477d;
            if (i3 != 0) {
                bundle.putInt(f39469j, i3);
            }
            long j3 = this.f39478f;
            if (j3 != C16907C.TIME_UNSET) {
                bundle.putLong(f39470k, j3);
            }
            long j4 = this.f39479g;
            if (j4 != 0) {
                bundle.putLong(f39471l, j4);
            }
            boolean z2 = this.f39480h;
            if (z2) {
                bundle.putBoolean(f39472m, z2);
            }
            if (!this.f39481i.equals(AdPlaybackState.f38783i)) {
                bundle.putBundle(f39473n, this.f39481i.toBundle());
            }
            return bundle;
        }

        /* JADX INFO: renamed from: u */
        public boolean m32384u(int i3) {
            return i3 == m32369f() - 1 && this.f39481i.m31739h(i3);
        }

        /* JADX INFO: renamed from: v */
        public boolean m32385v(int i3) {
            return this.f39481i.m31735d(i3).f38812j;
        }

        /* JADX INFO: renamed from: w */
        public Period m32386w(Object obj, Object obj2, int i3, long j3, long j4) {
            return m32387x(obj, obj2, i3, j3, j4, AdPlaybackState.f38783i, false);
        }

        /* JADX INFO: renamed from: x */
        public Period m32387x(Object obj, Object obj2, int i3, long j3, long j4, AdPlaybackState adPlaybackState, boolean z2) {
            this.f39475b = obj;
            this.f39476c = obj2;
            this.f39477d = i3;
            this.f39478f = j3;
            this.f39479g = j4;
            this.f39481i = adPlaybackState;
            this.f39480h = z2;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @UnstableApi
    public static final class RemotableTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final ImmutableList f39482h;

        /* JADX INFO: renamed from: i */
        private final ImmutableList f39483i;

        /* JADX INFO: renamed from: j */
        private final int[] f39484j;

        /* JADX INFO: renamed from: k */
        private final int[] f39485k;

        public RemotableTimeline(ImmutableList immutableList, ImmutableList immutableList2, int[] iArr) {
            Assertions.m32640a(immutableList.size() == iArr.length);
            this.f39482h = immutableList;
            this.f39483i = immutableList2;
            this.f39484j = iArr;
            this.f39485k = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f39485k[iArr[i3]] = i3;
            }
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: e */
        public int mo32280e(boolean z2) {
            if (m32362u()) {
                return -1;
            }
            if (z2) {
                return this.f39484j[0];
            }
            return 0;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: f */
        public int mo32281f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: g */
        public int mo32282g(boolean z2) {
            if (m32362u()) {
                return -1;
            }
            return z2 ? this.f39484j[mo32290t() - 1] : mo32290t() - 1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: i */
        public int mo32283i(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo32282g(z2)) {
                return z2 ? this.f39484j[this.f39485k[i3] + 1] : i3 + 1;
            }
            if (i4 == 2) {
                return mo32280e(z2);
            }
            return -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: k */
        public Period mo32284k(int i3, Period period, boolean z2) {
            Period period2 = (Period) this.f39483i.get(i3);
            period.m32387x(period2.f39475b, period2.f39476c, period2.f39477d, period2.f39478f, period2.f39479g, period2.f39481i, period2.f39480h);
            return period;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: m */
        public int mo32286m() {
            return this.f39483i.size();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: p */
        public int mo32287p(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo32280e(z2)) {
                return z2 ? this.f39484j[this.f39485k[i3] - 1] : i3 - 1;
            }
            if (i4 == 2) {
                return mo32282g(z2);
            }
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo32288q(int i3) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: s */
        public Window mo32289s(int i3, Window window, long j3) {
            Window window2 = (Window) this.f39482h.get(i3);
            window.m32396i(window2.f39503b, window2.f39505d, window2.f39506f, window2.f39507g, window2.f39508h, window2.f39509i, window2.f39510j, window2.f39511k, window2.f39513m, window2.f39515o, window2.f39516p, window2.f39517q, window2.f39518r, window2.f39519s);
            window.f39514n = window2.f39514n;
            return window;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: t */
        public int mo32290t() {
            return this.f39482h.size();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Window implements Bundleable {

        /* JADX INFO: renamed from: c */
        public Object f39504c;

        /* JADX INFO: renamed from: f */
        public Object f39506f;

        /* JADX INFO: renamed from: g */
        public long f39507g;

        /* JADX INFO: renamed from: h */
        public long f39508h;

        /* JADX INFO: renamed from: i */
        public long f39509i;

        /* JADX INFO: renamed from: j */
        public boolean f39510j;

        /* JADX INFO: renamed from: k */
        public boolean f39511k;

        /* JADX INFO: renamed from: l */
        public boolean f39512l;

        /* JADX INFO: renamed from: m */
        public MediaItem.LiveConfiguration f39513m;

        /* JADX INFO: renamed from: n */
        public boolean f39514n;

        /* JADX INFO: renamed from: o */
        public long f39515o;

        /* JADX INFO: renamed from: p */
        public long f39516p;

        /* JADX INFO: renamed from: q */
        public int f39517q;

        /* JADX INFO: renamed from: r */
        public int f39518r;

        /* JADX INFO: renamed from: s */
        public long f39519s;

        /* JADX INFO: renamed from: t */
        public static final Object f39496t = new Object();

        /* JADX INFO: renamed from: u */
        private static final Object f39497u = new Object();

        /* JADX INFO: renamed from: v */
        private static final MediaItem f39498v = new MediaItem.Builder().m31939e("androidx.media3.common.Timeline").m31944j(Uri.EMPTY).m31935a();

        /* JADX INFO: renamed from: w */
        private static final String f39499w = Util.m33029t0(1);

        /* JADX INFO: renamed from: x */
        private static final String f39500x = Util.m33029t0(2);

        /* JADX INFO: renamed from: y */
        private static final String f39501y = Util.m33029t0(3);

        /* JADX INFO: renamed from: z */
        private static final String f39502z = Util.m33029t0(4);

        /* JADX INFO: renamed from: A */
        private static final String f39486A = Util.m33029t0(5);

        /* JADX INFO: renamed from: B */
        private static final String f39487B = Util.m33029t0(6);

        /* JADX INFO: renamed from: C */
        private static final String f39488C = Util.m33029t0(7);

        /* JADX INFO: renamed from: D */
        private static final String f39489D = Util.m33029t0(8);

        /* JADX INFO: renamed from: E */
        private static final String f39490E = Util.m33029t0(9);

        /* JADX INFO: renamed from: F */
        private static final String f39491F = Util.m33029t0(10);

        /* JADX INFO: renamed from: G */
        private static final String f39492G = Util.m33029t0(11);

        /* JADX INFO: renamed from: H */
        private static final String f39493H = Util.m33029t0(12);

        /* JADX INFO: renamed from: I */
        private static final String f39494I = Util.m33029t0(13);

        /* JADX INFO: renamed from: J */
        public static final Bundleable.Creator f39495J = new Bundleable.Creator() { // from class: androidx.media3.common.x1
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Timeline.Window.m32389b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public Object f39503b = f39496t;

        /* JADX INFO: renamed from: d */
        public MediaItem f39505d = f39498v;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static Window m32389b(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f39499w);
            MediaItem mediaItem = bundle2 != null ? (MediaItem) MediaItem.f39025r.fromBundle(bundle2) : MediaItem.f39018k;
            long j3 = bundle.getLong(f39500x, C16907C.TIME_UNSET);
            long j4 = bundle.getLong(f39501y, C16907C.TIME_UNSET);
            long j5 = bundle.getLong(f39502z, C16907C.TIME_UNSET);
            boolean z2 = bundle.getBoolean(f39486A, false);
            boolean z3 = bundle.getBoolean(f39487B, false);
            Bundle bundle3 = bundle.getBundle(f39488C);
            MediaItem.LiveConfiguration liveConfiguration = bundle3 != null ? (MediaItem.LiveConfiguration) MediaItem.LiveConfiguration.f39106n.fromBundle(bundle3) : null;
            boolean z4 = bundle.getBoolean(f39489D, false);
            long j6 = bundle.getLong(f39490E, 0L);
            long j7 = bundle.getLong(f39491F, C16907C.TIME_UNSET);
            int i3 = bundle.getInt(f39492G, 0);
            int i4 = bundle.getInt(f39493H, 0);
            long j8 = bundle.getLong(f39494I, 0L);
            Window window = new Window();
            window.m32396i(f39497u, mediaItem, null, j3, j4, j5, z2, z3, liveConfiguration, j6, j7, i3, i4, j8);
            window.f39514n = z4;
            return window;
        }

        /* JADX INFO: renamed from: c */
        public long m32390c() {
            return Util.m32982c0(this.f39509i);
        }

        /* JADX INFO: renamed from: d */
        public long m32391d() {
            return Util.m33016n1(this.f39515o);
        }

        /* JADX INFO: renamed from: e */
        public long m32392e() {
            return this.f39515o;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Window.class.equals(obj.getClass())) {
                return false;
            }
            Window window = (Window) obj;
            return Util.m32981c(this.f39503b, window.f39503b) && Util.m32981c(this.f39505d, window.f39505d) && Util.m32981c(this.f39506f, window.f39506f) && Util.m32981c(this.f39513m, window.f39513m) && this.f39507g == window.f39507g && this.f39508h == window.f39508h && this.f39509i == window.f39509i && this.f39510j == window.f39510j && this.f39511k == window.f39511k && this.f39514n == window.f39514n && this.f39515o == window.f39515o && this.f39516p == window.f39516p && this.f39517q == window.f39517q && this.f39518r == window.f39518r && this.f39519s == window.f39519s;
        }

        /* JADX INFO: renamed from: f */
        public long m32393f() {
            return Util.m33016n1(this.f39516p);
        }

        /* JADX INFO: renamed from: g */
        public long m32394g() {
            return this.f39519s;
        }

        /* JADX INFO: renamed from: h */
        public boolean m32395h() {
            Assertions.m32646g(this.f39512l == (this.f39513m != null));
            return this.f39513m != null;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f39503b.hashCode()) * 31) + this.f39505d.hashCode()) * 31;
            Object obj = this.f39506f;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.f39513m;
            int iHashCode3 = (iHashCode2 + (liveConfiguration != null ? liveConfiguration.hashCode() : 0)) * 31;
            long j3 = this.f39507g;
            int i3 = (iHashCode3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f39508h;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f39509i;
            int i5 = (((((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f39510j ? 1 : 0)) * 31) + (this.f39511k ? 1 : 0)) * 31) + (this.f39514n ? 1 : 0)) * 31;
            long j6 = this.f39515o;
            int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f39516p;
            int i7 = (((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f39517q) * 31) + this.f39518r) * 31;
            long j8 = this.f39519s;
            return i7 + ((int) (j8 ^ (j8 >>> 32)));
        }

        /* JADX INFO: renamed from: i */
        public Window m32396i(Object obj, MediaItem mediaItem, Object obj2, long j3, long j4, long j5, boolean z2, boolean z3, MediaItem.LiveConfiguration liveConfiguration, long j6, long j7, int i3, int i4, long j8) {
            MediaItem.LocalConfiguration localConfiguration;
            this.f39503b = obj;
            this.f39505d = mediaItem != null ? mediaItem : f39498v;
            this.f39504c = (mediaItem == null || (localConfiguration = mediaItem.f39027c) == null) ? null : localConfiguration.f39134k;
            this.f39506f = obj2;
            this.f39507g = j3;
            this.f39508h = j4;
            this.f39509i = j5;
            this.f39510j = z2;
            this.f39511k = z3;
            this.f39512l = liveConfiguration != null;
            this.f39513m = liveConfiguration;
            this.f39515o = j6;
            this.f39516p = j7;
            this.f39517q = i3;
            this.f39518r = i4;
            this.f39519s = j8;
            this.f39514n = false;
            return this;
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            if (!MediaItem.f39018k.equals(this.f39505d)) {
                bundle.putBundle(f39499w, this.f39505d.toBundle());
            }
            long j3 = this.f39507g;
            if (j3 != C16907C.TIME_UNSET) {
                bundle.putLong(f39500x, j3);
            }
            long j4 = this.f39508h;
            if (j4 != C16907C.TIME_UNSET) {
                bundle.putLong(f39501y, j4);
            }
            long j5 = this.f39509i;
            if (j5 != C16907C.TIME_UNSET) {
                bundle.putLong(f39502z, j5);
            }
            boolean z2 = this.f39510j;
            if (z2) {
                bundle.putBoolean(f39486A, z2);
            }
            boolean z3 = this.f39511k;
            if (z3) {
                bundle.putBoolean(f39487B, z3);
            }
            MediaItem.LiveConfiguration liveConfiguration = this.f39513m;
            if (liveConfiguration != null) {
                bundle.putBundle(f39488C, liveConfiguration.toBundle());
            }
            boolean z4 = this.f39514n;
            if (z4) {
                bundle.putBoolean(f39489D, z4);
            }
            long j6 = this.f39515o;
            if (j6 != 0) {
                bundle.putLong(f39490E, j6);
            }
            long j7 = this.f39516p;
            if (j7 != C16907C.TIME_UNSET) {
                bundle.putLong(f39491F, j7);
            }
            int i3 = this.f39517q;
            if (i3 != 0) {
                bundle.putInt(f39492G, i3);
            }
            int i4 = this.f39518r;
            if (i4 != 0) {
                bundle.putInt(f39493H, i4);
            }
            long j8 = this.f39519s;
            if (j8 != 0) {
                bundle.putLong(f39494I, j8);
            }
            return bundle;
        }
    }

    protected Timeline() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Timeline m32354b(Bundle bundle) {
        ImmutableList immutableListM32355c = m32355c(Window.f39495J, BundleUtil.m32656a(bundle, f39465c));
        ImmutableList immutableListM32355c2 = m32355c(Period.f39474o, BundleUtil.m32656a(bundle, f39466d));
        int[] intArray = bundle.getIntArray(f39467f);
        if (intArray == null) {
            intArray = m32356d(immutableListM32355c.size());
        }
        return new RemotableTimeline(immutableListM32355c, immutableListM32355c2, intArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private static ImmutableList m32355c(Bundleable.Creator creator, IBinder iBinder) {
        if (iBinder == null) {
            return ImmutableList.m80208z();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableList immutableListM31780a = BundleListRetriever.m31780a(iBinder);
        for (int i3 = 0; i3 < immutableListM31780a.size(); i3++) {
            builder.mo80186a(creator.fromBundle((Bundle) immutableListM31780a.get(i3)));
        }
        return builder.m80218m();
    }

    /* JADX INFO: renamed from: d */
    private static int[] m32356d(int i3) {
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = i4;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public int mo32280e(boolean z2) {
        return m32362u() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        int iMo32282g;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (timeline.mo32290t() != mo32290t() || timeline.mo32286m() != mo32286m()) {
            return false;
        }
        Window window = new Window();
        Period period = new Period();
        Window window2 = new Window();
        Period period2 = new Period();
        for (int i3 = 0; i3 < mo32290t(); i3++) {
            if (!m32361r(i3, window).equals(timeline.m32361r(i3, window2))) {
                return false;
            }
        }
        for (int i4 = 0; i4 < mo32286m(); i4++) {
            if (!mo32284k(i4, period, true).equals(timeline.mo32284k(i4, period2, true))) {
                return false;
            }
        }
        int iMo32280e = mo32280e(true);
        if (iMo32280e != timeline.mo32280e(true) || (iMo32282g = mo32282g(true)) != timeline.mo32282g(true)) {
            return false;
        }
        while (iMo32280e != iMo32282g) {
            int iMo32283i = mo32283i(iMo32280e, 0, true);
            if (iMo32283i != timeline.mo32283i(iMo32280e, 0, true)) {
                return false;
            }
            iMo32280e = iMo32283i;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo32281f(Object obj);

    /* JADX INFO: renamed from: g */
    public int mo32282g(boolean z2) {
        if (m32362u()) {
            return -1;
        }
        return mo32290t() - 1;
    }

    /* JADX INFO: renamed from: h */
    public final int m32357h(int i3, Period period, Window window, int i4, boolean z2) {
        int i5 = m32358j(i3, period).f39477d;
        if (m32361r(i5, window).f39518r != i3) {
            return i3 + 1;
        }
        int iMo32283i = mo32283i(i5, i4, z2);
        if (iMo32283i == -1) {
            return -1;
        }
        return m32361r(iMo32283i, window).f39517q;
    }

    public int hashCode() {
        Window window = new Window();
        Period period = new Period();
        int iMo32290t = 217 + mo32290t();
        for (int i3 = 0; i3 < mo32290t(); i3++) {
            iMo32290t = (iMo32290t * 31) + m32361r(i3, window).hashCode();
        }
        int iMo32286m = (iMo32290t * 31) + mo32286m();
        for (int i4 = 0; i4 < mo32286m(); i4++) {
            iMo32286m = (iMo32286m * 31) + mo32284k(i4, period, true).hashCode();
        }
        int iMo32280e = mo32280e(true);
        while (iMo32280e != -1) {
            iMo32286m = (iMo32286m * 31) + iMo32280e;
            iMo32280e = mo32283i(iMo32280e, 0, true);
        }
        return iMo32286m;
    }

    /* JADX INFO: renamed from: i */
    public int mo32283i(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo32282g(z2)) {
                return -1;
            }
            return i3 + 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo32282g(z2) ? mo32280e(z2) : i3 + 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: j */
    public final Period m32358j(int i3, Period period) {
        return mo32284k(i3, period, false);
    }

    /* JADX INFO: renamed from: k */
    public abstract Period mo32284k(int i3, Period period, boolean z2);

    /* JADX INFO: renamed from: l */
    public Period mo32285l(Object obj, Period period) {
        return mo32284k(mo32281f(obj), period, true);
    }

    /* JADX INFO: renamed from: m */
    public abstract int mo32286m();

    /* JADX INFO: renamed from: n */
    public final Pair m32359n(Window window, Period period, int i3, long j3) {
        return (Pair) Assertions.m32644e(m32360o(window, period, i3, j3, 0L));
    }

    /* JADX INFO: renamed from: o */
    public final Pair m32360o(Window window, Period period, int i3, long j3, long j4) {
        Assertions.m32642c(i3, 0, mo32290t());
        mo32289s(i3, window, j4);
        if (j3 == C16907C.TIME_UNSET) {
            j3 = window.m32392e();
            if (j3 == C16907C.TIME_UNSET) {
                return null;
            }
        }
        int i4 = window.f39517q;
        m32358j(i4, period);
        while (i4 < window.f39518r && period.f39479g != j3) {
            int i5 = i4 + 1;
            if (m32358j(i5, period).f39479g > j3) {
                break;
            }
            i4 = i5;
        }
        mo32284k(i4, period, true);
        long jMin = j3 - period.f39479g;
        long j5 = period.f39478f;
        if (j5 != C16907C.TIME_UNSET) {
            jMin = Math.min(jMin, j5 - 1);
        }
        return Pair.create(Assertions.m32644e(period.f39476c), Long.valueOf(Math.max(0L, jMin)));
    }

    /* JADX INFO: renamed from: p */
    public int mo32287p(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo32280e(z2)) {
                return -1;
            }
            return i3 - 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo32280e(z2) ? mo32282g(z2) : i3 - 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: q */
    public abstract Object mo32288q(int i3);

    /* JADX INFO: renamed from: r */
    public final Window m32361r(int i3, Window window) {
        return mo32289s(i3, window, 0L);
    }

    /* JADX INFO: renamed from: s */
    public abstract Window mo32289s(int i3, Window window, long j3);

    /* JADX INFO: renamed from: t */
    public abstract int mo32290t();

    @Override // androidx.media3.common.Bundleable
    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int iMo32290t = mo32290t();
        Window window = new Window();
        for (int i3 = 0; i3 < iMo32290t; i3++) {
            arrayList.add(mo32289s(i3, window, 0L).toBundle());
        }
        ArrayList arrayList2 = new ArrayList();
        int iMo32286m = mo32286m();
        Period period = new Period();
        for (int i4 = 0; i4 < iMo32286m; i4++) {
            arrayList2.add(mo32284k(i4, period, false).toBundle());
        }
        int[] iArr = new int[iMo32290t];
        if (iMo32290t > 0) {
            iArr[0] = mo32280e(true);
        }
        for (int i5 = 1; i5 < iMo32290t; i5++) {
            iArr[i5] = mo32283i(iArr[i5 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        BundleUtil.m32658c(bundle, f39465c, new BundleListRetriever(arrayList));
        BundleUtil.m32658c(bundle, f39466d, new BundleListRetriever(arrayList2));
        bundle.putIntArray(f39467f, iArr);
        return bundle;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m32362u() {
        return mo32290t() == 0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m32363v(int i3, Period period, Window window, int i4, boolean z2) {
        return m32357h(i3, period, window, i4, z2) == -1;
    }
}
