package com.iab.omid.library.mmadbridge.internal;

import com.iab.omid.library.mmadbridge.adsession.C12809a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.c */
/* JADX INFO: loaded from: classes6.dex */
public class C12819c {

    /* JADX INFO: renamed from: c */
    private static C12819c f95062c = new C12819c();

    /* JADX INFO: renamed from: a */
    private final ArrayList<C12809a> f95063a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<C12809a> f95064b = new ArrayList<>();

    private C12819c() {
    }

    /* JADX INFO: renamed from: c */
    public static C12819c m90169c() {
        return f95062c;
    }

    /* JADX INFO: renamed from: a */
    public Collection<C12809a> m90170a() {
        return Collections.unmodifiableCollection(this.f95064b);
    }

    /* JADX INFO: renamed from: a */
    public void m90171a(C12809a c12809a) {
        this.f95063a.add(c12809a);
    }

    /* JADX INFO: renamed from: b */
    public Collection<C12809a> m90172b() {
        return Collections.unmodifiableCollection(this.f95063a);
    }

    /* JADX INFO: renamed from: b */
    public void m90173b(C12809a c12809a) {
        boolean zM90175d = m90175d();
        this.f95063a.remove(c12809a);
        this.f95064b.remove(c12809a);
        if (!zM90175d || m90175d()) {
            return;
        }
        C12825i.m90217c().m90221e();
    }

    /* JADX INFO: renamed from: c */
    public void m90174c(C12809a c12809a) {
        boolean zM90175d = m90175d();
        this.f95064b.add(c12809a);
        if (zM90175d) {
            return;
        }
        C12825i.m90217c().m90220d();
    }

    /* JADX INFO: renamed from: d */
    public boolean m90175d() {
        return this.f95064b.size() > 0;
    }
}
