package com.iab.omid.library.ironsrc.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.f */
/* JADX INFO: loaded from: classes6.dex */
public class C12774f {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C12774f f94948b = new C12774f();

    /* JADX INFO: renamed from: a */
    private Context f94949a;

    private C12774f() {
    }

    /* JADX INFO: renamed from: b */
    public static C12774f m89956b() {
        return f94948b;
    }

    /* JADX INFO: renamed from: a */
    public Context m89957a() {
        return this.f94949a;
    }

    /* JADX INFO: renamed from: a */
    public void m89958a(Context context) {
        this.f94949a = context != null ? context.getApplicationContext() : null;
    }
}
