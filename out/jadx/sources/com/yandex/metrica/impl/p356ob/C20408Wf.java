package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wf */
/* JADX INFO: loaded from: classes13.dex */
public final class C20408Wf extends AbstractC20603e {

    /* JADX INFO: renamed from: g */
    private static volatile C20408Wf[] f146650g;

    /* JADX INFO: renamed from: b */
    public String f146651b;

    /* JADX INFO: renamed from: c */
    public int f146652c;

    /* JADX INFO: renamed from: d */
    public String f146653d;

    /* JADX INFO: renamed from: e */
    public boolean f146654e;

    /* JADX INFO: renamed from: f */
    public long f146655f;

    public C20408Wf() {
        m131565b();
    }

    /* JADX INFO: renamed from: c */
    public static C20408Wf[] m131564c() {
        if (f146650g == null) {
            synchronized (C20548c.f147122a) {
                try {
                    if (f146650g == null) {
                        f146650g = new C20408Wf[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f146650g;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131807a = C20520b.m131807a(1, this.f146651b);
        int i3 = this.f146652c;
        if (i3 != 0) {
            iM131807a += C20520b.m131815b(2, i3);
        }
        if (!this.f146653d.equals("")) {
            iM131807a += C20520b.m131807a(3, this.f146653d);
        }
        boolean z2 = this.f146654e;
        if (z2) {
            iM131807a += C20520b.m131808a(4, z2);
        }
        long j3 = this.f146655f;
        return j3 != 0 ? iM131807a + C20520b.m131816b(5, j3) : iM131807a;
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
                this.f146651b = c20492a.m131767k();
            } else if (iM131768l == 16) {
                this.f146652c = c20492a.m131766j();
            } else if (iM131768l == 26) {
                this.f146653d = c20492a.m131767k();
            } else if (iM131768l == 32) {
                this.f146654e = c20492a.m131755c();
            } else if (iM131768l == 40) {
                this.f146655f = c20492a.m131765i();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        c20520b.m131824b(1, this.f146651b);
        int i3 = this.f146652c;
        if (i3 != 0) {
            c20520b.m131833e(2, i3);
        }
        if (!this.f146653d.equals("")) {
            c20520b.m131824b(3, this.f146653d);
        }
        boolean z2 = this.f146654e;
        if (z2) {
            c20520b.m131825b(4, z2);
        }
        long j3 = this.f146655f;
        if (j3 != 0) {
            c20520b.m131834e(5, j3);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20408Wf m131565b() {
        this.f146651b = "";
        this.f146652c = 0;
        this.f146653d = "";
        this.f146654e = false;
        this.f146655f = 0L;
        this.f147241a = -1;
        return this;
    }
}
