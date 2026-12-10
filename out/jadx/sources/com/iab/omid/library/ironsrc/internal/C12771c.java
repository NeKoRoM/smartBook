package com.iab.omid.library.ironsrc.internal;

import com.iab.omid.library.ironsrc.adsession.C12761a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.c */
/* JADX INFO: loaded from: classes8.dex */
public class C12771c {

    /* JADX INFO: renamed from: c */
    private static C12771c f94938c = new C12771c();

    /* JADX INFO: renamed from: a */
    private final ArrayList<C12761a> f94939a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<C12761a> f94940b = new ArrayList<>();

    private C12771c() {
    }

    /* JADX INFO: renamed from: c */
    public static C12771c m89937c() {
        return f94938c;
    }

    /* JADX INFO: renamed from: a */
    public Collection<C12761a> m89938a() {
        return Collections.unmodifiableCollection(this.f94940b);
    }

    /* JADX INFO: renamed from: a */
    public void m89939a(C12761a c12761a) {
        this.f94939a.add(c12761a);
    }

    /* JADX INFO: renamed from: b */
    public Collection<C12761a> m89940b() {
        return Collections.unmodifiableCollection(this.f94939a);
    }

    /* JADX INFO: renamed from: b */
    public void m89941b(C12761a c12761a) {
        boolean zM89943d = m89943d();
        this.f94939a.remove(c12761a);
        this.f94940b.remove(c12761a);
        if (!zM89943d || m89943d()) {
            return;
        }
        C12776h.m89978c().m89982e();
    }

    /* JADX INFO: renamed from: c */
    public void m89942c(C12761a c12761a) {
        boolean zM89943d = m89943d();
        this.f94940b.add(c12761a);
        if (zM89943d) {
            return;
        }
        C12776h.m89978c().m89981d();
    }

    /* JADX INFO: renamed from: d */
    public boolean m89943d() {
        return this.f94940b.size() > 0;
    }
}
