package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nf */
/* JADX INFO: loaded from: classes6.dex */
public final class C20184Nf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public int f145736b;

    /* JADX INFO: renamed from: c */
    public String f145737c;

    public C20184Nf() {
        m130821b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int i3 = this.f145736b;
        int iM131804a = i3 != 0 ? C20520b.m131804a(1, i3) : 0;
        return !this.f145737c.equals("") ? iM131804a + C20520b.m131807a(2, this.f145737c) : iM131804a;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            if (iM131768l == 0) {
                break;
            }
            if (iM131768l == 8) {
                int iM131764h = c20492a.m131764h();
                if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                    this.f145736b = iM131764h;
                }
            } else if (iM131768l == 18) {
                this.f145737c = c20492a.m131767k();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        int i3 = this.f145736b;
        if (i3 != 0) {
            c20520b.m131830d(1, i3);
        }
        if (this.f145737c.equals("")) {
            return;
        }
        c20520b.m131824b(2, this.f145737c);
    }

    /* JADX INFO: renamed from: b */
    public C20184Nf m130821b() {
        this.f145736b = 0;
        this.f145737c = "";
        this.f147241a = -1;
        return this;
    }
}
