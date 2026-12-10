package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hg */
/* JADX INFO: loaded from: classes2.dex */
public final class C20701hg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a[] f147534b;

    /* JADX INFO: renamed from: c */
    public String[] f147535c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hg$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: h */
        private static volatile a[] f147536h;

        /* JADX INFO: renamed from: b */
        public String f147537b;

        /* JADX INFO: renamed from: c */
        public String f147538c;

        /* JADX INFO: renamed from: d */
        public String f147539d;

        /* JADX INFO: renamed from: e */
        public C28385a[] f147540e;

        /* JADX INFO: renamed from: f */
        public long f147541f;

        /* JADX INFO: renamed from: g */
        public int[] f147542g;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hg$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class C28385a extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile C28385a[] f147543d;

            /* JADX INFO: renamed from: b */
            public String f147544b;

            /* JADX INFO: renamed from: c */
            public String f147545c;

            public C28385a() {
                m132233b();
            }

            /* JADX INFO: renamed from: c */
            public static C28385a[] m132232c() {
                if (f147543d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f147543d == null) {
                                f147543d = new C28385a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f147543d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                return C20520b.m131807a(1, this.f147544b) + C20520b.m131807a(2, this.f147545c);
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
                        this.f147544b = c20492a.m131767k();
                    } else if (iM131768l == 18) {
                        this.f147545c = c20492a.m131767k();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                c20520b.m131824b(1, this.f147544b);
                c20520b.m131824b(2, this.f147545c);
            }

            /* JADX INFO: renamed from: b */
            public C28385a m132233b() {
                this.f147544b = "";
                this.f147545c = "";
                this.f147241a = -1;
                return this;
            }
        }

        public a() {
            m132231b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m132230c() {
            if (f147536h == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147536h == null) {
                            f147536h = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147536h;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131807a = C20520b.m131807a(1, this.f147537b) + C20520b.m131807a(2, this.f147538c) + C20520b.m131807a(3, this.f147539d);
            C28385a[] c28385aArr = this.f147540e;
            int i3 = 0;
            if (c28385aArr != null && c28385aArr.length > 0) {
                int i4 = 0;
                while (true) {
                    C28385a[] c28385aArr2 = this.f147540e;
                    if (i4 >= c28385aArr2.length) {
                        break;
                    }
                    C28385a c28385a = c28385aArr2[i4];
                    if (c28385a != null) {
                        iM131807a += C20520b.m131806a(4, c28385a);
                    }
                    i4++;
                }
            }
            int iM131816b = iM131807a + C20520b.m131816b(5, this.f147541f);
            int[] iArr = this.f147542g;
            if (iArr == null || iArr.length <= 0) {
                return iM131816b;
            }
            int iM131802a = 0;
            while (true) {
                int[] iArr2 = this.f147542g;
                if (i3 >= iArr2.length) {
                    return iM131816b + iM131802a + iArr2.length;
                }
                iM131802a += C20520b.m131802a(iArr2[i3]);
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
                if (iM131768l != 10) {
                    if (iM131768l != 18) {
                        if (iM131768l != 26) {
                            if (iM131768l != 34) {
                                if (iM131768l != 40) {
                                    if (iM131768l != 48) {
                                        if (iM131768l != 50) {
                                            if (!c20492a.m131761f(iM131768l)) {
                                                break;
                                            }
                                        } else {
                                            int iM131754c = c20492a.m131754c(c20492a.m131764h());
                                            int iM131752b = c20492a.m131752b();
                                            int i3 = 0;
                                            while (c20492a.m131749a() > 0) {
                                                int iM131764h = c20492a.m131764h();
                                                if (iM131764h == 1 || iM131764h == 2) {
                                                    i3++;
                                                }
                                            }
                                            if (i3 != 0) {
                                                c20492a.m131759e(iM131752b);
                                                int[] iArr = this.f147542g;
                                                int length = iArr == null ? 0 : iArr.length;
                                                int[] iArr2 = new int[i3 + length];
                                                if (length != 0) {
                                                    System.arraycopy(iArr, 0, iArr2, 0, length);
                                                }
                                                while (c20492a.m131749a() > 0) {
                                                    int iM131764h2 = c20492a.m131764h();
                                                    if (iM131764h2 == 1 || iM131764h2 == 2) {
                                                        iArr2[length] = iM131764h2;
                                                        length++;
                                                    }
                                                }
                                                this.f147542g = iArr2;
                                            }
                                            c20492a.m131753b(iM131754c);
                                        }
                                    } else {
                                        int iM132135a = C20657g.m132135a(c20492a, 48);
                                        int[] iArr3 = new int[iM132135a];
                                        int i4 = 0;
                                        for (int i5 = 0; i5 < iM132135a; i5++) {
                                            if (i5 != 0) {
                                                c20492a.m131768l();
                                            }
                                            int iM131764h3 = c20492a.m131764h();
                                            if (iM131764h3 == 1 || iM131764h3 == 2) {
                                                iArr3[i4] = iM131764h3;
                                                i4++;
                                            }
                                        }
                                        if (i4 != 0) {
                                            int[] iArr4 = this.f147542g;
                                            int length2 = iArr4 == null ? 0 : iArr4.length;
                                            if (length2 == 0 && i4 == iM132135a) {
                                                this.f147542g = iArr3;
                                            } else {
                                                int[] iArr5 = new int[length2 + i4];
                                                if (length2 != 0) {
                                                    System.arraycopy(iArr4, 0, iArr5, 0, length2);
                                                }
                                                System.arraycopy(iArr3, 0, iArr5, length2, i4);
                                                this.f147542g = iArr5;
                                            }
                                        }
                                    }
                                } else {
                                    this.f147541f = c20492a.m131765i();
                                }
                            } else {
                                int iM132135a2 = C20657g.m132135a(c20492a, 34);
                                C28385a[] c28385aArr = this.f147540e;
                                int length3 = c28385aArr == null ? 0 : c28385aArr.length;
                                int i6 = iM132135a2 + length3;
                                C28385a[] c28385aArr2 = new C28385a[i6];
                                if (length3 != 0) {
                                    System.arraycopy(c28385aArr, 0, c28385aArr2, 0, length3);
                                }
                                while (length3 < i6 - 1) {
                                    C28385a c28385a = new C28385a();
                                    c28385aArr2[length3] = c28385a;
                                    c20492a.m131751a(c28385a);
                                    c20492a.m131768l();
                                    length3++;
                                }
                                C28385a c28385a2 = new C28385a();
                                c28385aArr2[length3] = c28385a2;
                                c20492a.m131751a(c28385a2);
                                this.f147540e = c28385aArr2;
                            }
                        } else {
                            this.f147539d = c20492a.m131767k();
                        }
                    } else {
                        this.f147538c = c20492a.m131767k();
                    }
                } else {
                    this.f147537b = c20492a.m131767k();
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f147537b);
            c20520b.m131824b(2, this.f147538c);
            c20520b.m131824b(3, this.f147539d);
            C28385a[] c28385aArr = this.f147540e;
            int i3 = 0;
            if (c28385aArr != null && c28385aArr.length > 0) {
                int i4 = 0;
                while (true) {
                    C28385a[] c28385aArr2 = this.f147540e;
                    if (i4 >= c28385aArr2.length) {
                        break;
                    }
                    C28385a c28385a = c28385aArr2[i4];
                    if (c28385a != null) {
                        c20520b.m131823b(4, c28385a);
                    }
                    i4++;
                }
            }
            c20520b.m131834e(5, this.f147541f);
            int[] iArr = this.f147542g;
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            while (true) {
                int[] iArr2 = this.f147542g;
                if (i3 >= iArr2.length) {
                    return;
                }
                c20520b.m131830d(6, iArr2[i3]);
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public a m132231b() {
            this.f147537b = "";
            this.f147538c = "";
            this.f147539d = "";
            this.f147540e = C28385a.m132232c();
            this.f147541f = 0L;
            this.f147542g = C20657g.f147414a;
            this.f147241a = -1;
            return this;
        }
    }

    public C20701hg() {
        m132229b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131806a;
        a[] aVarArr = this.f147534b;
        int i3 = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i4 = 0;
            iM131806a = 0;
            while (true) {
                a[] aVarArr2 = this.f147534b;
                if (i4 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i4];
                if (aVar != null) {
                    iM131806a += C20520b.m131806a(1, aVar);
                }
                i4++;
            }
        } else {
            iM131806a = 0;
        }
        String[] strArr = this.f147535c;
        if (strArr == null || strArr.length <= 0) {
            return iM131806a;
        }
        int iM131812a = 0;
        int i5 = 0;
        while (true) {
            String[] strArr2 = this.f147535c;
            if (i3 >= strArr2.length) {
                return iM131806a + iM131812a + i5;
            }
            String str = strArr2[i3];
            if (str != null) {
                i5++;
                iM131812a += C20520b.m131812a(str);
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
                a[] aVarArr = this.f147534b;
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
                this.f147534b = aVarArr2;
            } else if (iM131768l == 18) {
                int iM132135a2 = C20657g.m132135a(c20492a, 18);
                String[] strArr = this.f147535c;
                int length2 = strArr == null ? 0 : strArr.length;
                int i4 = iM132135a2 + length2;
                String[] strArr2 = new String[i4];
                if (length2 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length2);
                }
                while (length2 < i4 - 1) {
                    strArr2[length2] = c20492a.m131767k();
                    c20492a.m131768l();
                    length2++;
                }
                strArr2[length2] = c20492a.m131767k();
                this.f147535c = strArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a[] aVarArr = this.f147534b;
        int i3 = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                a[] aVarArr2 = this.f147534b;
                if (i4 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i4];
                if (aVar != null) {
                    c20520b.m131823b(1, aVar);
                }
                i4++;
            }
        }
        String[] strArr = this.f147535c;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        while (true) {
            String[] strArr2 = this.f147535c;
            if (i3 >= strArr2.length) {
                return;
            }
            String str = strArr2[i3];
            if (str != null) {
                c20520b.m131824b(2, str);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20701hg m132229b() {
        this.f147534b = a.m132230c();
        this.f147535c = C20657g.f147415b;
        this.f147241a = -1;
        return this;
    }
}
