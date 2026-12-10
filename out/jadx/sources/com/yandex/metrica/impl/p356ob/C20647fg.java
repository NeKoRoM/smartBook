package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fg */
/* JADX INFO: loaded from: classes2.dex */
public final class C20647fg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public a[] f147396b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fg$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile a[] f147397d;

        /* JADX INFO: renamed from: b */
        public String f147398b;

        /* JADX INFO: renamed from: c */
        public boolean f147399c;

        public a() {
            m132119b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m132118c() {
            if (f147397d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147397d == null) {
                            f147397d = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147397d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131807a(1, this.f147398b) + C20520b.m131808a(2, this.f147399c);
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
                    this.f147398b = c20492a.m131767k();
                } else if (iM131768l == 16) {
                    this.f147399c = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f147398b);
            c20520b.m131825b(2, this.f147399c);
        }

        /* JADX INFO: renamed from: b */
        public a m132119b() {
            this.f147398b = "";
            this.f147399c = false;
            this.f147241a = -1;
            return this;
        }
    }

    public C20647fg() {
        m132117b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        a[] aVarArr = this.f147396b;
        int i3 = 0;
        if (aVarArr == null || aVarArr.length <= 0) {
            return 0;
        }
        int iM131806a = 0;
        while (true) {
            a[] aVarArr2 = this.f147396b;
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
                a[] aVarArr = this.f147396b;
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
                this.f147396b = aVarArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        a[] aVarArr = this.f147396b;
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            a[] aVarArr2 = this.f147396b;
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
    public C20647fg m132117b() {
        this.f147396b = a.m132118c();
        this.f147241a = -1;
        return this;
    }
}
