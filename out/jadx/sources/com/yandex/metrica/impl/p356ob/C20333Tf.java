package com.yandex.metrica.impl.p356ob;

import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Tf */
/* JADX INFO: loaded from: classes13.dex */
public final class C20333Tf extends AbstractC20603e {

    /* JADX INFO: renamed from: r */
    private static volatile C20333Tf[] f146345r;

    /* JADX INFO: renamed from: b */
    public int f146346b;

    /* JADX INFO: renamed from: c */
    public int f146347c;

    /* JADX INFO: renamed from: d */
    public int f146348d;

    /* JADX INFO: renamed from: e */
    public int f146349e;

    /* JADX INFO: renamed from: f */
    public int f146350f;

    /* JADX INFO: renamed from: g */
    public String f146351g;

    /* JADX INFO: renamed from: h */
    public boolean f146352h;

    /* JADX INFO: renamed from: i */
    public int f146353i;

    /* JADX INFO: renamed from: j */
    public int f146354j;

    /* JADX INFO: renamed from: k */
    public long f146355k;

    /* JADX INFO: renamed from: l */
    public int f146356l;

    /* JADX INFO: renamed from: m */
    public int f146357m;

    /* JADX INFO: renamed from: n */
    public int f146358n;

    /* JADX INFO: renamed from: o */
    public int f146359o;

    /* JADX INFO: renamed from: p */
    public int f146360p;

    /* JADX INFO: renamed from: q */
    public int f146361q;

    public C20333Tf() {
        m131371b();
    }

    /* JADX INFO: renamed from: c */
    public static C20333Tf[] m131370c() {
        if (f146345r == null) {
            synchronized (C20548c.f147122a) {
                try {
                    if (f146345r == null) {
                        f146345r = new C20333Tf[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f146345r;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int i3 = this.f146346b;
        int iM131818c = i3 != -1 ? C20520b.m131818c(1, i3) : 0;
        int i4 = this.f146347c;
        if (i4 != 0) {
            iM131818c += C20520b.m131815b(2, i4);
        }
        int i5 = this.f146348d;
        if (i5 != -1) {
            iM131818c += C20520b.m131818c(3, i5);
        }
        int i6 = this.f146349e;
        if (i6 != -1) {
            iM131818c += C20520b.m131818c(4, i6);
        }
        int i7 = this.f146350f;
        if (i7 != -1) {
            iM131818c += C20520b.m131818c(5, i7);
        }
        if (!this.f146351g.equals("")) {
            iM131818c += C20520b.m131807a(6, this.f146351g);
        }
        boolean z2 = this.f146352h;
        if (z2) {
            iM131818c += C20520b.m131808a(7, z2);
        }
        int i8 = this.f146353i;
        if (i8 != 0) {
            iM131818c += C20520b.m131804a(8, i8);
        }
        int i9 = this.f146354j;
        if (i9 != -1) {
            iM131818c += C20520b.m131818c(9, i9);
        }
        long j3 = this.f146355k;
        if (j3 != 0) {
            iM131818c += C20520b.m131816b(10, j3);
        }
        int i10 = this.f146356l;
        if (i10 != Integer.MAX_VALUE) {
            iM131818c += C20520b.m131815b(11, i10);
        }
        int i11 = this.f146357m;
        if (i11 != Integer.MAX_VALUE) {
            iM131818c += C20520b.m131815b(12, i11);
        }
        int i12 = this.f146358n;
        if (i12 != Integer.MAX_VALUE) {
            iM131818c += C20520b.m131815b(13, i12);
        }
        int i13 = this.f146359o;
        if (i13 != -1) {
            iM131818c += C20520b.m131818c(14, i13);
        }
        int i14 = this.f146360p;
        if (i14 != -1) {
            iM131818c += C20520b.m131818c(15, i14);
        }
        int i15 = this.f146361q;
        return i15 != -1 ? iM131818c + C20520b.m131818c(16, i15) : iM131818c;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            switch (iM131768l) {
                case 0:
                    break;
                case 8:
                    this.f146346b = c20492a.m131764h();
                    break;
                case 16:
                    this.f146347c = c20492a.m131766j();
                    break;
                case 24:
                    this.f146348d = c20492a.m131764h();
                    break;
                case 32:
                    this.f146349e = c20492a.m131764h();
                    break;
                case 40:
                    this.f146350f = c20492a.m131764h();
                    break;
                case 50:
                    this.f146351g = c20492a.m131767k();
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    this.f146352h = c20492a.m131755c();
                    break;
                case 64:
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3 || iM131764h == 4) {
                        this.f146353i = iM131764h;
                    }
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    this.f146354j = c20492a.m131764h();
                    break;
                case 80:
                    this.f146355k = c20492a.m131765i();
                    break;
                case 88:
                    this.f146356l = c20492a.m131766j();
                    break;
                case 96:
                    this.f146357m = c20492a.m131766j();
                    break;
                case 104:
                    this.f146358n = c20492a.m131766j();
                    break;
                case InterfaceC13347c3.d.b.f99519j /* 112 */:
                    this.f146359o = c20492a.m131764h();
                    break;
                case 120:
                    this.f146360p = c20492a.m131764h();
                    break;
                case 128:
                    this.f146361q = c20492a.m131764h();
                    break;
                default:
                    if (!c20492a.m131761f(iM131768l)) {
                    }
                    break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        int i3 = this.f146346b;
        if (i3 != -1) {
            c20520b.m131835f(1, i3);
        }
        int i4 = this.f146347c;
        if (i4 != 0) {
            c20520b.m131833e(2, i4);
        }
        int i5 = this.f146348d;
        if (i5 != -1) {
            c20520b.m131835f(3, i5);
        }
        int i6 = this.f146349e;
        if (i6 != -1) {
            c20520b.m131835f(4, i6);
        }
        int i7 = this.f146350f;
        if (i7 != -1) {
            c20520b.m131835f(5, i7);
        }
        if (!this.f146351g.equals("")) {
            c20520b.m131824b(6, this.f146351g);
        }
        boolean z2 = this.f146352h;
        if (z2) {
            c20520b.m131825b(7, z2);
        }
        int i8 = this.f146353i;
        if (i8 != 0) {
            c20520b.m131830d(8, i8);
        }
        int i9 = this.f146354j;
        if (i9 != -1) {
            c20520b.m131835f(9, i9);
        }
        long j3 = this.f146355k;
        if (j3 != 0) {
            c20520b.m131834e(10, j3);
        }
        int i10 = this.f146356l;
        if (i10 != Integer.MAX_VALUE) {
            c20520b.m131833e(11, i10);
        }
        int i11 = this.f146357m;
        if (i11 != Integer.MAX_VALUE) {
            c20520b.m131833e(12, i11);
        }
        int i12 = this.f146358n;
        if (i12 != Integer.MAX_VALUE) {
            c20520b.m131833e(13, i12);
        }
        int i13 = this.f146359o;
        if (i13 != -1) {
            c20520b.m131835f(14, i13);
        }
        int i14 = this.f146360p;
        if (i14 != -1) {
            c20520b.m131835f(15, i14);
        }
        int i15 = this.f146361q;
        if (i15 != -1) {
            c20520b.m131835f(16, i15);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20333Tf m131371b() {
        this.f146346b = -1;
        this.f146347c = 0;
        this.f146348d = -1;
        this.f146349e = -1;
        this.f146350f = -1;
        this.f146351g = "";
        this.f146352h = false;
        this.f146353i = 0;
        this.f146354j = -1;
        this.f146355k = 0L;
        this.f146356l = Integer.MAX_VALUE;
        this.f146357m = Integer.MAX_VALUE;
        this.f146358n = Integer.MAX_VALUE;
        this.f146359o = -1;
        this.f146360p = -1;
        this.f146361q = -1;
        this.f147241a = -1;
        return this;
    }
}
