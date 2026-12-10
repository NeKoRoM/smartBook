package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gg */
/* JADX INFO: loaded from: classes2.dex */
public final class C20674gg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a f147473b;

    /* JADX INFO: renamed from: c */
    public b[] f147474c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gg$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public String f147475b;

        /* JADX INFO: renamed from: c */
        public String f147476c;

        /* JADX INFO: renamed from: d */
        public boolean f147477d;

        /* JADX INFO: renamed from: e */
        public boolean f147478e;

        /* JADX INFO: renamed from: f */
        public int f147479f;

        public a() {
            m132180b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131807a = !this.f147475b.equals("") ? C20520b.m131807a(1, this.f147475b) : 0;
            if (!this.f147476c.equals("")) {
                iM131807a += C20520b.m131807a(2, this.f147476c);
            }
            boolean z2 = this.f147477d;
            if (z2) {
                iM131807a += C20520b.m131808a(3, z2);
            }
            boolean z3 = this.f147478e;
            if (z3) {
                iM131807a += C20520b.m131808a(4, z3);
            }
            return iM131807a + C20520b.m131804a(5, this.f147479f);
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
                    this.f147475b = c20492a.m131767k();
                } else if (iM131768l == 18) {
                    this.f147476c = c20492a.m131767k();
                } else if (iM131768l == 24) {
                    this.f147477d = c20492a.m131755c();
                } else if (iM131768l == 32) {
                    this.f147478e = c20492a.m131755c();
                } else if (iM131768l == 40) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                        this.f147479f = iM131764h;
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
            if (!this.f147475b.equals("")) {
                c20520b.m131824b(1, this.f147475b);
            }
            if (!this.f147476c.equals("")) {
                c20520b.m131824b(2, this.f147476c);
            }
            boolean z2 = this.f147477d;
            if (z2) {
                c20520b.m131825b(3, z2);
            }
            boolean z3 = this.f147478e;
            if (z3) {
                c20520b.m131825b(4, z3);
            }
            c20520b.m131830d(5, this.f147479f);
        }

        /* JADX INFO: renamed from: b */
        public a m132180b() {
            this.f147475b = "";
            this.f147476c = "";
            this.f147477d = false;
            this.f147478e = false;
            this.f147479f = 0;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gg$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: e */
        private static volatile b[] f147480e;

        /* JADX INFO: renamed from: b */
        public String f147481b;

        /* JADX INFO: renamed from: c */
        public String f147482c;

        /* JADX INFO: renamed from: d */
        public int f147483d;

        public b() {
            m132182b();
        }

        /* JADX INFO: renamed from: c */
        public static b[] m132181c() {
            if (f147480e == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147480e == null) {
                            f147480e = new b[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147480e;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131807a = !this.f147481b.equals("") ? C20520b.m131807a(1, this.f147481b) : 0;
            if (!this.f147482c.equals("")) {
                iM131807a += C20520b.m131807a(2, this.f147482c);
            }
            return iM131807a + C20520b.m131804a(3, this.f147483d);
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
                    this.f147481b = c20492a.m131767k();
                } else if (iM131768l == 18) {
                    this.f147482c = c20492a.m131767k();
                } else if (iM131768l == 24) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                        this.f147483d = iM131764h;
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
            if (!this.f147481b.equals("")) {
                c20520b.m131824b(1, this.f147481b);
            }
            if (!this.f147482c.equals("")) {
                c20520b.m131824b(2, this.f147482c);
            }
            c20520b.m131830d(3, this.f147483d);
        }

        /* JADX INFO: renamed from: b */
        public b m132182b() {
            this.f147481b = "";
            this.f147482c = "";
            this.f147483d = 0;
            this.f147241a = -1;
            return this;
        }
    }

    public C20674gg() {
        m132179b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        a aVar = this.f147473b;
        int i3 = 0;
        int iM131806a = aVar != null ? C20520b.m131806a(1, aVar) : 0;
        b[] bVarArr = this.f147474c;
        if (bVarArr != null && bVarArr.length > 0) {
            while (true) {
                b[] bVarArr2 = this.f147474c;
                if (i3 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i3];
                if (bVar != null) {
                    iM131806a += C20520b.m131806a(2, bVar);
                }
                i3++;
            }
        }
        return iM131806a;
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
                if (this.f147473b == null) {
                    this.f147473b = new a();
                }
                c20492a.m131751a(this.f147473b);
            } else if (iM131768l == 18) {
                int iM132135a = C20657g.m132135a(c20492a, 18);
                b[] bVarArr = this.f147474c;
                int length = bVarArr == null ? 0 : bVarArr.length;
                int i3 = iM132135a + length;
                b[] bVarArr2 = new b[i3];
                if (length != 0) {
                    System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                }
                while (length < i3 - 1) {
                    b bVar = new b();
                    bVarArr2[length] = bVar;
                    c20492a.m131751a(bVar);
                    c20492a.m131768l();
                    length++;
                }
                b bVar2 = new b();
                bVarArr2[length] = bVar2;
                c20492a.m131751a(bVar2);
                this.f147474c = bVarArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a aVar = this.f147473b;
        if (aVar != null) {
            c20520b.m131823b(1, aVar);
        }
        b[] bVarArr = this.f147474c;
        if (bVarArr == null || bVarArr.length <= 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            b[] bVarArr2 = this.f147474c;
            if (i3 >= bVarArr2.length) {
                return;
            }
            b bVar = bVarArr2[i3];
            if (bVar != null) {
                c20520b.m131823b(2, bVar);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20674gg m132179b() {
        this.f147473b = null;
        this.f147474c = b.m132181c();
        this.f147241a = -1;
        return this;
    }
}
