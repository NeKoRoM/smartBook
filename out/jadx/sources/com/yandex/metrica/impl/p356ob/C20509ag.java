package com.yandex.metrica.impl.p356ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ag */
/* JADX INFO: loaded from: classes8.dex */
public final class C20509ag extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a[] f147009b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ag$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: f */
        private static volatile a[] f147010f;

        /* JADX INFO: renamed from: b */
        public byte[] f147011b;

        /* JADX INFO: renamed from: c */
        public int f147012c;

        /* JADX INFO: renamed from: d */
        public b f147013d;

        /* JADX INFO: renamed from: e */
        public c f147014e;

        public a() {
            m131785b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m131784c() {
            if (f147010f == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147010f == null) {
                            f147010f = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147010f;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131809a = C20520b.m131809a(1, this.f147011b) + C20520b.m131804a(2, this.f147012c);
            b bVar = this.f147013d;
            if (bVar != null) {
                iM131809a += C20520b.m131806a(3, bVar);
            }
            c cVar = this.f147014e;
            return cVar != null ? iM131809a + C20520b.m131806a(4, cVar) : iM131809a;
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
                    this.f147011b = c20492a.m131756d();
                } else if (iM131768l == 16) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                        this.f147012c = iM131764h;
                    }
                } else if (iM131768l == 26) {
                    if (this.f147013d == null) {
                        this.f147013d = new b();
                    }
                    c20492a.m131751a(this.f147013d);
                } else if (iM131768l == 34) {
                    if (this.f147014e == null) {
                        this.f147014e = new c();
                    }
                    c20492a.m131751a(this.f147014e);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131826b(1, this.f147011b);
            c20520b.m131830d(2, this.f147012c);
            b bVar = this.f147013d;
            if (bVar != null) {
                c20520b.m131823b(3, bVar);
            }
            c cVar = this.f147014e;
            if (cVar != null) {
                c20520b.m131823b(4, cVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public a m131785b() {
            this.f147011b = C20657g.f147417d;
            this.f147012c = 0;
            this.f147013d = null;
            this.f147014e = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ag$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public boolean f147015b;

        /* JADX INFO: renamed from: c */
        public boolean f147016c;

        public b() {
            m131786b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            boolean z2 = this.f147015b;
            int iM131808a = z2 ? C20520b.m131808a(1, z2) : 0;
            boolean z3 = this.f147016c;
            return z3 ? iM131808a + C20520b.m131808a(2, z3) : iM131808a;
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
                    this.f147015b = c20492a.m131755c();
                } else if (iM131768l == 16) {
                    this.f147016c = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            boolean z2 = this.f147015b;
            if (z2) {
                c20520b.m131825b(1, z2);
            }
            boolean z3 = this.f147016c;
            if (z3) {
                c20520b.m131825b(2, z3);
            }
        }

        /* JADX INFO: renamed from: b */
        public b m131786b() {
            this.f147015b = false;
            this.f147016c = false;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ag$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class c extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f147017b;

        /* JADX INFO: renamed from: c */
        public double f147018c;

        /* JADX INFO: renamed from: d */
        public double f147019d;

        /* JADX INFO: renamed from: e */
        public boolean f147020e;

        public c() {
            m131787b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131809a = !Arrays.equals(this.f147017b, C20657g.f147417d) ? C20520b.m131809a(1, this.f147017b) : 0;
            if (Double.doubleToLongBits(this.f147018c) != Double.doubleToLongBits(0.0d)) {
                iM131809a += C20520b.m131803a(2, this.f147018c);
            }
            if (Double.doubleToLongBits(this.f147019d) != Double.doubleToLongBits(0.0d)) {
                iM131809a += C20520b.m131803a(3, this.f147019d);
            }
            boolean z2 = this.f147020e;
            return z2 ? iM131809a + C20520b.m131808a(4, z2) : iM131809a;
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
                    this.f147017b = c20492a.m131756d();
                } else if (iM131768l == 17) {
                    this.f147018c = Double.longBitsToDouble(c20492a.m131762g());
                } else if (iM131768l == 25) {
                    this.f147019d = Double.longBitsToDouble(c20492a.m131762g());
                } else if (iM131768l == 32) {
                    this.f147020e = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            if (!Arrays.equals(this.f147017b, C20657g.f147417d)) {
                c20520b.m131826b(1, this.f147017b);
            }
            if (Double.doubleToLongBits(this.f147018c) != Double.doubleToLongBits(0.0d)) {
                c20520b.m131822b(2, this.f147018c);
            }
            if (Double.doubleToLongBits(this.f147019d) != Double.doubleToLongBits(0.0d)) {
                c20520b.m131822b(3, this.f147019d);
            }
            boolean z2 = this.f147020e;
            if (z2) {
                c20520b.m131825b(4, z2);
            }
        }

        /* JADX INFO: renamed from: b */
        public c m131787b() {
            this.f147017b = C20657g.f147417d;
            this.f147018c = 0.0d;
            this.f147019d = 0.0d;
            this.f147020e = false;
            this.f147241a = -1;
            return this;
        }
    }

    public C20509ag() {
        m131783b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        a[] aVarArr = this.f147009b;
        int i3 = 0;
        if (aVarArr == null || aVarArr.length <= 0) {
            return 0;
        }
        int iM131806a = 0;
        while (true) {
            a[] aVarArr2 = this.f147009b;
            if (i3 >= aVarArr2.length) {
                return iM131806a;
            }
            a aVar = aVarArr2[i3];
            if (aVar != null) {
                iM131806a += C20520b.m131806a(1, aVar);
            }
            i3++;
        }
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
                int iM132135a = C20657g.m132135a(c20492a, 10);
                a[] aVarArr = this.f147009b;
                int length = aVarArr == null ? 0 : aVarArr.length;
                int i3 = iM132135a + length;
                a[] aVarArr2 = new a[i3];
                if (length != 0) {
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                }
                while (length < i3 - 1) {
                    a aVar = new a();
                    aVarArr2[length] = aVar;
                    c20492a.m131751a(aVar);
                    c20492a.m131768l();
                    length++;
                }
                a aVar2 = new a();
                aVarArr2[length] = aVar2;
                c20492a.m131751a(aVar2);
                this.f147009b = aVarArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a[] aVarArr = this.f147009b;
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            a[] aVarArr2 = this.f147009b;
            if (i3 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i3];
            if (aVar != null) {
                c20520b.m131823b(1, aVar);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20509ag m131783b() {
        this.f147009b = a.m131784c();
        this.f147241a = -1;
        return this;
    }
}
