package com.yandex.metrica.impl.p356ob;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Uf */
/* JADX INFO: loaded from: classes3.dex */
public final class C20358Uf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public b[] f146414b;

    /* JADX INFO: renamed from: c */
    public a[] f146415c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Uf$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: i */
        private static volatile a[] f146416i;

        /* JADX INFO: renamed from: b */
        public long f146417b;

        /* JADX INFO: renamed from: c */
        public long f146418c;

        /* JADX INFO: renamed from: d */
        public C20333Tf[] f146419d;

        /* JADX INFO: renamed from: e */
        public C20408Wf[] f146420e;

        /* JADX INFO: renamed from: f */
        public long f146421f;

        /* JADX INFO: renamed from: g */
        public int f146422g;

        /* JADX INFO: renamed from: h */
        public int f146423h;

        public a() {
            m131448b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m131447c() {
            if (f146416i == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146416i == null) {
                            f146416i = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146416i;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131816b = C20520b.m131816b(1, this.f146417b) + C20520b.m131816b(2, this.f146418c);
            C20333Tf[] c20333TfArr = this.f146419d;
            int i3 = 0;
            if (c20333TfArr != null && c20333TfArr.length > 0) {
                int i4 = 0;
                while (true) {
                    C20333Tf[] c20333TfArr2 = this.f146419d;
                    if (i4 >= c20333TfArr2.length) {
                        break;
                    }
                    C20333Tf c20333Tf = c20333TfArr2[i4];
                    if (c20333Tf != null) {
                        iM131816b += C20520b.m131806a(3, c20333Tf);
                    }
                    i4++;
                }
            }
            C20408Wf[] c20408WfArr = this.f146420e;
            if (c20408WfArr != null && c20408WfArr.length > 0) {
                while (true) {
                    C20408Wf[] c20408WfArr2 = this.f146420e;
                    if (i3 >= c20408WfArr2.length) {
                        break;
                    }
                    C20408Wf c20408Wf = c20408WfArr2[i3];
                    if (c20408Wf != null) {
                        iM131816b += C20520b.m131806a(4, c20408Wf);
                    }
                    i3++;
                }
            }
            long j3 = this.f146421f;
            if (j3 != 0) {
                iM131816b += C20520b.m131816b(5, j3);
            }
            int i5 = this.f146422g;
            if (i5 != 0) {
                iM131816b += C20520b.m131804a(6, i5);
            }
            int i6 = this.f146423h;
            return i6 != 0 ? iM131816b + C20520b.m131804a(7, i6) : iM131816b;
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
                    this.f146417b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f146418c = c20492a.m131765i();
                } else if (iM131768l == 26) {
                    int iM132135a = C20657g.m132135a(c20492a, 26);
                    C20333Tf[] c20333TfArr = this.f146419d;
                    int length = c20333TfArr == null ? 0 : c20333TfArr.length;
                    int i3 = iM132135a + length;
                    C20333Tf[] c20333TfArr2 = new C20333Tf[i3];
                    if (length != 0) {
                        System.arraycopy(c20333TfArr, 0, c20333TfArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        C20333Tf c20333Tf = new C20333Tf();
                        c20333TfArr2[length] = c20333Tf;
                        c20492a.m131751a(c20333Tf);
                        c20492a.m131768l();
                        length++;
                    }
                    C20333Tf c20333Tf2 = new C20333Tf();
                    c20333TfArr2[length] = c20333Tf2;
                    c20492a.m131751a(c20333Tf2);
                    this.f146419d = c20333TfArr2;
                } else if (iM131768l == 34) {
                    int iM132135a2 = C20657g.m132135a(c20492a, 34);
                    C20408Wf[] c20408WfArr = this.f146420e;
                    int length2 = c20408WfArr == null ? 0 : c20408WfArr.length;
                    int i4 = iM132135a2 + length2;
                    C20408Wf[] c20408WfArr2 = new C20408Wf[i4];
                    if (length2 != 0) {
                        System.arraycopy(c20408WfArr, 0, c20408WfArr2, 0, length2);
                    }
                    while (length2 < i4 - 1) {
                        C20408Wf c20408Wf = new C20408Wf();
                        c20408WfArr2[length2] = c20408Wf;
                        c20492a.m131751a(c20408Wf);
                        c20492a.m131768l();
                        length2++;
                    }
                    C20408Wf c20408Wf2 = new C20408Wf();
                    c20408WfArr2[length2] = c20408Wf2;
                    c20492a.m131751a(c20408Wf2);
                    this.f146420e = c20408WfArr2;
                } else if (iM131768l == 40) {
                    this.f146421f = c20492a.m131765i();
                } else if (iM131768l == 48) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3 || iM131764h == 4) {
                        this.f146422g = iM131764h;
                    }
                } else if (iM131768l == 56) {
                    int iM131764h2 = c20492a.m131764h();
                    if (iM131764h2 == 0 || iM131764h2 == 1 || iM131764h2 == 2 || iM131764h2 == 3) {
                        this.f146423h = iM131764h2;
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
            c20520b.m131834e(1, this.f146417b);
            c20520b.m131834e(2, this.f146418c);
            C20333Tf[] c20333TfArr = this.f146419d;
            int i3 = 0;
            if (c20333TfArr != null && c20333TfArr.length > 0) {
                int i4 = 0;
                while (true) {
                    C20333Tf[] c20333TfArr2 = this.f146419d;
                    if (i4 >= c20333TfArr2.length) {
                        break;
                    }
                    C20333Tf c20333Tf = c20333TfArr2[i4];
                    if (c20333Tf != null) {
                        c20520b.m131823b(3, c20333Tf);
                    }
                    i4++;
                }
            }
            C20408Wf[] c20408WfArr = this.f146420e;
            if (c20408WfArr != null && c20408WfArr.length > 0) {
                while (true) {
                    C20408Wf[] c20408WfArr2 = this.f146420e;
                    if (i3 >= c20408WfArr2.length) {
                        break;
                    }
                    C20408Wf c20408Wf = c20408WfArr2[i3];
                    if (c20408Wf != null) {
                        c20520b.m131823b(4, c20408Wf);
                    }
                    i3++;
                }
            }
            long j3 = this.f146421f;
            if (j3 != 0) {
                c20520b.m131834e(5, j3);
            }
            int i5 = this.f146422g;
            if (i5 != 0) {
                c20520b.m131830d(6, i5);
            }
            int i6 = this.f146423h;
            if (i6 != 0) {
                c20520b.m131830d(7, i6);
            }
        }

        /* JADX INFO: renamed from: b */
        public a m131448b() {
            this.f146417b = 0L;
            this.f146418c = 0L;
            this.f146419d = C20333Tf.m131370c();
            this.f146420e = C20408Wf.m131564c();
            this.f146421f = 0L;
            this.f146422g = 0;
            this.f146423h = 0;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Uf$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: o */
        private static volatile b[] f146424o;

        /* JADX INFO: renamed from: b */
        public long f146425b;

        /* JADX INFO: renamed from: c */
        public long f146426c;

        /* JADX INFO: renamed from: d */
        public long f146427d;

        /* JADX INFO: renamed from: e */
        public double f146428e;

        /* JADX INFO: renamed from: f */
        public double f146429f;

        /* JADX INFO: renamed from: g */
        public int f146430g;

        /* JADX INFO: renamed from: h */
        public int f146431h;

        /* JADX INFO: renamed from: i */
        public int f146432i;

        /* JADX INFO: renamed from: j */
        public int f146433j;

        /* JADX INFO: renamed from: k */
        public int f146434k;

        /* JADX INFO: renamed from: l */
        public int f146435l;

        /* JADX INFO: renamed from: m */
        public long f146436m;

        /* JADX INFO: renamed from: n */
        public int f146437n;

        public b() {
            m131450b();
        }

        /* JADX INFO: renamed from: c */
        public static b[] m131449c() {
            if (f146424o == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146424o == null) {
                            f146424o = new b[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146424o;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131816b = C20520b.m131816b(1, this.f146425b) + C20520b.m131816b(2, this.f146426c);
            long j3 = this.f146427d;
            if (j3 != 0) {
                iM131816b += C20520b.m131816b(3, j3);
            }
            int iM131803a = iM131816b + C20520b.m131803a(4, this.f146428e) + C20520b.m131803a(5, this.f146429f);
            int i3 = this.f146430g;
            if (i3 != 0) {
                iM131803a += C20520b.m131818c(6, i3);
            }
            int i4 = this.f146431h;
            if (i4 != 0) {
                iM131803a += C20520b.m131818c(7, i4);
            }
            int i5 = this.f146432i;
            if (i5 != 0) {
                iM131803a += C20520b.m131818c(8, i5);
            }
            int i6 = this.f146433j;
            if (i6 != 0) {
                iM131803a += C20520b.m131804a(9, i6);
            }
            int i7 = this.f146434k;
            if (i7 != 0) {
                iM131803a += C20520b.m131804a(10, i7);
            }
            int i8 = this.f146435l;
            if (i8 != 0) {
                iM131803a += C20520b.m131804a(11, i8);
            }
            long j4 = this.f146436m;
            if (j4 != 0) {
                iM131803a += C20520b.m131816b(12, j4);
            }
            int i9 = this.f146437n;
            return i9 != 0 ? iM131803a + C20520b.m131804a(13, i9) : iM131803a;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
            while (true) {
                int iM131768l = c20492a.m131768l();
                switch (iM131768l) {
                    case 0:
                        break;
                    case 8:
                        this.f146425b = c20492a.m131765i();
                        break;
                    case 16:
                        this.f146426c = c20492a.m131765i();
                        break;
                    case 24:
                        this.f146427d = c20492a.m131765i();
                        break;
                    case 33:
                        this.f146428e = Double.longBitsToDouble(c20492a.m131762g());
                        break;
                    case 41:
                        this.f146429f = Double.longBitsToDouble(c20492a.m131762g());
                        break;
                    case 48:
                        this.f146430g = c20492a.m131764h();
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        this.f146431h = c20492a.m131764h();
                        break;
                    case 64:
                        this.f146432i = c20492a.m131764h();
                        break;
                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        this.f146433j = c20492a.m131764h();
                        break;
                    case 80:
                        int iM131764h = c20492a.m131764h();
                        if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                            this.f146434k = iM131764h;
                        }
                        break;
                    case 88:
                        int iM131764h2 = c20492a.m131764h();
                        if (iM131764h2 == 0 || iM131764h2 == 1 || iM131764h2 == 2 || iM131764h2 == 3) {
                            this.f146435l = iM131764h2;
                        }
                        break;
                    case 96:
                        this.f146436m = c20492a.m131765i();
                        break;
                    case 104:
                        int iM131764h3 = c20492a.m131764h();
                        if (iM131764h3 == 0 || iM131764h3 == 1 || iM131764h3 == 2 || iM131764h3 == 3 || iM131764h3 == 4) {
                            this.f146437n = iM131764h3;
                        }
                        break;
                    default:
                        if (!c20492a.m131761f(iM131768l)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131834e(1, this.f146425b);
            c20520b.m131834e(2, this.f146426c);
            long j3 = this.f146427d;
            if (j3 != 0) {
                c20520b.m131834e(3, j3);
            }
            c20520b.m131822b(4, this.f146428e);
            c20520b.m131822b(5, this.f146429f);
            int i3 = this.f146430g;
            if (i3 != 0) {
                c20520b.m131835f(6, i3);
            }
            int i4 = this.f146431h;
            if (i4 != 0) {
                c20520b.m131835f(7, i4);
            }
            int i5 = this.f146432i;
            if (i5 != 0) {
                c20520b.m131835f(8, i5);
            }
            int i6 = this.f146433j;
            if (i6 != 0) {
                c20520b.m131830d(9, i6);
            }
            int i7 = this.f146434k;
            if (i7 != 0) {
                c20520b.m131830d(10, i7);
            }
            int i8 = this.f146435l;
            if (i8 != 0) {
                c20520b.m131830d(11, i8);
            }
            long j4 = this.f146436m;
            if (j4 != 0) {
                c20520b.m131834e(12, j4);
            }
            int i9 = this.f146437n;
            if (i9 != 0) {
                c20520b.m131830d(13, i9);
            }
        }

        /* JADX INFO: renamed from: b */
        public b m131450b() {
            this.f146425b = 0L;
            this.f146426c = 0L;
            this.f146427d = 0L;
            this.f146428e = 0.0d;
            this.f146429f = 0.0d;
            this.f146430g = 0;
            this.f146431h = 0;
            this.f146432i = 0;
            this.f146433j = 0;
            this.f146434k = 0;
            this.f146435l = 0;
            this.f146436m = 0L;
            this.f146437n = 0;
            this.f147241a = -1;
            return this;
        }
    }

    public C20358Uf() {
        m131446b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131806a;
        b[] bVarArr = this.f146414b;
        int i3 = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i4 = 0;
            iM131806a = 0;
            while (true) {
                b[] bVarArr2 = this.f146414b;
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
        a[] aVarArr = this.f146415c;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.f146415c;
                if (i3 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i3];
                if (aVar != null) {
                    iM131806a += C20520b.m131806a(2, aVar);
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
                int iM132135a = C20657g.m132135a(c20492a, 10);
                b[] bVarArr = this.f146414b;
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
                this.f146414b = bVarArr2;
            } else if (iM131768l == 18) {
                int iM132135a2 = C20657g.m132135a(c20492a, 18);
                a[] aVarArr = this.f146415c;
                int length2 = aVarArr == null ? 0 : aVarArr.length;
                int i4 = iM132135a2 + length2;
                a[] aVarArr2 = new a[i4];
                if (length2 != 0) {
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length2);
                }
                while (length2 < i4 - 1) {
                    a aVar = new a();
                    aVarArr2[length2] = aVar;
                    c20492a.m131751a(aVar);
                    c20492a.m131768l();
                    length2++;
                }
                a aVar2 = new a();
                aVarArr2[length2] = aVar2;
                c20492a.m131751a(aVar2);
                this.f146415c = aVarArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        b[] bVarArr = this.f146414b;
        int i3 = 0;
        if (bVarArr != null && bVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                b[] bVarArr2 = this.f146414b;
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
        a[] aVarArr = this.f146415c;
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        while (true) {
            a[] aVarArr2 = this.f146415c;
            if (i3 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i3];
            if (aVar != null) {
                c20520b.m131823b(2, aVar);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20358Uf m131446b() {
        this.f146414b = b.m131449c();
        this.f146415c = a.m131447c();
        this.f147241a = -1;
        return this;
    }
}
