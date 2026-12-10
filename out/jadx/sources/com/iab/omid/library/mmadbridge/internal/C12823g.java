package com.iab.omid.library.mmadbridge.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.g */
/* JADX INFO: loaded from: classes8.dex */
public class C12823g {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C12823g f95074b = new C12823g();

    /* JADX INFO: renamed from: a */
    private Context f95075a;

    private C12823g() {
    }

    /* JADX INFO: renamed from: b */
    public static C12823g m90195b() {
        return f95074b;
    }

    /* JADX INFO: renamed from: a */
    public Context m90196a() {
        return this.f95075a;
    }

    /* JADX INFO: renamed from: a */
    public void m90197a(Context context) {
        this.f95075a = context != null ? context.getApplicationContext() : null;
    }
}
