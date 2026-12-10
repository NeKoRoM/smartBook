package com.iab.omid.library.applovin.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.g */
/* JADX INFO: loaded from: classes.dex */
public class C12639g {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C12639g f94581b = new C12639g();

    /* JADX INFO: renamed from: a */
    private Context f94582a;

    private C12639g() {
    }

    /* JADX INFO: renamed from: b */
    public static C12639g m89275b() {
        return f94581b;
    }

    /* JADX INFO: renamed from: a */
    public Context m89276a() {
        return this.f94582a;
    }

    /* JADX INFO: renamed from: a */
    public void m89277a(Context context) {
        this.f94582a = context != null ? context.getApplicationContext() : null;
    }
}
