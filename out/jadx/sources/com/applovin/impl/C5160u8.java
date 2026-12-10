package com.applovin.impl;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.u8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C5160u8 implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: o */
    public static final InterfaceC4750n8 f59427o = new InterfaceC4750n8() { // from class: com.applovin.impl.v60
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C5160u8.m52855b();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final byte[] f59428a;

    /* JADX INFO: renamed from: b */
    private final C4177ah f59429b;

    /* JADX INFO: renamed from: c */
    private final boolean f59430c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5197v8.a f59431d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4575l8 f59432e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4883qo f59433f;

    /* JADX INFO: renamed from: g */
    private int f59434g;

    /* JADX INFO: renamed from: h */
    private C4175af f59435h;

    /* JADX INFO: renamed from: i */
    private C5345z8 f59436i;

    /* JADX INFO: renamed from: j */
    private int f59437j;

    /* JADX INFO: renamed from: k */
    private int f59438k;

    /* JADX INFO: renamed from: l */
    private C5123t8 f59439l;

    /* JADX INFO: renamed from: m */
    private int f59440m;

    /* JADX INFO: renamed from: n */
    private long f59441n;

    public C5160u8() {
        this(0);
    }

    public C5160u8(int i3) {
        this.f59428a = new byte[42];
        this.f59429b = new C4177ah(new byte[32768], 0);
        this.f59430c = (i3 & 1) != 0;
        this.f59431d = new AbstractC5197v8.a();
        this.f59434g = 0;
    }

    /* JADX INFO: renamed from: a */
    private long m52851a(C4177ah c4177ah, boolean z2) {
        boolean zM53127a;
        AbstractC4198b1.m46363a(this.f59436i);
        int iM46088d = c4177ah.m46088d();
        while (iM46088d <= c4177ah.m46090e() - 16) {
            c4177ah.m46093f(iM46088d);
            if (AbstractC5197v8.m53127a(c4177ah, this.f59436i, this.f59438k, this.f59431d)) {
                c4177ah.m46093f(iM46088d);
                return this.f59431d.f59819a;
            }
            iM46088d++;
        }
        if (!z2) {
            c4177ah.m46093f(iM46088d);
            return -1L;
        }
        while (iM46088d <= c4177ah.m46090e() - this.f59437j) {
            c4177ah.m46093f(iM46088d);
            try {
                zM53127a = AbstractC5197v8.m53127a(c4177ah, this.f59436i, this.f59438k, this.f59431d);
            } catch (IndexOutOfBoundsException unused) {
                zM53127a = false;
            }
            if (c4177ah.m46088d() <= c4177ah.m46090e() && zM53127a) {
                c4177ah.m46093f(iM46088d);
                return this.f59431d.f59819a;
            }
            iM46088d++;
        }
        c4177ah.m46093f(c4177ah.m46090e());
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    private int m52852b(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        boolean z2;
        AbstractC4198b1.m46363a(this.f59433f);
        AbstractC4198b1.m46363a(this.f59436i);
        C5123t8 c5123t8 = this.f59439l;
        if (c5123t8 != null && c5123t8.m48650b()) {
            return this.f59439l.m48643a(interfaceC4538k8, c5132th);
        }
        if (this.f59441n == -1) {
            this.f59441n = AbstractC5197v8.m53123a(interfaceC4538k8, this.f59436i);
            return 0;
        }
        int iM46090e = this.f59429b.m46090e();
        if (iM46090e < 32768) {
            int iMo45800a = interfaceC4538k8.mo45800a(this.f59429b.m46087c(), iM46090e, 32768 - iM46090e);
            z2 = iMo45800a == -1;
            if (!z2) {
                this.f59429b.m46091e(iM46090e + iMo45800a);
            } else if (this.f59429b.m46076a() == 0) {
                m52856c();
                return -1;
            }
        } else {
            z2 = false;
        }
        int iM46088d = this.f59429b.m46088d();
        int i3 = this.f59440m;
        int i4 = this.f59437j;
        if (i3 < i4) {
            C4177ah c4177ah = this.f59429b;
            c4177ah.m46095g(Math.min(i4 - i3, c4177ah.m46076a()));
        }
        long jM52851a = m52851a(this.f59429b, z2);
        int iM46088d2 = this.f59429b.m46088d() - iM46088d;
        this.f59429b.m46093f(iM46088d);
        this.f59433f.mo46618a(this.f59429b, iM46088d2);
        this.f59440m += iM46088d2;
        if (jM52851a != -1) {
            m52856c();
            this.f59440m = 0;
            this.f59441n = jM52851a;
        }
        if (this.f59429b.m46076a() < 16) {
            int iM46076a = this.f59429b.m46076a();
            System.arraycopy(this.f59429b.m46087c(), this.f59429b.m46088d(), this.f59429b.m46087c(), 0, iM46076a);
            this.f59429b.m46093f(0);
            this.f59429b.m46091e(iM46076a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC4476ij m52853b(long j3, long j4) {
        AbstractC4198b1.m46363a(this.f59436i);
        C5345z8 c5345z8 = this.f59436i;
        if (c5345z8.f60866k != null) {
            return new C5308y8(c5345z8, j3);
        }
        if (j4 == -1 || c5345z8.f60865j <= 0) {
            return new InterfaceC4476ij.b(c5345z8.m54418b());
        }
        C5123t8 c5123t8 = new C5123t8(c5345z8, this.f59438k, j3, j4);
        this.f59439l = c5123t8;
        return c5123t8.m48645a();
    }

    /* JADX INFO: renamed from: b */
    private void m52854b(InterfaceC4538k8 interfaceC4538k8) {
        this.f59438k = AbstractC5234w8.m53380b(interfaceC4538k8);
        ((InterfaceC4575l8) AbstractC5288xp.m53932a(this.f59432e)).mo46156a(m52853b(interfaceC4538k8.mo45814f(), interfaceC4538k8.mo45801a()));
        this.f59434g = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4501j8[] m52855b() {
        return new InterfaceC4501j8[]{new C5160u8()};
    }

    /* JADX INFO: renamed from: c */
    private void m52856c() {
        ((InterfaceC4883qo) AbstractC5288xp.m53932a(this.f59433f)).mo46617a((this.f59441n * 1000000) / ((long) ((C5345z8) AbstractC5288xp.m53932a(this.f59436i)).f60860e), 1, this.f59440m, 0, null);
    }

    /* JADX INFO: renamed from: c */
    private void m52857c(InterfaceC4538k8 interfaceC4538k8) {
        byte[] bArr = this.f59428a;
        interfaceC4538k8.mo45811c(bArr, 0, bArr.length);
        interfaceC4538k8.mo45807b();
        this.f59434g = 2;
    }

    /* JADX INFO: renamed from: d */
    private void m52858d(InterfaceC4538k8 interfaceC4538k8) {
        this.f59435h = AbstractC5234w8.m53381b(interfaceC4538k8, !this.f59430c);
        this.f59434g = 1;
    }

    /* JADX INFO: renamed from: e */
    private void m52860e(InterfaceC4538k8 interfaceC4538k8) {
        AbstractC5234w8.a aVar = new AbstractC5234w8.a(this.f59436i);
        boolean zM53379a = false;
        while (!zM53379a) {
            zM53379a = AbstractC5234w8.m53379a(interfaceC4538k8, aVar);
            this.f59436i = (C5345z8) AbstractC5288xp.m53932a(aVar.f60017a);
        }
        AbstractC4198b1.m46363a(this.f59436i);
        this.f59437j = Math.max(this.f59436i.f60858c, 6);
        ((InterfaceC4883qo) AbstractC5288xp.m53932a(this.f59433f)).mo46621a(this.f59436i.m54415a(this.f59428a, this.f59435h));
        this.f59434g = 4;
    }

    /* JADX INFO: renamed from: f */
    private void m52861f(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        AbstractC5234w8.m53385d(interfaceC4538k8);
        this.f59434g = 3;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        int i3 = this.f59434g;
        if (i3 == 0) {
            m52858d(interfaceC4538k8);
            return 0;
        }
        if (i3 == 1) {
            m52857c(interfaceC4538k8);
            return 0;
        }
        if (i3 == 2) {
            m52861f(interfaceC4538k8);
            return 0;
        }
        if (i3 == 3) {
            m52860e(interfaceC4538k8);
            return 0;
        }
        if (i3 == 4) {
            m52854b(interfaceC4538k8);
            return 0;
        }
        if (i3 == 5) {
            return m52852b(interfaceC4538k8, c5132th);
        }
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        if (j3 == 0) {
            this.f59434g = 0;
        } else {
            C5123t8 c5123t8 = this.f59439l;
            if (c5123t8 != null) {
                c5123t8.m48648b(j4);
            }
        }
        this.f59441n = j4 != 0 ? -1L : 0L;
        this.f59440m = 0;
        this.f59429b.m46089d(0);
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f59432e = interfaceC4575l8;
        this.f59433f = interfaceC4575l8.mo46151a(0, 1);
        interfaceC4575l8.mo46164c();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        AbstractC5234w8.m53375a(interfaceC4538k8, false);
        return AbstractC5234w8.m53378a(interfaceC4538k8);
    }
}
