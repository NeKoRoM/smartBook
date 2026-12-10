package com.iab.omid.library.unity3d.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.f */
/* JADX INFO: loaded from: classes14.dex */
public class C12871f {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C12871f f95208b = new C12871f();

    /* JADX INFO: renamed from: a */
    private Context f95209a;

    private C12871f() {
    }

    /* JADX INFO: renamed from: b */
    public static C12871f m90444b() {
        return f95208b;
    }

    /* JADX INFO: renamed from: a */
    public Context m90445a() {
        return this.f95209a;
    }

    /* JADX INFO: renamed from: a */
    public void m90446a(Context context) {
        this.f95209a = context != null ? context.getApplicationContext() : null;
    }
}
