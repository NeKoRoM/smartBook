package com.yandex.metrica.impl.p356ob;

import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf */
/* JADX INFO: loaded from: classes2.dex */
public final class C20383Vf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public d[] f146495b;

    /* JADX INFO: renamed from: c */
    public c f146496c;

    /* JADX INFO: renamed from: d */
    public a[] f146497d;

    /* JADX INFO: renamed from: e */
    public e[] f146498e;

    /* JADX INFO: renamed from: f */
    public String[] f146499f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile a[] f146500d;

        /* JADX INFO: renamed from: b */
        public String f146501b;

        /* JADX INFO: renamed from: c */
        public String f146502c;

        public a() {
            m131485b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m131484c() {
            if (f146500d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146500d == null) {
                            f146500d = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146500d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131807a(1, this.f146501b) + C20520b.m131807a(2, this.f146502c);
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
                    this.f146501b = c20492a.m131767k();
                } else if (iM131768l == 18) {
                    this.f146502c = c20492a.m131767k();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f146501b);
            c20520b.m131824b(2, this.f146502c);
        }

        /* JADX INFO: renamed from: b */
        public a m131485b() {
            this.f146501b = "";
            this.f146502c = "";
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public double f146503b;

        /* JADX INFO: renamed from: c */
        public double f146504c;

        /* JADX INFO: renamed from: d */
        public long f146505d;

        /* JADX INFO: renamed from: e */
        public int f146506e;

        /* JADX INFO: renamed from: f */
        public int f146507f;

        /* JADX INFO: renamed from: g */
        public int f146508g;

        /* JADX INFO: renamed from: h */
        public int f146509h;

        /* JADX INFO: renamed from: i */
        public int f146510i;

        /* JADX INFO: renamed from: j */
        public String f146511j;

        public b() {
            m131486b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131803a = C20520b.m131803a(1, this.f146503b) + C20520b.m131803a(2, this.f146504c);
            long j3 = this.f146505d;
            if (j3 != 0) {
                iM131803a += C20520b.m131816b(3, j3);
            }
            int i3 = this.f146506e;
            if (i3 != 0) {
                iM131803a += C20520b.m131818c(4, i3);
            }
            int i4 = this.f146507f;
            if (i4 != 0) {
                iM131803a += C20520b.m131818c(5, i4);
            }
            int i5 = this.f146508g;
            if (i5 != 0) {
                iM131803a += C20520b.m131818c(6, i5);
            }
            int i6 = this.f146509h;
            if (i6 != 0) {
                iM131803a += C20520b.m131804a(7, i6);
            }
            int i7 = this.f146510i;
            if (i7 != 0) {
                iM131803a += C20520b.m131804a(8, i7);
            }
            return !this.f146511j.equals("") ? iM131803a + C20520b.m131807a(9, this.f146511j) : iM131803a;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
            while (true) {
                int iM131768l = c20492a.m131768l();
                if (iM131768l == 0) {
                    break;
                }
                if (iM131768l == 9) {
                    this.f146503b = Double.longBitsToDouble(c20492a.m131762g());
                } else if (iM131768l == 17) {
                    this.f146504c = Double.longBitsToDouble(c20492a.m131762g());
                } else if (iM131768l == 24) {
                    this.f146505d = c20492a.m131765i();
                } else if (iM131768l == 32) {
                    this.f146506e = c20492a.m131764h();
                } else if (iM131768l == 40) {
                    this.f146507f = c20492a.m131764h();
                } else if (iM131768l == 48) {
                    this.f146508g = c20492a.m131764h();
                } else if (iM131768l == 56) {
                    this.f146509h = c20492a.m131764h();
                } else if (iM131768l == 64) {
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2) {
                        this.f146510i = iM131764h;
                    }
                } else if (iM131768l == 74) {
                    this.f146511j = c20492a.m131767k();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131822b(1, this.f146503b);
            c20520b.m131822b(2, this.f146504c);
            long j3 = this.f146505d;
            if (j3 != 0) {
                c20520b.m131834e(3, j3);
            }
            int i3 = this.f146506e;
            if (i3 != 0) {
                c20520b.m131835f(4, i3);
            }
            int i4 = this.f146507f;
            if (i4 != 0) {
                c20520b.m131835f(5, i4);
            }
            int i5 = this.f146508g;
            if (i5 != 0) {
                c20520b.m131835f(6, i5);
            }
            int i6 = this.f146509h;
            if (i6 != 0) {
                c20520b.m131830d(7, i6);
            }
            int i7 = this.f146510i;
            if (i7 != 0) {
                c20520b.m131830d(8, i7);
            }
            if (this.f146511j.equals("")) {
                return;
            }
            c20520b.m131824b(9, this.f146511j);
        }

        /* JADX INFO: renamed from: b */
        public b m131486b() {
            this.f146503b = 0.0d;
            this.f146504c = 0.0d;
            this.f146505d = 0L;
            this.f146506e = 0;
            this.f146507f = 0;
            this.f146508g = 0;
            this.f146509h = 0;
            this.f146510i = 0;
            this.f146511j = "";
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$c */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class c extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public String f146512b;

        /* JADX INFO: renamed from: c */
        public String f146513c;

        /* JADX INFO: renamed from: d */
        public String f146514d;

        /* JADX INFO: renamed from: e */
        public int f146515e;

        /* JADX INFO: renamed from: f */
        public String f146516f;

        /* JADX INFO: renamed from: g */
        public String f146517g;

        /* JADX INFO: renamed from: h */
        public boolean f146518h;

        /* JADX INFO: renamed from: i */
        public int f146519i;

        /* JADX INFO: renamed from: j */
        public String f146520j;

        /* JADX INFO: renamed from: k */
        public String f146521k;

        /* JADX INFO: renamed from: l */
        public int f146522l;

        /* JADX INFO: renamed from: m */
        public a[] f146523m;

        /* JADX INFO: renamed from: n */
        public String f146524n;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$c$a */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile a[] f146525d;

            /* JADX INFO: renamed from: b */
            public String f146526b;

            /* JADX INFO: renamed from: c */
            public long f146527c;

            public a() {
                m131489b();
            }

            /* JADX INFO: renamed from: c */
            public static a[] m131488c() {
                if (f146525d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f146525d == null) {
                                f146525d = new a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f146525d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                return C20520b.m131807a(1, this.f146526b) + C20520b.m131816b(2, this.f146527c);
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
                        this.f146526b = c20492a.m131767k();
                    } else if (iM131768l == 16) {
                        this.f146527c = c20492a.m131765i();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                c20520b.m131824b(1, this.f146526b);
                c20520b.m131834e(2, this.f146527c);
            }

            /* JADX INFO: renamed from: b */
            public a m131489b() {
                this.f146526b = "";
                this.f146527c = 0L;
                this.f147241a = -1;
                return this;
            }
        }

        public c() {
            m131487b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int i3 = 0;
            int iM131807a = !this.f146512b.equals("") ? C20520b.m131807a(1, this.f146512b) : 0;
            if (!this.f146513c.equals("")) {
                iM131807a += C20520b.m131807a(2, this.f146513c);
            }
            if (!this.f146514d.equals("")) {
                iM131807a += C20520b.m131807a(4, this.f146514d);
            }
            int i4 = this.f146515e;
            if (i4 != 0) {
                iM131807a += C20520b.m131818c(5, i4);
            }
            if (!this.f146516f.equals("")) {
                iM131807a += C20520b.m131807a(10, this.f146516f);
            }
            if (!this.f146517g.equals("")) {
                iM131807a += C20520b.m131807a(15, this.f146517g);
            }
            boolean z2 = this.f146518h;
            if (z2) {
                iM131807a += C20520b.m131808a(17, z2);
            }
            int i5 = this.f146519i;
            if (i5 != 0) {
                iM131807a += C20520b.m131818c(18, i5);
            }
            if (!this.f146520j.equals("")) {
                iM131807a += C20520b.m131807a(19, this.f146520j);
            }
            if (!this.f146521k.equals("")) {
                iM131807a += C20520b.m131807a(21, this.f146521k);
            }
            int i6 = this.f146522l;
            if (i6 != 0) {
                iM131807a += C20520b.m131818c(22, i6);
            }
            a[] aVarArr = this.f146523m;
            if (aVarArr != null && aVarArr.length > 0) {
                while (true) {
                    a[] aVarArr2 = this.f146523m;
                    if (i3 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i3];
                    if (aVar != null) {
                        iM131807a += C20520b.m131806a(23, aVar);
                    }
                    i3++;
                }
            }
            return !this.f146524n.equals("") ? iM131807a + C20520b.m131807a(24, this.f146524n) : iM131807a;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
            while (true) {
                int iM131768l = c20492a.m131768l();
                switch (iM131768l) {
                    case 0:
                        break;
                    case 10:
                        this.f146512b = c20492a.m131767k();
                        break;
                    case 18:
                        this.f146513c = c20492a.m131767k();
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        this.f146514d = c20492a.m131767k();
                        break;
                    case 40:
                        this.f146515e = c20492a.m131764h();
                        break;
                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                        this.f146516f = c20492a.m131767k();
                        break;
                    case 122:
                        this.f146517g = c20492a.m131767k();
                        break;
                    case 136:
                        this.f146518h = c20492a.m131755c();
                        break;
                    case 144:
                        this.f146519i = c20492a.m131764h();
                        break;
                    case 154:
                        this.f146520j = c20492a.m131767k();
                        break;
                    case 170:
                        this.f146521k = c20492a.m131767k();
                        break;
                    case 176:
                        this.f146522l = c20492a.m131764h();
                        break;
                    case 186:
                        int iM132135a = C20657g.m132135a(c20492a, 186);
                        a[] aVarArr = this.f146523m;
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
                        this.f146523m = aVarArr2;
                        break;
                    case 194:
                        this.f146524n = c20492a.m131767k();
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
            if (!this.f146512b.equals("")) {
                c20520b.m131824b(1, this.f146512b);
            }
            if (!this.f146513c.equals("")) {
                c20520b.m131824b(2, this.f146513c);
            }
            if (!this.f146514d.equals("")) {
                c20520b.m131824b(4, this.f146514d);
            }
            int i3 = this.f146515e;
            if (i3 != 0) {
                c20520b.m131835f(5, i3);
            }
            if (!this.f146516f.equals("")) {
                c20520b.m131824b(10, this.f146516f);
            }
            if (!this.f146517g.equals("")) {
                c20520b.m131824b(15, this.f146517g);
            }
            boolean z2 = this.f146518h;
            if (z2) {
                c20520b.m131825b(17, z2);
            }
            int i4 = this.f146519i;
            if (i4 != 0) {
                c20520b.m131835f(18, i4);
            }
            if (!this.f146520j.equals("")) {
                c20520b.m131824b(19, this.f146520j);
            }
            if (!this.f146521k.equals("")) {
                c20520b.m131824b(21, this.f146521k);
            }
            int i5 = this.f146522l;
            if (i5 != 0) {
                c20520b.m131835f(22, i5);
            }
            a[] aVarArr = this.f146523m;
            if (aVarArr != null && aVarArr.length > 0) {
                int i6 = 0;
                while (true) {
                    a[] aVarArr2 = this.f146523m;
                    if (i6 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i6];
                    if (aVar != null) {
                        c20520b.m131823b(23, aVar);
                    }
                    i6++;
                }
            }
            if (this.f146524n.equals("")) {
                return;
            }
            c20520b.m131824b(24, this.f146524n);
        }

        /* JADX INFO: renamed from: b */
        public c m131487b() {
            this.f146512b = "";
            this.f146513c = "";
            this.f146514d = "";
            this.f146515e = 0;
            this.f146516f = "";
            this.f146517g = "";
            this.f146518h = false;
            this.f146519i = 0;
            this.f146520j = "";
            this.f146521k = "";
            this.f146522l = 0;
            this.f146523m = a.m131488c();
            this.f146524n = "";
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$d */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class d extends AbstractC20603e {

        /* JADX INFO: renamed from: e */
        private static volatile d[] f146528e;

        /* JADX INFO: renamed from: b */
        public long f146529b;

        /* JADX INFO: renamed from: c */
        public b f146530c;

        /* JADX INFO: renamed from: d */
        public a[] f146531d;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$d$a */
        /* JADX INFO: loaded from: classes13.dex */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: y */
            private static volatile a[] f146532y;

            /* JADX INFO: renamed from: b */
            public long f146533b;

            /* JADX INFO: renamed from: c */
            public long f146534c;

            /* JADX INFO: renamed from: d */
            public int f146535d;

            /* JADX INFO: renamed from: e */
            public String f146536e;

            /* JADX INFO: renamed from: f */
            public byte[] f146537f;

            /* JADX INFO: renamed from: g */
            public b f146538g;

            /* JADX INFO: renamed from: h */
            public b f146539h;

            /* JADX INFO: renamed from: i */
            public String f146540i;

            /* JADX INFO: renamed from: j */
            public C28383a f146541j;

            /* JADX INFO: renamed from: k */
            public int f146542k;

            /* JADX INFO: renamed from: l */
            public int f146543l;

            /* JADX INFO: renamed from: m */
            public int f146544m;

            /* JADX INFO: renamed from: n */
            public byte[] f146545n;

            /* JADX INFO: renamed from: o */
            public int f146546o;

            /* JADX INFO: renamed from: p */
            public long f146547p;

            /* JADX INFO: renamed from: q */
            public long f146548q;

            /* JADX INFO: renamed from: r */
            public int f146549r;

            /* JADX INFO: renamed from: s */
            public int f146550s;

            /* JADX INFO: renamed from: t */
            public int f146551t;

            /* JADX INFO: renamed from: u */
            public int f146552u;

            /* JADX INFO: renamed from: v */
            public int f146553v;

            /* JADX INFO: renamed from: w */
            public boolean f146554w;

            /* JADX INFO: renamed from: x */
            public long f146555x;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes7.dex */
            public static final class C28383a extends AbstractC20603e {

                /* JADX INFO: renamed from: b */
                public String f146556b;

                /* JADX INFO: renamed from: c */
                public String f146557c;

                /* JADX INFO: renamed from: d */
                public String f146558d;

                public C28383a() {
                    m131494b();
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                protected int mo130516a() {
                    int iM131807a = C20520b.m131807a(1, this.f146556b);
                    if (!this.f146557c.equals("")) {
                        iM131807a += C20520b.m131807a(2, this.f146557c);
                    }
                    return !this.f146558d.equals("") ? iM131807a + C20520b.m131807a(3, this.f146558d) : iM131807a;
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
                            this.f146556b = c20492a.m131767k();
                        } else if (iM131768l == 18) {
                            this.f146557c = c20492a.m131767k();
                        } else if (iM131768l == 26) {
                            this.f146558d = c20492a.m131767k();
                        } else if (!c20492a.m131761f(iM131768l)) {
                            break;
                        }
                    }
                    return this;
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                public void mo130518a(C20520b c20520b) throws IOException {
                    c20520b.m131824b(1, this.f146556b);
                    if (!this.f146557c.equals("")) {
                        c20520b.m131824b(2, this.f146557c);
                    }
                    if (this.f146558d.equals("")) {
                        return;
                    }
                    c20520b.m131824b(3, this.f146558d);
                }

                /* JADX INFO: renamed from: b */
                public C28383a m131494b() {
                    this.f146556b = "";
                    this.f146557c = "";
                    this.f146558d = "";
                    this.f147241a = -1;
                    return this;
                }
            }

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$d$a$b */
            public static final class b extends AbstractC20603e {

                /* JADX INFO: renamed from: b */
                public C20333Tf[] f146559b;

                /* JADX INFO: renamed from: c */
                public C20408Wf[] f146560c;

                /* JADX INFO: renamed from: d */
                public int f146561d;

                /* JADX INFO: renamed from: e */
                public String f146562e;

                public b() {
                    m131495b();
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                protected int mo130516a() {
                    int iM131804a;
                    C20333Tf[] c20333TfArr = this.f146559b;
                    int i3 = 0;
                    if (c20333TfArr != null && c20333TfArr.length > 0) {
                        int i4 = 0;
                        iM131804a = 0;
                        while (true) {
                            C20333Tf[] c20333TfArr2 = this.f146559b;
                            if (i4 >= c20333TfArr2.length) {
                                break;
                            }
                            C20333Tf c20333Tf = c20333TfArr2[i4];
                            if (c20333Tf != null) {
                                iM131804a += C20520b.m131806a(1, c20333Tf);
                            }
                            i4++;
                        }
                    } else {
                        iM131804a = 0;
                    }
                    C20408Wf[] c20408WfArr = this.f146560c;
                    if (c20408WfArr != null && c20408WfArr.length > 0) {
                        while (true) {
                            C20408Wf[] c20408WfArr2 = this.f146560c;
                            if (i3 >= c20408WfArr2.length) {
                                break;
                            }
                            C20408Wf c20408Wf = c20408WfArr2[i3];
                            if (c20408Wf != null) {
                                iM131804a += C20520b.m131806a(2, c20408Wf);
                            }
                            i3++;
                        }
                    }
                    int i5 = this.f146561d;
                    if (i5 != 2) {
                        iM131804a += C20520b.m131804a(3, i5);
                    }
                    return !this.f146562e.equals("") ? iM131804a + C20520b.m131807a(4, this.f146562e) : iM131804a;
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
                    while (true) {
                        int iM131768l = c20492a.m131768l();
                        if (iM131768l != 0) {
                            if (iM131768l == 10) {
                                int iM132135a = C20657g.m132135a(c20492a, 10);
                                C20333Tf[] c20333TfArr = this.f146559b;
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
                                this.f146559b = c20333TfArr2;
                            } else if (iM131768l == 18) {
                                int iM132135a2 = C20657g.m132135a(c20492a, 18);
                                C20408Wf[] c20408WfArr = this.f146560c;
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
                                this.f146560c = c20408WfArr2;
                            } else if (iM131768l == 24) {
                                int iM131764h = c20492a.m131764h();
                                switch (iM131764h) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                        this.f146561d = iM131764h;
                                        break;
                                }
                            } else if (iM131768l == 34) {
                                this.f146562e = c20492a.m131767k();
                            } else if (!c20492a.m131761f(iM131768l)) {
                            }
                        }
                    }
                    return this;
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                public void mo130518a(C20520b c20520b) throws IOException {
                    C20333Tf[] c20333TfArr = this.f146559b;
                    int i3 = 0;
                    if (c20333TfArr != null && c20333TfArr.length > 0) {
                        int i4 = 0;
                        while (true) {
                            C20333Tf[] c20333TfArr2 = this.f146559b;
                            if (i4 >= c20333TfArr2.length) {
                                break;
                            }
                            C20333Tf c20333Tf = c20333TfArr2[i4];
                            if (c20333Tf != null) {
                                c20520b.m131823b(1, c20333Tf);
                            }
                            i4++;
                        }
                    }
                    C20408Wf[] c20408WfArr = this.f146560c;
                    if (c20408WfArr != null && c20408WfArr.length > 0) {
                        while (true) {
                            C20408Wf[] c20408WfArr2 = this.f146560c;
                            if (i3 >= c20408WfArr2.length) {
                                break;
                            }
                            C20408Wf c20408Wf = c20408WfArr2[i3];
                            if (c20408Wf != null) {
                                c20520b.m131823b(2, c20408Wf);
                            }
                            i3++;
                        }
                    }
                    int i5 = this.f146561d;
                    if (i5 != 2) {
                        c20520b.m131830d(3, i5);
                    }
                    if (this.f146562e.equals("")) {
                        return;
                    }
                    c20520b.m131824b(4, this.f146562e);
                }

                /* JADX INFO: renamed from: b */
                public b m131495b() {
                    this.f146559b = C20333Tf.m131370c();
                    this.f146560c = C20408Wf.m131564c();
                    this.f146561d = 2;
                    this.f146562e = "";
                    this.f147241a = -1;
                    return this;
                }
            }

            public a() {
                m131493b();
            }

            /* JADX INFO: renamed from: c */
            public static a[] m131492c() {
                if (f146532y == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f146532y == null) {
                                f146532y = new a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f146532y;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                int iM131816b = C20520b.m131816b(1, this.f146533b) + C20520b.m131816b(2, this.f146534c) + C20520b.m131818c(3, this.f146535d);
                if (!this.f146536e.equals("")) {
                    iM131816b += C20520b.m131807a(4, this.f146536e);
                }
                byte[] bArr = this.f146537f;
                byte[] bArr2 = C20657g.f147417d;
                if (!Arrays.equals(bArr, bArr2)) {
                    iM131816b += C20520b.m131809a(5, this.f146537f);
                }
                b bVar = this.f146538g;
                if (bVar != null) {
                    iM131816b += C20520b.m131806a(6, bVar);
                }
                b bVar2 = this.f146539h;
                if (bVar2 != null) {
                    iM131816b += C20520b.m131806a(7, bVar2);
                }
                if (!this.f146540i.equals("")) {
                    iM131816b += C20520b.m131807a(8, this.f146540i);
                }
                C28383a c28383a = this.f146541j;
                if (c28383a != null) {
                    iM131816b += C20520b.m131806a(9, c28383a);
                }
                int i3 = this.f146542k;
                if (i3 != 0) {
                    iM131816b += C20520b.m131818c(10, i3);
                }
                int i4 = this.f146543l;
                if (i4 != 0) {
                    iM131816b += C20520b.m131804a(12, i4);
                }
                int i5 = this.f146544m;
                if (i5 != -1) {
                    iM131816b += C20520b.m131804a(13, i5);
                }
                if (!Arrays.equals(this.f146545n, bArr2)) {
                    iM131816b += C20520b.m131809a(14, this.f146545n);
                }
                int i6 = this.f146546o;
                if (i6 != -1) {
                    iM131816b += C20520b.m131804a(15, i6);
                }
                long j3 = this.f146547p;
                if (j3 != 0) {
                    iM131816b += C20520b.m131816b(16, j3);
                }
                long j4 = this.f146548q;
                if (j4 != 0) {
                    iM131816b += C20520b.m131816b(17, j4);
                }
                int i7 = this.f146549r;
                if (i7 != 0) {
                    iM131816b += C20520b.m131804a(18, i7);
                }
                int i8 = this.f146550s;
                if (i8 != 0) {
                    iM131816b += C20520b.m131804a(19, i8);
                }
                int i9 = this.f146551t;
                if (i9 != -1) {
                    iM131816b += C20520b.m131804a(20, i9);
                }
                int i10 = this.f146552u;
                if (i10 != 0) {
                    iM131816b += C20520b.m131804a(21, i10);
                }
                int i11 = this.f146553v;
                if (i11 != 0) {
                    iM131816b += C20520b.m131804a(22, i11);
                }
                boolean z2 = this.f146554w;
                if (z2) {
                    iM131816b += C20520b.m131808a(23, z2);
                }
                long j5 = this.f146555x;
                return j5 != 1 ? iM131816b + C20520b.m131816b(24, j5) : iM131816b;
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
                            this.f146533b = c20492a.m131765i();
                            break;
                        case 16:
                            this.f146534c = c20492a.m131765i();
                            break;
                        case 24:
                            this.f146535d = c20492a.m131764h();
                            break;
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                            this.f146536e = c20492a.m131767k();
                            break;
                        case 42:
                            this.f146537f = c20492a.m131756d();
                            break;
                        case 50:
                            if (this.f146538g == null) {
                                this.f146538g = new b();
                            }
                            c20492a.m131751a(this.f146538g);
                            break;
                        case 58:
                            if (this.f146539h == null) {
                                this.f146539h = new b();
                            }
                            c20492a.m131751a(this.f146539h);
                            break;
                        case 66:
                            this.f146540i = c20492a.m131767k();
                            break;
                        case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                            if (this.f146541j == null) {
                                this.f146541j = new C28383a();
                            }
                            c20492a.m131751a(this.f146541j);
                            break;
                        case 80:
                            this.f146542k = c20492a.m131764h();
                            break;
                        case 96:
                            int iM131764h = c20492a.m131764h();
                            if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2) {
                                this.f146543l = iM131764h;
                            }
                            break;
                        case 104:
                            int iM131764h2 = c20492a.m131764h();
                            if (iM131764h2 == -1 || iM131764h2 == 0 || iM131764h2 == 1) {
                                this.f146544m = iM131764h2;
                            }
                            break;
                        case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                            this.f146545n = c20492a.m131756d();
                            break;
                        case 120:
                            int iM131764h3 = c20492a.m131764h();
                            if (iM131764h3 == -1 || iM131764h3 == 0 || iM131764h3 == 1) {
                                this.f146546o = iM131764h3;
                            }
                            break;
                        case 128:
                            this.f146547p = c20492a.m131765i();
                            break;
                        case 136:
                            this.f146548q = c20492a.m131765i();
                            break;
                        case 144:
                            int iM131764h4 = c20492a.m131764h();
                            if (iM131764h4 == 0 || iM131764h4 == 1 || iM131764h4 == 2 || iM131764h4 == 3 || iM131764h4 == 4) {
                                this.f146549r = iM131764h4;
                            }
                            break;
                        case 152:
                            int iM131764h5 = c20492a.m131764h();
                            if (iM131764h5 == 0 || iM131764h5 == 1 || iM131764h5 == 2 || iM131764h5 == 3) {
                                this.f146550s = iM131764h5;
                            }
                            break;
                        case 160:
                            int iM131764h6 = c20492a.m131764h();
                            if (iM131764h6 == -1 || iM131764h6 == 0 || iM131764h6 == 1) {
                                this.f146551t = iM131764h6;
                            }
                            break;
                        case 168:
                            int iM131764h7 = c20492a.m131764h();
                            if (iM131764h7 == 0 || iM131764h7 == 1 || iM131764h7 == 2 || iM131764h7 == 3) {
                                this.f146552u = iM131764h7;
                            }
                            break;
                        case 176:
                            int iM131764h8 = c20492a.m131764h();
                            if (iM131764h8 == 0 || iM131764h8 == 1) {
                                this.f146553v = iM131764h8;
                            }
                            break;
                        case 184:
                            this.f146554w = c20492a.m131755c();
                            break;
                        case PsExtractor.AUDIO_STREAM /* 192 */:
                            this.f146555x = c20492a.m131765i();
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
                c20520b.m131834e(1, this.f146533b);
                c20520b.m131834e(2, this.f146534c);
                c20520b.m131835f(3, this.f146535d);
                if (!this.f146536e.equals("")) {
                    c20520b.m131824b(4, this.f146536e);
                }
                byte[] bArr = this.f146537f;
                byte[] bArr2 = C20657g.f147417d;
                if (!Arrays.equals(bArr, bArr2)) {
                    c20520b.m131826b(5, this.f146537f);
                }
                b bVar = this.f146538g;
                if (bVar != null) {
                    c20520b.m131823b(6, bVar);
                }
                b bVar2 = this.f146539h;
                if (bVar2 != null) {
                    c20520b.m131823b(7, bVar2);
                }
                if (!this.f146540i.equals("")) {
                    c20520b.m131824b(8, this.f146540i);
                }
                C28383a c28383a = this.f146541j;
                if (c28383a != null) {
                    c20520b.m131823b(9, c28383a);
                }
                int i3 = this.f146542k;
                if (i3 != 0) {
                    c20520b.m131835f(10, i3);
                }
                int i4 = this.f146543l;
                if (i4 != 0) {
                    c20520b.m131830d(12, i4);
                }
                int i5 = this.f146544m;
                if (i5 != -1) {
                    c20520b.m131830d(13, i5);
                }
                if (!Arrays.equals(this.f146545n, bArr2)) {
                    c20520b.m131826b(14, this.f146545n);
                }
                int i6 = this.f146546o;
                if (i6 != -1) {
                    c20520b.m131830d(15, i6);
                }
                long j3 = this.f146547p;
                if (j3 != 0) {
                    c20520b.m131834e(16, j3);
                }
                long j4 = this.f146548q;
                if (j4 != 0) {
                    c20520b.m131834e(17, j4);
                }
                int i7 = this.f146549r;
                if (i7 != 0) {
                    c20520b.m131830d(18, i7);
                }
                int i8 = this.f146550s;
                if (i8 != 0) {
                    c20520b.m131830d(19, i8);
                }
                int i9 = this.f146551t;
                if (i9 != -1) {
                    c20520b.m131830d(20, i9);
                }
                int i10 = this.f146552u;
                if (i10 != 0) {
                    c20520b.m131830d(21, i10);
                }
                int i11 = this.f146553v;
                if (i11 != 0) {
                    c20520b.m131830d(22, i11);
                }
                boolean z2 = this.f146554w;
                if (z2) {
                    c20520b.m131825b(23, z2);
                }
                long j5 = this.f146555x;
                if (j5 != 1) {
                    c20520b.m131834e(24, j5);
                }
            }

            /* JADX INFO: renamed from: b */
            public a m131493b() {
                this.f146533b = 0L;
                this.f146534c = 0L;
                this.f146535d = 0;
                this.f146536e = "";
                byte[] bArr = C20657g.f147417d;
                this.f146537f = bArr;
                this.f146538g = null;
                this.f146539h = null;
                this.f146540i = "";
                this.f146541j = null;
                this.f146542k = 0;
                this.f146543l = 0;
                this.f146544m = -1;
                this.f146545n = bArr;
                this.f146546o = -1;
                this.f146547p = 0L;
                this.f146548q = 0L;
                this.f146549r = 0;
                this.f146550s = 0;
                this.f146551t = -1;
                this.f146552u = 0;
                this.f146553v = 0;
                this.f146554w = false;
                this.f146555x = 1L;
                this.f147241a = -1;
                return this;
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$d$b */
        /* JADX INFO: loaded from: classes9.dex */
        public static final class b extends AbstractC20603e {

            /* JADX INFO: renamed from: b */
            public f f146563b;

            /* JADX INFO: renamed from: c */
            public String f146564c;

            /* JADX INFO: renamed from: d */
            public int f146565d;

            public b() {
                m131496b();
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                f fVar = this.f146563b;
                int iM131806a = (fVar != null ? C20520b.m131806a(1, fVar) : 0) + C20520b.m131807a(2, this.f146564c);
                int i3 = this.f146565d;
                return i3 != 0 ? iM131806a + C20520b.m131804a(5, i3) : iM131806a;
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
                        if (this.f146563b == null) {
                            this.f146563b = new f();
                        }
                        c20492a.m131751a(this.f146563b);
                    } else if (iM131768l == 18) {
                        this.f146564c = c20492a.m131767k();
                    } else if (iM131768l == 40) {
                        int iM131764h = c20492a.m131764h();
                        if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2) {
                            this.f146565d = iM131764h;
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
                f fVar = this.f146563b;
                if (fVar != null) {
                    c20520b.m131823b(1, fVar);
                }
                c20520b.m131824b(2, this.f146564c);
                int i3 = this.f146565d;
                if (i3 != 0) {
                    c20520b.m131830d(5, i3);
                }
            }

            /* JADX INFO: renamed from: b */
            public b m131496b() {
                this.f146563b = null;
                this.f146564c = "";
                this.f146565d = 0;
                this.f147241a = -1;
                return this;
            }
        }

        public d() {
            m131491b();
        }

        /* JADX INFO: renamed from: c */
        public static d[] m131490c() {
            if (f146528e == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146528e == null) {
                            f146528e = new d[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146528e;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131816b = C20520b.m131816b(1, this.f146529b);
            b bVar = this.f146530c;
            if (bVar != null) {
                iM131816b += C20520b.m131806a(2, bVar);
            }
            a[] aVarArr = this.f146531d;
            if (aVarArr != null && aVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    a[] aVarArr2 = this.f146531d;
                    if (i3 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i3];
                    if (aVar != null) {
                        iM131816b += C20520b.m131806a(3, aVar);
                    }
                    i3++;
                }
            }
            return iM131816b;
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
                    this.f146529b = c20492a.m131765i();
                } else if (iM131768l == 18) {
                    if (this.f146530c == null) {
                        this.f146530c = new b();
                    }
                    c20492a.m131751a(this.f146530c);
                } else if (iM131768l == 26) {
                    int iM132135a = C20657g.m132135a(c20492a, 26);
                    a[] aVarArr = this.f146531d;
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
                    this.f146531d = aVarArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131834e(1, this.f146529b);
            b bVar = this.f146530c;
            if (bVar != null) {
                c20520b.m131823b(2, bVar);
            }
            a[] aVarArr = this.f146531d;
            if (aVarArr == null || aVarArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.f146531d;
                if (i3 >= aVarArr2.length) {
                    return;
                }
                a aVar = aVarArr2[i3];
                if (aVar != null) {
                    c20520b.m131823b(3, aVar);
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public d m131491b() {
            this.f146529b = 0L;
            this.f146530c = null;
            this.f146531d = a.m131492c();
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$e */
    /* JADX INFO: loaded from: classes.dex */
    public static final class e extends AbstractC20603e {

        /* JADX INFO: renamed from: f */
        private static volatile e[] f146566f;

        /* JADX INFO: renamed from: b */
        public int f146567b;

        /* JADX INFO: renamed from: c */
        public int f146568c;

        /* JADX INFO: renamed from: d */
        public String f146569d;

        /* JADX INFO: renamed from: e */
        public boolean f146570e;

        public e() {
            m131498b();
        }

        /* JADX INFO: renamed from: c */
        public static e[] m131497c() {
            if (f146566f == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146566f == null) {
                            f146566f = new e[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146566f;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int i3 = this.f146567b;
            int iM131818c = i3 != 0 ? C20520b.m131818c(1, i3) : 0;
            int i4 = this.f146568c;
            if (i4 != 0) {
                iM131818c += C20520b.m131818c(2, i4);
            }
            if (!this.f146569d.equals("")) {
                iM131818c += C20520b.m131807a(3, this.f146569d);
            }
            boolean z2 = this.f146570e;
            return z2 ? iM131818c + C20520b.m131808a(4, z2) : iM131818c;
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
                    this.f146567b = c20492a.m131764h();
                } else if (iM131768l == 16) {
                    this.f146568c = c20492a.m131764h();
                } else if (iM131768l == 26) {
                    this.f146569d = c20492a.m131767k();
                } else if (iM131768l == 32) {
                    this.f146570e = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            int i3 = this.f146567b;
            if (i3 != 0) {
                c20520b.m131835f(1, i3);
            }
            int i4 = this.f146568c;
            if (i4 != 0) {
                c20520b.m131835f(2, i4);
            }
            if (!this.f146569d.equals("")) {
                c20520b.m131824b(3, this.f146569d);
            }
            boolean z2 = this.f146570e;
            if (z2) {
                c20520b.m131825b(4, z2);
            }
        }

        /* JADX INFO: renamed from: b */
        public e m131498b() {
            this.f146567b = 0;
            this.f146568c = 0;
            this.f146569d = "";
            this.f146570e = false;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vf$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class f extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f146571b;

        /* JADX INFO: renamed from: c */
        public int f146572c;

        /* JADX INFO: renamed from: d */
        public long f146573d;

        /* JADX INFO: renamed from: e */
        public boolean f146574e;

        public f() {
            m131499b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131816b = C20520b.m131816b(1, this.f146571b) + C20520b.m131815b(2, this.f146572c);
            long j3 = this.f146573d;
            if (j3 != 0) {
                iM131816b += C20520b.m131805a(3, j3);
            }
            boolean z2 = this.f146574e;
            return z2 ? iM131816b + C20520b.m131808a(4, z2) : iM131816b;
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
                    this.f146571b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f146572c = c20492a.m131766j();
                } else if (iM131768l == 24) {
                    this.f146573d = c20492a.m131765i();
                } else if (iM131768l == 32) {
                    this.f146574e = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131834e(1, this.f146571b);
            c20520b.m131833e(2, this.f146572c);
            long j3 = this.f146573d;
            if (j3 != 0) {
                c20520b.m131828c(3, j3);
            }
            boolean z2 = this.f146574e;
            if (z2) {
                c20520b.m131825b(4, z2);
            }
        }

        /* JADX INFO: renamed from: b */
        public f m131499b() {
            this.f146571b = 0L;
            this.f146572c = 0;
            this.f146573d = 0L;
            this.f146574e = false;
            this.f147241a = -1;
            return this;
        }
    }

    public C20383Vf() {
        m131483b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131806a;
        d[] dVarArr = this.f146495b;
        int i3 = 0;
        if (dVarArr != null && dVarArr.length > 0) {
            int i4 = 0;
            iM131806a = 0;
            while (true) {
                d[] dVarArr2 = this.f146495b;
                if (i4 >= dVarArr2.length) {
                    break;
                }
                d dVar = dVarArr2[i4];
                if (dVar != null) {
                    iM131806a += C20520b.m131806a(3, dVar);
                }
                i4++;
            }
        } else {
            iM131806a = 0;
        }
        c cVar = this.f146496c;
        if (cVar != null) {
            iM131806a += C20520b.m131806a(4, cVar);
        }
        a[] aVarArr = this.f146497d;
        if (aVarArr != null && aVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                a[] aVarArr2 = this.f146497d;
                if (i5 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i5];
                if (aVar != null) {
                    iM131806a += C20520b.m131806a(7, aVar);
                }
                i5++;
            }
        }
        e[] eVarArr = this.f146498e;
        if (eVarArr != null && eVarArr.length > 0) {
            int i6 = 0;
            while (true) {
                e[] eVarArr2 = this.f146498e;
                if (i6 >= eVarArr2.length) {
                    break;
                }
                e eVar = eVarArr2[i6];
                if (eVar != null) {
                    iM131806a += C20520b.m131806a(10, eVar);
                }
                i6++;
            }
        }
        String[] strArr = this.f146499f;
        if (strArr == null || strArr.length <= 0) {
            return iM131806a;
        }
        int iM131812a = 0;
        int i7 = 0;
        while (true) {
            String[] strArr2 = this.f146499f;
            if (i3 >= strArr2.length) {
                return iM131806a + iM131812a + i7;
            }
            String str = strArr2[i3];
            if (str != null) {
                i7++;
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
            if (iM131768l == 26) {
                int iM132135a = C20657g.m132135a(c20492a, 26);
                d[] dVarArr = this.f146495b;
                int length = dVarArr == null ? 0 : dVarArr.length;
                int i3 = iM132135a + length;
                d[] dVarArr2 = new d[i3];
                if (length != 0) {
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                }
                while (length < i3 - 1) {
                    d dVar = new d();
                    dVarArr2[length] = dVar;
                    c20492a.m131751a(dVar);
                    c20492a.m131768l();
                    length++;
                }
                d dVar2 = new d();
                dVarArr2[length] = dVar2;
                c20492a.m131751a(dVar2);
                this.f146495b = dVarArr2;
            } else if (iM131768l == 34) {
                if (this.f146496c == null) {
                    this.f146496c = new c();
                }
                c20492a.m131751a(this.f146496c);
            } else if (iM131768l == 58) {
                int iM132135a2 = C20657g.m132135a(c20492a, 58);
                a[] aVarArr = this.f146497d;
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
                this.f146497d = aVarArr2;
            } else if (iM131768l == 82) {
                int iM132135a3 = C20657g.m132135a(c20492a, 82);
                e[] eVarArr = this.f146498e;
                int length3 = eVarArr == null ? 0 : eVarArr.length;
                int i5 = iM132135a3 + length3;
                e[] eVarArr2 = new e[i5];
                if (length3 != 0) {
                    System.arraycopy(eVarArr, 0, eVarArr2, 0, length3);
                }
                while (length3 < i5 - 1) {
                    e eVar = new e();
                    eVarArr2[length3] = eVar;
                    c20492a.m131751a(eVar);
                    c20492a.m131768l();
                    length3++;
                }
                e eVar2 = new e();
                eVarArr2[length3] = eVar2;
                c20492a.m131751a(eVar2);
                this.f146498e = eVarArr2;
            } else if (iM131768l == 90) {
                int iM132135a4 = C20657g.m132135a(c20492a, 90);
                String[] strArr = this.f146499f;
                int length4 = strArr == null ? 0 : strArr.length;
                int i6 = iM132135a4 + length4;
                String[] strArr2 = new String[i6];
                if (length4 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length4);
                }
                while (length4 < i6 - 1) {
                    strArr2[length4] = c20492a.m131767k();
                    c20492a.m131768l();
                    length4++;
                }
                strArr2[length4] = c20492a.m131767k();
                this.f146499f = strArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        d[] dVarArr = this.f146495b;
        int i3 = 0;
        if (dVarArr != null && dVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                d[] dVarArr2 = this.f146495b;
                if (i4 >= dVarArr2.length) {
                    break;
                }
                d dVar = dVarArr2[i4];
                if (dVar != null) {
                    c20520b.m131823b(3, dVar);
                }
                i4++;
            }
        }
        c cVar = this.f146496c;
        if (cVar != null) {
            c20520b.m131823b(4, cVar);
        }
        a[] aVarArr = this.f146497d;
        if (aVarArr != null && aVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                a[] aVarArr2 = this.f146497d;
                if (i5 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i5];
                if (aVar != null) {
                    c20520b.m131823b(7, aVar);
                }
                i5++;
            }
        }
        e[] eVarArr = this.f146498e;
        if (eVarArr != null && eVarArr.length > 0) {
            int i6 = 0;
            while (true) {
                e[] eVarArr2 = this.f146498e;
                if (i6 >= eVarArr2.length) {
                    break;
                }
                e eVar = eVarArr2[i6];
                if (eVar != null) {
                    c20520b.m131823b(10, eVar);
                }
                i6++;
            }
        }
        String[] strArr = this.f146499f;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        while (true) {
            String[] strArr2 = this.f146499f;
            if (i3 >= strArr2.length) {
                return;
            }
            String str = strArr2[i3];
            if (str != null) {
                c20520b.m131824b(11, str);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20383Vf m131483b() {
        this.f146495b = d.m131490c();
        this.f146496c = null;
        this.f146497d = a.m131484c();
        this.f146498e = e.m131497c();
        this.f146499f = C20657g.f147415b;
        this.f147241a = -1;
        return this;
    }
}
