package com.yandex.metrica.impl.p356ob;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf */
/* JADX INFO: loaded from: classes11.dex */
public final class C20283Rf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public int f146087b;

    /* JADX INFO: renamed from: c */
    public q f146088c;

    /* JADX INFO: renamed from: d */
    public o f146089d;

    /* JADX INFO: renamed from: e */
    public p f146090e;

    /* JADX INFO: renamed from: f */
    public b f146091f;

    /* JADX INFO: renamed from: g */
    public h f146092g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile a[] f146093d;

        /* JADX INFO: renamed from: b */
        public byte[] f146094b;

        /* JADX INFO: renamed from: c */
        public e f146095c;

        public a() {
            m131175b();
        }

        /* JADX INFO: renamed from: c */
        public static a[] m131174c() {
            if (f146093d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146093d == null) {
                            f146093d = new a[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146093d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131809a = !Arrays.equals(this.f146094b, C20657g.f147417d) ? C20520b.m131809a(1, this.f146094b) : 0;
            e eVar = this.f146095c;
            return eVar != null ? iM131809a + C20520b.m131806a(2, eVar) : iM131809a;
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
                    this.f146094b = c20492a.m131756d();
                } else if (iM131768l == 18) {
                    if (this.f146095c == null) {
                        this.f146095c = new e();
                    }
                    c20492a.m131751a(this.f146095c);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            if (!Arrays.equals(this.f146094b, C20657g.f147417d)) {
                c20520b.m131826b(1, this.f146094b);
            }
            e eVar = this.f146095c;
            if (eVar != null) {
                c20520b.m131823b(2, eVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public a m131175b() {
            this.f146094b = C20657g.f147417d;
            this.f146095c = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public c f146096b;

        public b() {
            m131176b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            c cVar = this.f146096b;
            if (cVar != null) {
                return C20520b.m131806a(1, cVar);
            }
            return 0;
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
                    if (this.f146096b == null) {
                        this.f146096b = new c();
                    }
                    c20492a.m131751a(this.f146096b);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c cVar = this.f146096b;
            if (cVar != null) {
                c20520b.m131823b(1, cVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public b m131176b() {
            this.f146096b = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class c extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public k f146097b;

        /* JADX INFO: renamed from: c */
        public m f146098c;

        /* JADX INFO: renamed from: d */
        public e f146099d;

        /* JADX INFO: renamed from: e */
        public j f146100e;

        public c() {
            m131177b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            k kVar = this.f146097b;
            int iM131806a = kVar != null ? C20520b.m131806a(1, kVar) : 0;
            m mVar = this.f146098c;
            if (mVar != null) {
                iM131806a += C20520b.m131806a(2, mVar);
            }
            e eVar = this.f146099d;
            if (eVar != null) {
                iM131806a += C20520b.m131806a(3, eVar);
            }
            j jVar = this.f146100e;
            return jVar != null ? iM131806a + C20520b.m131806a(4, jVar) : iM131806a;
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
                    if (this.f146097b == null) {
                        this.f146097b = new k();
                    }
                    c20492a.m131751a(this.f146097b);
                } else if (iM131768l == 18) {
                    if (this.f146098c == null) {
                        this.f146098c = new m();
                    }
                    c20492a.m131751a(this.f146098c);
                } else if (iM131768l == 26) {
                    if (this.f146099d == null) {
                        this.f146099d = new e();
                    }
                    c20492a.m131751a(this.f146099d);
                } else if (iM131768l == 34) {
                    if (this.f146100e == null) {
                        this.f146100e = new j();
                    }
                    c20492a.m131751a(this.f146100e);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            k kVar = this.f146097b;
            if (kVar != null) {
                c20520b.m131823b(1, kVar);
            }
            m mVar = this.f146098c;
            if (mVar != null) {
                c20520b.m131823b(2, mVar);
            }
            e eVar = this.f146099d;
            if (eVar != null) {
                c20520b.m131823b(3, eVar);
            }
            j jVar = this.f146100e;
            if (jVar != null) {
                c20520b.m131823b(4, jVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public c m131177b() {
            this.f146097b = null;
            this.f146098c = null;
            this.f146099d = null;
            this.f146100e = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class d extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[][] f146101b;

        public d() {
            m131178b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            byte[][] bArr = this.f146101b;
            int i3 = 0;
            if (bArr == null || bArr.length <= 0) {
                return 0;
            }
            int iM131814b = 0;
            int i4 = 0;
            while (true) {
                byte[][] bArr2 = this.f146101b;
                if (i3 >= bArr2.length) {
                    return iM131814b + i4;
                }
                byte[] bArr3 = bArr2[i3];
                if (bArr3 != null) {
                    i4++;
                    iM131814b += C20520b.m131814b(bArr3.length) + bArr3.length;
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
                    byte[][] bArr = this.f146101b;
                    int length = bArr == null ? 0 : bArr.length;
                    int i3 = iM132135a + length;
                    byte[][] bArr2 = new byte[i3][];
                    if (length != 0) {
                        System.arraycopy(bArr, 0, bArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        bArr2[length] = c20492a.m131756d();
                        c20492a.m131768l();
                        length++;
                    }
                    bArr2[length] = c20492a.m131756d();
                    this.f146101b = bArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            byte[][] bArr = this.f146101b;
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                byte[][] bArr2 = this.f146101b;
                if (i3 >= bArr2.length) {
                    return;
                }
                byte[] bArr3 = bArr2[i3];
                if (bArr3 != null) {
                    c20520b.m131826b(1, bArr3);
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public d m131178b() {
            this.f146101b = C20657g.f147416c;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$e */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class e extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f146102b;

        /* JADX INFO: renamed from: c */
        public int f146103c;

        public e() {
            m131179b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            long j3 = this.f146102b;
            int iM131805a = j3 != 0 ? C20520b.m131805a(1, j3) : 0;
            int i3 = this.f146103c;
            return i3 != 0 ? iM131805a + C20520b.m131804a(2, i3) : iM131805a;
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
                    this.f146102b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f146103c = c20492a.m131764h();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            long j3 = this.f146102b;
            if (j3 != 0) {
                c20520b.m131828c(1, j3);
            }
            int i3 = this.f146103c;
            if (i3 != 0) {
                c20520b.m131830d(2, i3);
            }
        }

        /* JADX INFO: renamed from: b */
        public e m131179b() {
            this.f146102b = 0L;
            this.f146103c = 0;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$f */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class f extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f146104b;

        /* JADX INFO: renamed from: c */
        public byte[] f146105c;

        /* JADX INFO: renamed from: d */
        public i f146106d;

        /* JADX INFO: renamed from: e */
        public g[] f146107e;

        /* JADX INFO: renamed from: f */
        public int f146108f;

        public f() {
            m131180b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            byte[] bArr = this.f146104b;
            byte[] bArr2 = C20657g.f147417d;
            int i3 = 0;
            int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f146104b) : 0;
            if (!Arrays.equals(this.f146105c, bArr2)) {
                iM131809a += C20520b.m131809a(2, this.f146105c);
            }
            i iVar = this.f146106d;
            if (iVar != null) {
                iM131809a += C20520b.m131806a(3, iVar);
            }
            g[] gVarArr = this.f146107e;
            if (gVarArr != null && gVarArr.length > 0) {
                while (true) {
                    g[] gVarArr2 = this.f146107e;
                    if (i3 >= gVarArr2.length) {
                        break;
                    }
                    g gVar = gVarArr2[i3];
                    if (gVar != null) {
                        iM131809a += C20520b.m131806a(4, gVar);
                    }
                    i3++;
                }
            }
            int i4 = this.f146108f;
            return i4 != 0 ? iM131809a + C20520b.m131818c(5, i4) : iM131809a;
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
                    this.f146104b = c20492a.m131756d();
                } else if (iM131768l == 18) {
                    this.f146105c = c20492a.m131756d();
                } else if (iM131768l == 26) {
                    if (this.f146106d == null) {
                        this.f146106d = new i();
                    }
                    c20492a.m131751a(this.f146106d);
                } else if (iM131768l == 34) {
                    int iM132135a = C20657g.m132135a(c20492a, 34);
                    g[] gVarArr = this.f146107e;
                    int length = gVarArr == null ? 0 : gVarArr.length;
                    int i3 = iM132135a + length;
                    g[] gVarArr2 = new g[i3];
                    if (length != 0) {
                        System.arraycopy(gVarArr, 0, gVarArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        g gVar = new g();
                        gVarArr2[length] = gVar;
                        c20492a.m131751a(gVar);
                        c20492a.m131768l();
                        length++;
                    }
                    g gVar2 = new g();
                    gVarArr2[length] = gVar2;
                    c20492a.m131751a(gVar2);
                    this.f146107e = gVarArr2;
                } else if (iM131768l == 40) {
                    this.f146108f = c20492a.m131764h();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            byte[] bArr = this.f146104b;
            byte[] bArr2 = C20657g.f147417d;
            if (!Arrays.equals(bArr, bArr2)) {
                c20520b.m131826b(1, this.f146104b);
            }
            if (!Arrays.equals(this.f146105c, bArr2)) {
                c20520b.m131826b(2, this.f146105c);
            }
            i iVar = this.f146106d;
            if (iVar != null) {
                c20520b.m131823b(3, iVar);
            }
            g[] gVarArr = this.f146107e;
            if (gVarArr != null && gVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    g[] gVarArr2 = this.f146107e;
                    if (i3 >= gVarArr2.length) {
                        break;
                    }
                    g gVar = gVarArr2[i3];
                    if (gVar != null) {
                        c20520b.m131823b(4, gVar);
                    }
                    i3++;
                }
            }
            int i4 = this.f146108f;
            if (i4 != 0) {
                c20520b.m131835f(5, i4);
            }
        }

        /* JADX INFO: renamed from: b */
        public f m131180b() {
            byte[] bArr = C20657g.f147417d;
            this.f146104b = bArr;
            this.f146105c = bArr;
            this.f146106d = null;
            this.f146107e = g.m131181c();
            this.f146108f = 0;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$g */
    public static final class g extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile g[] f146109d;

        /* JADX INFO: renamed from: b */
        public int f146110b;

        /* JADX INFO: renamed from: c */
        public c f146111c;

        public g() {
            m131182b();
        }

        /* JADX INFO: renamed from: c */
        public static g[] m131181c() {
            if (f146109d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146109d == null) {
                            f146109d = new g[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146109d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int i3 = this.f146110b;
            int iM131818c = i3 != 0 ? C20520b.m131818c(1, i3) : 0;
            c cVar = this.f146111c;
            return cVar != null ? iM131818c + C20520b.m131806a(2, cVar) : iM131818c;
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
                    this.f146110b = c20492a.m131764h();
                } else if (iM131768l == 18) {
                    if (this.f146111c == null) {
                        this.f146111c = new c();
                    }
                    c20492a.m131751a(this.f146111c);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            int i3 = this.f146110b;
            if (i3 != 0) {
                c20520b.m131835f(1, i3);
            }
            c cVar = this.f146111c;
            if (cVar != null) {
                c20520b.m131823b(2, cVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public g m131182b() {
            this.f146110b = 0;
            this.f146111c = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$h */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class h extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public f f146112b;

        public h() {
            m131183b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            f fVar = this.f146112b;
            if (fVar != null) {
                return C20520b.m131806a(1, fVar);
            }
            return 0;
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
                    if (this.f146112b == null) {
                        this.f146112b = new f();
                    }
                    c20492a.m131751a(this.f146112b);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            f fVar = this.f146112b;
            if (fVar != null) {
                c20520b.m131823b(1, fVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public h m131183b() {
            this.f146112b = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$i */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class i extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public a[] f146113b;

        /* JADX INFO: renamed from: c */
        public int f146114c;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$i$a */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile a[] f146115d;

            /* JADX INFO: renamed from: b */
            public byte[] f146116b;

            /* JADX INFO: renamed from: c */
            public byte[] f146117c;

            public a() {
                m131186b();
            }

            /* JADX INFO: renamed from: c */
            public static a[] m131185c() {
                if (f146115d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f146115d == null) {
                                f146115d = new a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f146115d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                byte[] bArr = this.f146116b;
                byte[] bArr2 = C20657g.f147417d;
                int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f146116b) : 0;
                return !Arrays.equals(this.f146117c, bArr2) ? iM131809a + C20520b.m131809a(2, this.f146117c) : iM131809a;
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
                        this.f146116b = c20492a.m131756d();
                    } else if (iM131768l == 18) {
                        this.f146117c = c20492a.m131756d();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                byte[] bArr = this.f146116b;
                byte[] bArr2 = C20657g.f147417d;
                if (!Arrays.equals(bArr, bArr2)) {
                    c20520b.m131826b(1, this.f146116b);
                }
                if (Arrays.equals(this.f146117c, bArr2)) {
                    return;
                }
                c20520b.m131826b(2, this.f146117c);
            }

            /* JADX INFO: renamed from: b */
            public a m131186b() {
                byte[] bArr = C20657g.f147417d;
                this.f146116b = bArr;
                this.f146117c = bArr;
                this.f147241a = -1;
                return this;
            }
        }

        public i() {
            m131184b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            a[] aVarArr = this.f146113b;
            int i3 = 0;
            if (aVarArr != null && aVarArr.length > 0) {
                int iM131806a = 0;
                while (true) {
                    a[] aVarArr2 = this.f146113b;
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
            int i4 = this.f146114c;
            return i4 != 0 ? i3 + C20520b.m131818c(2, i4) : i3;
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
                    a[] aVarArr = this.f146113b;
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
                    this.f146113b = aVarArr2;
                } else if (iM131768l == 16) {
                    this.f146114c = c20492a.m131764h();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            a[] aVarArr = this.f146113b;
            if (aVarArr != null && aVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    a[] aVarArr2 = this.f146113b;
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
            int i4 = this.f146114c;
            if (i4 != 0) {
                c20520b.m131835f(2, i4);
            }
        }

        /* JADX INFO: renamed from: b */
        public i m131184b() {
            this.f146113b = a.m131185c();
            this.f146114c = 0;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$j */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class j extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public a f146118b;

        /* JADX INFO: renamed from: c */
        public a[] f146119c;

        public j() {
            m131187b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            a aVar = this.f146118b;
            int i3 = 0;
            int iM131806a = aVar != null ? C20520b.m131806a(1, aVar) : 0;
            a[] aVarArr = this.f146119c;
            if (aVarArr != null && aVarArr.length > 0) {
                while (true) {
                    a[] aVarArr2 = this.f146119c;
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
                    if (this.f146118b == null) {
                        this.f146118b = new a();
                    }
                    c20492a.m131751a(this.f146118b);
                } else if (iM131768l == 18) {
                    int iM132135a = C20657g.m132135a(c20492a, 18);
                    a[] aVarArr = this.f146119c;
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
                    this.f146119c = aVarArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            a aVar = this.f146118b;
            if (aVar != null) {
                c20520b.m131823b(1, aVar);
            }
            a[] aVarArr = this.f146119c;
            if (aVarArr == null || aVarArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.f146119c;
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
        public j m131187b() {
            this.f146118b = null;
            this.f146119c = a.m131174c();
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$k */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class k extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f146120b;

        /* JADX INFO: renamed from: c */
        public byte[] f146121c;

        /* JADX INFO: renamed from: d */
        public d f146122d;

        /* JADX INFO: renamed from: e */
        public i f146123e;

        /* JADX INFO: renamed from: f */
        public j f146124f;

        /* JADX INFO: renamed from: g */
        public j f146125g;

        /* JADX INFO: renamed from: h */
        public l[] f146126h;

        public k() {
            m131188b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            byte[] bArr = this.f146120b;
            byte[] bArr2 = C20657g.f147417d;
            int i3 = 0;
            int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f146120b) : 0;
            if (!Arrays.equals(this.f146121c, bArr2)) {
                iM131809a += C20520b.m131809a(2, this.f146121c);
            }
            d dVar = this.f146122d;
            if (dVar != null) {
                iM131809a += C20520b.m131806a(3, dVar);
            }
            i iVar = this.f146123e;
            if (iVar != null) {
                iM131809a += C20520b.m131806a(4, iVar);
            }
            j jVar = this.f146124f;
            if (jVar != null) {
                iM131809a += C20520b.m131806a(5, jVar);
            }
            j jVar2 = this.f146125g;
            if (jVar2 != null) {
                iM131809a += C20520b.m131806a(6, jVar2);
            }
            l[] lVarArr = this.f146126h;
            if (lVarArr != null && lVarArr.length > 0) {
                while (true) {
                    l[] lVarArr2 = this.f146126h;
                    if (i3 >= lVarArr2.length) {
                        break;
                    }
                    l lVar = lVarArr2[i3];
                    if (lVar != null) {
                        iM131809a += C20520b.m131806a(7, lVar);
                    }
                    i3++;
                }
            }
            return iM131809a;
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
                    this.f146120b = c20492a.m131756d();
                } else if (iM131768l == 18) {
                    this.f146121c = c20492a.m131756d();
                } else if (iM131768l == 26) {
                    if (this.f146122d == null) {
                        this.f146122d = new d();
                    }
                    c20492a.m131751a(this.f146122d);
                } else if (iM131768l == 34) {
                    if (this.f146123e == null) {
                        this.f146123e = new i();
                    }
                    c20492a.m131751a(this.f146123e);
                } else if (iM131768l == 42) {
                    if (this.f146124f == null) {
                        this.f146124f = new j();
                    }
                    c20492a.m131751a(this.f146124f);
                } else if (iM131768l == 50) {
                    if (this.f146125g == null) {
                        this.f146125g = new j();
                    }
                    c20492a.m131751a(this.f146125g);
                } else if (iM131768l == 58) {
                    int iM132135a = C20657g.m132135a(c20492a, 58);
                    l[] lVarArr = this.f146126h;
                    int length = lVarArr == null ? 0 : lVarArr.length;
                    int i3 = iM132135a + length;
                    l[] lVarArr2 = new l[i3];
                    if (length != 0) {
                        System.arraycopy(lVarArr, 0, lVarArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        l lVar = new l();
                        lVarArr2[length] = lVar;
                        c20492a.m131751a(lVar);
                        c20492a.m131768l();
                        length++;
                    }
                    l lVar2 = new l();
                    lVarArr2[length] = lVar2;
                    c20492a.m131751a(lVar2);
                    this.f146126h = lVarArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            byte[] bArr = this.f146120b;
            byte[] bArr2 = C20657g.f147417d;
            if (!Arrays.equals(bArr, bArr2)) {
                c20520b.m131826b(1, this.f146120b);
            }
            if (!Arrays.equals(this.f146121c, bArr2)) {
                c20520b.m131826b(2, this.f146121c);
            }
            d dVar = this.f146122d;
            if (dVar != null) {
                c20520b.m131823b(3, dVar);
            }
            i iVar = this.f146123e;
            if (iVar != null) {
                c20520b.m131823b(4, iVar);
            }
            j jVar = this.f146124f;
            if (jVar != null) {
                c20520b.m131823b(5, jVar);
            }
            j jVar2 = this.f146125g;
            if (jVar2 != null) {
                c20520b.m131823b(6, jVar2);
            }
            l[] lVarArr = this.f146126h;
            if (lVarArr == null || lVarArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                l[] lVarArr2 = this.f146126h;
                if (i3 >= lVarArr2.length) {
                    return;
                }
                l lVar = lVarArr2[i3];
                if (lVar != null) {
                    c20520b.m131823b(7, lVar);
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public k m131188b() {
            byte[] bArr = C20657g.f147417d;
            this.f146120b = bArr;
            this.f146121c = bArr;
            this.f146122d = null;
            this.f146123e = null;
            this.f146124f = null;
            this.f146125g = null;
            this.f146126h = l.m131189c();
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$l */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class l extends AbstractC20603e {

        /* JADX INFO: renamed from: c */
        private static volatile l[] f146127c;

        /* JADX INFO: renamed from: b */
        public byte[] f146128b;

        public l() {
            m131190b();
        }

        /* JADX INFO: renamed from: c */
        public static l[] m131189c() {
            if (f146127c == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f146127c == null) {
                            f146127c = new l[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f146127c;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            if (Arrays.equals(this.f146128b, C20657g.f147417d)) {
                return 0;
            }
            return C20520b.m131809a(1, this.f146128b);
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
                    this.f146128b = c20492a.m131756d();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            if (Arrays.equals(this.f146128b, C20657g.f147417d)) {
                return;
            }
            c20520b.m131826b(1, this.f146128b);
        }

        /* JADX INFO: renamed from: b */
        public l m131190b() {
            this.f146128b = C20657g.f147417d;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$m */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class m extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f146129b;

        /* JADX INFO: renamed from: c */
        public byte[] f146130c;

        /* JADX INFO: renamed from: d */
        public n f146131d;

        public m() {
            m131191b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            byte[] bArr = this.f146129b;
            byte[] bArr2 = C20657g.f147417d;
            int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f146129b) : 0;
            if (!Arrays.equals(this.f146130c, bArr2)) {
                iM131809a += C20520b.m131809a(2, this.f146130c);
            }
            n nVar = this.f146131d;
            return nVar != null ? iM131809a + C20520b.m131806a(3, nVar) : iM131809a;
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
                    this.f146129b = c20492a.m131756d();
                } else if (iM131768l == 18) {
                    this.f146130c = c20492a.m131756d();
                } else if (iM131768l == 26) {
                    if (this.f146131d == null) {
                        this.f146131d = new n();
                    }
                    c20492a.m131751a(this.f146131d);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            byte[] bArr = this.f146129b;
            byte[] bArr2 = C20657g.f147417d;
            if (!Arrays.equals(bArr, bArr2)) {
                c20520b.m131826b(1, this.f146129b);
            }
            if (!Arrays.equals(this.f146130c, bArr2)) {
                c20520b.m131826b(2, this.f146130c);
            }
            n nVar = this.f146131d;
            if (nVar != null) {
                c20520b.m131823b(3, nVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public m m131191b() {
            byte[] bArr = C20657g.f147417d;
            this.f146129b = bArr;
            this.f146130c = bArr;
            this.f146131d = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$n */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class n extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public byte[] f146132b;

        /* JADX INFO: renamed from: c */
        public d f146133c;

        /* JADX INFO: renamed from: d */
        public byte[] f146134d;

        /* JADX INFO: renamed from: e */
        public i f146135e;

        public n() {
            m131192b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            byte[] bArr = this.f146132b;
            byte[] bArr2 = C20657g.f147417d;
            int iM131809a = !Arrays.equals(bArr, bArr2) ? C20520b.m131809a(1, this.f146132b) : 0;
            d dVar = this.f146133c;
            if (dVar != null) {
                iM131809a += C20520b.m131806a(2, dVar);
            }
            if (!Arrays.equals(this.f146134d, bArr2)) {
                iM131809a += C20520b.m131809a(3, this.f146134d);
            }
            i iVar = this.f146135e;
            return iVar != null ? iM131809a + C20520b.m131806a(4, iVar) : iM131809a;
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
                    this.f146132b = c20492a.m131756d();
                } else if (iM131768l == 18) {
                    if (this.f146133c == null) {
                        this.f146133c = new d();
                    }
                    c20492a.m131751a(this.f146133c);
                } else if (iM131768l == 26) {
                    this.f146134d = c20492a.m131756d();
                } else if (iM131768l == 34) {
                    if (this.f146135e == null) {
                        this.f146135e = new i();
                    }
                    c20492a.m131751a(this.f146135e);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            byte[] bArr = this.f146132b;
            byte[] bArr2 = C20657g.f147417d;
            if (!Arrays.equals(bArr, bArr2)) {
                c20520b.m131826b(1, this.f146132b);
            }
            d dVar = this.f146133c;
            if (dVar != null) {
                c20520b.m131823b(2, dVar);
            }
            if (!Arrays.equals(this.f146134d, bArr2)) {
                c20520b.m131826b(3, this.f146134d);
            }
            i iVar = this.f146135e;
            if (iVar != null) {
                c20520b.m131823b(4, iVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public n m131192b() {
            byte[] bArr = C20657g.f147417d;
            this.f146132b = bArr;
            this.f146133c = null;
            this.f146134d = bArr;
            this.f146135e = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$o */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class o extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public k f146136b;

        /* JADX INFO: renamed from: c */
        public n f146137c;

        public o() {
            m131193b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            k kVar = this.f146136b;
            int iM131806a = kVar != null ? C20520b.m131806a(1, kVar) : 0;
            n nVar = this.f146137c;
            return nVar != null ? iM131806a + C20520b.m131806a(2, nVar) : iM131806a;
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
                    if (this.f146136b == null) {
                        this.f146136b = new k();
                    }
                    c20492a.m131751a(this.f146136b);
                } else if (iM131768l == 18) {
                    if (this.f146137c == null) {
                        this.f146137c = new n();
                    }
                    c20492a.m131751a(this.f146137c);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            k kVar = this.f146136b;
            if (kVar != null) {
                c20520b.m131823b(1, kVar);
            }
            n nVar = this.f146137c;
            if (nVar != null) {
                c20520b.m131823b(2, nVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public o m131193b() {
            this.f146136b = null;
            this.f146137c = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$p */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class p extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public k f146138b;

        /* JADX INFO: renamed from: c */
        public m f146139c;

        public p() {
            m131194b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            k kVar = this.f146138b;
            int iM131806a = kVar != null ? C20520b.m131806a(1, kVar) : 0;
            m mVar = this.f146139c;
            return mVar != null ? iM131806a + C20520b.m131806a(2, mVar) : iM131806a;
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
                    if (this.f146138b == null) {
                        this.f146138b = new k();
                    }
                    c20492a.m131751a(this.f146138b);
                } else if (iM131768l == 18) {
                    if (this.f146139c == null) {
                        this.f146139c = new m();
                    }
                    c20492a.m131751a(this.f146139c);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            k kVar = this.f146138b;
            if (kVar != null) {
                c20520b.m131823b(1, kVar);
            }
            m mVar = this.f146139c;
            if (mVar != null) {
                c20520b.m131823b(2, mVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public p m131194b() {
            this.f146138b = null;
            this.f146139c = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rf$q */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class q extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public n f146140b;

        public q() {
            m131195b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            n nVar = this.f146140b;
            if (nVar != null) {
                return C20520b.m131806a(1, nVar);
            }
            return 0;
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
                    if (this.f146140b == null) {
                        this.f146140b = new n();
                    }
                    c20492a.m131751a(this.f146140b);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            n nVar = this.f146140b;
            if (nVar != null) {
                c20520b.m131823b(1, nVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public q m131195b() {
            this.f146140b = null;
            this.f147241a = -1;
            return this;
        }
    }

    public C20283Rf() {
        m131173b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int i3 = this.f146087b;
        int iM131804a = i3 != 0 ? C20520b.m131804a(1, i3) : 0;
        q qVar = this.f146088c;
        if (qVar != null) {
            iM131804a += C20520b.m131806a(2, qVar);
        }
        o oVar = this.f146089d;
        if (oVar != null) {
            iM131804a += C20520b.m131806a(3, oVar);
        }
        p pVar = this.f146090e;
        if (pVar != null) {
            iM131804a += C20520b.m131806a(4, pVar);
        }
        b bVar = this.f146091f;
        if (bVar != null) {
            iM131804a += C20520b.m131806a(5, bVar);
        }
        h hVar = this.f146092g;
        return hVar != null ? iM131804a + C20520b.m131806a(6, hVar) : iM131804a;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            if (iM131768l != 0) {
                if (iM131768l == 8) {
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
                            this.f146087b = iM131764h;
                            break;
                    }
                } else if (iM131768l == 18) {
                    if (this.f146088c == null) {
                        this.f146088c = new q();
                    }
                    c20492a.m131751a(this.f146088c);
                } else if (iM131768l == 26) {
                    if (this.f146089d == null) {
                        this.f146089d = new o();
                    }
                    c20492a.m131751a(this.f146089d);
                } else if (iM131768l == 34) {
                    if (this.f146090e == null) {
                        this.f146090e = new p();
                    }
                    c20492a.m131751a(this.f146090e);
                } else if (iM131768l == 42) {
                    if (this.f146091f == null) {
                        this.f146091f = new b();
                    }
                    c20492a.m131751a(this.f146091f);
                } else if (iM131768l == 50) {
                    if (this.f146092g == null) {
                        this.f146092g = new h();
                    }
                    c20492a.m131751a(this.f146092g);
                } else if (!c20492a.m131761f(iM131768l)) {
                }
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        int i3 = this.f146087b;
        if (i3 != 0) {
            c20520b.m131830d(1, i3);
        }
        q qVar = this.f146088c;
        if (qVar != null) {
            c20520b.m131823b(2, qVar);
        }
        o oVar = this.f146089d;
        if (oVar != null) {
            c20520b.m131823b(3, oVar);
        }
        p pVar = this.f146090e;
        if (pVar != null) {
            c20520b.m131823b(4, pVar);
        }
        b bVar = this.f146091f;
        if (bVar != null) {
            c20520b.m131823b(5, bVar);
        }
        h hVar = this.f146092g;
        if (hVar != null) {
            c20520b.m131823b(6, hVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20283Rf m131173b() {
        this.f146087b = 0;
        this.f146088c = null;
        this.f146089d = null;
        this.f146090e = null;
        this.f146091f = null;
        this.f146092g = null;
        this.f147241a = -1;
        return this;
    }
}
