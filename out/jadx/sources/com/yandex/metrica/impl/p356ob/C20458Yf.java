package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yf */
/* JADX INFO: loaded from: classes13.dex */
public final class C20458Yf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public String f146849b;

    /* JADX INFO: renamed from: c */
    public long f146850c;

    /* JADX INFO: renamed from: d */
    public long f146851d;

    /* JADX INFO: renamed from: e */
    public int f146852e;

    public C20458Yf() {
        m131683b();
    }

    /* JADX INFO: renamed from: a */
    public static C20458Yf m131682a(byte[] bArr) throws C20576d {
        return (C20458Yf) AbstractC20603e.m131989a(new C20458Yf(), bArr);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131807a = !this.f146849b.equals("") ? C20520b.m131807a(1, this.f146849b) : 0;
        long j3 = this.f146850c;
        if (j3 != 0) {
            iM131807a += C20520b.m131816b(2, j3);
        }
        long j4 = this.f146851d;
        if (j4 != 0) {
            iM131807a += C20520b.m131816b(3, j4);
        }
        int i3 = this.f146852e;
        return i3 != 0 ? iM131807a + C20520b.m131804a(4, i3) : iM131807a;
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
                this.f146849b = c20492a.m131767k();
            } else if (iM131768l == 16) {
                this.f146850c = c20492a.m131765i();
            } else if (iM131768l == 24) {
                this.f146851d = c20492a.m131765i();
            } else if (iM131768l == 32) {
                int iM131764h = c20492a.m131764h();
                if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2) {
                    this.f146852e = iM131764h;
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
        if (!this.f146849b.equals("")) {
            c20520b.m131824b(1, this.f146849b);
        }
        long j3 = this.f146850c;
        if (j3 != 0) {
            c20520b.m131834e(2, j3);
        }
        long j4 = this.f146851d;
        if (j4 != 0) {
            c20520b.m131834e(3, j4);
        }
        int i3 = this.f146852e;
        if (i3 != 0) {
            c20520b.m131830d(4, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20458Yf m131683b() {
        this.f146849b = "";
        this.f146850c = 0L;
        this.f146851d = 0L;
        this.f146852e = 0;
        this.f147241a = -1;
        return this;
    }
}
