package com.iab.omid.library.bytedance2.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.f */
/* JADX INFO: loaded from: classes14.dex */
public class C12686f {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static C12686f f94709b = new C12686f();

    /* JADX INFO: renamed from: a */
    private Context f94710a;

    private C12686f() {
    }

    /* JADX INFO: renamed from: b */
    public static C12686f m89512b() {
        return f94709b;
    }

    /* JADX INFO: renamed from: a */
    public Context m89513a() {
        return this.f94710a;
    }

    /* JADX INFO: renamed from: a */
    public void m89514a(Context context) {
        this.f94710a = context != null ? context.getApplicationContext() : null;
    }
}
