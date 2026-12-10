package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ig */
/* JADX INFO: loaded from: classes3.dex */
public final class C20728ig extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a f147607b;

    /* JADX INFO: renamed from: c */
    public boolean f147608c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ig$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public C28386a[] f147609b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ig$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class C28386a extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile C28386a[] f147610d;

            /* JADX INFO: renamed from: b */
            public String f147611b;

            /* JADX INFO: renamed from: c */
            public String f147612c;

            public C28386a() {
                m132276b();
            }

            /* JADX INFO: renamed from: c */
            public static C28386a[] m132275c() {
                if (f147610d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f147610d == null) {
                                f147610d = new C28386a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f147610d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                int iM131807a = C20520b.m131807a(1, this.f147611b);
                return !this.f147612c.equals("") ? iM131807a + C20520b.m131807a(2, this.f147612c) : iM131807a;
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
                        this.f147611b = c20492a.m131767k();
                    } else if (iM131768l == 18) {
                        this.f147612c = c20492a.m131767k();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                c20520b.m131824b(1, this.f147611b);
                if (this.f147612c.equals("")) {
                    return;
                }
                c20520b.m131824b(2, this.f147612c);
            }

            /* JADX INFO: renamed from: b */
            public C28386a m132276b() {
                this.f147611b = "";
                this.f147612c = "";
                this.f147241a = -1;
                return this;
            }
        }

        public a() {
            m132274b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            C28386a[] c28386aArr = this.f147609b;
            int i3 = 0;
            if (c28386aArr == null || c28386aArr.length <= 0) {
                return 0;
            }
            int iM131806a = 0;
            while (true) {
                C28386a[] c28386aArr2 = this.f147609b;
                if (i3 >= c28386aArr2.length) {
                    return iM131806a;
                }
                C28386a c28386a = c28386aArr2[i3];
                if (c28386a != null) {
                    iM131806a += C20520b.m131806a(1, c28386a);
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
                    C28386a[] c28386aArr = this.f147609b;
                    int length = c28386aArr == null ? 0 : c28386aArr.length;
                    int i3 = iM132135a + length;
                    C28386a[] c28386aArr2 = new C28386a[i3];
                    if (length != 0) {
                        System.arraycopy(c28386aArr, 0, c28386aArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        C28386a c28386a = new C28386a();
                        c28386aArr2[length] = c28386a;
                        c20492a.m131751a(c28386a);
                        c20492a.m131768l();
                        length++;
                    }
                    C28386a c28386a2 = new C28386a();
                    c28386aArr2[length] = c28386a2;
                    c20492a.m131751a(c28386a2);
                    this.f147609b = c28386aArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            C28386a[] c28386aArr = this.f147609b;
            if (c28386aArr == null || c28386aArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                C28386a[] c28386aArr2 = this.f147609b;
                if (i3 >= c28386aArr2.length) {
                    return;
                }
                C28386a c28386a = c28386aArr2[i3];
                if (c28386a != null) {
                    c20520b.m131823b(1, c28386a);
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public a m132274b() {
            this.f147609b = C28386a.m132275c();
            this.f147241a = -1;
            return this;
        }
    }

    public C20728ig() {
        m132273b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        a aVar = this.f147607b;
        int iM131806a = aVar != null ? C20520b.m131806a(1, aVar) : 0;
        boolean z2 = this.f147608c;
        return z2 ? iM131806a + C20520b.m131808a(2, z2) : iM131806a;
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
                if (this.f147607b == null) {
                    this.f147607b = new a();
                }
                c20492a.m131751a(this.f147607b);
            } else if (iM131768l == 16) {
                this.f147608c = c20492a.m131755c();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a aVar = this.f147607b;
        if (aVar != null) {
            c20520b.m131823b(1, aVar);
        }
        boolean z2 = this.f147608c;
        if (z2) {
            c20520b.m131825b(2, z2);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20728ig m132273b() {
        this.f147607b = null;
        this.f147608c = false;
        this.f147241a = -1;
        return this;
    }
}
