package com.json;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.h5 */
/* JADX INFO: loaded from: classes8.dex */
public class C13541h5 {

    /* JADX INFO: renamed from: a */
    private boolean f100460a;

    /* JADX INFO: renamed from: b */
    private String f100461b;

    /* JADX INFO: renamed from: c */
    private String f100462c;

    /* JADX INFO: renamed from: d */
    private String f100463d;

    /* JADX INFO: renamed from: e */
    private int f100464e;

    /* JADX INFO: renamed from: f */
    private int f100465f;

    /* JADX INFO: renamed from: g */
    private int f100466g;

    /* JADX INFO: renamed from: h */
    private long f100467h;

    /* JADX INFO: renamed from: i */
    private long f100468i;

    /* JADX INFO: renamed from: j */
    private long f100469j;

    /* JADX INFO: renamed from: k */
    private long f100470k;

    /* JADX INFO: renamed from: l */
    private long f100471l;

    /* JADX INFO: renamed from: m */
    private boolean f100472m;

    /* JADX INFO: renamed from: n */
    private ArrayList<String> f100473n;

    /* JADX INFO: renamed from: o */
    private boolean f100474o;

    /* JADX INFO: renamed from: p */
    private boolean f100475p;

    /* JADX INFO: renamed from: q */
    private int f100476q;

    /* JADX INFO: renamed from: r */
    private boolean f100477r;

    public C13541h5() {
        this.f100461b = "";
        this.f100462c = "";
        this.f100463d = "";
        this.f100468i = 0L;
        this.f100469j = 0L;
        this.f100470k = 0L;
        this.f100471l = 0L;
        this.f100472m = true;
        this.f100473n = new ArrayList<>();
        this.f100466g = 0;
        this.f100474o = false;
        this.f100475p = false;
        this.f100476q = 1;
    }

    C13541h5(String str, String str2, String str3, int i3, int i4, long j3, long j4, long j5, long j6, long j7, boolean z2, int i5, boolean z3, boolean z4, boolean z5, int i6, boolean z6) {
        this.f100461b = str;
        this.f100462c = str2;
        this.f100463d = str3;
        this.f100464e = i3;
        this.f100465f = i4;
        this.f100467h = j3;
        this.f100460a = z5;
        this.f100468i = j4;
        this.f100469j = j5;
        this.f100470k = j6;
        this.f100471l = j7;
        this.f100472m = z2;
        this.f100466g = i5;
        this.f100473n = new ArrayList<>();
        this.f100474o = z3;
        this.f100475p = z4;
        this.f100476q = i6;
        this.f100477r = z6;
    }

    /* JADX INFO: renamed from: a */
    public String m94978a() {
        return this.f100461b;
    }

    /* JADX INFO: renamed from: a */
    public String m94979a(boolean z2) {
        return z2 ? this.f100463d : this.f100462c;
    }

    /* JADX INFO: renamed from: a */
    public void m94980a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f100473n.add(str);
    }

    /* JADX INFO: renamed from: b */
    public long m94981b() {
        return this.f100469j;
    }

    /* JADX INFO: renamed from: c */
    public int m94982c() {
        return this.f100465f;
    }

    /* JADX INFO: renamed from: d */
    public int m94983d() {
        return this.f100476q;
    }

    /* JADX INFO: renamed from: e */
    public boolean m94984e() {
        return this.f100472m;
    }

    /* JADX INFO: renamed from: f */
    public ArrayList<String> m94985f() {
        return this.f100473n;
    }

    /* JADX INFO: renamed from: g */
    public int m94986g() {
        return this.f100464e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m94987h() {
        return this.f100460a;
    }

    /* JADX INFO: renamed from: i */
    public int m94988i() {
        return this.f100466g;
    }

    /* JADX INFO: renamed from: j */
    public long m94989j() {
        return this.f100470k;
    }

    /* JADX INFO: renamed from: k */
    public long m94990k() {
        return this.f100468i;
    }

    /* JADX INFO: renamed from: l */
    public long m94991l() {
        return this.f100471l;
    }

    /* JADX INFO: renamed from: m */
    public long m94992m() {
        return this.f100467h;
    }

    /* JADX INFO: renamed from: n */
    public boolean m94993n() {
        return this.f100474o;
    }

    /* JADX INFO: renamed from: o */
    public boolean m94994o() {
        return this.f100475p;
    }

    /* JADX INFO: renamed from: p */
    public boolean m94995p() {
        return this.f100477r;
    }
}
