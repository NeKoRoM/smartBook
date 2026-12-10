package com.apm.insight.p022b;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.apm.insight.b.g */
/* JADX INFO: loaded from: classes13.dex */
public class C3909g {

    /* JADX INFO: renamed from: a */
    private static volatile C3909g f51933a;

    /* JADX INFO: renamed from: c */
    private static C3910h f51934c;

    /* JADX INFO: renamed from: b */
    private final C3904b f51935b;

    private C3909g(@NonNull Context context) {
        this.f51935b = new C3904b(context);
        C3910h c3910h = new C3910h(0);
        f51934c = c3910h;
        c3910h.m44502b();
    }

    /* JADX INFO: renamed from: a */
    public static C3909g m44477a(Context context) {
        if (f51933a == null) {
            synchronized (C3909g.class) {
                try {
                    if (f51933a == null) {
                        f51933a = new C3909g(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f51933a;
    }

    /* JADX INFO: renamed from: b */
    public static C3910h m44478b() {
        return f51934c;
    }

    /* JADX INFO: renamed from: a */
    public C3904b m44479a() {
        return this.f51935b;
    }

    /* JADX INFO: renamed from: c */
    public void m44480c() {
        this.f51935b.m44449a();
    }

    /* JADX INFO: renamed from: d */
    public void m44481d() {
        this.f51935b.m44451b();
    }
}
