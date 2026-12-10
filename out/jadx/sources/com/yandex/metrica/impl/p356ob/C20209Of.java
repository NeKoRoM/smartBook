package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Of */
/* JADX INFO: loaded from: classes6.dex */
public final class C20209Of extends AbstractC20603e {

    /* JADX INFO: renamed from: h */
    private static volatile C20209Of[] f145822h;

    /* JADX INFO: renamed from: b */
    public String f145823b;

    /* JADX INFO: renamed from: c */
    public String f145824c;

    /* JADX INFO: renamed from: d */
    public int f145825d;

    /* JADX INFO: renamed from: e */
    public String f145826e;

    /* JADX INFO: renamed from: f */
    public boolean f145827f;

    /* JADX INFO: renamed from: g */
    public int f145828g;

    public C20209Of() {
        m130876b();
    }

    /* JADX INFO: renamed from: c */
    public static C20209Of[] m130875c() {
        if (f145822h == null) {
            synchronized (C20548c.f147122a) {
                try {
                    if (f145822h == null) {
                        f145822h = new C20209Of[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f145822h;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131807a = !this.f145823b.equals("") ? C20520b.m131807a(1, this.f145823b) : 0;
        if (!this.f145824c.equals("")) {
            iM131807a += C20520b.m131807a(2, this.f145824c);
        }
        int i3 = this.f145825d;
        if (i3 != -1) {
            iM131807a += C20520b.m131815b(3, i3);
        }
        if (!this.f145826e.equals("")) {
            iM131807a += C20520b.m131807a(4, this.f145826e);
        }
        boolean z2 = this.f145827f;
        if (z2) {
            iM131807a += C20520b.m131808a(5, z2);
        }
        int i4 = this.f145828g;
        return i4 != -1 ? iM131807a + C20520b.m131815b(6, i4) : iM131807a;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            if (iM131768l == 0) {
                break;
            }
            if (iM131768l == 10) {
                this.f145823b = c20492a.m131767k();
            } else if (iM131768l == 18) {
                this.f145824c = c20492a.m131767k();
            } else if (iM131768l == 24) {
                this.f145825d = c20492a.m131766j();
            } else if (iM131768l == 34) {
                this.f145826e = c20492a.m131767k();
            } else if (iM131768l == 40) {
                this.f145827f = c20492a.m131755c();
            } else if (iM131768l == 48) {
                this.f145828g = c20492a.m131766j();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        if (!this.f145823b.equals("")) {
            c20520b.m131824b(1, this.f145823b);
        }
        if (!this.f145824c.equals("")) {
            c20520b.m131824b(2, this.f145824c);
        }
        int i3 = this.f145825d;
        if (i3 != -1) {
            c20520b.m131833e(3, i3);
        }
        if (!this.f145826e.equals("")) {
            c20520b.m131824b(4, this.f145826e);
        }
        boolean z2 = this.f145827f;
        if (z2) {
            c20520b.m131825b(5, z2);
        }
        int i4 = this.f145828g;
        if (i4 != -1) {
            c20520b.m131833e(6, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20209Of m130876b() {
        this.f145823b = "";
        this.f145824c = "";
        this.f145825d = -1;
        this.f145826e = "";
        this.f145827f = false;
        this.f145828g = -1;
        this.f147241a = -1;
        return this;
    }
}
