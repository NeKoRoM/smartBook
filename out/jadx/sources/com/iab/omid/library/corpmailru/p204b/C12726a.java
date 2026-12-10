package com.iab.omid.library.corpmailru.p204b;

import com.iab.omid.library.corpmailru.adsession.C12724a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b.a */
/* JADX INFO: loaded from: classes12.dex */
public class C12726a {

    /* JADX INFO: renamed from: a */
    private static C12726a f94810a = new C12726a();

    /* JADX INFO: renamed from: b */
    private final ArrayList<C12724a> f94811b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private final ArrayList<C12724a> f94812c = new ArrayList<>();

    private C12726a() {
    }

    /* JADX INFO: renamed from: a */
    public static C12726a m89710a() {
        return f94810a;
    }

    /* JADX INFO: renamed from: a */
    public void m89711a(C12724a c12724a) {
        this.f94811b.add(c12724a);
    }

    /* JADX INFO: renamed from: b */
    public Collection<C12724a> m89712b() {
        return Collections.unmodifiableCollection(this.f94811b);
    }

    /* JADX INFO: renamed from: b */
    public void m89713b(C12724a c12724a) {
        boolean zM89716d = m89716d();
        this.f94812c.add(c12724a);
        if (zM89716d) {
            return;
        }
        C12731f.m89750a().m89753b();
    }

    /* JADX INFO: renamed from: c */
    public Collection<C12724a> m89714c() {
        return Collections.unmodifiableCollection(this.f94812c);
    }

    /* JADX INFO: renamed from: c */
    public void m89715c(C12724a c12724a) {
        boolean zM89716d = m89716d();
        this.f94811b.remove(c12724a);
        this.f94812c.remove(c12724a);
        if (!zM89716d || m89716d()) {
            return;
        }
        C12731f.m89750a().m89754c();
    }

    /* JADX INFO: renamed from: d */
    public boolean m89716d() {
        return this.f94812c.size() > 0;
    }
}
