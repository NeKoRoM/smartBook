package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class Timeline implements Bundleable {

    /* JADX INFO: renamed from: b */
    public static final Timeline f74221b = new Timeline() { // from class: com.google.android.exoplayer2.Timeline.1
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: f */
        public int mo67156f(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Period mo67159k(int i3, Period period, boolean z2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo67162q(int i3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Window mo67163s(int i3, Window window, long j3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return 0;
        }
    };

    /* JADX INFO: renamed from: c */
    private static final String f74222c = Util.m74051q0(0);

    /* JADX INFO: renamed from: d */
    private static final String f74223d = Util.m74051q0(1);

    /* JADX INFO: renamed from: f */
    private static final String f74224f = Util.m74051q0(2);

    /* JADX INFO: renamed from: g */
    public static final Bundleable.Creator f74225g = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.r3
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Timeline.m68253b(bundle);
        }
    };

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Period implements Bundleable {

        /* JADX INFO: renamed from: j */
        private static final String f74226j = Util.m74051q0(0);

        /* JADX INFO: renamed from: k */
        private static final String f74227k = Util.m74051q0(1);

        /* JADX INFO: renamed from: l */
        private static final String f74228l = Util.m74051q0(2);

        /* JADX INFO: renamed from: m */
        private static final String f74229m = Util.m74051q0(3);

        /* JADX INFO: renamed from: n */
        private static final String f74230n = Util.m74051q0(4);

        /* JADX INFO: renamed from: o */
        public static final Bundleable.Creator f74231o = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.s3
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Timeline.Period.m68265c(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public Object f74232b;

        /* JADX INFO: renamed from: c */
        public Object f74233c;

        /* JADX INFO: renamed from: d */
        public int f74234d;

        /* JADX INFO: renamed from: f */
        public long f74235f;

        /* JADX INFO: renamed from: g */
        public long f74236g;

        /* JADX INFO: renamed from: h */
        public boolean f74237h;

        /* JADX INFO: renamed from: i */
        private AdPlaybackState f74238i = AdPlaybackState.f77312i;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Period m68265c(Bundle bundle) {
            int i3 = bundle.getInt(f74226j, 0);
            long j3 = bundle.getLong(f74227k, C16907C.TIME_UNSET);
            long j4 = bundle.getLong(f74228l, 0L);
            boolean z2 = bundle.getBoolean(f74229m, false);
            Bundle bundle2 = bundle.getBundle(f74230n);
            AdPlaybackState adPlaybackState = bundle2 != null ? (AdPlaybackState) AdPlaybackState.f77318o.fromBundle(bundle2) : AdPlaybackState.f77312i;
            Period period = new Period();
            period.m68286x(null, null, i3, j3, j4, adPlaybackState, z2);
            return period;
        }

        /* JADX INFO: renamed from: d */
        public int m68266d(int i3) {
            return this.f74238i.m71050d(i3).f77335c;
        }

        /* JADX INFO: renamed from: e */
        public long m68267e(int i3, int i4) {
            AdPlaybackState.AdGroup adGroupM71050d = this.f74238i.m71050d(i3);
            return adGroupM71050d.f77335c != -1 ? adGroupM71050d.f77339h[i4] : C16907C.TIME_UNSET;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Period.class.equals(obj.getClass())) {
                return false;
            }
            Period period = (Period) obj;
            return Util.m74015c(this.f74232b, period.f74232b) && Util.m74015c(this.f74233c, period.f74233c) && this.f74234d == period.f74234d && this.f74235f == period.f74235f && this.f74236g == period.f74236g && this.f74237h == period.f74237h && Util.m74015c(this.f74238i, period.f74238i);
        }

        /* JADX INFO: renamed from: f */
        public int m68268f() {
            return this.f74238i.f77320c;
        }

        /* JADX INFO: renamed from: g */
        public int m68269g(long j3) {
            return this.f74238i.m71051e(j3, this.f74235f);
        }

        /* JADX INFO: renamed from: h */
        public int m68270h(long j3) {
            return this.f74238i.m71052f(j3, this.f74235f);
        }

        public int hashCode() {
            Object obj = this.f74232b;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f74233c;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f74234d) * 31;
            long j3 = this.f74235f;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f74236g;
            return ((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f74237h ? 1 : 0)) * 31) + this.f74238i.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public long m68271i(int i3) {
            return this.f74238i.m71050d(i3).f77334b;
        }

        /* JADX INFO: renamed from: j */
        public long m68272j() {
            return this.f74238i.f77321d;
        }

        /* JADX INFO: renamed from: k */
        public int m68273k(int i3, int i4) {
            AdPlaybackState.AdGroup adGroupM71050d = this.f74238i.m71050d(i3);
            if (adGroupM71050d.f77335c != -1) {
                return adGroupM71050d.f77338g[i4];
            }
            return 0;
        }

        /* JADX INFO: renamed from: l */
        public long m68274l(int i3) {
            return this.f74238i.m71050d(i3).f77340i;
        }

        /* JADX INFO: renamed from: m */
        public long m68275m() {
            return Util.m74032h1(this.f74235f);
        }

        /* JADX INFO: renamed from: n */
        public long m68276n() {
            return this.f74235f;
        }

        /* JADX INFO: renamed from: o */
        public int m68277o(int i3) {
            return this.f74238i.m71050d(i3).m71069f();
        }

        /* JADX INFO: renamed from: p */
        public int m68278p(int i3, int i4) {
            return this.f74238i.m71050d(i3).m71070g(i4);
        }

        /* JADX INFO: renamed from: q */
        public long m68279q() {
            return Util.m74032h1(this.f74236g);
        }

        /* JADX INFO: renamed from: r */
        public long m68280r() {
            return this.f74236g;
        }

        /* JADX INFO: renamed from: s */
        public int m68281s() {
            return this.f74238i.f77323g;
        }

        /* JADX INFO: renamed from: t */
        public boolean m68282t(int i3) {
            return !this.f74238i.m71050d(i3).m71071h();
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            int i3 = this.f74234d;
            if (i3 != 0) {
                bundle.putInt(f74226j, i3);
            }
            long j3 = this.f74235f;
            if (j3 != C16907C.TIME_UNSET) {
                bundle.putLong(f74227k, j3);
            }
            long j4 = this.f74236g;
            if (j4 != 0) {
                bundle.putLong(f74228l, j4);
            }
            boolean z2 = this.f74237h;
            if (z2) {
                bundle.putBoolean(f74229m, z2);
            }
            if (!this.f74238i.equals(AdPlaybackState.f77312i)) {
                bundle.putBundle(f74230n, this.f74238i.toBundle());
            }
            return bundle;
        }

        /* JADX INFO: renamed from: u */
        public boolean m68283u(int i3) {
            return i3 == m68268f() - 1 && this.f74238i.m71054h(i3);
        }

        /* JADX INFO: renamed from: v */
        public boolean m68284v(int i3) {
            return this.f74238i.m71050d(i3).f77341j;
        }

        /* JADX INFO: renamed from: w */
        public Period m68285w(Object obj, Object obj2, int i3, long j3, long j4) {
            return m68286x(obj, obj2, i3, j3, j4, AdPlaybackState.f77312i, false);
        }

        /* JADX INFO: renamed from: x */
        public Period m68286x(Object obj, Object obj2, int i3, long j3, long j4, AdPlaybackState adPlaybackState, boolean z2) {
            this.f74232b = obj;
            this.f74233c = obj2;
            this.f74234d = i3;
            this.f74235f = j3;
            this.f74236g = j4;
            this.f74238i = adPlaybackState;
            this.f74237h = z2;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class RemotableTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final ImmutableList f74239h;

        /* JADX INFO: renamed from: i */
        private final ImmutableList f74240i;

        /* JADX INFO: renamed from: j */
        private final int[] f74241j;

        /* JADX INFO: renamed from: k */
        private final int[] f74242k;

        public RemotableTimeline(ImmutableList immutableList, ImmutableList immutableList2, int[] iArr) {
            Assertions.m73582a(immutableList.size() == iArr.length);
            this.f74239h = immutableList;
            this.f74240i = immutableList2;
            this.f74241j = iArr;
            this.f74242k = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f74242k[iArr[i3]] = i3;
            }
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: e */
        public int mo67155e(boolean z2) {
            if (m68261u()) {
                return -1;
            }
            if (z2) {
                return this.f74241j[0];
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: f */
        public int mo67156f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: g */
        public int mo67157g(boolean z2) {
            if (m68261u()) {
                return -1;
            }
            return z2 ? this.f74241j[mo68033t() - 1] : mo68033t() - 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: i */
        public int mo67158i(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo67157g(z2)) {
                return z2 ? this.f74241j[this.f74242k[i3] + 1] : i3 + 1;
            }
            if (i4 == 2) {
                return mo67155e(z2);
            }
            return -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Period mo67159k(int i3, Period period, boolean z2) {
            Period period2 = (Period) this.f74240i.get(i3);
            period.m68286x(period2.f74232b, period2.f74233c, period2.f74234d, period2.f74235f, period2.f74236g, period2.f74238i, period2.f74237h);
            return period;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return this.f74240i.size();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: p */
        public int mo67161p(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo67155e(z2)) {
                return z2 ? this.f74241j[this.f74242k[i3] - 1] : i3 - 1;
            }
            if (i4 == 2) {
                return mo67157g(z2);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo67162q(int i3) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Window mo67163s(int i3, Window window, long j3) {
            Window window2 = (Window) this.f74239h.get(i3);
            window.m68295i(window2.f74260b, window2.f74262d, window2.f74263f, window2.f74264g, window2.f74265h, window2.f74266i, window2.f74267j, window2.f74268k, window2.f74270m, window2.f74272o, window2.f74273p, window2.f74274q, window2.f74275r, window2.f74276s);
            window.f74271n = window2.f74271n;
            return window;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return this.f74239h.size();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Window implements Bundleable {

        /* JADX INFO: renamed from: c */
        public Object f74261c;

        /* JADX INFO: renamed from: f */
        public Object f74263f;

        /* JADX INFO: renamed from: g */
        public long f74264g;

        /* JADX INFO: renamed from: h */
        public long f74265h;

        /* JADX INFO: renamed from: i */
        public long f74266i;

        /* JADX INFO: renamed from: j */
        public boolean f74267j;

        /* JADX INFO: renamed from: k */
        public boolean f74268k;

        /* JADX INFO: renamed from: l */
        public boolean f74269l;

        /* JADX INFO: renamed from: m */
        public MediaItem.LiveConfiguration f74270m;

        /* JADX INFO: renamed from: n */
        public boolean f74271n;

        /* JADX INFO: renamed from: o */
        public long f74272o;

        /* JADX INFO: renamed from: p */
        public long f74273p;

        /* JADX INFO: renamed from: q */
        public int f74274q;

        /* JADX INFO: renamed from: r */
        public int f74275r;

        /* JADX INFO: renamed from: s */
        public long f74276s;

        /* JADX INFO: renamed from: t */
        public static final Object f74253t = new Object();

        /* JADX INFO: renamed from: u */
        private static final Object f74254u = new Object();

        /* JADX INFO: renamed from: v */
        private static final MediaItem f74255v = new MediaItem.Builder().m67659e("com.google.android.exoplayer2.Timeline").m67664j(Uri.EMPTY).m67655a();

        /* JADX INFO: renamed from: w */
        private static final String f74256w = Util.m74051q0(1);

        /* JADX INFO: renamed from: x */
        private static final String f74257x = Util.m74051q0(2);

        /* JADX INFO: renamed from: y */
        private static final String f74258y = Util.m74051q0(3);

        /* JADX INFO: renamed from: z */
        private static final String f74259z = Util.m74051q0(4);

        /* JADX INFO: renamed from: A */
        private static final String f74243A = Util.m74051q0(5);

        /* JADX INFO: renamed from: B */
        private static final String f74244B = Util.m74051q0(6);

        /* JADX INFO: renamed from: C */
        private static final String f74245C = Util.m74051q0(7);

        /* JADX INFO: renamed from: D */
        private static final String f74246D = Util.m74051q0(8);

        /* JADX INFO: renamed from: E */
        private static final String f74247E = Util.m74051q0(9);

        /* JADX INFO: renamed from: F */
        private static final String f74248F = Util.m74051q0(10);

        /* JADX INFO: renamed from: G */
        private static final String f74249G = Util.m74051q0(11);

        /* JADX INFO: renamed from: H */
        private static final String f74250H = Util.m74051q0(12);

        /* JADX INFO: renamed from: I */
        private static final String f74251I = Util.m74051q0(13);

        /* JADX INFO: renamed from: J */
        public static final Bundleable.Creator f74252J = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.t3
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return Timeline.Window.m68288b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public Object f74260b = f74253t;

        /* JADX INFO: renamed from: d */
        public MediaItem f74262d = f74255v;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static Window m68288b(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f74256w);
            MediaItem mediaItem = bundle2 != null ? (MediaItem) MediaItem.f73659r.fromBundle(bundle2) : MediaItem.f73652k;
            long j3 = bundle.getLong(f74257x, C16907C.TIME_UNSET);
            long j4 = bundle.getLong(f74258y, C16907C.TIME_UNSET);
            long j5 = bundle.getLong(f74259z, C16907C.TIME_UNSET);
            boolean z2 = bundle.getBoolean(f74243A, false);
            boolean z3 = bundle.getBoolean(f74244B, false);
            Bundle bundle3 = bundle.getBundle(f74245C);
            MediaItem.LiveConfiguration liveConfiguration = bundle3 != null ? (MediaItem.LiveConfiguration) MediaItem.LiveConfiguration.f73739n.fromBundle(bundle3) : null;
            boolean z4 = bundle.getBoolean(f74246D, false);
            long j6 = bundle.getLong(f74247E, 0L);
            long j7 = bundle.getLong(f74248F, C16907C.TIME_UNSET);
            int i3 = bundle.getInt(f74249G, 0);
            int i4 = bundle.getInt(f74250H, 0);
            long j8 = bundle.getLong(f74251I, 0L);
            Window window = new Window();
            window.m68295i(f74254u, mediaItem, null, j3, j4, j5, z2, z3, liveConfiguration, j6, j7, i3, i4, j8);
            window.f74271n = z4;
            return window;
        }

        /* JADX INFO: renamed from: c */
        public long m68289c() {
            return Util.m74003X(this.f74266i);
        }

        /* JADX INFO: renamed from: d */
        public long m68290d() {
            return Util.m74032h1(this.f74272o);
        }

        /* JADX INFO: renamed from: e */
        public long m68291e() {
            return this.f74272o;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Window.class.equals(obj.getClass())) {
                return false;
            }
            Window window = (Window) obj;
            return Util.m74015c(this.f74260b, window.f74260b) && Util.m74015c(this.f74262d, window.f74262d) && Util.m74015c(this.f74263f, window.f74263f) && Util.m74015c(this.f74270m, window.f74270m) && this.f74264g == window.f74264g && this.f74265h == window.f74265h && this.f74266i == window.f74266i && this.f74267j == window.f74267j && this.f74268k == window.f74268k && this.f74271n == window.f74271n && this.f74272o == window.f74272o && this.f74273p == window.f74273p && this.f74274q == window.f74274q && this.f74275r == window.f74275r && this.f74276s == window.f74276s;
        }

        /* JADX INFO: renamed from: f */
        public long m68292f() {
            return Util.m74032h1(this.f74273p);
        }

        /* JADX INFO: renamed from: g */
        public long m68293g() {
            return this.f74276s;
        }

        /* JADX INFO: renamed from: h */
        public boolean m68294h() {
            Assertions.m73588g(this.f74269l == (this.f74270m != null));
            return this.f74270m != null;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f74260b.hashCode()) * 31) + this.f74262d.hashCode()) * 31;
            Object obj = this.f74263f;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.f74270m;
            int iHashCode3 = (iHashCode2 + (liveConfiguration != null ? liveConfiguration.hashCode() : 0)) * 31;
            long j3 = this.f74264g;
            int i3 = (iHashCode3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f74265h;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f74266i;
            int i5 = (((((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f74267j ? 1 : 0)) * 31) + (this.f74268k ? 1 : 0)) * 31) + (this.f74271n ? 1 : 0)) * 31;
            long j6 = this.f74272o;
            int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f74273p;
            int i7 = (((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f74274q) * 31) + this.f74275r) * 31;
            long j8 = this.f74276s;
            return i7 + ((int) (j8 ^ (j8 >>> 32)));
        }

        /* JADX INFO: renamed from: i */
        public Window m68295i(Object obj, MediaItem mediaItem, Object obj2, long j3, long j4, long j5, boolean z2, boolean z3, MediaItem.LiveConfiguration liveConfiguration, long j6, long j7, int i3, int i4, long j8) {
            MediaItem.LocalConfiguration localConfiguration;
            this.f74260b = obj;
            this.f74262d = mediaItem != null ? mediaItem : f74255v;
            this.f74261c = (mediaItem == null || (localConfiguration = mediaItem.f73661c) == null) ? null : localConfiguration.f73766k;
            this.f74263f = obj2;
            this.f74264g = j3;
            this.f74265h = j4;
            this.f74266i = j5;
            this.f74267j = z2;
            this.f74268k = z3;
            this.f74269l = liveConfiguration != null;
            this.f74270m = liveConfiguration;
            this.f74272o = j6;
            this.f74273p = j7;
            this.f74274q = i3;
            this.f74275r = i4;
            this.f74276s = j8;
            this.f74271n = false;
            return this;
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            if (!MediaItem.f73652k.equals(this.f74262d)) {
                bundle.putBundle(f74256w, this.f74262d.toBundle());
            }
            long j3 = this.f74264g;
            if (j3 != C16907C.TIME_UNSET) {
                bundle.putLong(f74257x, j3);
            }
            long j4 = this.f74265h;
            if (j4 != C16907C.TIME_UNSET) {
                bundle.putLong(f74258y, j4);
            }
            long j5 = this.f74266i;
            if (j5 != C16907C.TIME_UNSET) {
                bundle.putLong(f74259z, j5);
            }
            boolean z2 = this.f74267j;
            if (z2) {
                bundle.putBoolean(f74243A, z2);
            }
            boolean z3 = this.f74268k;
            if (z3) {
                bundle.putBoolean(f74244B, z3);
            }
            MediaItem.LiveConfiguration liveConfiguration = this.f74270m;
            if (liveConfiguration != null) {
                bundle.putBundle(f74245C, liveConfiguration.toBundle());
            }
            boolean z4 = this.f74271n;
            if (z4) {
                bundle.putBoolean(f74246D, z4);
            }
            long j6 = this.f74272o;
            if (j6 != 0) {
                bundle.putLong(f74247E, j6);
            }
            long j7 = this.f74273p;
            if (j7 != C16907C.TIME_UNSET) {
                bundle.putLong(f74248F, j7);
            }
            int i3 = this.f74274q;
            if (i3 != 0) {
                bundle.putInt(f74249G, i3);
            }
            int i4 = this.f74275r;
            if (i4 != 0) {
                bundle.putInt(f74250H, i4);
            }
            long j8 = this.f74276s;
            if (j8 != 0) {
                bundle.putLong(f74251I, j8);
            }
            return bundle;
        }
    }

    protected Timeline() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Timeline m68253b(Bundle bundle) {
        ImmutableList immutableListM68254c = m68254c(Window.f74252J, BundleUtil.m73598a(bundle, f74222c));
        ImmutableList immutableListM68254c2 = m68254c(Period.f74231o, BundleUtil.m73598a(bundle, f74223d));
        int[] intArray = bundle.getIntArray(f74224f);
        if (intArray == null) {
            intArray = m68255d(immutableListM68254c.size());
        }
        return new RemotableTimeline(immutableListM68254c, immutableListM68254c2, intArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private static ImmutableList m68254c(Bundleable.Creator creator, IBinder iBinder) {
        if (iBinder == null) {
            return ImmutableList.m80208z();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableList immutableListM67229a = BundleListRetriever.m67229a(iBinder);
        for (int i3 = 0; i3 < immutableListM67229a.size(); i3++) {
            builder.mo80186a(creator.fromBundle((Bundle) immutableListM67229a.get(i3)));
        }
        return builder.m80218m();
    }

    /* JADX INFO: renamed from: d */
    private static int[] m68255d(int i3) {
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = i4;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public int mo67155e(boolean z2) {
        return m68261u() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        int iMo67157g;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (timeline.mo68033t() != mo68033t() || timeline.mo68032m() != mo68032m()) {
            return false;
        }
        Window window = new Window();
        Period period = new Period();
        Window window2 = new Window();
        Period period2 = new Period();
        for (int i3 = 0; i3 < mo68033t(); i3++) {
            if (!m68260r(i3, window).equals(timeline.m68260r(i3, window2))) {
                return false;
            }
        }
        for (int i4 = 0; i4 < mo68032m(); i4++) {
            if (!mo67159k(i4, period, true).equals(timeline.mo67159k(i4, period2, true))) {
                return false;
            }
        }
        int iMo67155e = mo67155e(true);
        if (iMo67155e != timeline.mo67155e(true) || (iMo67157g = mo67157g(true)) != timeline.mo67157g(true)) {
            return false;
        }
        while (iMo67155e != iMo67157g) {
            int iMo67158i = mo67158i(iMo67155e, 0, true);
            if (iMo67158i != timeline.mo67158i(iMo67155e, 0, true)) {
                return false;
            }
            iMo67155e = iMo67158i;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo67156f(Object obj);

    /* JADX INFO: renamed from: g */
    public int mo67157g(boolean z2) {
        if (m68261u()) {
            return -1;
        }
        return mo68033t() - 1;
    }

    /* JADX INFO: renamed from: h */
    public final int m68256h(int i3, Period period, Window window, int i4, boolean z2) {
        int i5 = m68257j(i3, period).f74234d;
        if (m68260r(i5, window).f74275r != i3) {
            return i3 + 1;
        }
        int iMo67158i = mo67158i(i5, i4, z2);
        if (iMo67158i == -1) {
            return -1;
        }
        return m68260r(iMo67158i, window).f74274q;
    }

    public int hashCode() {
        Window window = new Window();
        Period period = new Period();
        int iMo68033t = 217 + mo68033t();
        for (int i3 = 0; i3 < mo68033t(); i3++) {
            iMo68033t = (iMo68033t * 31) + m68260r(i3, window).hashCode();
        }
        int iMo68032m = (iMo68033t * 31) + mo68032m();
        for (int i4 = 0; i4 < mo68032m(); i4++) {
            iMo68032m = (iMo68032m * 31) + mo67159k(i4, period, true).hashCode();
        }
        int iMo67155e = mo67155e(true);
        while (iMo67155e != -1) {
            iMo68032m = (iMo68032m * 31) + iMo67155e;
            iMo67155e = mo67158i(iMo67155e, 0, true);
        }
        return iMo68032m;
    }

    /* JADX INFO: renamed from: i */
    public int mo67158i(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo67157g(z2)) {
                return -1;
            }
            return i3 + 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo67157g(z2) ? mo67155e(z2) : i3 + 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: j */
    public final Period m68257j(int i3, Period period) {
        return mo67159k(i3, period, false);
    }

    /* JADX INFO: renamed from: k */
    public abstract Period mo67159k(int i3, Period period, boolean z2);

    /* JADX INFO: renamed from: l */
    public Period mo67160l(Object obj, Period period) {
        return mo67159k(mo67156f(obj), period, true);
    }

    /* JADX INFO: renamed from: m */
    public abstract int mo68032m();

    /* JADX INFO: renamed from: n */
    public final Pair m68258n(Window window, Period period, int i3, long j3) {
        return (Pair) Assertions.m73586e(m68259o(window, period, i3, j3, 0L));
    }

    /* JADX INFO: renamed from: o */
    public final Pair m68259o(Window window, Period period, int i3, long j3, long j4) {
        Assertions.m73584c(i3, 0, mo68033t());
        mo67163s(i3, window, j4);
        if (j3 == C16907C.TIME_UNSET) {
            j3 = window.m68291e();
            if (j3 == C16907C.TIME_UNSET) {
                return null;
            }
        }
        int i4 = window.f74274q;
        m68257j(i4, period);
        while (i4 < window.f74275r && period.f74236g != j3) {
            int i5 = i4 + 1;
            if (m68257j(i5, period).f74236g > j3) {
                break;
            }
            i4 = i5;
        }
        mo67159k(i4, period, true);
        long jMin = j3 - period.f74236g;
        long j5 = period.f74235f;
        if (j5 != C16907C.TIME_UNSET) {
            jMin = Math.min(jMin, j5 - 1);
        }
        return Pair.create(Assertions.m73586e(period.f74233c), Long.valueOf(Math.max(0L, jMin)));
    }

    /* JADX INFO: renamed from: p */
    public int mo67161p(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo67155e(z2)) {
                return -1;
            }
            return i3 - 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo67155e(z2) ? mo67157g(z2) : i3 - 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: q */
    public abstract Object mo67162q(int i3);

    /* JADX INFO: renamed from: r */
    public final Window m68260r(int i3, Window window) {
        return mo67163s(i3, window, 0L);
    }

    /* JADX INFO: renamed from: s */
    public abstract Window mo67163s(int i3, Window window, long j3);

    /* JADX INFO: renamed from: t */
    public abstract int mo68033t();

    @Override // com.google.android.exoplayer2.Bundleable
    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int iMo68033t = mo68033t();
        Window window = new Window();
        for (int i3 = 0; i3 < iMo68033t; i3++) {
            arrayList.add(mo67163s(i3, window, 0L).toBundle());
        }
        ArrayList arrayList2 = new ArrayList();
        int iMo68032m = mo68032m();
        Period period = new Period();
        for (int i4 = 0; i4 < iMo68032m; i4++) {
            arrayList2.add(mo67159k(i4, period, false).toBundle());
        }
        int[] iArr = new int[iMo68033t];
        if (iMo68033t > 0) {
            iArr[0] = mo67155e(true);
        }
        for (int i5 = 1; i5 < iMo68033t; i5++) {
            iArr[i5] = mo67158i(iArr[i5 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        BundleUtil.m73600c(bundle, f74222c, new BundleListRetriever(arrayList));
        BundleUtil.m73600c(bundle, f74223d, new BundleListRetriever(arrayList2));
        bundle.putIntArray(f74224f, iArr);
        return bundle;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m68261u() {
        return mo68033t() == 0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m68262v(int i3, Period period, Window window, int i4, boolean z2) {
        return m68256h(i3, period, window, i4, z2) == -1;
    }
}
