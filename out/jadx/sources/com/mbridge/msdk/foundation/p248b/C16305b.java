package com.mbridge.msdk.foundation.p248b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16528z;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.b.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C16305b {

    /* JADX INFO: renamed from: a */
    private CopyOnWriteArrayList<CampaignEx> f122669a;

    /* JADX INFO: renamed from: b */
    private double f122670b;

    /* JADX INFO: renamed from: c */
    private String f122671c;

    /* JADX INFO: renamed from: d */
    private String f122672d;

    /* JADX INFO: renamed from: e */
    private int f122673e;

    /* JADX INFO: renamed from: f */
    private long f122674f;

    /* JADX INFO: renamed from: g */
    private int f122675g;

    /* JADX INFO: renamed from: h */
    private long f122676h;

    /* JADX INFO: renamed from: i */
    private String f122677i;

    /* JADX INFO: renamed from: j */
    private long f122678j;

    /* JADX INFO: renamed from: a */
    public final long m111907a() {
        return this.f122678j;
    }

    /* JADX INFO: renamed from: a */
    public final void m111908a(int i3) {
        this.f122673e = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111909a(long j3) {
        this.f122678j = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111910a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM113184a = C16528z.m113184a(str);
        if (TextUtils.isEmpty(strM113184a)) {
            return;
        }
        try {
            double d3 = Double.parseDouble(strM113184a);
            if (d3 <= 0.0d) {
                return;
            }
            this.f122670b = d3;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111911a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f122669a = copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<CampaignEx> m111912b() {
        return this.f122669a;
    }

    /* JADX INFO: renamed from: b */
    public final void m111913b(int i3) {
        this.f122675g = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111914b(long j3) {
        this.f122676h = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111915b(String str) {
        this.f122671c = str;
    }

    /* JADX INFO: renamed from: c */
    public final double m111916c() {
        return this.f122670b;
    }

    /* JADX INFO: renamed from: c */
    public final void m111917c(long j3) {
        this.f122674f = j3;
    }

    /* JADX INFO: renamed from: c */
    public final void m111918c(String str) {
        this.f122672d = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m111919d() {
        return this.f122671c;
    }

    /* JADX INFO: renamed from: d */
    public final void m111920d(String str) {
        this.f122677i = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m111921e() {
        return this.f122672d;
    }

    /* JADX INFO: renamed from: f */
    public final int m111922f() {
        return this.f122673e;
    }

    /* JADX INFO: renamed from: g */
    public final int m111923g() {
        return this.f122675g;
    }

    /* JADX INFO: renamed from: h */
    public final long m111924h() {
        return this.f122676h;
    }
}
