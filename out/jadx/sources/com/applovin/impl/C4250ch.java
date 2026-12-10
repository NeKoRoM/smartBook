package com.applovin.impl;

import java.io.IOException;

/* JADX INFO: renamed from: com.applovin.impl.ch */
/* JADX INFO: loaded from: classes4.dex */
public class C4250ch extends IOException {

    /* JADX INFO: renamed from: a */
    public final boolean f53619a;

    /* JADX INFO: renamed from: b */
    public final int f53620b;

    protected C4250ch(String str, Throwable th, boolean z2, int i3) {
        super(str, th);
        this.f53619a = z2;
        this.f53620b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C4250ch m46848a(String str) {
        return new C4250ch(str, null, false, 1);
    }

    /* JADX INFO: renamed from: a */
    public static C4250ch m46849a(String str, Throwable th) {
        return new C4250ch(str, th, true, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C4250ch m46850b(String str, Throwable th) {
        return new C4250ch(str, th, true, 0);
    }
}
