package com.applovin.impl;

import android.text.Layout;

/* JADX INFO: renamed from: com.applovin.impl.jp */
/* JADX INFO: loaded from: classes14.dex */
final class C4518jp {

    /* JADX INFO: renamed from: a */
    private String f55568a;

    /* JADX INFO: renamed from: b */
    private int f55569b;

    /* JADX INFO: renamed from: c */
    private boolean f55570c;

    /* JADX INFO: renamed from: d */
    private int f55571d;

    /* JADX INFO: renamed from: e */
    private boolean f55572e;

    /* JADX INFO: renamed from: k */
    private float f55578k;

    /* JADX INFO: renamed from: l */
    private String f55579l;

    /* JADX INFO: renamed from: o */
    private Layout.Alignment f55582o;

    /* JADX INFO: renamed from: p */
    private Layout.Alignment f55583p;

    /* JADX INFO: renamed from: r */
    private C5286xn f55585r;

    /* JADX INFO: renamed from: f */
    private int f55573f = -1;

    /* JADX INFO: renamed from: g */
    private int f55574g = -1;

    /* JADX INFO: renamed from: h */
    private int f55575h = -1;

    /* JADX INFO: renamed from: i */
    private int f55576i = -1;

    /* JADX INFO: renamed from: j */
    private int f55577j = -1;

    /* JADX INFO: renamed from: m */
    private int f55580m = -1;

    /* JADX INFO: renamed from: n */
    private int f55581n = -1;

    /* JADX INFO: renamed from: q */
    private int f55584q = -1;

    /* JADX INFO: renamed from: s */
    private float f55586s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    private C4518jp m49104a(C4518jp c4518jp, boolean z2) {
        int i3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c4518jp != null) {
            if (!this.f55570c && c4518jp.f55570c) {
                m49115b(c4518jp.f55569b);
            }
            if (this.f55575h == -1) {
                this.f55575h = c4518jp.f55575h;
            }
            if (this.f55576i == -1) {
                this.f55576i = c4518jp.f55576i;
            }
            if (this.f55568a == null && (str = c4518jp.f55568a) != null) {
                this.f55568a = str;
            }
            if (this.f55573f == -1) {
                this.f55573f = c4518jp.f55573f;
            }
            if (this.f55574g == -1) {
                this.f55574g = c4518jp.f55574g;
            }
            if (this.f55581n == -1) {
                this.f55581n = c4518jp.f55581n;
            }
            if (this.f55582o == null && (alignment2 = c4518jp.f55582o) != null) {
                this.f55582o = alignment2;
            }
            if (this.f55583p == null && (alignment = c4518jp.f55583p) != null) {
                this.f55583p = alignment;
            }
            if (this.f55584q == -1) {
                this.f55584q = c4518jp.f55584q;
            }
            if (this.f55577j == -1) {
                this.f55577j = c4518jp.f55577j;
                this.f55578k = c4518jp.f55578k;
            }
            if (this.f55585r == null) {
                this.f55585r = c4518jp.f55585r;
            }
            if (this.f55586s == Float.MAX_VALUE) {
                this.f55586s = c4518jp.f55586s;
            }
            if (z2 && !this.f55572e && c4518jp.f55572e) {
                m49107a(c4518jp.f55571d);
            }
            if (z2 && this.f55580m == -1 && (i3 = c4518jp.f55580m) != -1) {
                this.f55580m = i3;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m49105a() {
        if (this.f55572e) {
            return this.f55571d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* JADX INFO: renamed from: a */
    public C4518jp m49106a(float f3) {
        this.f55578k = f3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4518jp m49107a(int i3) {
        this.f55571d = i3;
        this.f55572e = true;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4518jp m49108a(Layout.Alignment alignment) {
        this.f55583p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4518jp m49109a(C4518jp c4518jp) {
        return m49104a(c4518jp, true);
    }

    /* JADX INFO: renamed from: a */
    public C4518jp m49110a(C5286xn c5286xn) {
        this.f55585r = c5286xn;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4518jp m49111a(String str) {
        this.f55568a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4518jp m49112a(boolean z2) {
        this.f55575h = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public int m49113b() {
        if (this.f55570c) {
            return this.f55569b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* JADX INFO: renamed from: b */
    public C4518jp m49114b(float f3) {
        this.f55586s = f3;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4518jp m49115b(int i3) {
        this.f55569b = i3;
        this.f55570c = true;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4518jp m49116b(Layout.Alignment alignment) {
        this.f55582o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4518jp m49117b(String str) {
        this.f55579l = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4518jp m49118b(boolean z2) {
        this.f55576i = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C4518jp m49119c(int i3) {
        this.f55577j = i3;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C4518jp m49120c(boolean z2) {
        this.f55573f = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m49121c() {
        return this.f55568a;
    }

    /* JADX INFO: renamed from: d */
    public float m49122d() {
        return this.f55578k;
    }

    /* JADX INFO: renamed from: d */
    public C4518jp m49123d(int i3) {
        this.f55581n = i3;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C4518jp m49124d(boolean z2) {
        this.f55584q = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public int m49125e() {
        return this.f55577j;
    }

    /* JADX INFO: renamed from: e */
    public C4518jp m49126e(int i3) {
        this.f55580m = i3;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C4518jp m49127e(boolean z2) {
        this.f55574g = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public String m49128f() {
        return this.f55579l;
    }

    /* JADX INFO: renamed from: g */
    public Layout.Alignment m49129g() {
        return this.f55583p;
    }

    /* JADX INFO: renamed from: h */
    public int m49130h() {
        return this.f55581n;
    }

    /* JADX INFO: renamed from: i */
    public int m49131i() {
        return this.f55580m;
    }

    /* JADX INFO: renamed from: j */
    public float m49132j() {
        return this.f55586s;
    }

    /* JADX INFO: renamed from: k */
    public int m49133k() {
        int i3 = this.f55575h;
        if (i3 == -1 && this.f55576i == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f55576i == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: l */
    public Layout.Alignment m49134l() {
        return this.f55582o;
    }

    /* JADX INFO: renamed from: m */
    public boolean m49135m() {
        return this.f55584q == 1;
    }

    /* JADX INFO: renamed from: n */
    public C5286xn m49136n() {
        return this.f55585r;
    }

    /* JADX INFO: renamed from: o */
    public boolean m49137o() {
        return this.f55572e;
    }

    /* JADX INFO: renamed from: p */
    public boolean m49138p() {
        return this.f55570c;
    }

    /* JADX INFO: renamed from: q */
    public boolean m49139q() {
        return this.f55573f == 1;
    }

    /* JADX INFO: renamed from: r */
    public boolean m49140r() {
        return this.f55574g == 1;
    }
}
