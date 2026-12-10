package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Jf */
/* JADX INFO: loaded from: classes6.dex */
public final class C20084Jf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public C20059If f145510b;

    /* JADX INFO: renamed from: c */
    public String f145511c;

    /* JADX INFO: renamed from: d */
    public int f145512d;

    public C20084Jf() {
        m130617b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        C20059If c20059If = this.f145510b;
        int iM131806a = c20059If != null ? C20520b.m131806a(1, c20059If) : 0;
        if (!this.f145511c.equals("")) {
            iM131806a += C20520b.m131807a(2, this.f145511c);
        }
        int i3 = this.f145512d;
        return i3 != -1 ? iM131806a + C20520b.m131804a(3, i3) : iM131806a;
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
                if (this.f145510b == null) {
                    this.f145510b = new C20059If();
                }
                c20492a.m131751a(this.f145510b);
            } else if (iM131768l == 18) {
                this.f145511c = c20492a.m131767k();
            } else if (iM131768l == 24) {
                int iM131764h = c20492a.m131764h();
                if (iM131764h == -1 || iM131764h == 0 || iM131764h == 1) {
                    this.f145512d = iM131764h;
                }
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        C20059If c20059If = this.f145510b;
        if (c20059If != null) {
            c20520b.m131823b(1, c20059If);
        }
        if (!this.f145511c.equals("")) {
            c20520b.m131824b(2, this.f145511c);
        }
        int i3 = this.f145512d;
        if (i3 != -1) {
            c20520b.m131830d(3, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20084Jf m130617b() {
        this.f145510b = null;
        this.f145511c = "";
        this.f145512d = -1;
        this.f147241a = -1;
        return this;
    }
}
