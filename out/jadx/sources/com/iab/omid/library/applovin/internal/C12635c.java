package com.iab.omid.library.applovin.internal;

import com.iab.omid.library.applovin.adsession.C12625a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.c */
/* JADX INFO: loaded from: classes7.dex */
public class C12635c {

    /* JADX INFO: renamed from: c */
    private static C12635c f94569c = new C12635c();

    /* JADX INFO: renamed from: a */
    private final ArrayList<C12625a> f94570a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<C12625a> f94571b = new ArrayList<>();

    private C12635c() {
    }

    /* JADX INFO: renamed from: c */
    public static C12635c m89249c() {
        return f94569c;
    }

    /* JADX INFO: renamed from: a */
    public Collection<C12625a> m89250a() {
        return Collections.unmodifiableCollection(this.f94571b);
    }

    /* JADX INFO: renamed from: a */
    public void m89251a(C12625a c12625a) {
        this.f94570a.add(c12625a);
    }

    /* JADX INFO: renamed from: b */
    public Collection<C12625a> m89252b() {
        return Collections.unmodifiableCollection(this.f94570a);
    }

    /* JADX INFO: renamed from: b */
    public void m89253b(C12625a c12625a) {
        boolean zM89255d = m89255d();
        this.f94570a.remove(c12625a);
        this.f94571b.remove(c12625a);
        if (!zM89255d || m89255d()) {
            return;
        }
        C12641i.m89296c().m89300e();
    }

    /* JADX INFO: renamed from: c */
    public void m89254c(C12625a c12625a) {
        boolean zM89255d = m89255d();
        this.f94571b.add(c12625a);
        if (zM89255d) {
            return;
        }
        C12641i.m89296c().m89299d();
    }

    /* JADX INFO: renamed from: d */
    public boolean m89255d() {
        return this.f94571b.size() > 0;
    }
}
