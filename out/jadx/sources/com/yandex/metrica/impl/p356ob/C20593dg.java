package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg */
/* JADX INFO: loaded from: classes8.dex */
public final class C20593dg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a f147207b;

    /* JADX INFO: renamed from: c */
    public a[] f147208c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile a[] f147209d;

        /* JADX INFO: renamed from: b */
        public b f147210b;

        /* JADX INFO: renamed from: c */
        public int f147211c;

        public a() {
            m131942b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m131941c() {
            if (f147209d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147209d == null) {
                            f147209d = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147209d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            b bVar = this.f147210b;
            int iM131806a = bVar != null ? C20520b.m131806a(1, bVar) : 0;
            int i3 = this.f147211c;
            return i3 != 0 ? iM131806a + C20520b.m131804a(2, i3) : iM131806a;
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
                    if (this.f147210b == null) {
                        this.f147210b = new b();
                    }
                    c20492a.m131751a(this.f147210b);
                } else if (iM131768l == 16) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                        this.f147211c = iM131764h;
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
            b bVar = this.f147210b;
            if (bVar != null) {
                c20520b.m131823b(1, bVar);
            }
            int i3 = this.f147211c;
            if (i3 != 0) {
                c20520b.m131830d(2, i3);
            }
        }

        /* JADX INFO: renamed from: b */
        public a m131942b() {
            this.f147210b = null;
            this.f147211c = 0;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public a[] f147212b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dg$b$a */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile a[] f147213d;

            /* JADX INFO: renamed from: b */
            public String f147214b;

            /* JADX INFO: renamed from: c */
            public String f147215c;

            public a() {
                m131945b();
            }

            /* JADX INFO: renamed from: c */
            public static a[] m131944c() {
                if (f147213d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f147213d == null) {
                                f147213d = new a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f147213d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                int iM131807a = !this.f147214b.equals("") ? C20520b.m131807a(1, this.f147214b) : 0;
                return !this.f147215c.equals("") ? iM131807a + C20520b.m131807a(2, this.f147215c) : iM131807a;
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
                        this.f147214b = c20492a.m131767k();
                    } else if (iM131768l == 18) {
                        this.f147215c = c20492a.m131767k();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                if (!this.f147214b.equals("")) {
                    c20520b.m131824b(1, this.f147214b);
                }
                if (this.f147215c.equals("")) {
                    return;
                }
                c20520b.m131824b(2, this.f147215c);
            }

            /* JADX INFO: renamed from: b */
            public a m131945b() {
                this.f147214b = "";
                this.f147215c = "";
                this.f147241a = -1;
                return this;
            }
        }

        public b() {
            m131943b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            a[] aVarArr = this.f147212b;
            int i3 = 0;
            if (aVarArr == null || aVarArr.length <= 0) {
                return 0;
            }
            int iM131806a = 0;
            while (true) {
                a[] aVarArr2 = this.f147212b;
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
                    a[] aVarArr = this.f147212b;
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
                    this.f147212b = aVarArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            a[] aVarArr = this.f147212b;
            if (aVarArr == null || aVarArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.f147212b;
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
        public b m131943b() {
            this.f147212b = a.m131944c();
            this.f147241a = -1;
            return this;
        }
    }

    public C20593dg() {
        m131940b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        a aVar = this.f147207b;
        int i3 = 0;
        int iM131806a = aVar != null ? C20520b.m131806a(1, aVar) : 0;
        a[] aVarArr = this.f147208c;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.f147208c;
                if (i3 >= aVarArr2.length) {
                    break;
                }
                a aVar2 = aVarArr2[i3];
                if (aVar2 != null) {
                    iM131806a += C20520b.m131806a(2, aVar2);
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
                if (this.f147207b == null) {
                    this.f147207b = new a();
                }
                c20492a.m131751a(this.f147207b);
            } else if (iM131768l == 18) {
                int iM132135a = C20657g.m132135a(c20492a, 18);
                a[] aVarArr = this.f147208c;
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
                this.f147208c = aVarArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a aVar = this.f147207b;
        if (aVar != null) {
            c20520b.m131823b(1, aVar);
        }
        a[] aVarArr = this.f147208c;
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            a[] aVarArr2 = this.f147208c;
            if (i3 >= aVarArr2.length) {
                return;
            }
            a aVar2 = aVarArr2[i3];
            if (aVar2 != null) {
                c20520b.m131823b(2, aVar2);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20593dg m131940b() {
        this.f147207b = null;
        this.f147208c = a.m131941c();
        this.f147241a = -1;
        return this;
    }
}
