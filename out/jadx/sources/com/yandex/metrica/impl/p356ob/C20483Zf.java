package com.yandex.metrica.impl.p356ob;

import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zf */
/* JADX INFO: loaded from: classes6.dex */
public final class C20483Zf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public int f146915b;

    /* JADX INFO: renamed from: c */
    public double f146916c;

    /* JADX INFO: renamed from: d */
    public byte[] f146917d;

    /* JADX INFO: renamed from: e */
    public byte[] f146918e;

    /* JADX INFO: renamed from: f */
    public byte[] f146919f;

    /* JADX INFO: renamed from: g */
    public a f146920g;

    /* JADX INFO: renamed from: h */
    public long f146921h;

    /* JADX INFO: renamed from: i */
    public boolean f146922i;

    /* JADX INFO: renamed from: j */
    public int f146923j;

    /* JADX INFO: renamed from: k */
    public int f146924k;

    /* JADX INFO: renamed from: l */
    public c f146925l;

    /* JADX INFO: renamed from: m */
    public b f146926m;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zf$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f146927b;

        /* JADX INFO: renamed from: c */
        public byte[] f146928c;

        public a() {
            m131718b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            byte[] bArr = this.f146927b;
            byte[] bArr2 = C20657g.f147417d;
            int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f146927b) : 0;
            return !Arrays.equals(this.f146928c, bArr2) ? iM131809a + C20520b.m131809a(2, this.f146928c) : iM131809a;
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
                    this.f146927b = c20492a.m131756d();
                } else if (iM131768l == 18) {
                    this.f146928c = c20492a.m131756d();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            byte[] bArr = this.f146927b;
            byte[] bArr2 = C20657g.f147417d;
            if (!Arrays.equals(bArr, bArr2)) {
                c20520b.m131826b(1, this.f146927b);
            }
            if (Arrays.equals(this.f146928c, bArr2)) {
                return;
            }
            c20520b.m131826b(2, this.f146928c);
        }

        /* JADX INFO: renamed from: b */
        public a m131718b() {
            byte[] bArr = C20657g.f147417d;
            this.f146927b = bArr;
            this.f146928c = bArr;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zf$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public boolean f146929b;

        /* JADX INFO: renamed from: c */
        public C28384b f146930c;

        /* JADX INFO: renamed from: d */
        public a f146931d;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zf$b$a */
        /* JADX INFO: loaded from: classes6.dex */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: b */
            public long f146932b;

            /* JADX INFO: renamed from: c */
            public C28384b f146933c;

            /* JADX INFO: renamed from: d */
            public int f146934d;

            /* JADX INFO: renamed from: e */
            public byte[] f146935e;

            public a() {
                m131720b();
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                long j3 = this.f146932b;
                int iM131805a = j3 != 0 ? C20520b.m131805a(1, j3) : 0;
                C28384b c28384b = this.f146933c;
                if (c28384b != null) {
                    iM131805a += C20520b.m131806a(2, c28384b);
                }
                int i3 = this.f146934d;
                if (i3 != 0) {
                    iM131805a += C20520b.m131818c(3, i3);
                }
                return !Arrays.equals(this.f146935e, C20657g.f147417d) ? iM131805a + C20520b.m131809a(4, this.f146935e) : iM131805a;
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
                        this.f146932b = c20492a.m131765i();
                    } else if (iM131768l == 18) {
                        if (this.f146933c == null) {
                            this.f146933c = new C28384b();
                        }
                        c20492a.m131751a(this.f146933c);
                    } else if (iM131768l == 24) {
                        this.f146934d = c20492a.m131764h();
                    } else if (iM131768l == 34) {
                        this.f146935e = c20492a.m131756d();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                long j3 = this.f146932b;
                if (j3 != 0) {
                    c20520b.m131828c(1, j3);
                }
                C28384b c28384b = this.f146933c;
                if (c28384b != null) {
                    c20520b.m131823b(2, c28384b);
                }
                int i3 = this.f146934d;
                if (i3 != 0) {
                    c20520b.m131835f(3, i3);
                }
                if (Arrays.equals(this.f146935e, C20657g.f147417d)) {
                    return;
                }
                c20520b.m131826b(4, this.f146935e);
            }

            /* JADX INFO: renamed from: b */
            public a m131720b() {
                this.f146932b = 0L;
                this.f146933c = null;
                this.f146934d = 0;
                this.f146935e = C20657g.f147417d;
                this.f147241a = -1;
                return this;
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zf$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class C28384b extends AbstractC20603e {

            /* JADX INFO: renamed from: b */
            public int f146936b;

            /* JADX INFO: renamed from: c */
            public int f146937c;

            public C28384b() {
                m131721b();
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                int i3 = this.f146936b;
                int iM131818c = i3 != 0 ? C20520b.m131818c(1, i3) : 0;
                int i4 = this.f146937c;
                return i4 != 0 ? iM131818c + C20520b.m131804a(2, i4) : iM131818c;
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
                        this.f146936b = c20492a.m131764h();
                    } else if (iM131768l == 16) {
                        int iM131764h = c20492a.m131764h();
                        if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3 || iM131764h == 4) {
                            this.f146937c = iM131764h;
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
                int i3 = this.f146936b;
                if (i3 != 0) {
                    c20520b.m131835f(1, i3);
                }
                int i4 = this.f146937c;
                if (i4 != 0) {
                    c20520b.m131830d(2, i4);
                }
            }

            /* JADX INFO: renamed from: b */
            public C28384b m131721b() {
                this.f146936b = 0;
                this.f146937c = 0;
                this.f147241a = -1;
                return this;
            }
        }

        public b() {
            m131719b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            boolean z2 = this.f146929b;
            int iM131808a = z2 ? C20520b.m131808a(1, z2) : 0;
            C28384b c28384b = this.f146930c;
            if (c28384b != null) {
                iM131808a += C20520b.m131806a(2, c28384b);
            }
            a aVar = this.f146931d;
            return aVar != null ? iM131808a + C20520b.m131806a(3, aVar) : iM131808a;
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
                    this.f146929b = c20492a.m131755c();
                } else if (iM131768l == 18) {
                    if (this.f146930c == null) {
                        this.f146930c = new C28384b();
                    }
                    c20492a.m131751a(this.f146930c);
                } else if (iM131768l == 26) {
                    if (this.f146931d == null) {
                        this.f146931d = new a();
                    }
                    c20492a.m131751a(this.f146931d);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            boolean z2 = this.f146929b;
            if (z2) {
                c20520b.m131825b(1, z2);
            }
            C28384b c28384b = this.f146930c;
            if (c28384b != null) {
                c20520b.m131823b(2, c28384b);
            }
            a aVar = this.f146931d;
            if (aVar != null) {
                c20520b.m131823b(3, aVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public b m131719b() {
            this.f146929b = false;
            this.f146930c = null;
            this.f146931d = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zf$c */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class c extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f146938b;

        /* JADX INFO: renamed from: c */
        public long f146939c;

        /* JADX INFO: renamed from: d */
        public int f146940d;

        /* JADX INFO: renamed from: e */
        public byte[] f146941e;

        /* JADX INFO: renamed from: f */
        public long f146942f;

        public c() {
            m131722b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            byte[] bArr = this.f146938b;
            byte[] bArr2 = C20657g.f147417d;
            int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f146938b) : 0;
            long j3 = this.f146939c;
            if (j3 != 0) {
                iM131809a += C20520b.m131816b(2, j3);
            }
            int i3 = this.f146940d;
            if (i3 != 0) {
                iM131809a += C20520b.m131804a(3, i3);
            }
            if (!Arrays.equals(this.f146941e, bArr2)) {
                iM131809a += C20520b.m131809a(4, this.f146941e);
            }
            long j4 = this.f146942f;
            return j4 != 0 ? iM131809a + C20520b.m131816b(5, j4) : iM131809a;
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
                    this.f146938b = c20492a.m131756d();
                } else if (iM131768l == 16) {
                    this.f146939c = c20492a.m131765i();
                } else if (iM131768l == 24) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2) {
                        this.f146940d = iM131764h;
                    }
                } else if (iM131768l == 34) {
                    this.f146941e = c20492a.m131756d();
                } else if (iM131768l == 40) {
                    this.f146942f = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            byte[] bArr = this.f146938b;
            byte[] bArr2 = C20657g.f147417d;
            if (!Arrays.equals(bArr, bArr2)) {
                c20520b.m131826b(1, this.f146938b);
            }
            long j3 = this.f146939c;
            if (j3 != 0) {
                c20520b.m131834e(2, j3);
            }
            int i3 = this.f146940d;
            if (i3 != 0) {
                c20520b.m131830d(3, i3);
            }
            if (!Arrays.equals(this.f146941e, bArr2)) {
                c20520b.m131826b(4, this.f146941e);
            }
            long j4 = this.f146942f;
            if (j4 != 0) {
                c20520b.m131834e(5, j4);
            }
        }

        /* JADX INFO: renamed from: b */
        public c m131722b() {
            byte[] bArr = C20657g.f147417d;
            this.f146938b = bArr;
            this.f146939c = 0L;
            this.f146940d = 0;
            this.f146941e = bArr;
            this.f146942f = 0L;
            this.f147241a = -1;
            return this;
        }
    }

    public C20483Zf() {
        m131717b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int i3 = this.f146915b;
        int iM131818c = i3 != 1 ? C20520b.m131818c(1, i3) : 0;
        if (Double.doubleToLongBits(this.f146916c) != Double.doubleToLongBits(0.0d)) {
            iM131818c += C20520b.m131803a(2, this.f146916c);
        }
        int iM131809a = iM131818c + C20520b.m131809a(3, this.f146917d);
        byte[] bArr = this.f146918e;
        byte[] bArr2 = C20657g.f147417d;
        if (!Arrays.equals(bArr, bArr2)) {
            iM131809a += C20520b.m131809a(4, this.f146918e);
        }
        if (!Arrays.equals(this.f146919f, bArr2)) {
            iM131809a += C20520b.m131809a(5, this.f146919f);
        }
        a aVar = this.f146920g;
        if (aVar != null) {
            iM131809a += C20520b.m131806a(6, aVar);
        }
        long j3 = this.f146921h;
        if (j3 != 0) {
            iM131809a += C20520b.m131805a(7, j3);
        }
        boolean z2 = this.f146922i;
        if (z2) {
            iM131809a += C20520b.m131808a(8, z2);
        }
        int i4 = this.f146923j;
        if (i4 != 0) {
            iM131809a += C20520b.m131804a(9, i4);
        }
        int i5 = this.f146924k;
        if (i5 != 1) {
            iM131809a += C20520b.m131804a(10, i5);
        }
        c cVar = this.f146925l;
        if (cVar != null) {
            iM131809a += C20520b.m131806a(11, cVar);
        }
        b bVar = this.f146926m;
        return bVar != null ? iM131809a + C20520b.m131806a(12, bVar) : iM131809a;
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
                    this.f146915b = c20492a.m131764h();
                    break;
                case 17:
                    this.f146916c = Double.longBitsToDouble(c20492a.m131762g());
                    break;
                case 26:
                    this.f146917d = c20492a.m131756d();
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    this.f146918e = c20492a.m131756d();
                    break;
                case 42:
                    this.f146919f = c20492a.m131756d();
                    break;
                case 50:
                    if (this.f146920g == null) {
                        this.f146920g = new a();
                    }
                    c20492a.m131751a(this.f146920g);
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    this.f146921h = c20492a.m131765i();
                    break;
                case 64:
                    this.f146922i = c20492a.m131755c();
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2) {
                        this.f146923j = iM131764h;
                    }
                    break;
                case 80:
                    int iM131764h2 = c20492a.m131764h();
                    if (iM131764h2 == 1 || iM131764h2 == 2) {
                        this.f146924k = iM131764h2;
                    }
                    break;
                case 90:
                    if (this.f146925l == null) {
                        this.f146925l = new c();
                    }
                    c20492a.m131751a(this.f146925l);
                    break;
                case 98:
                    if (this.f146926m == null) {
                        this.f146926m = new b();
                    }
                    c20492a.m131751a(this.f146926m);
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
        int i3 = this.f146915b;
        if (i3 != 1) {
            c20520b.m131835f(1, i3);
        }
        if (Double.doubleToLongBits(this.f146916c) != Double.doubleToLongBits(0.0d)) {
            c20520b.m131822b(2, this.f146916c);
        }
        c20520b.m131826b(3, this.f146917d);
        byte[] bArr = this.f146918e;
        byte[] bArr2 = C20657g.f147417d;
        if (!Arrays.equals(bArr, bArr2)) {
            c20520b.m131826b(4, this.f146918e);
        }
        if (!Arrays.equals(this.f146919f, bArr2)) {
            c20520b.m131826b(5, this.f146919f);
        }
        a aVar = this.f146920g;
        if (aVar != null) {
            c20520b.m131823b(6, aVar);
        }
        long j3 = this.f146921h;
        if (j3 != 0) {
            c20520b.m131828c(7, j3);
        }
        boolean z2 = this.f146922i;
        if (z2) {
            c20520b.m131825b(8, z2);
        }
        int i4 = this.f146923j;
        if (i4 != 0) {
            c20520b.m131830d(9, i4);
        }
        int i5 = this.f146924k;
        if (i5 != 1) {
            c20520b.m131830d(10, i5);
        }
        c cVar = this.f146925l;
        if (cVar != null) {
            c20520b.m131823b(11, cVar);
        }
        b bVar = this.f146926m;
        if (bVar != null) {
            c20520b.m131823b(12, bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20483Zf m131717b() {
        this.f146915b = 1;
        this.f146916c = 0.0d;
        byte[] bArr = C20657g.f147417d;
        this.f146917d = bArr;
        this.f146918e = bArr;
        this.f146919f = bArr;
        this.f146920g = null;
        this.f146921h = 0L;
        this.f146922i = false;
        this.f146923j = 0;
        this.f146924k = 1;
        this.f146925l = null;
        this.f146926m = null;
        this.f147241a = -1;
        return this;
    }
}
