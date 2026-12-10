package com.google.android.exoplayer2.trackselection;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class TrackSelectionParameters implements Bundleable {

    /* JADX INFO: renamed from: C */
    public static final TrackSelectionParameters f79387C;

    /* JADX INFO: renamed from: D */
    public static final TrackSelectionParameters f79388D;

    /* JADX INFO: renamed from: E */
    private static final String f79389E;

    /* JADX INFO: renamed from: F */
    private static final String f79390F;

    /* JADX INFO: renamed from: G */
    private static final String f79391G;

    /* JADX INFO: renamed from: H */
    private static final String f79392H;

    /* JADX INFO: renamed from: I */
    private static final String f79393I;

    /* JADX INFO: renamed from: J */
    private static final String f79394J;

    /* JADX INFO: renamed from: K */
    private static final String f79395K;

    /* JADX INFO: renamed from: L */
    private static final String f79396L;

    /* JADX INFO: renamed from: M */
    private static final String f79397M;

    /* JADX INFO: renamed from: N */
    private static final String f79398N;

    /* JADX INFO: renamed from: O */
    private static final String f79399O;

    /* JADX INFO: renamed from: P */
    private static final String f79400P;

    /* JADX INFO: renamed from: Q */
    private static final String f79401Q;

    /* JADX INFO: renamed from: R */
    private static final String f79402R;

    /* JADX INFO: renamed from: S */
    private static final String f79403S;

    /* JADX INFO: renamed from: T */
    private static final String f79404T;

    /* JADX INFO: renamed from: U */
    private static final String f79405U;

    /* JADX INFO: renamed from: V */
    private static final String f79406V;

    /* JADX INFO: renamed from: W */
    private static final String f79407W;

    /* JADX INFO: renamed from: X */
    private static final String f79408X;

    /* JADX INFO: renamed from: Y */
    private static final String f79409Y;

    /* JADX INFO: renamed from: Z */
    private static final String f79410Z;

    /* JADX INFO: renamed from: a0 */
    private static final String f79411a0;

    /* JADX INFO: renamed from: b0 */
    private static final String f79412b0;

    /* JADX INFO: renamed from: c0 */
    private static final String f79413c0;

    /* JADX INFO: renamed from: d0 */
    private static final String f79414d0;

    /* JADX INFO: renamed from: e0 */
    public static final Bundleable.Creator f79415e0;

    /* JADX INFO: renamed from: A */
    public final ImmutableMap f79416A;

    /* JADX INFO: renamed from: B */
    public final ImmutableSet f79417B;

    /* JADX INFO: renamed from: b */
    public final int f79418b;

    /* JADX INFO: renamed from: c */
    public final int f79419c;

    /* JADX INFO: renamed from: d */
    public final int f79420d;

    /* JADX INFO: renamed from: f */
    public final int f79421f;

    /* JADX INFO: renamed from: g */
    public final int f79422g;

    /* JADX INFO: renamed from: h */
    public final int f79423h;

    /* JADX INFO: renamed from: i */
    public final int f79424i;

    /* JADX INFO: renamed from: j */
    public final int f79425j;

    /* JADX INFO: renamed from: k */
    public final int f79426k;

    /* JADX INFO: renamed from: l */
    public final int f79427l;

    /* JADX INFO: renamed from: m */
    public final boolean f79428m;

    /* JADX INFO: renamed from: n */
    public final ImmutableList f79429n;

    /* JADX INFO: renamed from: o */
    public final int f79430o;

    /* JADX INFO: renamed from: p */
    public final ImmutableList f79431p;

    /* JADX INFO: renamed from: q */
    public final int f79432q;

    /* JADX INFO: renamed from: r */
    public final int f79433r;

    /* JADX INFO: renamed from: s */
    public final int f79434s;

    /* JADX INFO: renamed from: t */
    public final ImmutableList f79435t;

    /* JADX INFO: renamed from: u */
    public final ImmutableList f79436u;

    /* JADX INFO: renamed from: v */
    public final int f79437v;

    /* JADX INFO: renamed from: w */
    public final int f79438w;

    /* JADX INFO: renamed from: x */
    public final boolean f79439x;

    /* JADX INFO: renamed from: y */
    public final boolean f79440y;

    /* JADX INFO: renamed from: z */
    public final boolean f79441z;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private int f79442a;

        /* JADX INFO: renamed from: b */
        private int f79443b;

        /* JADX INFO: renamed from: c */
        private int f79444c;

        /* JADX INFO: renamed from: d */
        private int f79445d;

        /* JADX INFO: renamed from: e */
        private int f79446e;

        /* JADX INFO: renamed from: f */
        private int f79447f;

        /* JADX INFO: renamed from: g */
        private int f79448g;

        /* JADX INFO: renamed from: h */
        private int f79449h;

        /* JADX INFO: renamed from: i */
        private int f79450i;

        /* JADX INFO: renamed from: j */
        private int f79451j;

        /* JADX INFO: renamed from: k */
        private boolean f79452k;

        /* JADX INFO: renamed from: l */
        private ImmutableList f79453l;

        /* JADX INFO: renamed from: m */
        private int f79454m;

        /* JADX INFO: renamed from: n */
        private ImmutableList f79455n;

        /* JADX INFO: renamed from: o */
        private int f79456o;

        /* JADX INFO: renamed from: p */
        private int f79457p;

        /* JADX INFO: renamed from: q */
        private int f79458q;

        /* JADX INFO: renamed from: r */
        private ImmutableList f79459r;

        /* JADX INFO: renamed from: s */
        private ImmutableList f79460s;

        /* JADX INFO: renamed from: t */
        private int f79461t;

        /* JADX INFO: renamed from: u */
        private int f79462u;

        /* JADX INFO: renamed from: v */
        private boolean f79463v;

        /* JADX INFO: renamed from: w */
        private boolean f79464w;

        /* JADX INFO: renamed from: x */
        private boolean f79465x;

        /* JADX INFO: renamed from: y */
        private HashMap f79466y;

        /* JADX INFO: renamed from: z */
        private HashSet f79467z;

        public Builder() {
            this.f79442a = Integer.MAX_VALUE;
            this.f79443b = Integer.MAX_VALUE;
            this.f79444c = Integer.MAX_VALUE;
            this.f79445d = Integer.MAX_VALUE;
            this.f79450i = Integer.MAX_VALUE;
            this.f79451j = Integer.MAX_VALUE;
            this.f79452k = true;
            this.f79453l = ImmutableList.m80208z();
            this.f79454m = 0;
            this.f79455n = ImmutableList.m80208z();
            this.f79456o = 0;
            this.f79457p = Integer.MAX_VALUE;
            this.f79458q = Integer.MAX_VALUE;
            this.f79459r = ImmutableList.m80208z();
            this.f79460s = ImmutableList.m80208z();
            this.f79461t = 0;
            this.f79462u = 0;
            this.f79463v = false;
            this.f79464w = false;
            this.f79465x = false;
            this.f79466y = new HashMap();
            this.f79467z = new HashSet();
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected Builder(Bundle bundle) {
            String str = TrackSelectionParameters.f79394J;
            TrackSelectionParameters trackSelectionParameters = TrackSelectionParameters.f79387C;
            this.f79442a = bundle.getInt(str, trackSelectionParameters.f79418b);
            this.f79443b = bundle.getInt(TrackSelectionParameters.f79395K, trackSelectionParameters.f79419c);
            this.f79444c = bundle.getInt(TrackSelectionParameters.f79396L, trackSelectionParameters.f79420d);
            this.f79445d = bundle.getInt(TrackSelectionParameters.f79397M, trackSelectionParameters.f79421f);
            this.f79446e = bundle.getInt(TrackSelectionParameters.f79398N, trackSelectionParameters.f79422g);
            this.f79447f = bundle.getInt(TrackSelectionParameters.f79399O, trackSelectionParameters.f79423h);
            this.f79448g = bundle.getInt(TrackSelectionParameters.f79400P, trackSelectionParameters.f79424i);
            this.f79449h = bundle.getInt(TrackSelectionParameters.f79401Q, trackSelectionParameters.f79425j);
            this.f79450i = bundle.getInt(TrackSelectionParameters.f79402R, trackSelectionParameters.f79426k);
            this.f79451j = bundle.getInt(TrackSelectionParameters.f79403S, trackSelectionParameters.f79427l);
            this.f79452k = bundle.getBoolean(TrackSelectionParameters.f79404T, trackSelectionParameters.f79428m);
            this.f79453l = ImmutableList.m80207w((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f79405U), new String[0]));
            this.f79454m = bundle.getInt(TrackSelectionParameters.f79413c0, trackSelectionParameters.f79430o);
            this.f79455n = m72813D((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f79389E), new String[0]));
            this.f79456o = bundle.getInt(TrackSelectionParameters.f79390F, trackSelectionParameters.f79432q);
            this.f79457p = bundle.getInt(TrackSelectionParameters.f79406V, trackSelectionParameters.f79433r);
            this.f79458q = bundle.getInt(TrackSelectionParameters.f79407W, trackSelectionParameters.f79434s);
            this.f79459r = ImmutableList.m80207w((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f79408X), new String[0]));
            this.f79460s = m72813D((String[]) MoreObjects.m79257a(bundle.getStringArray(TrackSelectionParameters.f79391G), new String[0]));
            this.f79461t = bundle.getInt(TrackSelectionParameters.f79392H, trackSelectionParameters.f79437v);
            this.f79462u = bundle.getInt(TrackSelectionParameters.f79414d0, trackSelectionParameters.f79438w);
            this.f79463v = bundle.getBoolean(TrackSelectionParameters.f79393I, trackSelectionParameters.f79439x);
            this.f79464w = bundle.getBoolean(TrackSelectionParameters.f79409Y, trackSelectionParameters.f79440y);
            this.f79465x = bundle.getBoolean(TrackSelectionParameters.f79410Z, trackSelectionParameters.f79441z);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(TrackSelectionParameters.f79411a0);
            ImmutableList immutableListM80208z = parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m73605d(TrackSelectionOverride.f79384g, parcelableArrayList);
            this.f79466y = new HashMap();
            for (int i3 = 0; i3 < immutableListM80208z.size(); i3++) {
                TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) immutableListM80208z.get(i3);
                this.f79466y.put(trackSelectionOverride.f79385b, trackSelectionOverride);
            }
            int[] iArr = (int[]) MoreObjects.m79257a(bundle.getIntArray(TrackSelectionParameters.f79412b0), new int[0]);
            this.f79467z = new HashSet();
            for (int i4 : iArr) {
                this.f79467z.add(Integer.valueOf(i4));
            }
        }

        protected Builder(TrackSelectionParameters trackSelectionParameters) {
            m72812C(trackSelectionParameters);
        }

        /* JADX INFO: renamed from: C */
        private void m72812C(TrackSelectionParameters trackSelectionParameters) {
            this.f79442a = trackSelectionParameters.f79418b;
            this.f79443b = trackSelectionParameters.f79419c;
            this.f79444c = trackSelectionParameters.f79420d;
            this.f79445d = trackSelectionParameters.f79421f;
            this.f79446e = trackSelectionParameters.f79422g;
            this.f79447f = trackSelectionParameters.f79423h;
            this.f79448g = trackSelectionParameters.f79424i;
            this.f79449h = trackSelectionParameters.f79425j;
            this.f79450i = trackSelectionParameters.f79426k;
            this.f79451j = trackSelectionParameters.f79427l;
            this.f79452k = trackSelectionParameters.f79428m;
            this.f79453l = trackSelectionParameters.f79429n;
            this.f79454m = trackSelectionParameters.f79430o;
            this.f79455n = trackSelectionParameters.f79431p;
            this.f79456o = trackSelectionParameters.f79432q;
            this.f79457p = trackSelectionParameters.f79433r;
            this.f79458q = trackSelectionParameters.f79434s;
            this.f79459r = trackSelectionParameters.f79435t;
            this.f79460s = trackSelectionParameters.f79436u;
            this.f79461t = trackSelectionParameters.f79437v;
            this.f79462u = trackSelectionParameters.f79438w;
            this.f79463v = trackSelectionParameters.f79439x;
            this.f79464w = trackSelectionParameters.f79440y;
            this.f79465x = trackSelectionParameters.f79441z;
            this.f79467z = new HashSet(trackSelectionParameters.f79417B);
            this.f79466y = new HashMap(trackSelectionParameters.f79416A);
        }

        /* JADX INFO: renamed from: D */
        private static ImmutableList m72813D(String[] strArr) {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (String str : (String[]) Assertions.m73586e(strArr)) {
                builderM80202o.mo80186a(Util.m73964D0((String) Assertions.m73586e(str)));
            }
            return builderM80202o.m80218m();
        }

        /* JADX INFO: renamed from: A */
        public TrackSelectionParameters mo72715A() {
            return new TrackSelectionParameters(this);
        }

        /* JADX INFO: renamed from: B */
        public Builder mo72716B(int i3) {
            Iterator it = this.f79466y.values().iterator();
            while (it.hasNext()) {
                if (((TrackSelectionOverride) it.next()).m72784b() == i3) {
                    it.remove();
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: E */
        protected Builder m72840E(TrackSelectionParameters trackSelectionParameters) {
            m72812C(trackSelectionParameters);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public Builder m72841F(boolean z2) {
            this.f79465x = z2;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public Builder mo72717G(int i3) {
            this.f79462u = i3;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public Builder mo72718H(TrackSelectionOverride trackSelectionOverride) {
            mo72716B(trackSelectionOverride.m72784b());
            this.f79466y.put(trackSelectionOverride.f79385b, trackSelectionOverride);
            return this;
        }

        /* JADX INFO: renamed from: I */
        public Builder mo72719I(int i3, boolean z2) {
            if (z2) {
                this.f79467z.add(Integer.valueOf(i3));
            } else {
                this.f79467z.remove(Integer.valueOf(i3));
            }
            return this;
        }
    }

    static {
        TrackSelectionParameters trackSelectionParametersMo72715A = new Builder().mo72715A();
        f79387C = trackSelectionParametersMo72715A;
        f79388D = trackSelectionParametersMo72715A;
        f79389E = Util.m74051q0(1);
        f79390F = Util.m74051q0(2);
        f79391G = Util.m74051q0(3);
        f79392H = Util.m74051q0(4);
        f79393I = Util.m74051q0(5);
        f79394J = Util.m74051q0(6);
        f79395K = Util.m74051q0(7);
        f79396L = Util.m74051q0(8);
        f79397M = Util.m74051q0(9);
        f79398N = Util.m74051q0(10);
        f79399O = Util.m74051q0(11);
        f79400P = Util.m74051q0(12);
        f79401Q = Util.m74051q0(13);
        f79402R = Util.m74051q0(14);
        f79403S = Util.m74051q0(15);
        f79404T = Util.m74051q0(16);
        f79405U = Util.m74051q0(17);
        f79406V = Util.m74051q0(18);
        f79407W = Util.m74051q0(19);
        f79408X = Util.m74051q0(20);
        f79409Y = Util.m74051q0(21);
        f79410Z = Util.m74051q0(22);
        f79411a0 = Util.m74051q0(23);
        f79412b0 = Util.m74051q0(24);
        f79413c0 = Util.m74051q0(25);
        f79414d0 = Util.m74051q0(26);
        f79415e0 = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.trackselection.r
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return TrackSelectionParameters.m72785B(bundle);
            }
        };
    }

    protected TrackSelectionParameters(Builder builder) {
        this.f79418b = builder.f79442a;
        this.f79419c = builder.f79443b;
        this.f79420d = builder.f79444c;
        this.f79421f = builder.f79445d;
        this.f79422g = builder.f79446e;
        this.f79423h = builder.f79447f;
        this.f79424i = builder.f79448g;
        this.f79425j = builder.f79449h;
        this.f79426k = builder.f79450i;
        this.f79427l = builder.f79451j;
        this.f79428m = builder.f79452k;
        this.f79429n = builder.f79453l;
        this.f79430o = builder.f79454m;
        this.f79431p = builder.f79455n;
        this.f79432q = builder.f79456o;
        this.f79433r = builder.f79457p;
        this.f79434s = builder.f79458q;
        this.f79435t = builder.f79459r;
        this.f79436u = builder.f79460s;
        this.f79437v = builder.f79461t;
        this.f79438w = builder.f79462u;
        this.f79439x = builder.f79463v;
        this.f79440y = builder.f79464w;
        this.f79441z = builder.f79465x;
        this.f79416A = ImmutableMap.m80233c(builder.f79466y);
        this.f79417B = ImmutableSet.m80311v(builder.f79467z);
    }

    /* JADX INFO: renamed from: B */
    public static TrackSelectionParameters m72785B(Bundle bundle) {
        return new Builder(bundle).mo72715A();
    }

    /* JADX INFO: renamed from: A */
    public Builder mo72690A() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
        return this.f79418b == trackSelectionParameters.f79418b && this.f79419c == trackSelectionParameters.f79419c && this.f79420d == trackSelectionParameters.f79420d && this.f79421f == trackSelectionParameters.f79421f && this.f79422g == trackSelectionParameters.f79422g && this.f79423h == trackSelectionParameters.f79423h && this.f79424i == trackSelectionParameters.f79424i && this.f79425j == trackSelectionParameters.f79425j && this.f79428m == trackSelectionParameters.f79428m && this.f79426k == trackSelectionParameters.f79426k && this.f79427l == trackSelectionParameters.f79427l && this.f79429n.equals(trackSelectionParameters.f79429n) && this.f79430o == trackSelectionParameters.f79430o && this.f79431p.equals(trackSelectionParameters.f79431p) && this.f79432q == trackSelectionParameters.f79432q && this.f79433r == trackSelectionParameters.f79433r && this.f79434s == trackSelectionParameters.f79434s && this.f79435t.equals(trackSelectionParameters.f79435t) && this.f79436u.equals(trackSelectionParameters.f79436u) && this.f79437v == trackSelectionParameters.f79437v && this.f79438w == trackSelectionParameters.f79438w && this.f79439x == trackSelectionParameters.f79439x && this.f79440y == trackSelectionParameters.f79440y && this.f79441z == trackSelectionParameters.f79441z && this.f79416A.equals(trackSelectionParameters.f79416A) && this.f79417B.equals(trackSelectionParameters.f79417B);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((this.f79418b + 31) * 31) + this.f79419c) * 31) + this.f79420d) * 31) + this.f79421f) * 31) + this.f79422g) * 31) + this.f79423h) * 31) + this.f79424i) * 31) + this.f79425j) * 31) + (this.f79428m ? 1 : 0)) * 31) + this.f79426k) * 31) + this.f79427l) * 31) + this.f79429n.hashCode()) * 31) + this.f79430o) * 31) + this.f79431p.hashCode()) * 31) + this.f79432q) * 31) + this.f79433r) * 31) + this.f79434s) * 31) + this.f79435t.hashCode()) * 31) + this.f79436u.hashCode()) * 31) + this.f79437v) * 31) + this.f79438w) * 31) + (this.f79439x ? 1 : 0)) * 31) + (this.f79440y ? 1 : 0)) * 31) + (this.f79441z ? 1 : 0)) * 31) + this.f79416A.hashCode()) * 31) + this.f79417B.hashCode();
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f79394J, this.f79418b);
        bundle.putInt(f79395K, this.f79419c);
        bundle.putInt(f79396L, this.f79420d);
        bundle.putInt(f79397M, this.f79421f);
        bundle.putInt(f79398N, this.f79422g);
        bundle.putInt(f79399O, this.f79423h);
        bundle.putInt(f79400P, this.f79424i);
        bundle.putInt(f79401Q, this.f79425j);
        bundle.putInt(f79402R, this.f79426k);
        bundle.putInt(f79403S, this.f79427l);
        bundle.putBoolean(f79404T, this.f79428m);
        bundle.putStringArray(f79405U, (String[]) this.f79429n.toArray(new String[0]));
        bundle.putInt(f79413c0, this.f79430o);
        bundle.putStringArray(f79389E, (String[]) this.f79431p.toArray(new String[0]));
        bundle.putInt(f79390F, this.f79432q);
        bundle.putInt(f79406V, this.f79433r);
        bundle.putInt(f79407W, this.f79434s);
        bundle.putStringArray(f79408X, (String[]) this.f79435t.toArray(new String[0]));
        bundle.putStringArray(f79391G, (String[]) this.f79436u.toArray(new String[0]));
        bundle.putInt(f79392H, this.f79437v);
        bundle.putInt(f79414d0, this.f79438w);
        bundle.putBoolean(f79393I, this.f79439x);
        bundle.putBoolean(f79409Y, this.f79440y);
        bundle.putBoolean(f79410Z, this.f79441z);
        bundle.putParcelableArrayList(f79411a0, BundleableUtil.m73610i(this.f79416A.values()));
        bundle.putIntArray(f79412b0, Ints.m81720n(this.f79417B));
        return bundle;
    }
}
