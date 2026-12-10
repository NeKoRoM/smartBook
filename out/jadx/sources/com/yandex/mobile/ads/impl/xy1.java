package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class xy1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: B */
    public static final xy1 f161097B = new xy1(new C22793a());

    /* JADX INFO: renamed from: A */
    public final ag0<Integer> f161098A;

    /* JADX INFO: renamed from: b */
    public final int f161099b;

    /* JADX INFO: renamed from: c */
    public final int f161100c;

    /* JADX INFO: renamed from: d */
    public final int f161101d;

    /* JADX INFO: renamed from: e */
    public final int f161102e;

    /* JADX INFO: renamed from: f */
    public final int f161103f;

    /* JADX INFO: renamed from: g */
    public final int f161104g;

    /* JADX INFO: renamed from: h */
    public final int f161105h;

    /* JADX INFO: renamed from: i */
    public final int f161106i;

    /* JADX INFO: renamed from: j */
    public final int f161107j;

    /* JADX INFO: renamed from: k */
    public final int f161108k;

    /* JADX INFO: renamed from: l */
    public final boolean f161109l;

    /* JADX INFO: renamed from: m */
    public final yf0<String> f161110m;

    /* JADX INFO: renamed from: n */
    public final int f161111n;

    /* JADX INFO: renamed from: o */
    public final yf0<String> f161112o;

    /* JADX INFO: renamed from: p */
    public final int f161113p;

    /* JADX INFO: renamed from: q */
    public final int f161114q;

    /* JADX INFO: renamed from: r */
    public final int f161115r;

    /* JADX INFO: renamed from: s */
    public final yf0<String> f161116s;

    /* JADX INFO: renamed from: t */
    public final yf0<String> f161117t;

    /* JADX INFO: renamed from: u */
    public final int f161118u;

    /* JADX INFO: renamed from: v */
    public final int f161119v;

    /* JADX INFO: renamed from: w */
    public final boolean f161120w;

    /* JADX INFO: renamed from: x */
    public final boolean f161121x;

    /* JADX INFO: renamed from: y */
    public final boolean f161122y;

    /* JADX INFO: renamed from: z */
    public final zf0<ry1, wy1> f161123z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xy1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static class C22793a {

        /* JADX INFO: renamed from: a */
        private int f161124a;

        /* JADX INFO: renamed from: b */
        private int f161125b;

        /* JADX INFO: renamed from: c */
        private int f161126c;

        /* JADX INFO: renamed from: d */
        private int f161127d;

        /* JADX INFO: renamed from: e */
        private int f161128e;

        /* JADX INFO: renamed from: f */
        private int f161129f;

        /* JADX INFO: renamed from: g */
        private int f161130g;

        /* JADX INFO: renamed from: h */
        private int f161131h;

        /* JADX INFO: renamed from: i */
        private int f161132i;

        /* JADX INFO: renamed from: j */
        private int f161133j;

        /* JADX INFO: renamed from: k */
        private boolean f161134k;

        /* JADX INFO: renamed from: l */
        private yf0<String> f161135l;

        /* JADX INFO: renamed from: m */
        private int f161136m;

        /* JADX INFO: renamed from: n */
        private yf0<String> f161137n;

        /* JADX INFO: renamed from: o */
        private int f161138o;

        /* JADX INFO: renamed from: p */
        private int f161139p;

        /* JADX INFO: renamed from: q */
        private int f161140q;

        /* JADX INFO: renamed from: r */
        private yf0<String> f161141r;

        /* JADX INFO: renamed from: s */
        private yf0<String> f161142s;

        /* JADX INFO: renamed from: t */
        private int f161143t;

        /* JADX INFO: renamed from: u */
        private int f161144u;

        /* JADX INFO: renamed from: v */
        private boolean f161145v;

        /* JADX INFO: renamed from: w */
        private boolean f161146w;

        /* JADX INFO: renamed from: x */
        private boolean f161147x;

        /* JADX INFO: renamed from: y */
        private HashMap<ry1, wy1> f161148y;

        /* JADX INFO: renamed from: z */
        private HashSet<Integer> f161149z;

        @Deprecated
        public C22793a() {
            this.f161124a = Integer.MAX_VALUE;
            this.f161125b = Integer.MAX_VALUE;
            this.f161126c = Integer.MAX_VALUE;
            this.f161127d = Integer.MAX_VALUE;
            this.f161132i = Integer.MAX_VALUE;
            this.f161133j = Integer.MAX_VALUE;
            this.f161134k = true;
            this.f161135l = yf0.m143224h();
            this.f161136m = 0;
            this.f161137n = yf0.m143224h();
            this.f161138o = 0;
            this.f161139p = Integer.MAX_VALUE;
            this.f161140q = Integer.MAX_VALUE;
            this.f161141r = yf0.m143224h();
            this.f161142s = yf0.m143224h();
            this.f161143t = 0;
            this.f161144u = 0;
            this.f161145v = false;
            this.f161146w = false;
            this.f161147x = false;
            this.f161148y = new HashMap<>();
            this.f161149z = new HashSet<>();
        }

        public C22793a(Context context) {
            this();
            mo142918a(context);
            mo142919b(context);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v35, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r0v44, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r0v59, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r0v65, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r0v91, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Serializable, java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r7v1, types: [int[], java.io.Serializable] */
        protected C22793a(Bundle bundle) {
            String strM142889a = xy1.m142889a(6);
            xy1 xy1Var = xy1.f161097B;
            this.f161124a = bundle.getInt(strM142889a, xy1Var.f161099b);
            this.f161125b = bundle.getInt(xy1.m142889a(7), xy1Var.f161100c);
            this.f161126c = bundle.getInt(xy1.m142889a(8), xy1Var.f161101d);
            this.f161127d = bundle.getInt(xy1.m142889a(9), xy1Var.f161102e);
            this.f161128e = bundle.getInt(xy1.m142889a(10), xy1Var.f161103f);
            this.f161129f = bundle.getInt(xy1.m142889a(11), xy1Var.f161104g);
            this.f161130g = bundle.getInt(xy1.m142889a(12), xy1Var.f161105h);
            this.f161131h = bundle.getInt(xy1.m142889a(13), xy1Var.f161106i);
            this.f161132i = bundle.getInt(xy1.m142889a(14), xy1Var.f161107j);
            this.f161133j = bundle.getInt(xy1.m142889a(15), xy1Var.f161108k);
            this.f161134k = bundle.getBoolean(xy1.m142889a(16), xy1Var.f161109l);
            this.f161135l = yf0.m143222b((String[]) xw0.m142879a(bundle.getStringArray(xy1.m142889a(17)), new String[0]));
            this.f161136m = bundle.getInt(xy1.m142889a(25), xy1Var.f161111n);
            this.f161137n = m142891a((String[]) xw0.m142879a(bundle.getStringArray(xy1.m142889a(1)), new String[0]));
            this.f161138o = bundle.getInt(xy1.m142889a(2), xy1Var.f161113p);
            this.f161139p = bundle.getInt(xy1.m142889a(18), xy1Var.f161114q);
            this.f161140q = bundle.getInt(xy1.m142889a(19), xy1Var.f161115r);
            this.f161141r = yf0.m143222b((String[]) xw0.m142879a(bundle.getStringArray(xy1.m142889a(20)), new String[0]));
            this.f161142s = m142891a((String[]) xw0.m142879a(bundle.getStringArray(xy1.m142889a(3)), new String[0]));
            this.f161143t = bundle.getInt(xy1.m142889a(4), xy1Var.f161118u);
            this.f161144u = bundle.getInt(xy1.m142889a(26), xy1Var.f161119v);
            this.f161145v = bundle.getBoolean(xy1.m142889a(5), xy1Var.f161120w);
            this.f161146w = bundle.getBoolean(xy1.m142889a(21), xy1Var.f161121x);
            this.f161147x = bundle.getBoolean(xy1.m142889a(22), xy1Var.f161122y);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(xy1.m142889a(23));
            yf0 yf0VarM143224h = parcelableArrayList == null ? yf0.m143224h() : C21677gk.m136727a(wy1.f160696d, parcelableArrayList);
            this.f161148y = new HashMap<>();
            for (int i3 = 0; i3 < yf0VarM143224h.size(); i3++) {
                wy1 wy1Var = (wy1) yf0VarM143224h.get(i3);
                this.f161148y.put(wy1Var.f160697b, wy1Var);
            }
            int[] iArr = (int[]) xw0.m142879a(bundle.getIntArray(xy1.m142889a(24)), new int[0]);
            this.f161149z = new HashSet<>();
            for (int i4 : iArr) {
                this.f161149z.add(Integer.valueOf(i4));
            }
        }

        /* JADX INFO: renamed from: a */
        private static yf0<String> m142891a(String[] strArr) {
            int i3 = yf0.f161414d;
            yf0.C22831a c22831a = new yf0.C22831a();
            for (String str : strArr) {
                str.getClass();
                c22831a.m142412b(u12.m141323e(str));
            }
            return c22831a.m143227a();
        }

        /* JADX INFO: renamed from: a */
        public C22793a mo142917a(int i3, int i4) {
            this.f161132i = i3;
            this.f161133j = i4;
            this.f161134k = true;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public void mo142918a(Context context) {
            CaptioningManager captioningManager;
            int i3 = u12.f159069a;
            if (i3 >= 19) {
                if ((i3 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                    this.f161143t = 1088;
                    Locale locale = captioningManager.getLocale();
                    if (locale != null) {
                        this.f161142s = yf0.m143217a(u12.m141292a(locale));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo142919b(Context context) {
            Point pointM141316c = u12.m141316c(context);
            mo142917a(pointM141316c.x, pointM141316c.y);
        }
    }

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.dx2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return xy1.m142888a(bundle);
            }
        };
    }

    protected xy1(C22793a c22793a) {
        this.f161099b = c22793a.f161124a;
        this.f161100c = c22793a.f161125b;
        this.f161101d = c22793a.f161126c;
        this.f161102e = c22793a.f161127d;
        this.f161103f = c22793a.f161128e;
        this.f161104g = c22793a.f161129f;
        this.f161105h = c22793a.f161130g;
        this.f161106i = c22793a.f161131h;
        this.f161107j = c22793a.f161132i;
        this.f161108k = c22793a.f161133j;
        this.f161109l = c22793a.f161134k;
        this.f161110m = c22793a.f161135l;
        this.f161111n = c22793a.f161136m;
        this.f161112o = c22793a.f161137n;
        this.f161113p = c22793a.f161138o;
        this.f161114q = c22793a.f161139p;
        this.f161115r = c22793a.f161140q;
        this.f161116s = c22793a.f161141r;
        this.f161117t = c22793a.f161142s;
        this.f161118u = c22793a.f161143t;
        this.f161119v = c22793a.f161144u;
        this.f161120w = c22793a.f161145v;
        this.f161121x = c22793a.f161146w;
        this.f161122y = c22793a.f161147x;
        this.f161123z = zf0.m143543a(c22793a.f161148y);
        this.f161098A = ag0.m133945a(c22793a.f161149z);
    }

    /* JADX INFO: renamed from: a */
    public static xy1 m142888a(Bundle bundle) {
        return new xy1(new C22793a(bundle));
    }

    /* JADX INFO: renamed from: a */
    protected static String m142889a(int i3) {
        return Integer.toString(i3, 36);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        xy1 xy1Var = (xy1) obj;
        return this.f161099b == xy1Var.f161099b && this.f161100c == xy1Var.f161100c && this.f161101d == xy1Var.f161101d && this.f161102e == xy1Var.f161102e && this.f161103f == xy1Var.f161103f && this.f161104g == xy1Var.f161104g && this.f161105h == xy1Var.f161105h && this.f161106i == xy1Var.f161106i && this.f161109l == xy1Var.f161109l && this.f161107j == xy1Var.f161107j && this.f161108k == xy1Var.f161108k && this.f161110m.equals(xy1Var.f161110m) && this.f161111n == xy1Var.f161111n && this.f161112o.equals(xy1Var.f161112o) && this.f161113p == xy1Var.f161113p && this.f161114q == xy1Var.f161114q && this.f161115r == xy1Var.f161115r && this.f161116s.equals(xy1Var.f161116s) && this.f161117t.equals(xy1Var.f161117t) && this.f161118u == xy1Var.f161118u && this.f161119v == xy1Var.f161119v && this.f161120w == xy1Var.f161120w && this.f161121x == xy1Var.f161121x && this.f161122y == xy1Var.f161122y && this.f161123z.equals(xy1Var.f161123z) && this.f161098A.equals(xy1Var.f161098A);
    }

    public int hashCode() {
        return this.f161098A.hashCode() + ((this.f161123z.hashCode() + ((((((((((((this.f161117t.hashCode() + ((this.f161116s.hashCode() + ((((((((this.f161112o.hashCode() + ((((this.f161110m.hashCode() + ((((((((((((((((((((((this.f161099b + 31) * 31) + this.f161100c) * 31) + this.f161101d) * 31) + this.f161102e) * 31) + this.f161103f) * 31) + this.f161104g) * 31) + this.f161105h) * 31) + this.f161106i) * 31) + (this.f161109l ? 1 : 0)) * 31) + this.f161107j) * 31) + this.f161108k) * 31)) * 31) + this.f161111n) * 31)) * 31) + this.f161113p) * 31) + this.f161114q) * 31) + this.f161115r) * 31)) * 31)) * 31) + this.f161118u) * 31) + this.f161119v) * 31) + (this.f161120w ? 1 : 0)) * 31) + (this.f161121x ? 1 : 0)) * 31) + (this.f161122y ? 1 : 0)) * 31)) * 31);
    }
}
