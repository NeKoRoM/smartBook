package androidx.media3.common;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
public class TrackSelectionParameters implements Bundleable {

    /* JADX INFO: renamed from: D */
    public static final TrackSelectionParameters f39533D;

    /* JADX INFO: renamed from: E */
    public static final TrackSelectionParameters f39534E;

    /* JADX INFO: renamed from: F */
    private static final String f39535F;

    /* JADX INFO: renamed from: G */
    private static final String f39536G;

    /* JADX INFO: renamed from: H */
    private static final String f39537H;

    /* JADX INFO: renamed from: I */
    private static final String f39538I;

    /* JADX INFO: renamed from: J */
    private static final String f39539J;

    /* JADX INFO: renamed from: K */
    private static final String f39540K;

    /* JADX INFO: renamed from: L */
    private static final String f39541L;

    /* JADX INFO: renamed from: M */
    private static final String f39542M;

    /* JADX INFO: renamed from: N */
    private static final String f39543N;

    /* JADX INFO: renamed from: O */
    private static final String f39544O;

    /* JADX INFO: renamed from: P */
    private static final String f39545P;

    /* JADX INFO: renamed from: Q */
    private static final String f39546Q;

    /* JADX INFO: renamed from: R */
    private static final String f39547R;

    /* JADX INFO: renamed from: S */
    private static final String f39548S;

    /* JADX INFO: renamed from: T */
    private static final String f39549T;

    /* JADX INFO: renamed from: U */
    private static final String f39550U;

    /* JADX INFO: renamed from: V */
    private static final String f39551V;

    /* JADX INFO: renamed from: W */
    private static final String f39552W;

    /* JADX INFO: renamed from: X */
    private static final String f39553X;

    /* JADX INFO: renamed from: Y */
    private static final String f39554Y;

    /* JADX INFO: renamed from: Z */
    private static final String f39555Z;

    /* JADX INFO: renamed from: a0 */
    private static final String f39556a0;

    /* JADX INFO: renamed from: b0 */
    private static final String f39557b0;

    /* JADX INFO: renamed from: c0 */
    private static final String f39558c0;

    /* JADX INFO: renamed from: d0 */
    private static final String f39559d0;

    /* JADX INFO: renamed from: e0 */
    private static final String f39560e0;

    /* JADX INFO: renamed from: f0 */
    private static final String f39561f0;

    /* JADX INFO: renamed from: g0 */
    private static final String f39562g0;

    /* JADX INFO: renamed from: h0 */
    private static final String f39563h0;

    /* JADX INFO: renamed from: i0 */
    private static final String f39564i0;

    /* JADX INFO: renamed from: j0 */
    public static final Bundleable.Creator f39565j0;

    /* JADX INFO: renamed from: A */
    public final boolean f39566A;

    /* JADX INFO: renamed from: B */
    public final ImmutableMap f39567B;

    /* JADX INFO: renamed from: C */
    public final ImmutableSet f39568C;

    /* JADX INFO: renamed from: b */
    public final int f39569b;

    /* JADX INFO: renamed from: c */
    public final int f39570c;

    /* JADX INFO: renamed from: d */
    public final int f39571d;

    /* JADX INFO: renamed from: f */
    public final int f39572f;

    /* JADX INFO: renamed from: g */
    public final int f39573g;

    /* JADX INFO: renamed from: h */
    public final int f39574h;

    /* JADX INFO: renamed from: i */
    public final int f39575i;

    /* JADX INFO: renamed from: j */
    public final int f39576j;

    /* JADX INFO: renamed from: k */
    public final int f39577k;

    /* JADX INFO: renamed from: l */
    public final int f39578l;

    /* JADX INFO: renamed from: m */
    public final boolean f39579m;

    /* JADX INFO: renamed from: n */
    public final ImmutableList f39580n;

    /* JADX INFO: renamed from: o */
    public final int f39581o;

    /* JADX INFO: renamed from: p */
    public final ImmutableList f39582p;

    /* JADX INFO: renamed from: q */
    public final int f39583q;

    /* JADX INFO: renamed from: r */
    public final int f39584r;

    /* JADX INFO: renamed from: s */
    public final int f39585s;

    /* JADX INFO: renamed from: t */
    public final ImmutableList f39586t;

    /* JADX INFO: renamed from: u */
    public final AudioOffloadPreferences f39587u;

    /* JADX INFO: renamed from: v */
    public final ImmutableList f39588v;

    /* JADX INFO: renamed from: w */
    public final int f39589w;

    /* JADX INFO: renamed from: x */
    public final int f39590x;

    /* JADX INFO: renamed from: y */
    public final boolean f39591y;

    /* JADX INFO: renamed from: z */
    public final boolean f39592z;

    /* JADX INFO: loaded from: classes8.dex */
    @UnstableApi
    public static final class AudioOffloadPreferences implements Bundleable {

        /* JADX INFO: renamed from: f */
        public static final AudioOffloadPreferences f39593f = new Builder().m32444d();

        /* JADX INFO: renamed from: g */
        private static final String f39594g = Util.m33029t0(1);

        /* JADX INFO: renamed from: h */
        private static final String f39595h = Util.m33029t0(2);

        /* JADX INFO: renamed from: i */
        private static final String f39596i = Util.m33029t0(3);

        /* JADX INFO: renamed from: b */
        public final int f39597b;

        /* JADX INFO: renamed from: c */
        public final boolean f39598c;

        /* JADX INFO: renamed from: d */
        public final boolean f39599d;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface AudioOffloadMode {
        }

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            private int f39600a = 0;

            /* JADX INFO: renamed from: b */
            private boolean f39601b = false;

            /* JADX INFO: renamed from: c */
            private boolean f39602c = false;

            /* JADX INFO: renamed from: d */
            public AudioOffloadPreferences m32444d() {
                return new AudioOffloadPreferences(this);
            }

            /* JADX INFO: renamed from: e */
            public Builder m32445e(int i3) {
                this.f39600a = i3;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public Builder m32446f(boolean z2) {
                this.f39601b = z2;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public Builder m32447g(boolean z2) {
                this.f39602c = z2;
                return this;
            }
        }

        private AudioOffloadPreferences(Builder builder) {
            this.f39597b = builder.f39600a;
            this.f39598c = builder.f39601b;
            this.f39599d = builder.f39602c;
        }

        /* JADX INFO: renamed from: a */
        public static AudioOffloadPreferences m32440a(Bundle bundle) {
            Builder builder = new Builder();
            String str = f39594g;
            AudioOffloadPreferences audioOffloadPreferences = f39593f;
            return builder.m32445e(bundle.getInt(str, audioOffloadPreferences.f39597b)).m32446f(bundle.getBoolean(f39595h, audioOffloadPreferences.f39598c)).m32447g(bundle.getBoolean(f39596i, audioOffloadPreferences.f39599d)).m32444d();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AudioOffloadPreferences.class != obj.getClass()) {
                return false;
            }
            AudioOffloadPreferences audioOffloadPreferences = (AudioOffloadPreferences) obj;
            return this.f39597b == audioOffloadPreferences.f39597b && this.f39598c == audioOffloadPreferences.f39598c && this.f39599d == audioOffloadPreferences.f39599d;
        }

        public int hashCode() {
            return ((((this.f39597b + 31) * 31) + (this.f39598c ? 1 : 0)) * 31) + (this.f39599d ? 1 : 0);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(f39594g, this.f39597b);
            bundle.putBoolean(f39595h, this.f39598c);
            bundle.putBoolean(f39596i, this.f39599d);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder {

        /* JADX INFO: renamed from: A */
        private HashSet f39603A;

        /* JADX INFO: renamed from: a */
        private int f39604a;

        /* JADX INFO: renamed from: b */
        private int f39605b;

        /* JADX INFO: renamed from: c */
        private int f39606c;

        /* JADX INFO: renamed from: d */
        private int f39607d;

        /* JADX INFO: renamed from: e */
        private int f39608e;

        /* JADX INFO: renamed from: f */
        private int f39609f;

        /* JADX INFO: renamed from: g */
        private int f39610g;

        /* JADX INFO: renamed from: h */
        private int f39611h;

        /* JADX INFO: renamed from: i */
        private int f39612i;

        /* JADX INFO: renamed from: j */
        private int f39613j;

        /* JADX INFO: renamed from: k */
        private boolean f39614k;

        /* JADX INFO: renamed from: l */
        private ImmutableList f39615l;

        /* JADX INFO: renamed from: m */
        private int f39616m;

        /* JADX INFO: renamed from: n */
        private ImmutableList f39617n;

        /* JADX INFO: renamed from: o */
        private int f39618o;

        /* JADX INFO: renamed from: p */
        private int f39619p;

        /* JADX INFO: renamed from: q */
        private int f39620q;

        /* JADX INFO: renamed from: r */
        private ImmutableList f39621r;

        /* JADX INFO: renamed from: s */
        private AudioOffloadPreferences f39622s;

        /* JADX INFO: renamed from: t */
        private ImmutableList f39623t;

        /* JADX INFO: renamed from: u */
        private int f39624u;

        /* JADX INFO: renamed from: v */
        private int f39625v;

        /* JADX INFO: renamed from: w */
        private boolean f39626w;

        /* JADX INFO: renamed from: x */
        private boolean f39627x;

        /* JADX INFO: renamed from: y */
        private boolean f39628y;

        /* JADX INFO: renamed from: z */
        private HashMap f39629z;

        public Builder() {
            this.f39604a = Integer.MAX_VALUE;
            this.f39605b = Integer.MAX_VALUE;
            this.f39606c = Integer.MAX_VALUE;
            this.f39607d = Integer.MAX_VALUE;
            this.f39612i = Integer.MAX_VALUE;
            this.f39613j = Integer.MAX_VALUE;
            this.f39614k = true;
            this.f39615l = ImmutableList.m80208z();
            this.f39616m = 0;
            this.f39617n = ImmutableList.m80208z();
            this.f39618o = 0;
            this.f39619p = Integer.MAX_VALUE;
            this.f39620q = Integer.MAX_VALUE;
            this.f39621r = ImmutableList.m80208z();
            this.f39622s = AudioOffloadPreferences.f39593f;
            this.f39623t = ImmutableList.m80208z();
            this.f39624u = 0;
            this.f39625v = 0;
            this.f39626w = false;
            this.f39627x = false;
            this.f39628y = false;
            this.f39629z = new HashMap();
            this.f39603A = new HashSet();
        }

        public Builder(Context context) {
            this();
            mo32482H(context);
            mo32484K(context, true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected Builder(Bundle bundle) {
            String str = TrackSelectionParameters.f39540K;
            TrackSelectionParameters trackSelectionParameters = TrackSelectionParameters.f39533D;
            this.f39604a = bundle.getInt(str, trackSelectionParameters.f39569b);
            this.f39605b = bundle.getInt(TrackSelectionParameters.f39541L, trackSelectionParameters.f39570c);
            this.f39606c = bundle.getInt(TrackSelectionParameters.f39542M, trackSelectionParameters.f39571d);
            this.f39607d = bundle.getInt(TrackSelectionParameters.f39543N, trackSelectionParameters.f39572f);
            this.f39608e = bundle.getInt(TrackSelectionParameters.f39544O, trackSelectionParameters.f39573g);
            this.f39609f = bundle.getInt(TrackSelectionParameters.f39545P, trackSelectionParameters.f39574h);
            this.f39610g = bundle.getInt(TrackSelectionParameters.f39546Q, trackSelectionParameters.f39575i);
            this.f39611h = bundle.getInt(TrackSelectionParameters.f39547R, trackSelectionParameters.f39576j);
            this.f39612i = bundle.getInt(TrackSelectionParameters.f39548S, trackSelectionParameters.f39577k);
            this.f39613j = bundle.getInt(TrackSelectionParameters.f39549T, trackSelectionParameters.f39578l);
            this.f39614k = bundle.getBoolean(TrackSelectionParameters.f39550U, trackSelectionParameters.f39579m);
            this.f39615l = ImmutableList.m80207w((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f39551V), new String[0]));
            this.f39616m = bundle.getInt(TrackSelectionParameters.f39559d0, trackSelectionParameters.f39581o);
            this.f39617n = m32451E((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f39535F), new String[0]));
            this.f39618o = bundle.getInt(TrackSelectionParameters.f39536G, trackSelectionParameters.f39583q);
            this.f39619p = bundle.getInt(TrackSelectionParameters.f39552W, trackSelectionParameters.f39584r);
            this.f39620q = bundle.getInt(TrackSelectionParameters.f39553X, trackSelectionParameters.f39585s);
            this.f39621r = ImmutableList.m80207w((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f39554Y), new String[0]));
            this.f39622s = m32449C(bundle);
            this.f39623t = m32451E((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f39537H), new String[0]));
            this.f39624u = bundle.getInt(TrackSelectionParameters.f39538I, trackSelectionParameters.f39589w);
            this.f39625v = bundle.getInt(TrackSelectionParameters.f39560e0, trackSelectionParameters.f39590x);
            this.f39626w = bundle.getBoolean(TrackSelectionParameters.f39539J, trackSelectionParameters.f39591y);
            this.f39627x = bundle.getBoolean(TrackSelectionParameters.f39555Z, trackSelectionParameters.f39592z);
            this.f39628y = bundle.getBoolean(TrackSelectionParameters.f39556a0, trackSelectionParameters.f39566A);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(TrackSelectionParameters.f39557b0);
            ImmutableList immutableListM80208z = parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m32663d(TrackSelectionOverride.f39530g, parcelableArrayList);
            this.f39629z = new HashMap();
            for (int i3 = 0; i3 < immutableListM80208z.size(); i3++) {
                TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) immutableListM80208z.get(i3);
                this.f39629z.put(trackSelectionOverride.f39531b, trackSelectionOverride);
            }
            int[] iArr = (int[]) MoreObjects.m79257a(bundle.getIntArray(TrackSelectionParameters.f39558c0), new int[0]);
            this.f39603A = new HashSet();
            for (int i4 : iArr) {
                this.f39603A.add(Integer.valueOf(i4));
            }
        }

        protected Builder(TrackSelectionParameters trackSelectionParameters) {
            m32450D(trackSelectionParameters);
        }

        /* JADX INFO: renamed from: C */
        private static AudioOffloadPreferences m32449C(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(TrackSelectionParameters.f39564i0);
            if (bundle2 != null) {
                return AudioOffloadPreferences.m32440a(bundle2);
            }
            AudioOffloadPreferences.Builder builder = new AudioOffloadPreferences.Builder();
            String str = TrackSelectionParameters.f39561f0;
            AudioOffloadPreferences audioOffloadPreferences = AudioOffloadPreferences.f39593f;
            return builder.m32445e(bundle.getInt(str, audioOffloadPreferences.f39597b)).m32446f(bundle.getBoolean(TrackSelectionParameters.f39562g0, audioOffloadPreferences.f39598c)).m32447g(bundle.getBoolean(TrackSelectionParameters.f39563h0, audioOffloadPreferences.f39599d)).m32444d();
        }

        /* JADX INFO: renamed from: D */
        private void m32450D(TrackSelectionParameters trackSelectionParameters) {
            this.f39604a = trackSelectionParameters.f39569b;
            this.f39605b = trackSelectionParameters.f39570c;
            this.f39606c = trackSelectionParameters.f39571d;
            this.f39607d = trackSelectionParameters.f39572f;
            this.f39608e = trackSelectionParameters.f39573g;
            this.f39609f = trackSelectionParameters.f39574h;
            this.f39610g = trackSelectionParameters.f39575i;
            this.f39611h = trackSelectionParameters.f39576j;
            this.f39612i = trackSelectionParameters.f39577k;
            this.f39613j = trackSelectionParameters.f39578l;
            this.f39614k = trackSelectionParameters.f39579m;
            this.f39615l = trackSelectionParameters.f39580n;
            this.f39616m = trackSelectionParameters.f39581o;
            this.f39617n = trackSelectionParameters.f39582p;
            this.f39618o = trackSelectionParameters.f39583q;
            this.f39619p = trackSelectionParameters.f39584r;
            this.f39620q = trackSelectionParameters.f39585s;
            this.f39621r = trackSelectionParameters.f39586t;
            this.f39622s = trackSelectionParameters.f39587u;
            this.f39623t = trackSelectionParameters.f39588v;
            this.f39624u = trackSelectionParameters.f39589w;
            this.f39625v = trackSelectionParameters.f39590x;
            this.f39626w = trackSelectionParameters.f39591y;
            this.f39627x = trackSelectionParameters.f39592z;
            this.f39628y = trackSelectionParameters.f39566A;
            this.f39603A = new HashSet(trackSelectionParameters.f39568C);
            this.f39629z = new HashMap(trackSelectionParameters.f39567B);
        }

        /* JADX INFO: renamed from: E */
        private static ImmutableList m32451E(String[] strArr) {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (String str : (String[]) Assertions.m32644e(strArr)) {
                builderM80202o.mo80186a(Util.m32940I0((String) Assertions.m32644e(str)));
            }
            return builderM80202o.m80218m();
        }

        /* JADX INFO: renamed from: I */
        private void m32452I(Context context) {
            CaptioningManager captioningManager;
            if ((Util.f39943a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f39624u = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f39623t = ImmutableList.m80194A(Util.m32971Y(locale));
                }
            }
        }

        /* JADX INFO: renamed from: B */
        public TrackSelectionParameters mo32479B() {
            return new TrackSelectionParameters(this);
        }

        /* JADX INFO: renamed from: F */
        protected Builder m32480F(TrackSelectionParameters trackSelectionParameters) {
            m32450D(trackSelectionParameters);
            return this;
        }

        /* JADX INFO: renamed from: G */
        public Builder m32481G(boolean z2) {
            this.f39628y = z2;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public Builder mo32482H(Context context) {
            if (Util.f39943a >= 19) {
                m32452I(context);
            }
            return this;
        }

        /* JADX INFO: renamed from: J */
        public Builder mo32483J(int i3, int i4, boolean z2) {
            this.f39612i = i3;
            this.f39613j = i4;
            this.f39614k = z2;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public Builder mo32484K(Context context, boolean z2) {
            Point pointM32953P = Util.m32953P(context);
            return mo32483J(pointM32953P.x, pointM32953P.y, z2);
        }
    }

    static {
        TrackSelectionParameters trackSelectionParametersMo32479B = new Builder().mo32479B();
        f39533D = trackSelectionParametersMo32479B;
        f39534E = trackSelectionParametersMo32479B;
        f39535F = Util.m33029t0(1);
        f39536G = Util.m33029t0(2);
        f39537H = Util.m33029t0(3);
        f39538I = Util.m33029t0(4);
        f39539J = Util.m33029t0(5);
        f39540K = Util.m33029t0(6);
        f39541L = Util.m33029t0(7);
        f39542M = Util.m33029t0(8);
        f39543N = Util.m33029t0(9);
        f39544O = Util.m33029t0(10);
        f39545P = Util.m33029t0(11);
        f39546Q = Util.m33029t0(12);
        f39547R = Util.m33029t0(13);
        f39548S = Util.m33029t0(14);
        f39549T = Util.m33029t0(15);
        f39550U = Util.m33029t0(16);
        f39551V = Util.m33029t0(17);
        f39552W = Util.m33029t0(18);
        f39553X = Util.m33029t0(19);
        f39554Y = Util.m33029t0(20);
        f39555Z = Util.m33029t0(21);
        f39556a0 = Util.m33029t0(22);
        f39557b0 = Util.m33029t0(23);
        f39558c0 = Util.m33029t0(24);
        f39559d0 = Util.m33029t0(25);
        f39560e0 = Util.m33029t0(26);
        f39561f0 = Util.m33029t0(27);
        f39562g0 = Util.m33029t0(28);
        f39563h0 = Util.m33029t0(29);
        f39564i0 = Util.m33029t0(30);
        f39565j0 = new Bundleable.Creator() { // from class: androidx.media3.common.a2
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return TrackSelectionParameters.m32413E(bundle);
            }
        };
    }

    protected TrackSelectionParameters(Builder builder) {
        this.f39569b = builder.f39604a;
        this.f39570c = builder.f39605b;
        this.f39571d = builder.f39606c;
        this.f39572f = builder.f39607d;
        this.f39573g = builder.f39608e;
        this.f39574h = builder.f39609f;
        this.f39575i = builder.f39610g;
        this.f39576j = builder.f39611h;
        this.f39577k = builder.f39612i;
        this.f39578l = builder.f39613j;
        this.f39579m = builder.f39614k;
        this.f39580n = builder.f39615l;
        this.f39581o = builder.f39616m;
        this.f39582p = builder.f39617n;
        this.f39583q = builder.f39618o;
        this.f39584r = builder.f39619p;
        this.f39585s = builder.f39620q;
        this.f39586t = builder.f39621r;
        this.f39587u = builder.f39622s;
        this.f39588v = builder.f39623t;
        this.f39589w = builder.f39624u;
        this.f39590x = builder.f39625v;
        this.f39591y = builder.f39626w;
        this.f39592z = builder.f39627x;
        this.f39566A = builder.f39628y;
        this.f39567B = ImmutableMap.m80233c(builder.f39629z);
        this.f39568C = ImmutableSet.m80311v(builder.f39603A);
    }

    /* JADX INFO: renamed from: E */
    public static TrackSelectionParameters m32413E(Bundle bundle) {
        return new Builder(bundle).mo32479B();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
        return this.f39569b == trackSelectionParameters.f39569b && this.f39570c == trackSelectionParameters.f39570c && this.f39571d == trackSelectionParameters.f39571d && this.f39572f == trackSelectionParameters.f39572f && this.f39573g == trackSelectionParameters.f39573g && this.f39574h == trackSelectionParameters.f39574h && this.f39575i == trackSelectionParameters.f39575i && this.f39576j == trackSelectionParameters.f39576j && this.f39579m == trackSelectionParameters.f39579m && this.f39577k == trackSelectionParameters.f39577k && this.f39578l == trackSelectionParameters.f39578l && this.f39580n.equals(trackSelectionParameters.f39580n) && this.f39581o == trackSelectionParameters.f39581o && this.f39582p.equals(trackSelectionParameters.f39582p) && this.f39583q == trackSelectionParameters.f39583q && this.f39584r == trackSelectionParameters.f39584r && this.f39585s == trackSelectionParameters.f39585s && this.f39586t.equals(trackSelectionParameters.f39586t) && this.f39587u.equals(trackSelectionParameters.f39587u) && this.f39588v.equals(trackSelectionParameters.f39588v) && this.f39589w == trackSelectionParameters.f39589w && this.f39590x == trackSelectionParameters.f39590x && this.f39591y == trackSelectionParameters.f39591y && this.f39592z == trackSelectionParameters.f39592z && this.f39566A == trackSelectionParameters.f39566A && this.f39567B.equals(trackSelectionParameters.f39567B) && this.f39568C.equals(trackSelectionParameters.f39568C);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((this.f39569b + 31) * 31) + this.f39570c) * 31) + this.f39571d) * 31) + this.f39572f) * 31) + this.f39573g) * 31) + this.f39574h) * 31) + this.f39575i) * 31) + this.f39576j) * 31) + (this.f39579m ? 1 : 0)) * 31) + this.f39577k) * 31) + this.f39578l) * 31) + this.f39580n.hashCode()) * 31) + this.f39581o) * 31) + this.f39582p.hashCode()) * 31) + this.f39583q) * 31) + this.f39584r) * 31) + this.f39585s) * 31) + this.f39586t.hashCode()) * 31) + this.f39587u.hashCode()) * 31) + this.f39588v.hashCode()) * 31) + this.f39589w) * 31) + this.f39590x) * 31) + (this.f39591y ? 1 : 0)) * 31) + (this.f39592z ? 1 : 0)) * 31) + (this.f39566A ? 1 : 0)) * 31) + this.f39567B.hashCode()) * 31) + this.f39568C.hashCode();
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f39540K, this.f39569b);
        bundle.putInt(f39541L, this.f39570c);
        bundle.putInt(f39542M, this.f39571d);
        bundle.putInt(f39543N, this.f39572f);
        bundle.putInt(f39544O, this.f39573g);
        bundle.putInt(f39545P, this.f39574h);
        bundle.putInt(f39546Q, this.f39575i);
        bundle.putInt(f39547R, this.f39576j);
        bundle.putInt(f39548S, this.f39577k);
        bundle.putInt(f39549T, this.f39578l);
        bundle.putBoolean(f39550U, this.f39579m);
        bundle.putStringArray(f39551V, (String[]) this.f39580n.toArray(new String[0]));
        bundle.putInt(f39559d0, this.f39581o);
        bundle.putStringArray(f39535F, (String[]) this.f39582p.toArray(new String[0]));
        bundle.putInt(f39536G, this.f39583q);
        bundle.putInt(f39552W, this.f39584r);
        bundle.putInt(f39553X, this.f39585s);
        bundle.putStringArray(f39554Y, (String[]) this.f39586t.toArray(new String[0]));
        bundle.putStringArray(f39537H, (String[]) this.f39588v.toArray(new String[0]));
        bundle.putInt(f39538I, this.f39589w);
        bundle.putInt(f39560e0, this.f39590x);
        bundle.putBoolean(f39539J, this.f39591y);
        bundle.putInt(f39561f0, this.f39587u.f39597b);
        bundle.putBoolean(f39562g0, this.f39587u.f39598c);
        bundle.putBoolean(f39563h0, this.f39587u.f39599d);
        bundle.putBundle(f39564i0, this.f39587u.toBundle());
        bundle.putBoolean(f39555Z, this.f39592z);
        bundle.putBoolean(f39556a0, this.f39566A);
        bundle.putParcelableArrayList(f39557b0, BundleableUtil.m32668i(this.f39567B.values()));
        bundle.putIntArray(f39558c0, Ints.m81720n(this.f39568C));
        return bundle;
    }
}
