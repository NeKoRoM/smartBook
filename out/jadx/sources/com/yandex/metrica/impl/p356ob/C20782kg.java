package com.yandex.metrica.impl.p356ob;

import com.google.protobuf.DescriptorProtos;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg */
/* JADX INFO: loaded from: classes3.dex */
public final class C20782kg extends AbstractC20603e {

    /* JADX INFO: renamed from: A */
    public String f147881A;

    /* JADX INFO: renamed from: B */
    public String f147882B;

    /* JADX INFO: renamed from: C */
    public String f147883C;

    /* JADX INFO: renamed from: D */
    public String f147884D;

    /* JADX INFO: renamed from: E */
    public String f147885E;

    /* JADX INFO: renamed from: F */
    public long f147886F;

    /* JADX INFO: renamed from: G */
    public long f147887G;

    /* JADX INFO: renamed from: H */
    public boolean f147888H;

    /* JADX INFO: renamed from: I */
    public m f147889I;

    /* JADX INFO: renamed from: J */
    public j f147890J;

    /* JADX INFO: renamed from: K */
    public int f147891K;

    /* JADX INFO: renamed from: L */
    public int f147892L;

    /* JADX INFO: renamed from: M */
    public v f147893M;

    /* JADX INFO: renamed from: N */
    public u f147894N;

    /* JADX INFO: renamed from: O */
    public u f147895O;

    /* JADX INFO: renamed from: P */
    public u f147896P;

    /* JADX INFO: renamed from: Q */
    public s f147897Q;

    /* JADX INFO: renamed from: R */
    public c f147898R;

    /* JADX INFO: renamed from: S */
    public f f147899S;

    /* JADX INFO: renamed from: T */
    public String[] f147900T;

    /* JADX INFO: renamed from: U */
    public b f147901U;

    /* JADX INFO: renamed from: V */
    public a f147902V;

    /* JADX INFO: renamed from: W */
    public h f147903W;

    /* JADX INFO: renamed from: X */
    public g f147904X;

    /* JADX INFO: renamed from: Y */
    public q f147905Y;

    /* JADX INFO: renamed from: b */
    public String f147906b;

    /* JADX INFO: renamed from: c */
    public long f147907c;

    /* JADX INFO: renamed from: d */
    public String[] f147908d;

    /* JADX INFO: renamed from: e */
    public String f147909e;

    /* JADX INFO: renamed from: f */
    public String f147910f;

    /* JADX INFO: renamed from: g */
    public String[] f147911g;

    /* JADX INFO: renamed from: h */
    public String[] f147912h;

    /* JADX INFO: renamed from: i */
    public String[] f147913i;

    /* JADX INFO: renamed from: j */
    public String[] f147914j;

    /* JADX INFO: renamed from: k */
    public d[] f147915k;

    /* JADX INFO: renamed from: l */
    public i f147916l;

    /* JADX INFO: renamed from: m */
    public k[] f147917m;

    /* JADX INFO: renamed from: n */
    public y f147918n;

    /* JADX INFO: renamed from: o */
    public p f147919o;

    /* JADX INFO: renamed from: p */
    public n[] f147920p;

    /* JADX INFO: renamed from: q */
    public String f147921q;

    /* JADX INFO: renamed from: r */
    public String f147922r;

    /* JADX INFO: renamed from: s */
    public String f147923s;

    /* JADX INFO: renamed from: t */
    public boolean f147924t;

    /* JADX INFO: renamed from: u */
    public String f147925u;

    /* JADX INFO: renamed from: v */
    public String[] f147926v;

    /* JADX INFO: renamed from: w */
    public r f147927w;

    /* JADX INFO: renamed from: x */
    public boolean f147928x;

    /* JADX INFO: renamed from: y */
    public l[] f147929y;

    /* JADX INFO: renamed from: z */
    public o f147930z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public b[] f147931b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class C28387a extends AbstractC20603e {

            /* JADX INFO: renamed from: b */
            public String f147932b;

            public C28387a() {
                m132457b();
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                if (this.f147932b.equals("")) {
                    return 0;
                }
                return C20520b.m131807a(1, this.f147932b);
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
                        this.f147932b = c20492a.m131767k();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                if (this.f147932b.equals("")) {
                    return;
                }
                c20520b.m131824b(1, this.f147932b);
            }

            /* JADX INFO: renamed from: b */
            public C28387a m132457b() {
                this.f147932b = "";
                this.f147241a = -1;
                return this;
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$a$b */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class b extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile b[] f147933d;

            /* JADX INFO: renamed from: b */
            public String f147934b;

            /* JADX INFO: renamed from: c */
            public C28387a f147935c;

            public b() {
                m132459b();
            }

            /* JADX INFO: renamed from: c */
            public static b[] m132458c() {
                if (f147933d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f147933d == null) {
                                f147933d = new b[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f147933d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                int iM131807a = !this.f147934b.equals("") ? C20520b.m131807a(1, this.f147934b) : 0;
                C28387a c28387a = this.f147935c;
                return c28387a != null ? iM131807a + C20520b.m131806a(2, c28387a) : iM131807a;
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
                        this.f147934b = c20492a.m131767k();
                    } else if (iM131768l == 18) {
                        if (this.f147935c == null) {
                            this.f147935c = new C28387a();
                        }
                        c20492a.m131751a(this.f147935c);
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                if (!this.f147934b.equals("")) {
                    c20520b.m131824b(1, this.f147934b);
                }
                C28387a c28387a = this.f147935c;
                if (c28387a != null) {
                    c20520b.m131823b(2, c28387a);
                }
            }

            /* JADX INFO: renamed from: b */
            public b m132459b() {
                this.f147934b = "";
                this.f147935c = null;
                this.f147241a = -1;
                return this;
            }
        }

        public a() {
            m132456b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            b[] bVarArr = this.f147931b;
            int i3 = 0;
            if (bVarArr == null || bVarArr.length <= 0) {
                return 0;
            }
            int iM131806a = 0;
            while (true) {
                b[] bVarArr2 = this.f147931b;
                if (i3 >= bVarArr2.length) {
                    return iM131806a;
                }
                b bVar = bVarArr2[i3];
                if (bVar != null) {
                    iM131806a += C20520b.m131806a(1, bVar);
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
                    b[] bVarArr = this.f147931b;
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
                    this.f147931b = bVarArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            b[] bVarArr = this.f147931b;
            if (bVarArr == null || bVarArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                b[] bVarArr2 = this.f147931b;
                if (i3 >= bVarArr2.length) {
                    return;
                }
                b bVar = bVarArr2[i3];
                if (bVar != null) {
                    c20520b.m131823b(1, bVar);
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public a m132456b() {
            this.f147931b = b.m132458c();
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public int f147936b;

        /* JADX INFO: renamed from: c */
        public int f147937c;

        public b() {
            m132460b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int i3 = this.f147936b;
            int iM131804a = i3 != 86400 ? C20520b.m131804a(1, i3) : 0;
            int i4 = this.f147937c;
            return i4 != 86400 ? iM131804a + C20520b.m131804a(2, i4) : iM131804a;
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
                    this.f147936b = c20492a.m131764h();
                } else if (iM131768l == 16) {
                    this.f147937c = c20492a.m131764h();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            int i3 = this.f147936b;
            if (i3 != 86400) {
                c20520b.m131830d(1, i3);
            }
            int i4 = this.f147937c;
            if (i4 != 86400) {
                c20520b.m131830d(2, i4);
            }
        }

        /* JADX INFO: renamed from: b */
        public b m132460b() {
            this.f147936b = 86400;
            this.f147937c = 86400;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class c extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f147938b;

        /* JADX INFO: renamed from: c */
        public long f147939c;

        /* JADX INFO: renamed from: d */
        public long f147940d;

        /* JADX INFO: renamed from: e */
        public long f147941e;

        public c() {
            m132461b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            long j3 = this.f147938b;
            int iM131805a = j3 != 10000 ? C20520b.m131805a(1, j3) : 0;
            long j4 = this.f147939c;
            if (j4 != 10000) {
                iM131805a += C20520b.m131805a(2, j4);
            }
            long j5 = this.f147940d;
            if (j5 != 10000) {
                iM131805a += C20520b.m131805a(3, j5);
            }
            long j6 = this.f147941e;
            return j6 != 10000 ? iM131805a + C20520b.m131805a(4, j6) : iM131805a;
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
                    this.f147938b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f147939c = c20492a.m131765i();
                } else if (iM131768l == 24) {
                    this.f147940d = c20492a.m131765i();
                } else if (iM131768l == 32) {
                    this.f147941e = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            long j3 = this.f147938b;
            if (j3 != 10000) {
                c20520b.m131828c(1, j3);
            }
            long j4 = this.f147939c;
            if (j4 != 10000) {
                c20520b.m131828c(2, j4);
            }
            long j5 = this.f147940d;
            if (j5 != 10000) {
                c20520b.m131828c(3, j5);
            }
            long j6 = this.f147941e;
            if (j6 != 10000) {
                c20520b.m131828c(4, j6);
            }
        }

        /* JADX INFO: renamed from: b */
        public c m132461b() {
            this.f147938b = 10000L;
            this.f147939c = 10000L;
            this.f147940d = 10000L;
            this.f147941e = 10000L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$d */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class d extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile d[] f147942d;

        /* JADX INFO: renamed from: b */
        public String f147943b;

        /* JADX INFO: renamed from: c */
        public String[] f147944c;

        public d() {
            m132463b();
        }

        /* JADX INFO: renamed from: c */
        public static d[] m132462c() {
            if (f147942d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147942d == null) {
                            f147942d = new d[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147942d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int i3 = 0;
            int iM131807a = !this.f147943b.equals("") ? C20520b.m131807a(1, this.f147943b) : 0;
            String[] strArr = this.f147944c;
            if (strArr == null || strArr.length <= 0) {
                return iM131807a;
            }
            int iM131812a = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.f147944c;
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
                    this.f147943b = c20492a.m131767k();
                } else if (iM131768l == 18) {
                    int iM132135a = C20657g.m132135a(c20492a, 18);
                    String[] strArr = this.f147944c;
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
                    this.f147944c = strArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            if (!this.f147943b.equals("")) {
                c20520b.m131824b(1, this.f147943b);
            }
            String[] strArr = this.f147944c;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.f147944c;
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
        public d m132463b() {
            this.f147943b = "";
            this.f147944c = C20657g.f147415b;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$e */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class e extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f147945b;

        /* JADX INFO: renamed from: c */
        public int f147946c;

        public e() {
            m132464b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131805a = C20520b.m131805a(1, this.f147945b);
            int i3 = this.f147946c;
            return i3 != 86400 ? iM131805a + C20520b.m131804a(2, i3) : iM131805a;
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
                    this.f147945b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f147946c = c20492a.m131764h();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131828c(1, this.f147945b);
            int i3 = this.f147946c;
            if (i3 != 86400) {
                c20520b.m131830d(2, i3);
            }
        }

        /* JADX INFO: renamed from: b */
        public e m132464b() {
            this.f147945b = 0L;
            this.f147946c = 86400;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$f */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class f extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public e f147947b;

        /* JADX INFO: renamed from: c */
        public e f147948c;

        /* JADX INFO: renamed from: d */
        public e f147949d;

        public f() {
            m132465b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            e eVar = this.f147947b;
            int iM131806a = eVar != null ? C20520b.m131806a(1, eVar) : 0;
            e eVar2 = this.f147948c;
            if (eVar2 != null) {
                iM131806a += C20520b.m131806a(2, eVar2);
            }
            e eVar3 = this.f147949d;
            return eVar3 != null ? iM131806a + C20520b.m131806a(3, eVar3) : iM131806a;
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
                    if (this.f147947b == null) {
                        this.f147947b = new e();
                    }
                    c20492a.m131751a(this.f147947b);
                } else if (iM131768l == 18) {
                    if (this.f147948c == null) {
                        this.f147948c = new e();
                    }
                    c20492a.m131751a(this.f147948c);
                } else if (iM131768l == 26) {
                    if (this.f147949d == null) {
                        this.f147949d = new e();
                    }
                    c20492a.m131751a(this.f147949d);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            e eVar = this.f147947b;
            if (eVar != null) {
                c20520b.m131823b(1, eVar);
            }
            e eVar2 = this.f147948c;
            if (eVar2 != null) {
                c20520b.m131823b(2, eVar2);
            }
            e eVar3 = this.f147949d;
            if (eVar3 != null) {
                c20520b.m131823b(3, eVar3);
            }
        }

        /* JADX INFO: renamed from: b */
        public f m132465b() {
            this.f147947b = null;
            this.f147948c = null;
            this.f147949d = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$g */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class g extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f147950b;

        public g() {
            m132466b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            long j3 = this.f147950b;
            if (j3 != 1209600) {
                return C20520b.m131816b(1, j3);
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
                if (iM131768l == 8) {
                    this.f147950b = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            long j3 = this.f147950b;
            if (j3 != 1209600) {
                c20520b.m131834e(1, j3);
            }
        }

        /* JADX INFO: renamed from: b */
        public g m132466b() {
            this.f147950b = 1209600L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$h */
    /* JADX INFO: loaded from: classes.dex */
    public static final class h extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public String f147951b;

        /* JADX INFO: renamed from: c */
        public int f147952c;

        /* JADX INFO: renamed from: d */
        public int f147953d;

        /* JADX INFO: renamed from: e */
        public boolean f147954e;

        /* JADX INFO: renamed from: f */
        public boolean f147955f;

        public h() {
            m132467b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131807a = !this.f147951b.equals("") ? C20520b.m131807a(1, this.f147951b) : 0;
            int i3 = this.f147952c;
            if (i3 != 600) {
                iM131807a += C20520b.m131818c(2, i3);
            }
            int i4 = this.f147953d;
            if (i4 != 300) {
                iM131807a += C20520b.m131818c(3, i4);
            }
            boolean z2 = this.f147954e;
            if (z2) {
                iM131807a += C20520b.m131808a(4, z2);
            }
            boolean z3 = this.f147955f;
            return !z3 ? iM131807a + C20520b.m131808a(5, z3) : iM131807a;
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
                    this.f147951b = c20492a.m131767k();
                } else if (iM131768l == 16) {
                    this.f147952c = c20492a.m131764h();
                } else if (iM131768l == 24) {
                    this.f147953d = c20492a.m131764h();
                } else if (iM131768l == 32) {
                    this.f147954e = c20492a.m131755c();
                } else if (iM131768l == 40) {
                    this.f147955f = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            if (!this.f147951b.equals("")) {
                c20520b.m131824b(1, this.f147951b);
            }
            int i3 = this.f147952c;
            if (i3 != 600) {
                c20520b.m131835f(2, i3);
            }
            int i4 = this.f147953d;
            if (i4 != 300) {
                c20520b.m131835f(3, i4);
            }
            boolean z2 = this.f147954e;
            if (z2) {
                c20520b.m131825b(4, z2);
            }
            boolean z3 = this.f147955f;
            if (!z3) {
                c20520b.m131825b(5, z3);
            }
        }

        /* JADX INFO: renamed from: b */
        public h m132467b() {
            this.f147951b = "";
            this.f147952c = 600;
            this.f147953d = 300;
            this.f147954e = false;
            this.f147955f = true;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$i */
    public static final class i extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public boolean f147956b;

        /* JADX INFO: renamed from: c */
        public boolean f147957c;

        /* JADX INFO: renamed from: d */
        public boolean f147958d;

        /* JADX INFO: renamed from: e */
        public boolean f147959e;

        /* JADX INFO: renamed from: f */
        public boolean f147960f;

        /* JADX INFO: renamed from: g */
        public boolean f147961g;

        /* JADX INFO: renamed from: h */
        public boolean f147962h;

        /* JADX INFO: renamed from: i */
        public boolean f147963i;

        /* JADX INFO: renamed from: j */
        public boolean f147964j;

        /* JADX INFO: renamed from: k */
        public boolean f147965k;

        /* JADX INFO: renamed from: l */
        public boolean f147966l;

        /* JADX INFO: renamed from: m */
        public boolean f147967m;

        /* JADX INFO: renamed from: n */
        public boolean f147968n;

        /* JADX INFO: renamed from: o */
        public boolean f147969o;

        /* JADX INFO: renamed from: p */
        public boolean f147970p;

        /* JADX INFO: renamed from: q */
        public boolean f147971q;

        /* JADX INFO: renamed from: r */
        public boolean f147972r;

        /* JADX INFO: renamed from: s */
        public boolean f147973s;

        /* JADX INFO: renamed from: t */
        public boolean f147974t;

        /* JADX INFO: renamed from: u */
        public boolean f147975u;

        /* JADX INFO: renamed from: v */
        public boolean f147976v;

        /* JADX INFO: renamed from: w */
        public boolean f147977w;

        /* JADX INFO: renamed from: x */
        public boolean f147978x;

        /* JADX INFO: renamed from: y */
        public boolean f147979y;

        /* JADX INFO: renamed from: z */
        public int f147980z;

        public i() {
            m132468b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131808a = C20520b.m131808a(1, this.f147956b) + C20520b.m131808a(2, this.f147957c) + C20520b.m131808a(3, this.f147958d) + C20520b.m131808a(4, this.f147959e) + C20520b.m131808a(6, this.f147960f) + C20520b.m131808a(8, this.f147961g) + C20520b.m131808a(9, this.f147962h) + C20520b.m131808a(11, this.f147963i) + C20520b.m131808a(12, this.f147964j) + C20520b.m131808a(15, this.f147965k) + C20520b.m131808a(16, this.f147966l) + C20520b.m131808a(18, this.f147967m) + C20520b.m131808a(19, this.f147968n) + C20520b.m131808a(20, this.f147969o) + C20520b.m131808a(21, this.f147970p) + C20520b.m131808a(22, this.f147971q) + C20520b.m131808a(23, this.f147972r) + C20520b.m131808a(24, this.f147973s) + C20520b.m131808a(25, this.f147974t) + C20520b.m131808a(26, this.f147975u) + C20520b.m131808a(27, this.f147976v) + C20520b.m131808a(28, this.f147977w);
            boolean z2 = this.f147978x;
            if (z2) {
                iM131808a += C20520b.m131808a(29, z2);
            }
            boolean z3 = this.f147979y;
            if (z3) {
                iM131808a += C20520b.m131808a(33, z3);
            }
            int i3 = this.f147980z;
            return i3 != -1 ? iM131808a + C20520b.m131804a(34, i3) : iM131808a;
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
                        this.f147956b = c20492a.m131755c();
                        break;
                    case 16:
                        this.f147957c = c20492a.m131755c();
                        break;
                    case 24:
                        this.f147958d = c20492a.m131755c();
                        break;
                    case 32:
                        this.f147959e = c20492a.m131755c();
                        break;
                    case 48:
                        this.f147960f = c20492a.m131755c();
                        break;
                    case 64:
                        this.f147961g = c20492a.m131755c();
                        break;
                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        this.f147962h = c20492a.m131755c();
                        break;
                    case 88:
                        this.f147963i = c20492a.m131755c();
                        break;
                    case 96:
                        this.f147964j = c20492a.m131755c();
                        break;
                    case 120:
                        this.f147965k = c20492a.m131755c();
                        break;
                    case 128:
                        this.f147966l = c20492a.m131755c();
                        break;
                    case 144:
                        this.f147967m = c20492a.m131755c();
                        break;
                    case 152:
                        this.f147968n = c20492a.m131755c();
                        break;
                    case 160:
                        this.f147969o = c20492a.m131755c();
                        break;
                    case 168:
                        this.f147970p = c20492a.m131755c();
                        break;
                    case 176:
                        this.f147971q = c20492a.m131755c();
                        break;
                    case 184:
                        this.f147972r = c20492a.m131755c();
                        break;
                    case PsExtractor.AUDIO_STREAM /* 192 */:
                        this.f147973s = c20492a.m131755c();
                        break;
                    case 200:
                        this.f147974t = c20492a.m131755c();
                        break;
                    case 208:
                        this.f147975u = c20492a.m131755c();
                        break;
                    case 216:
                        this.f147976v = c20492a.m131755c();
                        break;
                    case 224:
                        this.f147977w = c20492a.m131755c();
                        break;
                    case 232:
                        this.f147978x = c20492a.m131755c();
                        break;
                    case 264:
                        this.f147979y = c20492a.m131755c();
                        break;
                    case 272:
                        int iM131764h = c20492a.m131764h();
                        if (iM131764h == -1 || iM131764h == 0 || iM131764h == 1) {
                            this.f147980z = iM131764h;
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
            c20520b.m131825b(1, this.f147956b);
            c20520b.m131825b(2, this.f147957c);
            c20520b.m131825b(3, this.f147958d);
            c20520b.m131825b(4, this.f147959e);
            c20520b.m131825b(6, this.f147960f);
            c20520b.m131825b(8, this.f147961g);
            c20520b.m131825b(9, this.f147962h);
            c20520b.m131825b(11, this.f147963i);
            c20520b.m131825b(12, this.f147964j);
            c20520b.m131825b(15, this.f147965k);
            c20520b.m131825b(16, this.f147966l);
            c20520b.m131825b(18, this.f147967m);
            c20520b.m131825b(19, this.f147968n);
            c20520b.m131825b(20, this.f147969o);
            c20520b.m131825b(21, this.f147970p);
            c20520b.m131825b(22, this.f147971q);
            c20520b.m131825b(23, this.f147972r);
            c20520b.m131825b(24, this.f147973s);
            c20520b.m131825b(25, this.f147974t);
            c20520b.m131825b(26, this.f147975u);
            c20520b.m131825b(27, this.f147976v);
            c20520b.m131825b(28, this.f147977w);
            boolean z2 = this.f147978x;
            if (z2) {
                c20520b.m131825b(29, z2);
            }
            boolean z3 = this.f147979y;
            if (z3) {
                c20520b.m131825b(33, z3);
            }
            int i3 = this.f147980z;
            if (i3 != -1) {
                c20520b.m131830d(34, i3);
            }
        }

        /* JADX INFO: renamed from: b */
        public i m132468b() {
            this.f147956b = false;
            this.f147957c = false;
            this.f147958d = false;
            this.f147959e = false;
            this.f147960f = false;
            this.f147961g = false;
            this.f147962h = false;
            this.f147963i = false;
            this.f147964j = false;
            this.f147965k = false;
            this.f147966l = true;
            this.f147967m = false;
            this.f147968n = false;
            this.f147969o = false;
            this.f147970p = false;
            this.f147971q = false;
            this.f147972r = false;
            this.f147973s = false;
            this.f147974t = false;
            this.f147975u = false;
            this.f147976v = true;
            this.f147977w = false;
            this.f147978x = false;
            this.f147979y = false;
            this.f147980z = -1;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$j */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class j extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f147981b;

        public j() {
            m132469b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131805a(1, this.f147981b);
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
                    this.f147981b = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131828c(1, this.f147981b);
        }

        /* JADX INFO: renamed from: b */
        public j m132469b() {
            this.f147981b = 900L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$k */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class k extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile k[] f147982d;

        /* JADX INFO: renamed from: b */
        public a f147983b;

        /* JADX INFO: renamed from: c */
        public b f147984c;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$k$a */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: b */
            public long f147985b;

            /* JADX INFO: renamed from: c */
            public float f147986c;

            /* JADX INFO: renamed from: d */
            public int f147987d;

            /* JADX INFO: renamed from: e */
            public int f147988e;

            /* JADX INFO: renamed from: f */
            public long f147989f;

            /* JADX INFO: renamed from: g */
            public int f147990g;

            /* JADX INFO: renamed from: h */
            public boolean f147991h;

            /* JADX INFO: renamed from: i */
            public boolean f147992i;

            /* JADX INFO: renamed from: j */
            public boolean f147993j;

            /* JADX INFO: renamed from: k */
            public long f147994k;

            /* JADX INFO: renamed from: l */
            public C28388a f147995l;

            /* JADX INFO: renamed from: m */
            public C28388a f147996m;

            /* JADX INFO: renamed from: n */
            public C28388a f147997n;

            /* JADX INFO: renamed from: o */
            public C28388a f147998o;

            /* JADX INFO: renamed from: p */
            public b f147999p;

            /* JADX INFO: renamed from: q */
            public boolean f148000q;

            /* JADX INFO: renamed from: r */
            public boolean f148001r;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes14.dex */
            public static final class C28388a extends AbstractC20603e {

                /* JADX INFO: renamed from: b */
                public boolean f148002b;

                /* JADX INFO: renamed from: c */
                public boolean f148003c;

                /* JADX INFO: renamed from: d */
                public C28389a f148004d;

                /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$k$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: loaded from: classes11.dex */
                public static final class C28389a extends AbstractC20603e {

                    /* JADX INFO: renamed from: b */
                    public long f148005b;

                    /* JADX INFO: renamed from: c */
                    public long f148006c;

                    public C28389a() {
                        m132474b();
                    }

                    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                    /* JADX INFO: renamed from: a */
                    protected int mo130516a() {
                        return C20520b.m131805a(1, this.f148005b) + C20520b.m131805a(2, this.f148006c);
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
                                this.f148005b = c20492a.m131765i();
                            } else if (iM131768l == 16) {
                                this.f148006c = c20492a.m131765i();
                            } else if (!c20492a.m131761f(iM131768l)) {
                                break;
                            }
                        }
                        return this;
                    }

                    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                    /* JADX INFO: renamed from: a */
                    public void mo130518a(C20520b c20520b) throws IOException {
                        c20520b.m131828c(1, this.f148005b);
                        c20520b.m131828c(2, this.f148006c);
                    }

                    /* JADX INFO: renamed from: b */
                    public C28389a m132474b() {
                        this.f148005b = 0L;
                        this.f148006c = 0L;
                        this.f147241a = -1;
                        return this;
                    }
                }

                public C28388a() {
                    m132473b();
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                protected int mo130516a() {
                    int iM131808a = C20520b.m131808a(1, this.f148002b) + C20520b.m131808a(2, this.f148003c);
                    C28389a c28389a = this.f148004d;
                    return c28389a != null ? iM131808a + C20520b.m131806a(3, c28389a) : iM131808a;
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
                            this.f148002b = c20492a.m131755c();
                        } else if (iM131768l == 16) {
                            this.f148003c = c20492a.m131755c();
                        } else if (iM131768l == 26) {
                            if (this.f148004d == null) {
                                this.f148004d = new C28389a();
                            }
                            c20492a.m131751a(this.f148004d);
                        } else if (!c20492a.m131761f(iM131768l)) {
                            break;
                        }
                    }
                    return this;
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                public void mo130518a(C20520b c20520b) throws IOException {
                    c20520b.m131825b(1, this.f148002b);
                    c20520b.m131825b(2, this.f148003c);
                    C28389a c28389a = this.f148004d;
                    if (c28389a != null) {
                        c20520b.m131823b(3, c28389a);
                    }
                }

                /* JADX INFO: renamed from: b */
                public C28388a m132473b() {
                    this.f148002b = true;
                    this.f148003c = false;
                    this.f148004d = null;
                    this.f147241a = -1;
                    return this;
                }
            }

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$k$a$b */
            /* JADX INFO: loaded from: classes8.dex */
            public static final class b extends AbstractC20603e {

                /* JADX INFO: renamed from: b */
                public boolean f148007b;

                /* JADX INFO: renamed from: c */
                public boolean f148008c;

                /* JADX INFO: renamed from: d */
                public C28390a f148009d;

                /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$k$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: loaded from: classes13.dex */
                public static final class C28390a extends AbstractC20603e {

                    /* JADX INFO: renamed from: b */
                    public long f148010b;

                    /* JADX INFO: renamed from: c */
                    public long f148011c;

                    /* JADX INFO: renamed from: d */
                    public int f148012d;

                    public C28390a() {
                        m132476b();
                    }

                    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                    /* JADX INFO: renamed from: a */
                    protected int mo130516a() {
                        return C20520b.m131805a(1, this.f148010b) + C20520b.m131805a(2, this.f148011c) + C20520b.m131804a(3, this.f148012d);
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
                                this.f148010b = c20492a.m131765i();
                            } else if (iM131768l == 16) {
                                this.f148011c = c20492a.m131765i();
                            } else if (iM131768l == 24) {
                                int iM131764h = c20492a.m131764h();
                                if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                                    this.f148012d = iM131764h;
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
                        c20520b.m131828c(1, this.f148010b);
                        c20520b.m131828c(2, this.f148011c);
                        c20520b.m131830d(3, this.f148012d);
                    }

                    /* JADX INFO: renamed from: b */
                    public C28390a m132476b() {
                        this.f148010b = 0L;
                        this.f148011c = 0L;
                        this.f148012d = 0;
                        this.f147241a = -1;
                        return this;
                    }
                }

                public b() {
                    m132475b();
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                protected int mo130516a() {
                    int iM131808a = C20520b.m131808a(1, this.f148007b) + C20520b.m131808a(2, this.f148008c);
                    C28390a c28390a = this.f148009d;
                    return c28390a != null ? iM131808a + C20520b.m131806a(3, c28390a) : iM131808a;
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
                            this.f148007b = c20492a.m131755c();
                        } else if (iM131768l == 16) {
                            this.f148008c = c20492a.m131755c();
                        } else if (iM131768l == 26) {
                            if (this.f148009d == null) {
                                this.f148009d = new C28390a();
                            }
                            c20492a.m131751a(this.f148009d);
                        } else if (!c20492a.m131761f(iM131768l)) {
                            break;
                        }
                    }
                    return this;
                }

                @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
                /* JADX INFO: renamed from: a */
                public void mo130518a(C20520b c20520b) throws IOException {
                    c20520b.m131825b(1, this.f148007b);
                    c20520b.m131825b(2, this.f148008c);
                    C28390a c28390a = this.f148009d;
                    if (c28390a != null) {
                        c20520b.m131823b(3, c28390a);
                    }
                }

                /* JADX INFO: renamed from: b */
                public b m132475b() {
                    this.f148007b = true;
                    this.f148008c = false;
                    this.f148009d = null;
                    this.f147241a = -1;
                    return this;
                }
            }

            public a() {
                m132472b();
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                int iM131805a = C20520b.m131805a(1, this.f147985b) + C20520b.m131817c(2) + 4 + C20520b.m131804a(3, this.f147987d) + C20520b.m131804a(4, this.f147988e) + C20520b.m131805a(5, this.f147989f) + C20520b.m131804a(6, this.f147990g) + C20520b.m131808a(7, this.f147991h) + C20520b.m131808a(8, this.f147992i) + C20520b.m131805a(9, this.f147994k);
                C28388a c28388a = this.f147995l;
                if (c28388a != null) {
                    iM131805a += C20520b.m131806a(10, c28388a);
                }
                C28388a c28388a2 = this.f147996m;
                if (c28388a2 != null) {
                    iM131805a += C20520b.m131806a(11, c28388a2);
                }
                C28388a c28388a3 = this.f147997n;
                if (c28388a3 != null) {
                    iM131805a += C20520b.m131806a(12, c28388a3);
                }
                int iM131808a = iM131805a + C20520b.m131808a(13, this.f147993j);
                C28388a c28388a4 = this.f147998o;
                if (c28388a4 != null) {
                    iM131808a += C20520b.m131806a(14, c28388a4);
                }
                b bVar = this.f147999p;
                if (bVar != null) {
                    iM131808a += C20520b.m131806a(15, bVar);
                }
                boolean z2 = this.f148000q;
                if (z2) {
                    iM131808a += C20520b.m131808a(16, z2);
                }
                boolean z3 = this.f148001r;
                return z3 ? iM131808a + C20520b.m131808a(17, z3) : iM131808a;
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
                            this.f147985b = c20492a.m131765i();
                            break;
                        case 21:
                            this.f147986c = Float.intBitsToFloat(c20492a.m131760f());
                            break;
                        case 24:
                            this.f147987d = c20492a.m131764h();
                            break;
                        case 32:
                            this.f147988e = c20492a.m131764h();
                            break;
                        case 40:
                            this.f147989f = c20492a.m131765i();
                            break;
                        case 48:
                            this.f147990g = c20492a.m131764h();
                            break;
                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                            this.f147991h = c20492a.m131755c();
                            break;
                        case 64:
                            this.f147992i = c20492a.m131755c();
                            break;
                        case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                            this.f147994k = c20492a.m131765i();
                            break;
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                            if (this.f147995l == null) {
                                this.f147995l = new C28388a();
                            }
                            c20492a.m131751a(this.f147995l);
                            break;
                        case 90:
                            if (this.f147996m == null) {
                                this.f147996m = new C28388a();
                            }
                            c20492a.m131751a(this.f147996m);
                            break;
                        case 98:
                            if (this.f147997n == null) {
                                this.f147997n = new C28388a();
                            }
                            c20492a.m131751a(this.f147997n);
                            break;
                        case 104:
                            this.f147993j = c20492a.m131755c();
                            break;
                        case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                            if (this.f147998o == null) {
                                this.f147998o = new C28388a();
                            }
                            c20492a.m131751a(this.f147998o);
                            break;
                        case 122:
                            if (this.f147999p == null) {
                                this.f147999p = new b();
                            }
                            c20492a.m131751a(this.f147999p);
                            break;
                        case 128:
                            this.f148000q = c20492a.m131755c();
                            break;
                        case 136:
                            this.f148001r = c20492a.m131755c();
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
                c20520b.m131828c(1, this.f147985b);
                c20520b.m131820a(2, this.f147986c);
                c20520b.m131830d(3, this.f147987d);
                c20520b.m131830d(4, this.f147988e);
                c20520b.m131828c(5, this.f147989f);
                c20520b.m131830d(6, this.f147990g);
                c20520b.m131825b(7, this.f147991h);
                c20520b.m131825b(8, this.f147992i);
                c20520b.m131828c(9, this.f147994k);
                C28388a c28388a = this.f147995l;
                if (c28388a != null) {
                    c20520b.m131823b(10, c28388a);
                }
                C28388a c28388a2 = this.f147996m;
                if (c28388a2 != null) {
                    c20520b.m131823b(11, c28388a2);
                }
                C28388a c28388a3 = this.f147997n;
                if (c28388a3 != null) {
                    c20520b.m131823b(12, c28388a3);
                }
                c20520b.m131825b(13, this.f147993j);
                C28388a c28388a4 = this.f147998o;
                if (c28388a4 != null) {
                    c20520b.m131823b(14, c28388a4);
                }
                b bVar = this.f147999p;
                if (bVar != null) {
                    c20520b.m131823b(15, bVar);
                }
                boolean z2 = this.f148000q;
                if (z2) {
                    c20520b.m131825b(16, z2);
                }
                boolean z3 = this.f148001r;
                if (z3) {
                    c20520b.m131825b(17, z3);
                }
            }

            /* JADX INFO: renamed from: b */
            public a m132472b() {
                this.f147985b = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                this.f147986c = 10.0f;
                this.f147987d = 20;
                this.f147988e = 200;
                this.f147989f = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                this.f147990g = 10000;
                this.f147991h = false;
                this.f147992i = false;
                this.f147993j = true;
                this.f147994k = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                this.f147995l = null;
                this.f147996m = null;
                this.f147997n = null;
                this.f147998o = null;
                this.f147999p = null;
                this.f148000q = false;
                this.f148001r = false;
                this.f147241a = -1;
                return this;
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$k$b */
        /* JADX INFO: loaded from: classes.dex */
        public static final class b extends AbstractC20603e {

            /* JADX INFO: renamed from: b */
            public int[] f148013b;

            /* JADX INFO: renamed from: c */
            public int[] f148014c;

            public b() {
                m132477b();
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                int length;
                int[] iArr;
                int[] iArr2 = this.f148013b;
                int i3 = 0;
                if (iArr2 == null || iArr2.length <= 0) {
                    length = 0;
                } else {
                    int i4 = 0;
                    int iM131802a = 0;
                    while (true) {
                        iArr = this.f148013b;
                        if (i4 >= iArr.length) {
                            break;
                        }
                        iM131802a += C20520b.m131802a(iArr[i4]);
                        i4++;
                    }
                    length = iM131802a + iArr.length;
                }
                int[] iArr3 = this.f148014c;
                if (iArr3 == null || iArr3.length <= 0) {
                    return length;
                }
                int iM131802a2 = 0;
                while (true) {
                    int[] iArr4 = this.f148014c;
                    if (i3 >= iArr4.length) {
                        return length + iM131802a2 + iArr4.length;
                    }
                    iM131802a2 += C20520b.m131802a(iArr4[i3]);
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
                    if (iM131768l != 8) {
                        if (iM131768l != 10) {
                            if (iM131768l != 16) {
                                if (iM131768l != 18) {
                                    if (!c20492a.m131761f(iM131768l)) {
                                        break;
                                    }
                                } else {
                                    int iM131754c = c20492a.m131754c(c20492a.m131764h());
                                    int iM131752b = c20492a.m131752b();
                                    int i3 = 0;
                                    while (c20492a.m131749a() > 0) {
                                        int iM131764h = c20492a.m131764h();
                                        if (iM131764h == 0 || iM131764h == 2 || iM131764h == 3) {
                                            i3++;
                                        }
                                    }
                                    if (i3 != 0) {
                                        c20492a.m131759e(iM131752b);
                                        int[] iArr = this.f148014c;
                                        int length = iArr == null ? 0 : iArr.length;
                                        int[] iArr2 = new int[i3 + length];
                                        if (length != 0) {
                                            System.arraycopy(iArr, 0, iArr2, 0, length);
                                        }
                                        while (c20492a.m131749a() > 0) {
                                            int iM131764h2 = c20492a.m131764h();
                                            if (iM131764h2 == 0 || iM131764h2 == 2 || iM131764h2 == 3) {
                                                iArr2[length] = iM131764h2;
                                                length++;
                                            }
                                        }
                                        this.f148014c = iArr2;
                                    }
                                    c20492a.m131753b(iM131754c);
                                }
                            } else {
                                int iM132135a = C20657g.m132135a(c20492a, 16);
                                int[] iArr3 = new int[iM132135a];
                                int i4 = 0;
                                for (int i5 = 0; i5 < iM132135a; i5++) {
                                    if (i5 != 0) {
                                        c20492a.m131768l();
                                    }
                                    int iM131764h3 = c20492a.m131764h();
                                    if (iM131764h3 == 0 || iM131764h3 == 2 || iM131764h3 == 3) {
                                        iArr3[i4] = iM131764h3;
                                        i4++;
                                    }
                                }
                                if (i4 != 0) {
                                    int[] iArr4 = this.f148014c;
                                    int length2 = iArr4 == null ? 0 : iArr4.length;
                                    if (length2 == 0 && i4 == iM132135a) {
                                        this.f148014c = iArr3;
                                    } else {
                                        int[] iArr5 = new int[length2 + i4];
                                        if (length2 != 0) {
                                            System.arraycopy(iArr4, 0, iArr5, 0, length2);
                                        }
                                        System.arraycopy(iArr3, 0, iArr5, length2, i4);
                                        this.f148014c = iArr5;
                                    }
                                }
                            }
                        } else {
                            int iM131754c2 = c20492a.m131754c(c20492a.m131764h());
                            int iM131752b2 = c20492a.m131752b();
                            int i6 = 0;
                            while (c20492a.m131749a() > 0) {
                                int iM131764h4 = c20492a.m131764h();
                                if (iM131764h4 == 0 || iM131764h4 == 1 || iM131764h4 == 2 || iM131764h4 == 3 || iM131764h4 == 4) {
                                    i6++;
                                }
                            }
                            if (i6 != 0) {
                                c20492a.m131759e(iM131752b2);
                                int[] iArr6 = this.f148013b;
                                int length3 = iArr6 == null ? 0 : iArr6.length;
                                int[] iArr7 = new int[i6 + length3];
                                if (length3 != 0) {
                                    System.arraycopy(iArr6, 0, iArr7, 0, length3);
                                }
                                while (c20492a.m131749a() > 0) {
                                    int iM131764h5 = c20492a.m131764h();
                                    if (iM131764h5 == 0 || iM131764h5 == 1 || iM131764h5 == 2 || iM131764h5 == 3 || iM131764h5 == 4) {
                                        iArr7[length3] = iM131764h5;
                                        length3++;
                                    }
                                }
                                this.f148013b = iArr7;
                            }
                            c20492a.m131753b(iM131754c2);
                        }
                    } else {
                        int iM132135a2 = C20657g.m132135a(c20492a, 8);
                        int[] iArr8 = new int[iM132135a2];
                        int i7 = 0;
                        for (int i8 = 0; i8 < iM132135a2; i8++) {
                            if (i8 != 0) {
                                c20492a.m131768l();
                            }
                            int iM131764h6 = c20492a.m131764h();
                            if (iM131764h6 == 0 || iM131764h6 == 1 || iM131764h6 == 2 || iM131764h6 == 3 || iM131764h6 == 4) {
                                iArr8[i7] = iM131764h6;
                                i7++;
                            }
                        }
                        if (i7 != 0) {
                            int[] iArr9 = this.f148013b;
                            int length4 = iArr9 == null ? 0 : iArr9.length;
                            if (length4 == 0 && i7 == iM132135a2) {
                                this.f148013b = iArr8;
                            } else {
                                int[] iArr10 = new int[length4 + i7];
                                if (length4 != 0) {
                                    System.arraycopy(iArr9, 0, iArr10, 0, length4);
                                }
                                System.arraycopy(iArr8, 0, iArr10, length4, i7);
                                this.f148013b = iArr10;
                            }
                        }
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                int[] iArr = this.f148013b;
                int i3 = 0;
                if (iArr != null && iArr.length > 0) {
                    int i4 = 0;
                    while (true) {
                        int[] iArr2 = this.f148013b;
                        if (i4 >= iArr2.length) {
                            break;
                        }
                        c20520b.m131830d(1, iArr2[i4]);
                        i4++;
                    }
                }
                int[] iArr3 = this.f148014c;
                if (iArr3 == null || iArr3.length <= 0) {
                    return;
                }
                while (true) {
                    int[] iArr4 = this.f148014c;
                    if (i3 >= iArr4.length) {
                        return;
                    }
                    c20520b.m131830d(2, iArr4[i3]);
                    i3++;
                }
            }

            /* JADX INFO: renamed from: b */
            public b m132477b() {
                int[] iArr = C20657g.f147414a;
                this.f148013b = iArr;
                this.f148014c = iArr;
                this.f147241a = -1;
                return this;
            }
        }

        public k() {
            m132471b();
        }

        /* JADX INFO: renamed from: c */
        public static k[] m132470c() {
            if (f147982d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f147982d == null) {
                            f147982d = new k[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f147982d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            a aVar = this.f147983b;
            int iM131806a = aVar != null ? C20520b.m131806a(1, aVar) : 0;
            b bVar = this.f147984c;
            return bVar != null ? iM131806a + C20520b.m131806a(2, bVar) : iM131806a;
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
                    if (this.f147983b == null) {
                        this.f147983b = new a();
                    }
                    c20492a.m131751a(this.f147983b);
                } else if (iM131768l == 18) {
                    if (this.f147984c == null) {
                        this.f147984c = new b();
                    }
                    c20492a.m131751a(this.f147984c);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            a aVar = this.f147983b;
            if (aVar != null) {
                c20520b.m131823b(1, aVar);
            }
            b bVar = this.f147984c;
            if (bVar != null) {
                c20520b.m131823b(2, bVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public k m132471b() {
            this.f147983b = null;
            this.f147984c = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$l */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class l extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile l[] f148015d;

        /* JADX INFO: renamed from: b */
        public String f148016b;

        /* JADX INFO: renamed from: c */
        public boolean f148017c;

        public l() {
            m132479b();
        }

        /* JADX INFO: renamed from: c */
        public static l[] m132478c() {
            if (f148015d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f148015d == null) {
                            f148015d = new l[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f148015d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131807a(1, this.f148016b) + C20520b.m131808a(2, this.f148017c);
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
                    this.f148016b = c20492a.m131767k();
                } else if (iM131768l == 16) {
                    this.f148017c = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f148016b);
            c20520b.m131825b(2, this.f148017c);
        }

        /* JADX INFO: renamed from: b */
        public l m132479b() {
            this.f148016b = "";
            this.f148017c = false;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$m */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class m extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f148018b;

        /* JADX INFO: renamed from: c */
        public long f148019c;

        public m() {
            m132480b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131805a(1, this.f148018b) + C20520b.m131805a(2, this.f148019c);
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
                    this.f148018b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f148019c = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131828c(1, this.f148018b);
            c20520b.m131828c(2, this.f148019c);
        }

        /* JADX INFO: renamed from: b */
        public m m132480b() {
            this.f148018b = 86400L;
            this.f148019c = 432000L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$n */
    public static final class n extends AbstractC20603e {

        /* JADX INFO: renamed from: h */
        private static volatile n[] f148020h;

        /* JADX INFO: renamed from: b */
        public String f148021b;

        /* JADX INFO: renamed from: c */
        public String f148022c;

        /* JADX INFO: renamed from: d */
        public String f148023d;

        /* JADX INFO: renamed from: e */
        public a[] f148024e;

        /* JADX INFO: renamed from: f */
        public long f148025f;

        /* JADX INFO: renamed from: g */
        public int[] f148026g;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$n$a */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile a[] f148027d;

            /* JADX INFO: renamed from: b */
            public String f148028b;

            /* JADX INFO: renamed from: c */
            public String f148029c;

            public a() {
                m132484b();
            }

            /* JADX INFO: renamed from: c */
            public static a[] m132483c() {
                if (f148027d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f148027d == null) {
                                f148027d = new a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f148027d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                return C20520b.m131807a(1, this.f148028b) + C20520b.m131807a(2, this.f148029c);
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
                        this.f148028b = c20492a.m131767k();
                    } else if (iM131768l == 18) {
                        this.f148029c = c20492a.m131767k();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                c20520b.m131824b(1, this.f148028b);
                c20520b.m131824b(2, this.f148029c);
            }

            /* JADX INFO: renamed from: b */
            public a m132484b() {
                this.f148028b = "";
                this.f148029c = "";
                this.f147241a = -1;
                return this;
            }
        }

        public n() {
            m132482b();
        }

        /* JADX INFO: renamed from: c */
        public static n[] m132481c() {
            if (f148020h == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f148020h == null) {
                            f148020h = new n[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f148020h;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131807a = C20520b.m131807a(1, this.f148021b) + C20520b.m131807a(2, this.f148022c) + C20520b.m131807a(3, this.f148023d);
            a[] aVarArr = this.f148024e;
            int i3 = 0;
            if (aVarArr != null && aVarArr.length > 0) {
                int i4 = 0;
                while (true) {
                    a[] aVarArr2 = this.f148024e;
                    if (i4 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i4];
                    if (aVar != null) {
                        iM131807a += C20520b.m131806a(4, aVar);
                    }
                    i4++;
                }
            }
            int iM131805a = iM131807a + C20520b.m131805a(5, this.f148025f);
            int[] iArr = this.f148026g;
            if (iArr == null || iArr.length <= 0) {
                return iM131805a;
            }
            int iM131802a = 0;
            while (true) {
                int[] iArr2 = this.f148026g;
                if (i3 >= iArr2.length) {
                    return iM131805a + iM131802a + iArr2.length;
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
                                                int[] iArr = this.f148026g;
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
                                                this.f148026g = iArr2;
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
                                            int[] iArr4 = this.f148026g;
                                            int length2 = iArr4 == null ? 0 : iArr4.length;
                                            if (length2 == 0 && i4 == iM132135a) {
                                                this.f148026g = iArr3;
                                            } else {
                                                int[] iArr5 = new int[length2 + i4];
                                                if (length2 != 0) {
                                                    System.arraycopy(iArr4, 0, iArr5, 0, length2);
                                                }
                                                System.arraycopy(iArr3, 0, iArr5, length2, i4);
                                                this.f148026g = iArr5;
                                            }
                                        }
                                    }
                                } else {
                                    this.f148025f = c20492a.m131765i();
                                }
                            } else {
                                int iM132135a2 = C20657g.m132135a(c20492a, 34);
                                a[] aVarArr = this.f148024e;
                                int length3 = aVarArr == null ? 0 : aVarArr.length;
                                int i6 = iM132135a2 + length3;
                                a[] aVarArr2 = new a[i6];
                                if (length3 != 0) {
                                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length3);
                                }
                                while (length3 < i6 - 1) {
                                    a aVar = new a();
                                    aVarArr2[length3] = aVar;
                                    c20492a.m131751a(aVar);
                                    c20492a.m131768l();
                                    length3++;
                                }
                                a aVar2 = new a();
                                aVarArr2[length3] = aVar2;
                                c20492a.m131751a(aVar2);
                                this.f148024e = aVarArr2;
                            }
                        } else {
                            this.f148023d = c20492a.m131767k();
                        }
                    } else {
                        this.f148022c = c20492a.m131767k();
                    }
                } else {
                    this.f148021b = c20492a.m131767k();
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131824b(1, this.f148021b);
            c20520b.m131824b(2, this.f148022c);
            c20520b.m131824b(3, this.f148023d);
            a[] aVarArr = this.f148024e;
            int i3 = 0;
            if (aVarArr != null && aVarArr.length > 0) {
                int i4 = 0;
                while (true) {
                    a[] aVarArr2 = this.f148024e;
                    if (i4 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i4];
                    if (aVar != null) {
                        c20520b.m131823b(4, aVar);
                    }
                    i4++;
                }
            }
            c20520b.m131828c(5, this.f148025f);
            int[] iArr = this.f148026g;
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            while (true) {
                int[] iArr2 = this.f148026g;
                if (i3 >= iArr2.length) {
                    return;
                }
                c20520b.m131830d(6, iArr2[i3]);
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public n m132482b() {
            this.f148021b = "";
            this.f148022c = "";
            this.f148023d = "";
            this.f148024e = a.m132483c();
            this.f148025f = 0L;
            this.f148026g = C20657g.f147414a;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$o */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class o extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f148030b;

        /* JADX INFO: renamed from: c */
        public long f148031c;

        /* JADX INFO: renamed from: d */
        public long f148032d;

        /* JADX INFO: renamed from: e */
        public long f148033e;

        public o() {
            m132485b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            long j3 = this.f148030b;
            int iM131805a = j3 != 432000000 ? C20520b.m131805a(1, j3) : 0;
            long j4 = this.f148031c;
            if (j4 != 86400000) {
                iM131805a += C20520b.m131805a(2, j4);
            }
            long j5 = this.f148032d;
            if (j5 != 10000) {
                iM131805a += C20520b.m131805a(3, j5);
            }
            long j6 = this.f148033e;
            return j6 != 3600000 ? iM131805a + C20520b.m131805a(4, j6) : iM131805a;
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
                    this.f148030b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f148031c = c20492a.m131765i();
                } else if (iM131768l == 24) {
                    this.f148032d = c20492a.m131765i();
                } else if (iM131768l == 32) {
                    this.f148033e = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            long j3 = this.f148030b;
            if (j3 != 432000000) {
                c20520b.m131828c(1, j3);
            }
            long j4 = this.f148031c;
            if (j4 != 86400000) {
                c20520b.m131828c(2, j4);
            }
            long j5 = this.f148032d;
            if (j5 != 10000) {
                c20520b.m131828c(3, j5);
            }
            long j6 = this.f148033e;
            if (j6 != 3600000) {
                c20520b.m131828c(4, j6);
            }
        }

        /* JADX INFO: renamed from: b */
        public o m132485b() {
            this.f148030b = 432000000L;
            this.f148031c = 86400000L;
            this.f148032d = 10000L;
            this.f148033e = 3600000L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$p */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class p extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f148034b;

        /* JADX INFO: renamed from: c */
        public String f148035c;

        /* JADX INFO: renamed from: d */
        public int[] f148036d;

        /* JADX INFO: renamed from: e */
        public int[] f148037e;

        /* JADX INFO: renamed from: f */
        public long f148038f;

        /* JADX INFO: renamed from: g */
        public int f148039g;

        /* JADX INFO: renamed from: h */
        public long f148040h;

        /* JADX INFO: renamed from: i */
        public long f148041i;

        /* JADX INFO: renamed from: j */
        public long f148042j;

        /* JADX INFO: renamed from: k */
        public long f148043k;

        public p() {
            m132486b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int[] iArr;
            int[] iArr2;
            int iM131805a = C20520b.m131805a(1, this.f148034b) + C20520b.m131807a(2, this.f148035c);
            int[] iArr3 = this.f148036d;
            int i3 = 0;
            if (iArr3 != null && iArr3.length > 0) {
                int i4 = 0;
                int iM131802a = 0;
                while (true) {
                    iArr2 = this.f148036d;
                    if (i4 >= iArr2.length) {
                        break;
                    }
                    iM131802a += C20520b.m131802a(iArr2[i4]);
                    i4++;
                }
                iM131805a = iM131805a + iM131802a + iArr2.length;
            }
            int iM131805a2 = iM131805a + C20520b.m131805a(4, this.f148038f) + C20520b.m131804a(5, this.f148039g);
            long j3 = this.f148040h;
            if (j3 != 43200) {
                iM131805a2 += C20520b.m131805a(6, j3);
            }
            long j4 = this.f148041i;
            if (j4 != 3600) {
                iM131805a2 += C20520b.m131805a(7, j4);
            }
            long j5 = this.f148042j;
            if (j5 != 86400) {
                iM131805a2 += C20520b.m131805a(8, j5);
            }
            int[] iArr4 = this.f148037e;
            if (iArr4 != null && iArr4.length > 0) {
                int iM131802a2 = 0;
                while (true) {
                    iArr = this.f148037e;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    iM131802a2 += C20520b.m131802a(iArr[i3]);
                    i3++;
                }
                iM131805a2 = iM131805a2 + iM131802a2 + iArr.length;
            }
            long j6 = this.f148043k;
            return j6 != 30 ? iM131805a2 + C20520b.m131805a(10, j6) : iM131805a2;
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
                        this.f148034b = c20492a.m131765i();
                        break;
                    case 18:
                        this.f148035c = c20492a.m131767k();
                        break;
                    case 24:
                        int iM132135a = C20657g.m132135a(c20492a, 24);
                        int[] iArr = this.f148036d;
                        int length = iArr == null ? 0 : iArr.length;
                        int i3 = iM132135a + length;
                        int[] iArr2 = new int[i3];
                        if (length != 0) {
                            System.arraycopy(iArr, 0, iArr2, 0, length);
                        }
                        while (length < i3 - 1) {
                            iArr2[length] = c20492a.m131764h();
                            c20492a.m131768l();
                            length++;
                        }
                        iArr2[length] = c20492a.m131764h();
                        this.f148036d = iArr2;
                        break;
                    case 26:
                        int iM131754c = c20492a.m131754c(c20492a.m131764h());
                        int iM131752b = c20492a.m131752b();
                        int i4 = 0;
                        while (c20492a.m131749a() > 0) {
                            c20492a.m131764h();
                            i4++;
                        }
                        c20492a.m131759e(iM131752b);
                        int[] iArr3 = this.f148036d;
                        int length2 = iArr3 == null ? 0 : iArr3.length;
                        int i5 = i4 + length2;
                        int[] iArr4 = new int[i5];
                        if (length2 != 0) {
                            System.arraycopy(iArr3, 0, iArr4, 0, length2);
                        }
                        while (length2 < i5) {
                            iArr4[length2] = c20492a.m131764h();
                            length2++;
                        }
                        this.f148036d = iArr4;
                        c20492a.m131753b(iM131754c);
                        break;
                    case 32:
                        this.f148038f = c20492a.m131765i();
                        break;
                    case 40:
                        this.f148039g = c20492a.m131764h();
                        break;
                    case 48:
                        this.f148040h = c20492a.m131765i();
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        this.f148041i = c20492a.m131765i();
                        break;
                    case 64:
                        this.f148042j = c20492a.m131765i();
                        break;
                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        int iM132135a2 = C20657g.m132135a(c20492a, 72);
                        int[] iArr5 = this.f148037e;
                        int length3 = iArr5 == null ? 0 : iArr5.length;
                        int i6 = iM132135a2 + length3;
                        int[] iArr6 = new int[i6];
                        if (length3 != 0) {
                            System.arraycopy(iArr5, 0, iArr6, 0, length3);
                        }
                        while (length3 < i6 - 1) {
                            iArr6[length3] = c20492a.m131764h();
                            c20492a.m131768l();
                            length3++;
                        }
                        iArr6[length3] = c20492a.m131764h();
                        this.f148037e = iArr6;
                        break;
                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                        int iM131754c2 = c20492a.m131754c(c20492a.m131764h());
                        int iM131752b2 = c20492a.m131752b();
                        int i7 = 0;
                        while (c20492a.m131749a() > 0) {
                            c20492a.m131764h();
                            i7++;
                        }
                        c20492a.m131759e(iM131752b2);
                        int[] iArr7 = this.f148037e;
                        int length4 = iArr7 == null ? 0 : iArr7.length;
                        int i8 = i7 + length4;
                        int[] iArr8 = new int[i8];
                        if (length4 != 0) {
                            System.arraycopy(iArr7, 0, iArr8, 0, length4);
                        }
                        while (length4 < i8) {
                            iArr8[length4] = c20492a.m131764h();
                            length4++;
                        }
                        this.f148037e = iArr8;
                        c20492a.m131753b(iM131754c2);
                        break;
                    case 80:
                        this.f148043k = c20492a.m131765i();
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
            c20520b.m131828c(1, this.f148034b);
            c20520b.m131824b(2, this.f148035c);
            int[] iArr = this.f148036d;
            int i3 = 0;
            if (iArr != null && iArr.length > 0) {
                int i4 = 0;
                while (true) {
                    int[] iArr2 = this.f148036d;
                    if (i4 >= iArr2.length) {
                        break;
                    }
                    c20520b.m131830d(3, iArr2[i4]);
                    i4++;
                }
            }
            c20520b.m131828c(4, this.f148038f);
            c20520b.m131830d(5, this.f148039g);
            long j3 = this.f148040h;
            if (j3 != 43200) {
                c20520b.m131828c(6, j3);
            }
            long j4 = this.f148041i;
            if (j4 != 3600) {
                c20520b.m131828c(7, j4);
            }
            long j5 = this.f148042j;
            if (j5 != 86400) {
                c20520b.m131828c(8, j5);
            }
            int[] iArr3 = this.f148037e;
            if (iArr3 != null && iArr3.length > 0) {
                while (true) {
                    int[] iArr4 = this.f148037e;
                    if (i3 >= iArr4.length) {
                        break;
                    }
                    c20520b.m131830d(9, iArr4[i3]);
                    i3++;
                }
            }
            long j6 = this.f148043k;
            if (j6 != 30) {
                c20520b.m131828c(10, j6);
            }
        }

        /* JADX INFO: renamed from: b */
        public p m132486b() {
            this.f148034b = 0L;
            this.f148035c = "";
            int[] iArr = C20657g.f147414a;
            this.f148036d = iArr;
            this.f148037e = iArr;
            this.f148038f = 259200L;
            this.f148039g = 10;
            this.f148040h = 43200L;
            this.f148041i = 3600L;
            this.f148042j = 86400L;
            this.f148043k = 30L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$q */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class q extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public int f148044b;

        public q() {
            m132487b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int i3 = this.f148044b;
            if (i3 != 86400) {
                return C20520b.m131818c(1, i3);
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
                if (iM131768l == 8) {
                    this.f148044b = c20492a.m131764h();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            int i3 = this.f148044b;
            if (i3 != 86400) {
                c20520b.m131835f(1, i3);
            }
        }

        /* JADX INFO: renamed from: b */
        public q m132487b() {
            this.f148044b = 86400;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$r */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class r extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f148045b;

        public r() {
            m132488b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131805a(1, this.f148045b);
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
                    this.f148045b = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131828c(1, this.f148045b);
        }

        /* JADX INFO: renamed from: b */
        public r m132488b() {
            this.f148045b = 18000000L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$s */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class s extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public t f148046b;

        /* JADX INFO: renamed from: c */
        public t f148047c;

        public s() {
            m132489b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            t tVar = this.f148046b;
            int iM131806a = tVar != null ? C20520b.m131806a(1, tVar) : 0;
            t tVar2 = this.f148047c;
            return tVar2 != null ? iM131806a + C20520b.m131806a(2, tVar2) : iM131806a;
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
                    if (this.f148046b == null) {
                        this.f148046b = new t();
                    }
                    c20492a.m131751a(this.f148046b);
                } else if (iM131768l == 18) {
                    if (this.f148047c == null) {
                        this.f148047c = new t();
                    }
                    c20492a.m131751a(this.f148047c);
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            t tVar = this.f148046b;
            if (tVar != null) {
                c20520b.m131823b(1, tVar);
            }
            t tVar2 = this.f148047c;
            if (tVar2 != null) {
                c20520b.m131823b(2, tVar2);
            }
        }

        /* JADX INFO: renamed from: b */
        public s m132489b() {
            this.f148046b = null;
            this.f148047c = null;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$t */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class t extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public int f148048b;

        /* JADX INFO: renamed from: c */
        public long f148049c;

        public t() {
            m132490b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int i3 = this.f148048b;
            int iM131804a = i3 != 100 ? C20520b.m131804a(1, i3) : 0;
            long j3 = this.f148049c;
            return j3 != 60 ? iM131804a + C20520b.m131805a(2, j3) : iM131804a;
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
                    this.f148048b = c20492a.m131764h();
                } else if (iM131768l == 16) {
                    this.f148049c = c20492a.m131765i();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            int i3 = this.f148048b;
            if (i3 != 100) {
                c20520b.m131830d(1, i3);
            }
            long j3 = this.f148049c;
            if (j3 != 60) {
                c20520b.m131828c(2, j3);
            }
        }

        /* JADX INFO: renamed from: b */
        public t m132490b() {
            this.f148048b = 100;
            this.f148049c = 60L;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$u */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class u extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public boolean f148050b;

        /* JADX INFO: renamed from: c */
        public boolean f148051c;

        /* JADX INFO: renamed from: d */
        public boolean f148052d;

        /* JADX INFO: renamed from: e */
        public boolean f148053e;

        /* JADX INFO: renamed from: f */
        public int f148054f;

        /* JADX INFO: renamed from: g */
        public int f148055g;

        /* JADX INFO: renamed from: h */
        public int f148056h;

        /* JADX INFO: renamed from: i */
        public int f148057i;

        /* JADX INFO: renamed from: j */
        public boolean f148058j;

        /* JADX INFO: renamed from: k */
        public boolean f148059k;

        /* JADX INFO: renamed from: l */
        public boolean f148060l;

        /* JADX INFO: renamed from: m */
        public boolean f148061m;

        /* JADX INFO: renamed from: n */
        public x[] f148062n;

        /* JADX INFO: renamed from: o */
        public boolean f148063o;

        /* JADX INFO: renamed from: p */
        public boolean f148064p;

        /* JADX INFO: renamed from: q */
        public int f148065q;

        public u() {
            m132491b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            boolean z2 = this.f148050b;
            int i3 = 0;
            int iM131808a = !z2 ? C20520b.m131808a(1, z2) : 0;
            boolean z3 = this.f148051c;
            if (!z3) {
                iM131808a += C20520b.m131808a(2, z3);
            }
            boolean z4 = this.f148052d;
            if (!z4) {
                iM131808a += C20520b.m131808a(3, z4);
            }
            boolean z5 = this.f148053e;
            if (!z5) {
                iM131808a += C20520b.m131808a(4, z5);
            }
            int i4 = this.f148054f;
            if (i4 != 10000) {
                iM131808a += C20520b.m131804a(5, i4);
            }
            int i5 = this.f148055g;
            if (i5 != 1000) {
                iM131808a += C20520b.m131804a(6, i5);
            }
            int i6 = this.f148056h;
            if (i6 != 1000) {
                iM131808a += C20520b.m131804a(7, i6);
            }
            int i7 = this.f148057i;
            if (i7 != 200000) {
                iM131808a += C20520b.m131804a(8, i7);
            }
            boolean z6 = this.f148058j;
            if (z6) {
                iM131808a += C20520b.m131808a(9, z6);
            }
            boolean z7 = this.f148059k;
            if (z7) {
                iM131808a += C20520b.m131808a(10, z7);
            }
            boolean z8 = this.f148060l;
            if (z8) {
                iM131808a += C20520b.m131808a(11, z8);
            }
            boolean z9 = this.f148061m;
            if (z9) {
                iM131808a += C20520b.m131808a(12, z9);
            }
            x[] xVarArr = this.f148062n;
            if (xVarArr != null && xVarArr.length > 0) {
                while (true) {
                    x[] xVarArr2 = this.f148062n;
                    if (i3 >= xVarArr2.length) {
                        break;
                    }
                    x xVar = xVarArr2[i3];
                    if (xVar != null) {
                        iM131808a += C20520b.m131806a(13, xVar);
                    }
                    i3++;
                }
            }
            boolean z10 = this.f148063o;
            if (z10) {
                iM131808a += C20520b.m131808a(14, z10);
            }
            boolean z11 = this.f148064p;
            if (z11) {
                iM131808a += C20520b.m131808a(15, z11);
            }
            int i8 = this.f148065q;
            return i8 != 4000 ? iM131808a + C20520b.m131804a(16, i8) : iM131808a;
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
                        this.f148050b = c20492a.m131755c();
                        break;
                    case 16:
                        this.f148051c = c20492a.m131755c();
                        break;
                    case 24:
                        this.f148052d = c20492a.m131755c();
                        break;
                    case 32:
                        this.f148053e = c20492a.m131755c();
                        break;
                    case 40:
                        this.f148054f = c20492a.m131764h();
                        break;
                    case 48:
                        this.f148055g = c20492a.m131764h();
                        break;
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        this.f148056h = c20492a.m131764h();
                        break;
                    case 64:
                        this.f148057i = c20492a.m131764h();
                        break;
                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        this.f148058j = c20492a.m131755c();
                        break;
                    case 80:
                        this.f148059k = c20492a.m131755c();
                        break;
                    case 88:
                        this.f148060l = c20492a.m131755c();
                        break;
                    case 96:
                        this.f148061m = c20492a.m131755c();
                        break;
                    case 106:
                        int iM132135a = C20657g.m132135a(c20492a, 106);
                        x[] xVarArr = this.f148062n;
                        int length = xVarArr == null ? 0 : xVarArr.length;
                        int i3 = iM132135a + length;
                        x[] xVarArr2 = new x[i3];
                        if (length != 0) {
                            System.arraycopy(xVarArr, 0, xVarArr2, 0, length);
                        }
                        while (length < i3 - 1) {
                            x xVar = new x();
                            xVarArr2[length] = xVar;
                            c20492a.m131751a(xVar);
                            c20492a.m131768l();
                            length++;
                        }
                        x xVar2 = new x();
                        xVarArr2[length] = xVar2;
                        c20492a.m131751a(xVar2);
                        this.f148062n = xVarArr2;
                        break;
                    case InterfaceC13347c3.d.b.f99519j /* 112 */:
                        this.f148063o = c20492a.m131755c();
                        break;
                    case 120:
                        this.f148064p = c20492a.m131755c();
                        break;
                    case 128:
                        this.f148065q = c20492a.m131764h();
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
            boolean z2 = this.f148050b;
            if (!z2) {
                c20520b.m131825b(1, z2);
            }
            boolean z3 = this.f148051c;
            if (!z3) {
                c20520b.m131825b(2, z3);
            }
            boolean z4 = this.f148052d;
            if (!z4) {
                c20520b.m131825b(3, z4);
            }
            boolean z5 = this.f148053e;
            if (!z5) {
                c20520b.m131825b(4, z5);
            }
            int i3 = this.f148054f;
            if (i3 != 10000) {
                c20520b.m131830d(5, i3);
            }
            int i4 = this.f148055g;
            if (i4 != 1000) {
                c20520b.m131830d(6, i4);
            }
            int i5 = this.f148056h;
            if (i5 != 1000) {
                c20520b.m131830d(7, i5);
            }
            int i6 = this.f148057i;
            if (i6 != 200000) {
                c20520b.m131830d(8, i6);
            }
            boolean z6 = this.f148058j;
            if (z6) {
                c20520b.m131825b(9, z6);
            }
            boolean z7 = this.f148059k;
            if (z7) {
                c20520b.m131825b(10, z7);
            }
            boolean z8 = this.f148060l;
            if (z8) {
                c20520b.m131825b(11, z8);
            }
            boolean z9 = this.f148061m;
            if (z9) {
                c20520b.m131825b(12, z9);
            }
            x[] xVarArr = this.f148062n;
            if (xVarArr != null && xVarArr.length > 0) {
                int i7 = 0;
                while (true) {
                    x[] xVarArr2 = this.f148062n;
                    if (i7 >= xVarArr2.length) {
                        break;
                    }
                    x xVar = xVarArr2[i7];
                    if (xVar != null) {
                        c20520b.m131823b(13, xVar);
                    }
                    i7++;
                }
            }
            boolean z10 = this.f148063o;
            if (z10) {
                c20520b.m131825b(14, z10);
            }
            boolean z11 = this.f148064p;
            if (z11) {
                c20520b.m131825b(15, z11);
            }
            int i8 = this.f148065q;
            if (i8 != 4000) {
                c20520b.m131830d(16, i8);
            }
        }

        /* JADX INFO: renamed from: b */
        public u m132491b() {
            this.f148050b = true;
            this.f148051c = true;
            this.f148052d = true;
            this.f148053e = true;
            this.f148054f = 10000;
            this.f148055g = 1000;
            this.f148056h = 1000;
            this.f148057i = C14170v8.b.f104007c;
            this.f148058j = false;
            this.f148059k = false;
            this.f148060l = false;
            this.f148061m = false;
            this.f148062n = x.m132494c();
            this.f148063o = false;
            this.f148064p = false;
            this.f148065q = 4000;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$v */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class v extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public int f148066b;

        /* JADX INFO: renamed from: c */
        public int f148067c;

        /* JADX INFO: renamed from: d */
        public int f148068d;

        /* JADX INFO: renamed from: e */
        public long f148069e;

        /* JADX INFO: renamed from: f */
        public boolean f148070f;

        /* JADX INFO: renamed from: g */
        public boolean f148071g;

        /* JADX INFO: renamed from: h */
        public boolean f148072h;

        /* JADX INFO: renamed from: i */
        public x[] f148073i;

        public v() {
            m132492b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131804a = C20520b.m131804a(1, this.f148066b) + C20520b.m131804a(2, this.f148067c) + C20520b.m131804a(3, this.f148068d) + C20520b.m131805a(4, this.f148069e) + C20520b.m131808a(5, this.f148070f) + C20520b.m131808a(6, this.f148071g) + C20520b.m131808a(7, this.f148072h);
            x[] xVarArr = this.f148073i;
            if (xVarArr != null && xVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    x[] xVarArr2 = this.f148073i;
                    if (i3 >= xVarArr2.length) {
                        break;
                    }
                    x xVar = xVarArr2[i3];
                    if (xVar != null) {
                        iM131804a += C20520b.m131806a(8, xVar);
                    }
                    i3++;
                }
            }
            return iM131804a;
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
                    this.f148066b = c20492a.m131764h();
                } else if (iM131768l == 16) {
                    this.f148067c = c20492a.m131764h();
                } else if (iM131768l == 24) {
                    this.f148068d = c20492a.m131764h();
                } else if (iM131768l == 32) {
                    this.f148069e = c20492a.m131765i();
                } else if (iM131768l == 40) {
                    this.f148070f = c20492a.m131755c();
                } else if (iM131768l == 48) {
                    this.f148071g = c20492a.m131755c();
                } else if (iM131768l == 56) {
                    this.f148072h = c20492a.m131755c();
                } else if (iM131768l == 66) {
                    int iM132135a = C20657g.m132135a(c20492a, 66);
                    x[] xVarArr = this.f148073i;
                    int length = xVarArr == null ? 0 : xVarArr.length;
                    int i3 = iM132135a + length;
                    x[] xVarArr2 = new x[i3];
                    if (length != 0) {
                        System.arraycopy(xVarArr, 0, xVarArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        x xVar = new x();
                        xVarArr2[length] = xVar;
                        c20492a.m131751a(xVar);
                        c20492a.m131768l();
                        length++;
                    }
                    x xVar2 = new x();
                    xVarArr2[length] = xVar2;
                    c20492a.m131751a(xVar2);
                    this.f148073i = xVarArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131830d(1, this.f148066b);
            c20520b.m131830d(2, this.f148067c);
            c20520b.m131830d(3, this.f148068d);
            c20520b.m131828c(4, this.f148069e);
            c20520b.m131825b(5, this.f148070f);
            c20520b.m131825b(6, this.f148071g);
            c20520b.m131825b(7, this.f148072h);
            x[] xVarArr = this.f148073i;
            if (xVarArr == null || xVarArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                x[] xVarArr2 = this.f148073i;
                if (i3 >= xVarArr2.length) {
                    return;
                }
                x xVar = xVarArr2[i3];
                if (xVar != null) {
                    c20520b.m131823b(8, xVar);
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public v m132492b() {
            this.f148066b = 10000;
            this.f148067c = 1000;
            this.f148068d = 100;
            this.f148069e = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            this.f148070f = true;
            this.f148071g = false;
            this.f148072h = true;
            this.f148073i = x.m132494c();
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$w */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class w extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public boolean f148074b;

        /* JADX INFO: renamed from: c */
        public boolean f148075c;

        public w() {
            m132493b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131808a(1, this.f148074b) + C20520b.m131808a(2, this.f148075c);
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
                    this.f148074b = c20492a.m131755c();
                } else if (iM131768l == 16) {
                    this.f148075c = c20492a.m131755c();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131825b(1, this.f148074b);
            c20520b.m131825b(2, this.f148075c);
        }

        /* JADX INFO: renamed from: b */
        public w m132493b() {
            this.f148074b = true;
            this.f148075c = false;
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$x */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class x extends AbstractC20603e {

        /* JADX INFO: renamed from: d */
        private static volatile x[] f148076d;

        /* JADX INFO: renamed from: b */
        public int f148077b;

        /* JADX INFO: renamed from: c */
        public String f148078c;

        public x() {
            m132495b();
        }

        /* JADX INFO: renamed from: c */
        public static x[] m132494c() {
            if (f148076d == null) {
                synchronized (C20548c.f147122a) {
                    try {
                        if (f148076d == null) {
                            f148076d = new x[0];
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f148076d;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            return C20520b.m131804a(1, this.f148077b) + C20520b.m131807a(2, this.f148078c);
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
                    int iM131764h = c20492a.m131764h();
                    if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2 || iM131764h == 3) {
                        this.f148077b = iM131764h;
                    }
                } else if (iM131768l == 18) {
                    this.f148078c = c20492a.m131767k();
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131830d(1, this.f148077b);
            c20520b.m131824b(2, this.f148078c);
        }

        /* JADX INFO: renamed from: b */
        public x m132495b() {
            this.f148077b = 0;
            this.f148078c = "";
            this.f147241a = -1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$y */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class y extends AbstractC20603e {

        /* JADX INFO: renamed from: b */
        public long f148079b;

        /* JADX INFO: renamed from: c */
        public boolean f148080c;

        /* JADX INFO: renamed from: d */
        public a[] f148081d;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg$y$a */
        /* JADX INFO: loaded from: classes10.dex */
        public static final class a extends AbstractC20603e {

            /* JADX INFO: renamed from: d */
            private static volatile a[] f148082d;

            /* JADX INFO: renamed from: b */
            public long f148083b;

            /* JADX INFO: renamed from: c */
            public long f148084c;

            public a() {
                m132498b();
            }

            /* JADX INFO: renamed from: c */
            public static a[] m132497c() {
                if (f148082d == null) {
                    synchronized (C20548c.f147122a) {
                        try {
                            if (f148082d == null) {
                                f148082d = new a[0];
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return f148082d;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            protected int mo130516a() {
                return C20520b.m131805a(1, this.f148083b) + C20520b.m131805a(2, this.f148084c);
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
                        this.f148083b = c20492a.m131765i();
                    } else if (iM131768l == 16) {
                        this.f148084c = c20492a.m131765i();
                    } else if (!c20492a.m131761f(iM131768l)) {
                        break;
                    }
                }
                return this;
            }

            @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
            /* JADX INFO: renamed from: a */
            public void mo130518a(C20520b c20520b) throws IOException {
                c20520b.m131828c(1, this.f148083b);
                c20520b.m131828c(2, this.f148084c);
            }

            /* JADX INFO: renamed from: b */
            public a m132498b() {
                this.f148083b = 0L;
                this.f148084c = 0L;
                this.f147241a = -1;
                return this;
            }
        }

        public y() {
            m132496b();
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        protected int mo130516a() {
            int iM131805a = C20520b.m131805a(1, this.f148079b) + C20520b.m131808a(2, this.f148080c);
            a[] aVarArr = this.f148081d;
            if (aVarArr != null && aVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    a[] aVarArr2 = this.f148081d;
                    if (i3 >= aVarArr2.length) {
                        break;
                    }
                    a aVar = aVarArr2[i3];
                    if (aVar != null) {
                        iM131805a += C20520b.m131806a(5, aVar);
                    }
                    i3++;
                }
            }
            return iM131805a;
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
                    this.f148079b = c20492a.m131765i();
                } else if (iM131768l == 16) {
                    this.f148080c = c20492a.m131755c();
                } else if (iM131768l == 42) {
                    int iM132135a = C20657g.m132135a(c20492a, 42);
                    a[] aVarArr = this.f148081d;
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
                    this.f148081d = aVarArr2;
                } else if (!c20492a.m131761f(iM131768l)) {
                    break;
                }
            }
            return this;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
        /* JADX INFO: renamed from: a */
        public void mo130518a(C20520b c20520b) throws IOException {
            c20520b.m131828c(1, this.f148079b);
            c20520b.m131825b(2, this.f148080c);
            a[] aVarArr = this.f148081d;
            if (aVarArr == null || aVarArr.length <= 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                a[] aVarArr2 = this.f148081d;
                if (i3 >= aVarArr2.length) {
                    return;
                }
                a aVar = aVarArr2[i3];
                if (aVar != null) {
                    c20520b.m131823b(5, aVar);
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: b */
        public y m132496b() {
            this.f148079b = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            this.f148080c = false;
            this.f148081d = a.m132497c();
            this.f147241a = -1;
            return this;
        }
    }

    public C20782kg() {
        m132455b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int i3 = 0;
        int iM131807a = (!this.f147906b.equals("") ? C20520b.m131807a(1, this.f147906b) : 0) + C20520b.m131805a(3, this.f147907c);
        String[] strArr = this.f147908d;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            int iM131812a = 0;
            int i5 = 0;
            while (true) {
                String[] strArr2 = this.f147908d;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    i5++;
                    iM131812a += C20520b.m131812a(str);
                }
                i4++;
            }
            iM131807a = iM131807a + iM131812a + i5;
        }
        if (!this.f147909e.equals("")) {
            iM131807a += C20520b.m131807a(5, this.f147909e);
        }
        if (!this.f147910f.equals("")) {
            iM131807a += C20520b.m131807a(6, this.f147910f);
        }
        String[] strArr3 = this.f147911g;
        if (strArr3 != null && strArr3.length > 0) {
            int i6 = 0;
            int iM131812a2 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr4 = this.f147911g;
                if (i6 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i6];
                if (str2 != null) {
                    i7++;
                    iM131812a2 += C20520b.m131812a(str2);
                }
                i6++;
            }
            iM131807a = iM131807a + iM131812a2 + i7;
        }
        String[] strArr5 = this.f147912h;
        if (strArr5 != null && strArr5.length > 0) {
            int i8 = 0;
            int iM131812a3 = 0;
            int i9 = 0;
            while (true) {
                String[] strArr6 = this.f147912h;
                if (i8 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i8];
                if (str3 != null) {
                    i9++;
                    iM131812a3 += C20520b.m131812a(str3);
                }
                i8++;
            }
            iM131807a = iM131807a + iM131812a3 + i9;
        }
        String[] strArr7 = this.f147913i;
        if (strArr7 != null && strArr7.length > 0) {
            int i10 = 0;
            int iM131812a4 = 0;
            int i11 = 0;
            while (true) {
                String[] strArr8 = this.f147913i;
                if (i10 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i10];
                if (str4 != null) {
                    i11++;
                    iM131812a4 += C20520b.m131812a(str4);
                }
                i10++;
            }
            iM131807a = iM131807a + iM131812a4 + i11;
        }
        i iVar = this.f147916l;
        if (iVar != null) {
            iM131807a += C20520b.m131806a(10, iVar);
        }
        k[] kVarArr = this.f147917m;
        if (kVarArr != null && kVarArr.length > 0) {
            int i12 = 0;
            while (true) {
                k[] kVarArr2 = this.f147917m;
                if (i12 >= kVarArr2.length) {
                    break;
                }
                k kVar = kVarArr2[i12];
                if (kVar != null) {
                    iM131807a += C20520b.m131806a(11, kVar);
                }
                i12++;
            }
        }
        y yVar = this.f147918n;
        if (yVar != null) {
            iM131807a += C20520b.m131806a(12, yVar);
        }
        p pVar = this.f147919o;
        if (pVar != null) {
            iM131807a += C20520b.m131806a(13, pVar);
        }
        n[] nVarArr = this.f147920p;
        if (nVarArr != null && nVarArr.length > 0) {
            int i13 = 0;
            while (true) {
                n[] nVarArr2 = this.f147920p;
                if (i13 >= nVarArr2.length) {
                    break;
                }
                n nVar = nVarArr2[i13];
                if (nVar != null) {
                    iM131807a += C20520b.m131806a(14, nVar);
                }
                i13++;
            }
        }
        if (!this.f147921q.equals("")) {
            iM131807a += C20520b.m131807a(15, this.f147921q);
        }
        if (!this.f147922r.equals("")) {
            iM131807a += C20520b.m131807a(16, this.f147922r);
        }
        int iM131808a = iM131807a + C20520b.m131808a(17, this.f147924t);
        if (!this.f147925u.equals("")) {
            iM131808a += C20520b.m131807a(19, this.f147925u);
        }
        String[] strArr9 = this.f147926v;
        if (strArr9 != null && strArr9.length > 0) {
            int i14 = 0;
            int iM131812a5 = 0;
            int i15 = 0;
            while (true) {
                String[] strArr10 = this.f147926v;
                if (i14 >= strArr10.length) {
                    break;
                }
                String str5 = strArr10[i14];
                if (str5 != null) {
                    i15++;
                    iM131812a5 += C20520b.m131812a(str5);
                }
                i14++;
            }
            iM131808a = iM131808a + iM131812a5 + (i15 * 2);
        }
        r rVar = this.f147927w;
        if (rVar != null) {
            iM131808a += C20520b.m131806a(21, rVar);
        }
        boolean z2 = this.f147928x;
        if (z2) {
            iM131808a += C20520b.m131808a(22, z2);
        }
        l[] lVarArr = this.f147929y;
        if (lVarArr != null && lVarArr.length > 0) {
            int i16 = 0;
            while (true) {
                l[] lVarArr2 = this.f147929y;
                if (i16 >= lVarArr2.length) {
                    break;
                }
                l lVar = lVarArr2[i16];
                if (lVar != null) {
                    iM131808a += C20520b.m131806a(23, lVar);
                }
                i16++;
            }
        }
        o oVar = this.f147930z;
        if (oVar != null) {
            iM131808a += C20520b.m131806a(24, oVar);
        }
        if (!this.f147881A.equals("")) {
            iM131808a += C20520b.m131807a(25, this.f147881A);
        }
        if (!this.f147882B.equals("")) {
            iM131808a += C20520b.m131807a(26, this.f147882B);
        }
        if (!this.f147884D.equals("")) {
            iM131808a += C20520b.m131807a(27, this.f147884D);
        }
        int iM131805a = iM131808a + C20520b.m131805a(28, this.f147886F) + C20520b.m131805a(29, this.f147887G);
        boolean z3 = this.f147888H;
        if (z3) {
            iM131805a += C20520b.m131808a(30, z3);
        }
        if (!this.f147883C.equals("")) {
            iM131805a += C20520b.m131807a(31, this.f147883C);
        }
        m mVar = this.f147889I;
        if (mVar != null) {
            iM131805a += C20520b.m131806a(32, mVar);
        }
        j jVar = this.f147890J;
        if (jVar != null) {
            iM131805a += C20520b.m131806a(33, jVar);
        }
        int iM131804a = iM131805a + C20520b.m131804a(35, this.f147891K) + C20520b.m131804a(36, this.f147892L);
        v vVar = this.f147893M;
        if (vVar != null) {
            iM131804a += C20520b.m131806a(37, vVar);
        }
        u uVar = this.f147894N;
        if (uVar != null) {
            iM131804a += C20520b.m131806a(38, uVar);
        }
        u uVar2 = this.f147895O;
        if (uVar2 != null) {
            iM131804a += C20520b.m131806a(39, uVar2);
        }
        s sVar = this.f147897Q;
        if (sVar != null) {
            iM131804a += C20520b.m131806a(41, sVar);
        }
        c cVar = this.f147898R;
        if (cVar != null) {
            iM131804a += C20520b.m131806a(42, cVar);
        }
        u uVar3 = this.f147896P;
        if (uVar3 != null) {
            iM131804a += C20520b.m131806a(43, uVar3);
        }
        if (!this.f147923s.equals("")) {
            iM131804a += C20520b.m131807a(44, this.f147923s);
        }
        f fVar = this.f147899S;
        if (fVar != null) {
            iM131804a += C20520b.m131806a(45, fVar);
        }
        String[] strArr11 = this.f147914j;
        if (strArr11 != null && strArr11.length > 0) {
            int i17 = 0;
            int iM131812a6 = 0;
            int i18 = 0;
            while (true) {
                String[] strArr12 = this.f147914j;
                if (i17 >= strArr12.length) {
                    break;
                }
                String str6 = strArr12[i17];
                if (str6 != null) {
                    i18++;
                    iM131812a6 += C20520b.m131812a(str6);
                }
                i17++;
            }
            iM131804a = iM131804a + iM131812a6 + (i18 * 2);
        }
        String[] strArr13 = this.f147900T;
        if (strArr13 != null && strArr13.length > 0) {
            int i19 = 0;
            int iM131812a7 = 0;
            int i20 = 0;
            while (true) {
                String[] strArr14 = this.f147900T;
                if (i19 >= strArr14.length) {
                    break;
                }
                String str7 = strArr14[i19];
                if (str7 != null) {
                    i20++;
                    iM131812a7 += C20520b.m131812a(str7);
                }
                i19++;
            }
            iM131804a = iM131804a + iM131812a7 + (i20 * 2);
        }
        b bVar = this.f147901U;
        if (bVar != null) {
            iM131804a += C20520b.m131806a(48, bVar);
        }
        if (!this.f147885E.equals("")) {
            iM131804a += C20520b.m131807a(49, this.f147885E);
        }
        a aVar = this.f147902V;
        if (aVar != null) {
            iM131804a += C20520b.m131806a(51, aVar);
        }
        h hVar = this.f147903W;
        if (hVar != null) {
            iM131804a += C20520b.m131806a(52, hVar);
        }
        g gVar = this.f147904X;
        if (gVar != null) {
            iM131804a += C20520b.m131806a(53, gVar);
        }
        d[] dVarArr = this.f147915k;
        if (dVarArr != null && dVarArr.length > 0) {
            while (true) {
                d[] dVarArr2 = this.f147915k;
                if (i3 >= dVarArr2.length) {
                    break;
                }
                d dVar = dVarArr2[i3];
                if (dVar != null) {
                    iM131804a += C20520b.m131806a(54, dVar);
                }
                i3++;
            }
        }
        q qVar = this.f147905Y;
        return qVar != null ? iM131804a + C20520b.m131806a(55, qVar) : iM131804a;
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
                    this.f147906b = c20492a.m131767k();
                    break;
                case 24:
                    this.f147907c = c20492a.m131765i();
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    int iM132135a = C20657g.m132135a(c20492a, 34);
                    String[] strArr = this.f147908d;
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
                    this.f147908d = strArr2;
                    break;
                case 42:
                    this.f147909e = c20492a.m131767k();
                    break;
                case 50:
                    this.f147910f = c20492a.m131767k();
                    break;
                case 58:
                    int iM132135a2 = C20657g.m132135a(c20492a, 58);
                    String[] strArr3 = this.f147911g;
                    int length2 = strArr3 == null ? 0 : strArr3.length;
                    int i4 = iM132135a2 + length2;
                    String[] strArr4 = new String[i4];
                    if (length2 != 0) {
                        System.arraycopy(strArr3, 0, strArr4, 0, length2);
                    }
                    while (length2 < i4 - 1) {
                        strArr4[length2] = c20492a.m131767k();
                        c20492a.m131768l();
                        length2++;
                    }
                    strArr4[length2] = c20492a.m131767k();
                    this.f147911g = strArr4;
                    break;
                case 66:
                    int iM132135a3 = C20657g.m132135a(c20492a, 66);
                    String[] strArr5 = this.f147912h;
                    int length3 = strArr5 == null ? 0 : strArr5.length;
                    int i5 = iM132135a3 + length3;
                    String[] strArr6 = new String[i5];
                    if (length3 != 0) {
                        System.arraycopy(strArr5, 0, strArr6, 0, length3);
                    }
                    while (length3 < i5 - 1) {
                        strArr6[length3] = c20492a.m131767k();
                        c20492a.m131768l();
                        length3++;
                    }
                    strArr6[length3] = c20492a.m131767k();
                    this.f147912h = strArr6;
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    int iM132135a4 = C20657g.m132135a(c20492a, 74);
                    String[] strArr7 = this.f147913i;
                    int length4 = strArr7 == null ? 0 : strArr7.length;
                    int i6 = iM132135a4 + length4;
                    String[] strArr8 = new String[i6];
                    if (length4 != 0) {
                        System.arraycopy(strArr7, 0, strArr8, 0, length4);
                    }
                    while (length4 < i6 - 1) {
                        strArr8[length4] = c20492a.m131767k();
                        c20492a.m131768l();
                        length4++;
                    }
                    strArr8[length4] = c20492a.m131767k();
                    this.f147913i = strArr8;
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    if (this.f147916l == null) {
                        this.f147916l = new i();
                    }
                    c20492a.m131751a(this.f147916l);
                    break;
                case 90:
                    int iM132135a5 = C20657g.m132135a(c20492a, 90);
                    k[] kVarArr = this.f147917m;
                    int length5 = kVarArr == null ? 0 : kVarArr.length;
                    int i7 = iM132135a5 + length5;
                    k[] kVarArr2 = new k[i7];
                    if (length5 != 0) {
                        System.arraycopy(kVarArr, 0, kVarArr2, 0, length5);
                    }
                    while (length5 < i7 - 1) {
                        k kVar = new k();
                        kVarArr2[length5] = kVar;
                        c20492a.m131751a(kVar);
                        c20492a.m131768l();
                        length5++;
                    }
                    k kVar2 = new k();
                    kVarArr2[length5] = kVar2;
                    c20492a.m131751a(kVar2);
                    this.f147917m = kVarArr2;
                    break;
                case 98:
                    if (this.f147918n == null) {
                        this.f147918n = new y();
                    }
                    c20492a.m131751a(this.f147918n);
                    break;
                case 106:
                    if (this.f147919o == null) {
                        this.f147919o = new p();
                    }
                    c20492a.m131751a(this.f147919o);
                    break;
                case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                    int iM132135a6 = C20657g.m132135a(c20492a, IronSourceConstants.FIRST_INSTANCE_RESULT);
                    n[] nVarArr = this.f147920p;
                    int length6 = nVarArr == null ? 0 : nVarArr.length;
                    int i8 = iM132135a6 + length6;
                    n[] nVarArr2 = new n[i8];
                    if (length6 != 0) {
                        System.arraycopy(nVarArr, 0, nVarArr2, 0, length6);
                    }
                    while (length6 < i8 - 1) {
                        n nVar = new n();
                        nVarArr2[length6] = nVar;
                        c20492a.m131751a(nVar);
                        c20492a.m131768l();
                        length6++;
                    }
                    n nVar2 = new n();
                    nVarArr2[length6] = nVar2;
                    c20492a.m131751a(nVar2);
                    this.f147920p = nVarArr2;
                    break;
                case 122:
                    this.f147921q = c20492a.m131767k();
                    break;
                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                    this.f147922r = c20492a.m131767k();
                    break;
                case 136:
                    this.f147924t = c20492a.m131755c();
                    break;
                case 154:
                    this.f147925u = c20492a.m131767k();
                    break;
                case 162:
                    int iM132135a7 = C20657g.m132135a(c20492a, 162);
                    String[] strArr9 = this.f147926v;
                    int length7 = strArr9 == null ? 0 : strArr9.length;
                    int i9 = iM132135a7 + length7;
                    String[] strArr10 = new String[i9];
                    if (length7 != 0) {
                        System.arraycopy(strArr9, 0, strArr10, 0, length7);
                    }
                    while (length7 < i9 - 1) {
                        strArr10[length7] = c20492a.m131767k();
                        c20492a.m131768l();
                        length7++;
                    }
                    strArr10[length7] = c20492a.m131767k();
                    this.f147926v = strArr10;
                    break;
                case 170:
                    if (this.f147927w == null) {
                        this.f147927w = new r();
                    }
                    c20492a.m131751a(this.f147927w);
                    break;
                case 176:
                    this.f147928x = c20492a.m131755c();
                    break;
                case 186:
                    int iM132135a8 = C20657g.m132135a(c20492a, 186);
                    l[] lVarArr = this.f147929y;
                    int length8 = lVarArr == null ? 0 : lVarArr.length;
                    int i10 = iM132135a8 + length8;
                    l[] lVarArr2 = new l[i10];
                    if (length8 != 0) {
                        System.arraycopy(lVarArr, 0, lVarArr2, 0, length8);
                    }
                    while (length8 < i10 - 1) {
                        l lVar = new l();
                        lVarArr2[length8] = lVar;
                        c20492a.m131751a(lVar);
                        c20492a.m131768l();
                        length8++;
                    }
                    l lVar2 = new l();
                    lVarArr2[length8] = lVar2;
                    c20492a.m131751a(lVar2);
                    this.f147929y = lVarArr2;
                    break;
                case 194:
                    if (this.f147930z == null) {
                        this.f147930z = new o();
                    }
                    c20492a.m131751a(this.f147930z);
                    break;
                case InterfaceC13347c3.c.b.f99504c /* 202 */:
                    this.f147881A = c20492a.m131767k();
                    break;
                case 210:
                    this.f147882B = c20492a.m131767k();
                    break;
                case 218:
                    this.f147884D = c20492a.m131767k();
                    break;
                case 224:
                    this.f147886F = c20492a.m131765i();
                    break;
                case 232:
                    this.f147887G = c20492a.m131765i();
                    break;
                case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                    this.f147888H = c20492a.m131755c();
                    break;
                case IronSourceConstants.INTERSTITIAL_DAILY_CAPPED /* 250 */:
                    this.f147883C = c20492a.m131767k();
                    break;
                case 258:
                    if (this.f147889I == null) {
                        this.f147889I = new m();
                    }
                    c20492a.m131751a(this.f147889I);
                    break;
                case 266:
                    if (this.f147890J == null) {
                        this.f147890J = new j();
                    }
                    c20492a.m131751a(this.f147890J);
                    break;
                case 280:
                    this.f147891K = c20492a.m131764h();
                    break;
                case 288:
                    this.f147892L = c20492a.m131764h();
                    break;
                case 298:
                    if (this.f147893M == null) {
                        this.f147893M = new v();
                    }
                    c20492a.m131751a(this.f147893M);
                    break;
                case 306:
                    if (this.f147894N == null) {
                        this.f147894N = new u();
                    }
                    c20492a.m131751a(this.f147894N);
                    break;
                case 314:
                    if (this.f147895O == null) {
                        this.f147895O = new u();
                    }
                    c20492a.m131751a(this.f147895O);
                    break;
                case 330:
                    if (this.f147897Q == null) {
                        this.f147897Q = new s();
                    }
                    c20492a.m131751a(this.f147897Q);
                    break;
                case 338:
                    if (this.f147898R == null) {
                        this.f147898R = new c();
                    }
                    c20492a.m131751a(this.f147898R);
                    break;
                case 346:
                    if (this.f147896P == null) {
                        this.f147896P = new u();
                    }
                    c20492a.m131751a(this.f147896P);
                    break;
                case 354:
                    this.f147923s = c20492a.m131767k();
                    break;
                case 362:
                    if (this.f147899S == null) {
                        this.f147899S = new f();
                    }
                    c20492a.m131751a(this.f147899S);
                    break;
                case 370:
                    int iM132135a9 = C20657g.m132135a(c20492a, 370);
                    String[] strArr11 = this.f147914j;
                    int length9 = strArr11 == null ? 0 : strArr11.length;
                    int i11 = iM132135a9 + length9;
                    String[] strArr12 = new String[i11];
                    if (length9 != 0) {
                        System.arraycopy(strArr11, 0, strArr12, 0, length9);
                    }
                    while (length9 < i11 - 1) {
                        strArr12[length9] = c20492a.m131767k();
                        c20492a.m131768l();
                        length9++;
                    }
                    strArr12[length9] = c20492a.m131767k();
                    this.f147914j = strArr12;
                    break;
                case 378:
                    int iM132135a10 = C20657g.m132135a(c20492a, 378);
                    String[] strArr13 = this.f147900T;
                    int length10 = strArr13 == null ? 0 : strArr13.length;
                    int i12 = iM132135a10 + length10;
                    String[] strArr14 = new String[i12];
                    if (length10 != 0) {
                        System.arraycopy(strArr13, 0, strArr14, 0, length10);
                    }
                    while (length10 < i12 - 1) {
                        strArr14[length10] = c20492a.m131767k();
                        c20492a.m131768l();
                        length10++;
                    }
                    strArr14[length10] = c20492a.m131767k();
                    this.f147900T = strArr14;
                    break;
                case 386:
                    if (this.f147901U == null) {
                        this.f147901U = new b();
                    }
                    c20492a.m131751a(this.f147901U);
                    break;
                case 394:
                    this.f147885E = c20492a.m131767k();
                    break;
                case 410:
                    if (this.f147902V == null) {
                        this.f147902V = new a();
                    }
                    c20492a.m131751a(this.f147902V);
                    break;
                case 418:
                    if (this.f147903W == null) {
                        this.f147903W = new h();
                    }
                    c20492a.m131751a(this.f147903W);
                    break;
                case 426:
                    if (this.f147904X == null) {
                        this.f147904X = new g();
                    }
                    c20492a.m131751a(this.f147904X);
                    break;
                case 434:
                    int iM132135a11 = C20657g.m132135a(c20492a, 434);
                    d[] dVarArr = this.f147915k;
                    int length11 = dVarArr == null ? 0 : dVarArr.length;
                    int i13 = iM132135a11 + length11;
                    d[] dVarArr2 = new d[i13];
                    if (length11 != 0) {
                        System.arraycopy(dVarArr, 0, dVarArr2, 0, length11);
                    }
                    while (length11 < i13 - 1) {
                        d dVar = new d();
                        dVarArr2[length11] = dVar;
                        c20492a.m131751a(dVar);
                        c20492a.m131768l();
                        length11++;
                    }
                    d dVar2 = new d();
                    dVarArr2[length11] = dVar2;
                    c20492a.m131751a(dVar2);
                    this.f147915k = dVarArr2;
                    break;
                case 442:
                    if (this.f147905Y == null) {
                        this.f147905Y = new q();
                    }
                    c20492a.m131751a(this.f147905Y);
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
        if (!this.f147906b.equals("")) {
            c20520b.m131824b(1, this.f147906b);
        }
        c20520b.m131828c(3, this.f147907c);
        String[] strArr = this.f147908d;
        int i3 = 0;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.f147908d;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    c20520b.m131824b(4, str);
                }
                i4++;
            }
        }
        if (!this.f147909e.equals("")) {
            c20520b.m131824b(5, this.f147909e);
        }
        if (!this.f147910f.equals("")) {
            c20520b.m131824b(6, this.f147910f);
        }
        String[] strArr3 = this.f147911g;
        if (strArr3 != null && strArr3.length > 0) {
            int i5 = 0;
            while (true) {
                String[] strArr4 = this.f147911g;
                if (i5 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i5];
                if (str2 != null) {
                    c20520b.m131824b(7, str2);
                }
                i5++;
            }
        }
        String[] strArr5 = this.f147912h;
        if (strArr5 != null && strArr5.length > 0) {
            int i6 = 0;
            while (true) {
                String[] strArr6 = this.f147912h;
                if (i6 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i6];
                if (str3 != null) {
                    c20520b.m131824b(8, str3);
                }
                i6++;
            }
        }
        String[] strArr7 = this.f147913i;
        if (strArr7 != null && strArr7.length > 0) {
            int i7 = 0;
            while (true) {
                String[] strArr8 = this.f147913i;
                if (i7 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i7];
                if (str4 != null) {
                    c20520b.m131824b(9, str4);
                }
                i7++;
            }
        }
        i iVar = this.f147916l;
        if (iVar != null) {
            c20520b.m131823b(10, iVar);
        }
        k[] kVarArr = this.f147917m;
        if (kVarArr != null && kVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                k[] kVarArr2 = this.f147917m;
                if (i8 >= kVarArr2.length) {
                    break;
                }
                k kVar = kVarArr2[i8];
                if (kVar != null) {
                    c20520b.m131823b(11, kVar);
                }
                i8++;
            }
        }
        y yVar = this.f147918n;
        if (yVar != null) {
            c20520b.m131823b(12, yVar);
        }
        p pVar = this.f147919o;
        if (pVar != null) {
            c20520b.m131823b(13, pVar);
        }
        n[] nVarArr = this.f147920p;
        if (nVarArr != null && nVarArr.length > 0) {
            int i9 = 0;
            while (true) {
                n[] nVarArr2 = this.f147920p;
                if (i9 >= nVarArr2.length) {
                    break;
                }
                n nVar = nVarArr2[i9];
                if (nVar != null) {
                    c20520b.m131823b(14, nVar);
                }
                i9++;
            }
        }
        if (!this.f147921q.equals("")) {
            c20520b.m131824b(15, this.f147921q);
        }
        if (!this.f147922r.equals("")) {
            c20520b.m131824b(16, this.f147922r);
        }
        c20520b.m131825b(17, this.f147924t);
        if (!this.f147925u.equals("")) {
            c20520b.m131824b(19, this.f147925u);
        }
        String[] strArr9 = this.f147926v;
        if (strArr9 != null && strArr9.length > 0) {
            int i10 = 0;
            while (true) {
                String[] strArr10 = this.f147926v;
                if (i10 >= strArr10.length) {
                    break;
                }
                String str5 = strArr10[i10];
                if (str5 != null) {
                    c20520b.m131824b(20, str5);
                }
                i10++;
            }
        }
        r rVar = this.f147927w;
        if (rVar != null) {
            c20520b.m131823b(21, rVar);
        }
        boolean z2 = this.f147928x;
        if (z2) {
            c20520b.m131825b(22, z2);
        }
        l[] lVarArr = this.f147929y;
        if (lVarArr != null && lVarArr.length > 0) {
            int i11 = 0;
            while (true) {
                l[] lVarArr2 = this.f147929y;
                if (i11 >= lVarArr2.length) {
                    break;
                }
                l lVar = lVarArr2[i11];
                if (lVar != null) {
                    c20520b.m131823b(23, lVar);
                }
                i11++;
            }
        }
        o oVar = this.f147930z;
        if (oVar != null) {
            c20520b.m131823b(24, oVar);
        }
        if (!this.f147881A.equals("")) {
            c20520b.m131824b(25, this.f147881A);
        }
        if (!this.f147882B.equals("")) {
            c20520b.m131824b(26, this.f147882B);
        }
        if (!this.f147884D.equals("")) {
            c20520b.m131824b(27, this.f147884D);
        }
        c20520b.m131828c(28, this.f147886F);
        c20520b.m131828c(29, this.f147887G);
        boolean z3 = this.f147888H;
        if (z3) {
            c20520b.m131825b(30, z3);
        }
        if (!this.f147883C.equals("")) {
            c20520b.m131824b(31, this.f147883C);
        }
        m mVar = this.f147889I;
        if (mVar != null) {
            c20520b.m131823b(32, mVar);
        }
        j jVar = this.f147890J;
        if (jVar != null) {
            c20520b.m131823b(33, jVar);
        }
        c20520b.m131830d(35, this.f147891K);
        c20520b.m131830d(36, this.f147892L);
        v vVar = this.f147893M;
        if (vVar != null) {
            c20520b.m131823b(37, vVar);
        }
        u uVar = this.f147894N;
        if (uVar != null) {
            c20520b.m131823b(38, uVar);
        }
        u uVar2 = this.f147895O;
        if (uVar2 != null) {
            c20520b.m131823b(39, uVar2);
        }
        s sVar = this.f147897Q;
        if (sVar != null) {
            c20520b.m131823b(41, sVar);
        }
        c cVar = this.f147898R;
        if (cVar != null) {
            c20520b.m131823b(42, cVar);
        }
        u uVar3 = this.f147896P;
        if (uVar3 != null) {
            c20520b.m131823b(43, uVar3);
        }
        if (!this.f147923s.equals("")) {
            c20520b.m131824b(44, this.f147923s);
        }
        f fVar = this.f147899S;
        if (fVar != null) {
            c20520b.m131823b(45, fVar);
        }
        String[] strArr11 = this.f147914j;
        if (strArr11 != null && strArr11.length > 0) {
            int i12 = 0;
            while (true) {
                String[] strArr12 = this.f147914j;
                if (i12 >= strArr12.length) {
                    break;
                }
                String str6 = strArr12[i12];
                if (str6 != null) {
                    c20520b.m131824b(46, str6);
                }
                i12++;
            }
        }
        String[] strArr13 = this.f147900T;
        if (strArr13 != null && strArr13.length > 0) {
            int i13 = 0;
            while (true) {
                String[] strArr14 = this.f147900T;
                if (i13 >= strArr14.length) {
                    break;
                }
                String str7 = strArr14[i13];
                if (str7 != null) {
                    c20520b.m131824b(47, str7);
                }
                i13++;
            }
        }
        b bVar = this.f147901U;
        if (bVar != null) {
            c20520b.m131823b(48, bVar);
        }
        if (!this.f147885E.equals("")) {
            c20520b.m131824b(49, this.f147885E);
        }
        a aVar = this.f147902V;
        if (aVar != null) {
            c20520b.m131823b(51, aVar);
        }
        h hVar = this.f147903W;
        if (hVar != null) {
            c20520b.m131823b(52, hVar);
        }
        g gVar = this.f147904X;
        if (gVar != null) {
            c20520b.m131823b(53, gVar);
        }
        d[] dVarArr = this.f147915k;
        if (dVarArr != null && dVarArr.length > 0) {
            while (true) {
                d[] dVarArr2 = this.f147915k;
                if (i3 >= dVarArr2.length) {
                    break;
                }
                d dVar = dVarArr2[i3];
                if (dVar != null) {
                    c20520b.m131823b(54, dVar);
                }
                i3++;
            }
        }
        q qVar = this.f147905Y;
        if (qVar != null) {
            c20520b.m131823b(55, qVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20782kg m132455b() {
        this.f147906b = "";
        this.f147907c = 0L;
        String[] strArr = C20657g.f147415b;
        this.f147908d = strArr;
        this.f147909e = "";
        this.f147910f = "";
        this.f147911g = strArr;
        this.f147912h = strArr;
        this.f147913i = strArr;
        this.f147914j = strArr;
        this.f147915k = d.m132462c();
        this.f147916l = null;
        this.f147917m = k.m132470c();
        this.f147918n = null;
        this.f147919o = null;
        this.f147920p = n.m132481c();
        this.f147921q = "";
        this.f147922r = "";
        this.f147923s = "";
        this.f147924t = false;
        this.f147925u = "";
        this.f147926v = strArr;
        this.f147927w = null;
        this.f147928x = false;
        this.f147929y = l.m132478c();
        this.f147930z = null;
        this.f147881A = "";
        this.f147882B = "";
        this.f147883C = "";
        this.f147884D = "";
        this.f147885E = "";
        this.f147886F = 0L;
        this.f147887G = 0L;
        this.f147888H = false;
        this.f147889I = null;
        this.f147890J = null;
        this.f147891K = 600;
        this.f147892L = 1;
        this.f147893M = null;
        this.f147894N = null;
        this.f147895O = null;
        this.f147896P = null;
        this.f147897Q = null;
        this.f147898R = null;
        this.f147899S = null;
        this.f147900T = strArr;
        this.f147901U = null;
        this.f147902V = null;
        this.f147903W = null;
        this.f147904X = null;
        this.f147905Y = null;
        this.f147241a = -1;
        return this;
    }
}
