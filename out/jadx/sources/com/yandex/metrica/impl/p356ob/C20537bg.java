package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bg */
/* JADX INFO: loaded from: classes7.dex */
public final class C20537bg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public b[] f147095b;

    /* JADX INFO: renamed from: c */
    public a f147096c;

    /* JADX INFO: renamed from: d */
    public String[] f147097d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bg$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public int f147098b;

        /* JADX INFO: renamed from: c */
        public int f147099c;

        public a() {
            m131866b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131804a(2, this.f147098b) + C20520b.m131804a(3, this.f147099c);
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
            while (true) {
                int iM131768l = c20492a.m131768l();
                if (iM131768l == 0) {
                    break;
                }
                if (iM131768l == 16) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3 || iM131764h == 4 || iM131764h == 5) {
                        this.f147098b = iM131764h;
                    }
                } else if (iM131768l == 24) {
                    int iM131764h2 = c20492a.m131764h();
                    if (iM131764h2 == -1 || iM131764h2 == 0 || iM131764h2 == 1) {
                        this.f147099c = iM131764h2;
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
            c20520b.m131830d(2, this.f147098b);
            c20520b.m131830d(3, this.f147099c);
        }

        /* JADX INFO: renamed from: b */
        public a m131866b() {
            this.f147098b = 0;
            this.f147099c = -1;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bg$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile b[] f147100d;

        /* JADX INFO: renamed from: b */
        public String f147101b;

        /* JADX INFO: renamed from: c */
        public boolean f147102c;

        public b() {
            m131868b();
        }

        /* JADX INFO: renamed from: c */
        public static b[] m131867c() {
            if (f147100d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147100d == null) {
                            f147100d = new b[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147100d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131807a(1, this.f147101b) + C20520b.m131808a(2, this.f147102c);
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
                    this.f147101b = c20492a.m131767k();
                } else if (iM131768l == 16) {
                    this.f147102c = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f147101b);
            c20520b.m131825b(2, this.f147102c);
        }

        /* JADX INFO: renamed from: b */
        public b m131868b() {
            this.f147101b = "";
            this.f147102c = false;
            this.f147241a = -1;
            return this;
        }
    }

    public C20537bg() {
        m131865b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131806a;
        b[] bVarArr = this.f147095b;
        int i3 = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i4 = 0;
            iM131806a = 0;
            while (true) {
                b[] bVarArr2 = this.f147095b;
                if (i4 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i4];
                if (bVar != null) {
                    iM131806a += C20520b.m131806a(1, bVar);
                }
                i4++;
            }
        } else {
            iM131806a = 0;
        }
        a aVar = this.f147096c;
        if (aVar != null) {
            iM131806a += C20520b.m131806a(2, aVar);
        }
        String[] strArr = this.f147097d;
        if (strArr == null || strArr.length <= 0) {
            return iM131806a;
        }
        int iM131812a = 0;
        int i5 = 0;
        while (true) {
            String[] strArr2 = this.f147097d;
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
                b[] bVarArr = this.f147095b;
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
                this.f147095b = bVarArr2;
            } else if (iM131768l == 18) {
                if (this.f147096c == null) {
                    this.f147096c = new a();
                }
                c20492a.m131751a(this.f147096c);
            } else if (iM131768l == 26) {
                int iM132135a2 = C20657g.m132135a(c20492a, 26);
                String[] strArr = this.f147097d;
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
                this.f147097d = strArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        b[] bVarArr = this.f147095b;
        int i3 = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                b[] bVarArr2 = this.f147095b;
                if (i4 >= bVarArr2.length) {
                    break;
                }
                b bVar = bVarArr2[i4];
                if (bVar != null) {
                    c20520b.m131823b(1, bVar);
                }
                i4++;
            }
        }
        a aVar = this.f147096c;
        if (aVar != null) {
            c20520b.m131823b(2, aVar);
        }
        String[] strArr = this.f147097d;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        while (true) {
            String[] strArr2 = this.f147097d;
            if (i3 >= strArr2.length) {
                return;
            }
            String str = strArr2[i3];
            if (str != null) {
                c20520b.m131824b(3, str);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20537bg m131865b() {
        this.f147095b = b.m131867c();
        this.f147096c = null;
        this.f147097d = C20657g.f147415b;
        this.f147241a = -1;
        return this;
    }
}
