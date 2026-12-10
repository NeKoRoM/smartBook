package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class xg2 implements lg2, bg2.InterfaceC21340a {

    /* JADX INFO: renamed from: f */
    private static xg2 f160948f;

    /* JADX INFO: renamed from: a */
    private float f160949a = 0.0f;

    /* JADX INFO: renamed from: b */
    private final ug2 f160950b;

    /* JADX INFO: renamed from: c */
    private final ag2 f160951c;

    /* JADX INFO: renamed from: d */
    private pg2 f160952d;

    /* JADX INFO: renamed from: e */
    private rf2 f160953e;

    public xg2(ug2 ug2Var, ag2 ag2Var) {
        this.f160950b = ug2Var;
        this.f160951c = ag2Var;
    }

    /* JADX INFO: renamed from: a */
    public static xg2 m142771a() {
        if (f160948f == null) {
            f160948f = new xg2(new ug2(), new ag2());
        }
        return f160948f;
    }

    /* JADX INFO: renamed from: a */
    public final void m142772a(float f3) {
        this.f160949a = f3;
        if (this.f160953e == null) {
            this.f160953e = rf2.m140302a();
        }
        Iterator<qf2> it = this.f160953e.m140306c().iterator();
        while (it.hasNext()) {
            it.next().m140058j().m135251a(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142773a(Context context) {
        this.f160951c.getClass();
        yf2 yf2Var = new yf2();
        ug2 ug2Var = this.f160950b;
        Handler handler = new Handler();
        ug2Var.getClass();
        this.f160952d = new pg2(handler, context, yf2Var, this);
    }

    /* JADX INFO: renamed from: b */
    public final void m142774b() {
        bg2.m134421a().m134423a(this);
        bg2.m134421a().m134424b();
        xz1.m142931g().getClass();
        xz1.m142925a();
        this.f160952d.m139800a();
    }

    /* JADX INFO: renamed from: c */
    public final void m142775c() {
        xz1.m142931g().m142933b();
        bg2.m134421a().m134425c();
        this.f160952d.m139801b();
    }

    /* JADX INFO: renamed from: d */
    public final float m142776d() {
        return this.f160949a;
    }
}
