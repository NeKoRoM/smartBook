package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jg */
/* JADX INFO: loaded from: classes6.dex */
public final class C20755jg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a[] f147682b;

    /* JADX INFO: renamed from: c */
    public String f147683c;

    /* JADX INFO: renamed from: d */
    public long f147684d;

    /* JADX INFO: renamed from: e */
    public boolean f147685e;

    /* JADX INFO: renamed from: f */
    public boolean f147686f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jg$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile a[] f147687d;

        /* JADX INFO: renamed from: b */
        public String f147688b;

        /* JADX INFO: renamed from: c */
        public String[] f147689c;

        public a() {
            m132313b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m132312c() {
            if (f147687d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147687d == null) {
                            f147687d = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147687d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131807a = C20520b.m131807a(1, this.f147688b);
            String[] strArr = this.f147689c;
            if (strArr == null || strArr.length <= 0) {
                return iM131807a;
            }
            int i3 = 0;
            int iM131812a = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.f147689c;
                if (i3 >= strArr2.length) {
                    return iM131807a + iM131812a + i4;
                }
                String str = strArr2[i3];
                if (str != null) {
                    i4++;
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
                    this.f147688b = c20492a.m131767k();
                } else if (iM131768l == 18) {
                    int iM132135a = C20657g.m132135a(c20492a, 18);
                    String[] strArr = this.f147689c;
                    int length = strArr == null ? 0 : strArr.length;
                    int i3 = iM132135a + length;
                    String[] strArr2 = new String[i3];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        strArr2[length] = c20492a.m131767k();
                        c20492a.m131768l();
                        length++;
                    }
                    strArr2[length] = c20492a.m131767k();
                    this.f147689c = strArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f147688b);
            String[] strArr = this.f147689c;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.f147689c;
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
        public a m132313b() {
            this.f147688b = "";
            this.f147689c = C20657g.f147415b;
            this.f147241a = -1;
            return this;
        }
    }

    public C20755jg() {
        m132311b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        a[] aVarArr = this.f147682b;
        int i3 = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int iM131806a = 0;
            while (true) {
                a[] aVarArr2 = this.f147682b;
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
        return i3 + C20520b.m131807a(2, this.f147683c) + C20520b.m131805a(3, this.f147684d) + C20520b.m131808a(4, this.f147685e) + C20520b.m131808a(5, this.f147686f);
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
                a[] aVarArr = this.f147682b;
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
                this.f147682b = aVarArr2;
            } else if (iM131768l == 18) {
                this.f147683c = c20492a.m131767k();
            } else if (iM131768l == 24) {
                this.f147684d = c20492a.m131765i();
            } else if (iM131768l == 32) {
                this.f147685e = c20492a.m131755c();
            } else if (iM131768l == 40) {
                this.f147686f = c20492a.m131755c();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a[] aVarArr = this.f147682b;
        if (aVarArr != null && aVarArr.length > 0) {
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.f147682b;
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
        c20520b.m131824b(2, this.f147683c);
        c20520b.m131828c(3, this.f147684d);
        c20520b.m131825b(4, this.f147685e);
        c20520b.m131825b(5, this.f147686f);
    }

    /* JADX INFO: renamed from: b */
    public C20755jg m132311b() {
        this.f147682b = a.m132312c();
        this.f147683c = "";
        this.f147684d = 0L;
        this.f147685e = false;
        this.f147686f = false;
        this.f147241a = -1;
        return this;
    }
}
