package com.iab.omid.library.unity3d.internal;

import com.iab.omid.library.unity3d.adsession.C12858a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.c */
/* JADX INFO: loaded from: classes8.dex */
public class C12868c {

    /* JADX INFO: renamed from: c */
    private static C12868c f95198c = new C12868c();

    /* JADX INFO: renamed from: a */
    private final ArrayList<C12858a> f95199a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<C12858a> f95200b = new ArrayList<>();

    private C12868c() {
    }

    /* JADX INFO: renamed from: c */
    public static C12868c m90425c() {
        return f95198c;
    }

    /* JADX INFO: renamed from: a */
    public Collection<C12858a> m90426a() {
        return Collections.unmodifiableCollection(this.f95200b);
    }

    /* JADX INFO: renamed from: a */
    public void m90427a(C12858a c12858a) {
        this.f95199a.add(c12858a);
    }

    /* JADX INFO: renamed from: b */
    public Collection<C12858a> m90428b() {
        return Collections.unmodifiableCollection(this.f95199a);
    }

    /* JADX INFO: renamed from: b */
    public void m90429b(C12858a c12858a) {
        boolean zM90431d = m90431d();
        this.f95199a.remove(c12858a);
        this.f95200b.remove(c12858a);
        if (!zM90431d || m90431d()) {
            return;
        }
        C12873h.m90465c().m90469e();
    }

    /* JADX INFO: renamed from: c */
    public void m90430c(C12858a c12858a) {
        boolean zM90431d = m90431d();
        this.f95200b.add(c12858a);
        if (zM90431d) {
            return;
        }
        C12873h.m90465c().m90468d();
    }

    /* JADX INFO: renamed from: d */
    public boolean m90431d() {
        return this.f95200b.size() > 0;
    }
}
