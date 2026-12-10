package com.iab.omid.library.bytedance2.internal;

import com.iab.omid.library.bytedance2.adsession.C12673a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.c */
/* JADX INFO: loaded from: classes6.dex */
public class C12683c {

    /* JADX INFO: renamed from: c */
    private static C12683c f94699c = new C12683c();

    /* JADX INFO: renamed from: a */
    private final ArrayList<C12673a> f94700a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<C12673a> f94701b = new ArrayList<>();

    private C12683c() {
    }

    /* JADX INFO: renamed from: c */
    public static C12683c m89493c() {
        return f94699c;
    }

    /* JADX INFO: renamed from: a */
    public Collection<C12673a> m89494a() {
        return Collections.unmodifiableCollection(this.f94701b);
    }

    /* JADX INFO: renamed from: a */
    public void m89495a(C12673a c12673a) {
        this.f94700a.add(c12673a);
    }

    /* JADX INFO: renamed from: b */
    public Collection<C12673a> m89496b() {
        return Collections.unmodifiableCollection(this.f94700a);
    }

    /* JADX INFO: renamed from: b */
    public void m89497b(C12673a c12673a) {
        boolean zM89499d = m89499d();
        this.f94700a.remove(c12673a);
        this.f94701b.remove(c12673a);
        if (!zM89499d || m89499d()) {
            return;
        }
        C12688h.m89534c().m89538e();
    }

    /* JADX INFO: renamed from: c */
    public void m89498c(C12673a c12673a) {
        boolean zM89499d = m89499d();
        this.f94701b.add(c12673a);
        if (zM89499d) {
            return;
        }
        C12688h.m89534c().m89537d();
    }

    /* JADX INFO: renamed from: d */
    public boolean m89499d() {
        return this.f94701b.size() > 0;
    }
}
