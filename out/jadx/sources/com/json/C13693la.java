package com.json;

import android.content.Context;

/* JADX INFO: renamed from: com.ironsource.la */
/* JADX INFO: loaded from: classes6.dex */
public class C13693la {

    /* JADX INFO: renamed from: h */
    private static C13693la f101085h;

    /* JADX INFO: renamed from: a */
    private String f101086a;

    /* JADX INFO: renamed from: b */
    private String f101087b;

    /* JADX INFO: renamed from: c */
    private String f101088c;

    /* JADX INFO: renamed from: d */
    private String f101089d;

    /* JADX INFO: renamed from: e */
    private int f101090e;

    /* JADX INFO: renamed from: f */
    private String f101091f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC13358ce f101092g;

    private C13693la(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        this.f101092g = interfaceC13358ceMo94422f;
        this.f101086a = interfaceC13358ceMo94422f.mo93928g();
        this.f101087b = interfaceC13358ceMo94422f.mo93925e();
        this.f101088c = interfaceC13358ceMo94422f.mo93939l();
        this.f101089d = interfaceC13358ceMo94422f.mo93944o();
        this.f101090e = interfaceC13358ceMo94422f.mo93936k();
        this.f101091f = interfaceC13358ceMo94422f.mo93935j(context);
    }

    /* JADX INFO: renamed from: b */
    public static C13693la m95850b(Context context) {
        if (f101085h == null) {
            f101085h = new C13693la(context);
        }
        return f101085h;
    }

    /* JADX INFO: renamed from: g */
    public static void m95851g() {
        f101085h = null;
    }

    /* JADX INFO: renamed from: a */
    public float m95852a(Context context) {
        return this.f101092g.mo93940m(context);
    }

    /* JADX INFO: renamed from: a */
    public int m95853a() {
        return this.f101090e;
    }

    /* JADX INFO: renamed from: b */
    public String m95854b() {
        return this.f101091f;
    }

    /* JADX INFO: renamed from: c */
    public String m95855c() {
        return this.f101087b;
    }

    /* JADX INFO: renamed from: d */
    public String m95856d() {
        return this.f101086a;
    }

    /* JADX INFO: renamed from: e */
    public String m95857e() {
        return this.f101088c;
    }

    /* JADX INFO: renamed from: f */
    public String m95858f() {
        return this.f101089d;
    }
}
