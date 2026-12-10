package com.p346my.target;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C18018s {

    /* JADX INFO: renamed from: A */
    public Boolean f129071A;

    /* JADX INFO: renamed from: B */
    public Boolean f129072B;

    /* JADX INFO: renamed from: C */
    public Boolean f129073C;

    /* JADX INFO: renamed from: D */
    public Boolean f129074D;

    /* JADX INFO: renamed from: E */
    public Boolean f129075E;

    /* JADX INFO: renamed from: F */
    public Boolean f129076F;

    /* JADX INFO: renamed from: G */
    public Boolean f129077G;

    /* JADX INFO: renamed from: H */
    public Boolean f129078H;

    /* JADX INFO: renamed from: I */
    public Boolean f129079I;

    /* JADX INFO: renamed from: J */
    public C17976p7 f129080J;

    /* JADX INFO: renamed from: K */
    public C17732c f129081K;

    /* JADX INFO: renamed from: a */
    public final String f129082a;

    /* JADX INFO: renamed from: b */
    public final String f129083b;

    /* JADX INFO: renamed from: f */
    public ArrayList f129087f;

    /* JADX INFO: renamed from: g */
    public ArrayList f129088g;

    /* JADX INFO: renamed from: h */
    public C18018s f129089h;

    /* JADX INFO: renamed from: i */
    public String f129090i;

    /* JADX INFO: renamed from: j */
    public String f129091j;

    /* JADX INFO: renamed from: k */
    public String f129092k;

    /* JADX INFO: renamed from: l */
    public int f129093l;

    /* JADX INFO: renamed from: t */
    public boolean f129101t;

    /* JADX INFO: renamed from: u */
    public boolean f129102u;

    /* JADX INFO: renamed from: v */
    public boolean f129103v;

    /* JADX INFO: renamed from: x */
    public Boolean f129105x;

    /* JADX INFO: renamed from: y */
    public Boolean f129106y;

    /* JADX INFO: renamed from: z */
    public Boolean f129107z;

    /* JADX INFO: renamed from: c */
    public final ArrayList f129084c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f129085d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final C17762da f129086e = C17762da.m116681c();

    /* JADX INFO: renamed from: m */
    public int f129094m = -1;

    /* JADX INFO: renamed from: n */
    public int f129095n = -1;

    /* JADX INFO: renamed from: o */
    public int f129096o = -1;

    /* JADX INFO: renamed from: p */
    public int f129097p = -1;

    /* JADX INFO: renamed from: q */
    public int f129098q = -1;

    /* JADX INFO: renamed from: r */
    public float f129099r = -1.0f;

    /* JADX INFO: renamed from: s */
    public float f129100s = -1.0f;

    /* JADX INFO: renamed from: w */
    public float f129104w = -1.0f;

    public C18018s(String str, String str2) {
        this.f129083b = str;
        this.f129082a = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C18018s m117794a(String str, String str2) {
        return new C18018s(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static C18018s m117795b(String str) {
        return m117794a(str, null);
    }

    /* JADX INFO: renamed from: A */
    public int m117796A() {
        return this.f129095n;
    }

    /* JADX INFO: renamed from: B */
    public int m117797B() {
        return this.f129093l;
    }

    /* JADX INFO: renamed from: C */
    public int m117798C() {
        return this.f129097p;
    }

    /* JADX INFO: renamed from: D */
    public ArrayList m117799D() {
        return this.f129084c;
    }

    /* JADX INFO: renamed from: E */
    public boolean m117800E() {
        return this.f129101t;
    }

    /* JADX INFO: renamed from: F */
    public boolean m117801F() {
        return this.f129102u;
    }

    /* JADX INFO: renamed from: G */
    public Boolean m117802G() {
        return this.f129079I;
    }

    /* JADX INFO: renamed from: H */
    public boolean m117803H() {
        return this.f129103v;
    }

    /* JADX INFO: renamed from: a */
    public C17732c m117804a() {
        return this.f129081K;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList m117805a(String str) {
        ArrayList arrayList = new ArrayList();
        for (C17743ca c17743ca : this.f129085d) {
            if (str.equals(c17743ca.m116621a())) {
                arrayList.add(c17743ca);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m117806a(float f3) {
        this.f129104w = f3;
    }

    /* JADX INFO: renamed from: a */
    public void m117807a(int i3) {
        this.f129098q = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m117808a(C17732c c17732c) {
        this.f129081K = c17732c;
    }

    /* JADX INFO: renamed from: a */
    public void m117809a(C17743ca c17743ca) {
        this.f129085d.add(c17743ca);
    }

    /* JADX INFO: renamed from: a */
    public void m117810a(C17976p7 c17976p7) {
        this.f129080J = c17976p7;
    }

    /* JADX INFO: renamed from: a */
    public void m117811a(C18018s c18018s) {
        this.f129084c.add(c18018s);
    }

    /* JADX INFO: renamed from: a */
    public void m117812a(Boolean bool) {
        this.f129076F = bool;
    }

    /* JADX INFO: renamed from: a */
    public void m117813a(ArrayList arrayList) {
        ArrayList arrayList2 = this.f129087f;
        if (arrayList2 == null) {
            this.f129087f = arrayList;
        } else if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117814a(boolean z2) {
        this.f129101t = z2;
    }

    /* JADX INFO: renamed from: b */
    public String m117815b() {
        return this.f129092k;
    }

    /* JADX INFO: renamed from: b */
    public void m117816b(float f3) {
        this.f129099r = f3;
    }

    /* JADX INFO: renamed from: b */
    public void m117817b(int i3) {
        this.f129096o = i3;
    }

    /* JADX INFO: renamed from: b */
    public void m117818b(C18018s c18018s) {
        this.f129089h = c18018s;
        if (c18018s != null) {
            c18018s.m117830d(this.f129095n);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117819b(Boolean bool) {
        this.f129105x = bool;
    }

    /* JADX INFO: renamed from: b */
    public void m117820b(ArrayList arrayList) {
        this.f129088g = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m117821b(boolean z2) {
        this.f129102u = z2;
    }

    /* JADX INFO: renamed from: c */
    public Boolean m117822c() {
        return this.f129076F;
    }

    /* JADX INFO: renamed from: c */
    public void m117823c(float f3) {
        this.f129100s = f3;
    }

    /* JADX INFO: renamed from: c */
    public void m117824c(int i3) {
        this.f129094m = i3;
    }

    /* JADX INFO: renamed from: c */
    public void m117825c(Boolean bool) {
        this.f129106y = bool;
    }

    /* JADX INFO: renamed from: c */
    public void m117826c(String str) {
        this.f129092k = str;
    }

    /* JADX INFO: renamed from: c */
    public void m117827c(ArrayList arrayList) {
        this.f129087f = arrayList;
    }

    /* JADX INFO: renamed from: c */
    public void m117828c(boolean z2) {
        this.f129103v = z2;
    }

    /* JADX INFO: renamed from: d */
    public Boolean m117829d() {
        return this.f129105x;
    }

    /* JADX INFO: renamed from: d */
    public void m117830d(int i3) {
        this.f129095n = i3;
        C18018s c18018s = this.f129089h;
        if (c18018s != null) {
            c18018s.m117830d(i3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m117831d(Boolean bool) {
        this.f129075E = bool;
    }

    /* JADX INFO: renamed from: d */
    public void m117832d(String str) {
        this.f129091j = str;
    }

    /* JADX INFO: renamed from: e */
    public float m117833e() {
        return this.f129104w;
    }

    /* JADX INFO: renamed from: e */
    public void m117834e(int i3) {
        this.f129093l = i3;
    }

    /* JADX INFO: renamed from: e */
    public void m117835e(Boolean bool) {
        this.f129107z = bool;
    }

    /* JADX INFO: renamed from: e */
    public void m117836e(String str) {
        this.f129090i = str;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m117837f() {
        return this.f129106y;
    }

    /* JADX INFO: renamed from: f */
    public void m117838f(int i3) {
        this.f129097p = i3;
    }

    /* JADX INFO: renamed from: f */
    public void m117839f(Boolean bool) {
        this.f129071A = bool;
    }

    /* JADX INFO: renamed from: g */
    public Boolean m117840g() {
        return this.f129075E;
    }

    /* JADX INFO: renamed from: g */
    public void m117841g(Boolean bool) {
        this.f129072B = bool;
    }

    /* JADX INFO: renamed from: h */
    public Boolean m117842h() {
        return this.f129107z;
    }

    /* JADX INFO: renamed from: h */
    public void m117843h(Boolean bool) {
        this.f129077G = bool;
    }

    /* JADX INFO: renamed from: i */
    public Boolean m117844i() {
        return this.f129071A;
    }

    /* JADX INFO: renamed from: i */
    public void m117845i(Boolean bool) {
        this.f129078H = bool;
    }

    /* JADX INFO: renamed from: j */
    public Boolean m117846j() {
        return this.f129072B;
    }

    /* JADX INFO: renamed from: j */
    public void m117847j(Boolean bool) {
        this.f129073C = bool;
    }

    /* JADX INFO: renamed from: k */
    public Boolean m117848k() {
        return this.f129077G;
    }

    /* JADX INFO: renamed from: k */
    public void m117849k(Boolean bool) {
        this.f129079I = bool;
    }

    /* JADX INFO: renamed from: l */
    public Boolean m117850l() {
        return this.f129078H;
    }

    /* JADX INFO: renamed from: l */
    public void m117851l(Boolean bool) {
        this.f129074D = bool;
    }

    /* JADX INFO: renamed from: m */
    public C17762da m117852m() {
        return this.f129086e;
    }

    /* JADX INFO: renamed from: n */
    public int m117853n() {
        return this.f129098q;
    }

    /* JADX INFO: renamed from: o */
    public ArrayList m117854o() {
        return this.f129088g;
    }

    /* JADX INFO: renamed from: p */
    public String m117855p() {
        return this.f129091j;
    }

    /* JADX INFO: renamed from: q */
    public Boolean m117856q() {
        return this.f129073C;
    }

    /* JADX INFO: renamed from: r */
    public int m117857r() {
        return this.f129096o;
    }

    /* JADX INFO: renamed from: s */
    public int m117858s() {
        return this.f129094m;
    }

    /* JADX INFO: renamed from: t */
    public ArrayList m117859t() {
        if (this.f129087f != null) {
            return new ArrayList(this.f129087f);
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public String m117860u() {
        return this.f129090i;
    }

    /* JADX INFO: renamed from: v */
    public C17976p7 m117861v() {
        return this.f129080J;
    }

    /* JADX INFO: renamed from: w */
    public C18018s m117862w() {
        return this.f129089h;
    }

    /* JADX INFO: renamed from: x */
    public Boolean m117863x() {
        return this.f129074D;
    }

    /* JADX INFO: renamed from: y */
    public float m117864y() {
        return this.f129099r;
    }

    /* JADX INFO: renamed from: z */
    public float m117865z() {
        return this.f129100s;
    }
}
