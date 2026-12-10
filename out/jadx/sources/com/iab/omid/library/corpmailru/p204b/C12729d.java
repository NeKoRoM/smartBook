package com.iab.omid.library.corpmailru.p204b;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b.d */
/* JADX INFO: loaded from: classes.dex */
public class C12729d {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static C12729d f94821a = new C12729d();

    /* JADX INFO: renamed from: b */
    private Context f94822b;

    private C12729d() {
    }

    /* JADX INFO: renamed from: a */
    public static C12729d m89730a() {
        return f94821a;
    }

    /* JADX INFO: renamed from: a */
    public void m89731a(Context context) {
        this.f94822b = context != null ? context.getApplicationContext() : null;
    }

    /* JADX INFO: renamed from: b */
    public Context m89732b() {
        return this.f94822b;
    }
}
