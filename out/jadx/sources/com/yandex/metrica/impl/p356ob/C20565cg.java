package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg */
/* JADX INFO: loaded from: classes13.dex */
public final class C20565cg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a[] f147139b;

    /* JADX INFO: renamed from: c */
    public boolean f147140c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cg$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: g */
        private static volatile a[] f147141g;

        /* JADX INFO: renamed from: b */
        public int f147142b;

        /* JADX INFO: renamed from: c */
        public String f147143c;

        /* JADX INFO: renamed from: d */
        public String f147144d;

        /* JADX INFO: renamed from: e */
        public long f147145e;

        /* JADX INFO: renamed from: f */
        public long f147146f;

        public a() {
            m131889b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m131888c() {
            if (f147141g == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147141g == null) {
                            f147141g = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147141g;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131804a(1, this.f147142b) + C20520b.m131807a(2, this.f147143c) + C20520b.m131807a(3, this.f147144d) + C20520b.m131816b(4, this.f147145e) + C20520b.m131816b(5, this.f147146f);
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
                    if (iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                        this.f147142b = iM131764h;
                    }
                } else if (iM131768l == 18) {
                    this.f147143c = c20492a.m131767k();
                } else if (iM131768l == 26) {
                    this.f147144d = c20492a.m131767k();
                } else if (iM131768l == 32) {
                    this.f147145e = c20492a.m131765i();
                } else if (iM131768l == 40) {
                    this.f147146f = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131830d(1, this.f147142b);
            c20520b.m131824b(2, this.f147143c);
            c20520b.m131824b(3, this.f147144d);
            c20520b.m131834e(4, this.f147145e);
            c20520b.m131834e(5, this.f147146f);
        }

        /* JADX INFO: renamed from: b */
        public a m131889b() {
            this.f147142b = 1;
            this.f147143c = "";
            this.f147144d = "";
            this.f147145e = 0L;
            this.f147146f = 0L;
            this.f147241a = -1;
            return this;
        }
    }

    public C20565cg() {
        m131887b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        a[] aVarArr = this.f147139b;
        int i3 = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int iM131806a = 0;
            while (true) {
                a[] aVarArr2 = this.f147139b;
                if (i3 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i3];
                if (aVar != null) {
                    iM131806a += C20520b.m131806a(1, aVar);
                }
                i3++;
            }
            i3 = iM131806a;
        }
        return i3 + C20520b.m131808a(2, this.f147140c);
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
                a[] aVarArr = this.f147139b;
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
                this.f147139b = aVarArr2;
            } else if (iM131768l == 16) {
                this.f147140c = c20492a.m131755c();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a[] aVarArr = this.f147139b;
        if (aVarArr != null && aVarArr.length > 0) {
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.f147139b;
                if (i3 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i3];
                if (aVar != null) {
                    c20520b.m131823b(1, aVar);
                }
                i3++;
            }
        }
        c20520b.m131825b(2, this.f147140c);
    }

    /* JADX INFO: renamed from: b */
    public C20565cg m131887b() {
        this.f147139b = a.m131888c();
        this.f147140c = false;
        this.f147241a = -1;
        return this;
    }
}
