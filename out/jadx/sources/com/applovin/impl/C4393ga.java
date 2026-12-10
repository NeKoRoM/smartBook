package com.applovin.impl;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.ga */
/* JADX INFO: loaded from: classes11.dex */
public final class C4393ga implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: a */
    private final C4761nj f54645a;

    /* JADX INFO: renamed from: b */
    private final boolean f54646b;

    /* JADX INFO: renamed from: c */
    private final boolean f54647c;

    /* JADX INFO: renamed from: g */
    private long f54651g;

    /* JADX INFO: renamed from: i */
    private String f54653i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4883qo f54654j;

    /* JADX INFO: renamed from: k */
    private b f54655k;

    /* JADX INFO: renamed from: l */
    private boolean f54656l;

    /* JADX INFO: renamed from: n */
    private boolean f54658n;

    /* JADX INFO: renamed from: h */
    private final boolean[] f54652h = new boolean[3];

    /* JADX INFO: renamed from: d */
    private final C5278xf f54648d = new C5278xf(7, 128);

    /* JADX INFO: renamed from: e */
    private final C5278xf f54649e = new C5278xf(8, 128);

    /* JADX INFO: renamed from: f */
    private final C5278xf f54650f = new C5278xf(6, 128);

    /* JADX INFO: renamed from: m */
    private long f54657m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: o */
    private final C4177ah f54659o = new C4177ah();

    /* JADX INFO: renamed from: com.applovin.impl.ga$b */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC4883qo f54660a;

        /* JADX INFO: renamed from: b */
        private final boolean f54661b;

        /* JADX INFO: renamed from: c */
        private final boolean f54662c;

        /* JADX INFO: renamed from: d */
        private final SparseArray f54663d = new SparseArray();

        /* JADX INFO: renamed from: e */
        private final SparseArray f54664e = new SparseArray();

        /* JADX INFO: renamed from: f */
        private final C4214bh f54665f;

        /* JADX INFO: renamed from: g */
        private byte[] f54666g;

        /* JADX INFO: renamed from: h */
        private int f54667h;

        /* JADX INFO: renamed from: i */
        private int f54668i;

        /* JADX INFO: renamed from: j */
        private long f54669j;

        /* JADX INFO: renamed from: k */
        private boolean f54670k;

        /* JADX INFO: renamed from: l */
        private long f54671l;

        /* JADX INFO: renamed from: m */
        private a f54672m;

        /* JADX INFO: renamed from: n */
        private a f54673n;

        /* JADX INFO: renamed from: o */
        private boolean f54674o;

        /* JADX INFO: renamed from: p */
        private long f54675p;

        /* JADX INFO: renamed from: q */
        private long f54676q;

        /* JADX INFO: renamed from: r */
        private boolean f54677r;

        /* JADX INFO: renamed from: com.applovin.impl.ga$b$a */
        /* JADX INFO: loaded from: classes8.dex */
        private static final class a {

            /* JADX INFO: renamed from: a */
            private boolean f54678a;

            /* JADX INFO: renamed from: b */
            private boolean f54679b;

            /* JADX INFO: renamed from: c */
            private AbstractC5315yf.b f54680c;

            /* JADX INFO: renamed from: d */
            private int f54681d;

            /* JADX INFO: renamed from: e */
            private int f54682e;

            /* JADX INFO: renamed from: f */
            private int f54683f;

            /* JADX INFO: renamed from: g */
            private int f54684g;

            /* JADX INFO: renamed from: h */
            private boolean f54685h;

            /* JADX INFO: renamed from: i */
            private boolean f54686i;

            /* JADX INFO: renamed from: j */
            private boolean f54687j;

            /* JADX INFO: renamed from: k */
            private boolean f54688k;

            /* JADX INFO: renamed from: l */
            private int f54689l;

            /* JADX INFO: renamed from: m */
            private int f54690m;

            /* JADX INFO: renamed from: n */
            private int f54691n;

            /* JADX INFO: renamed from: o */
            private int f54692o;

            /* JADX INFO: renamed from: p */
            private int f54693p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public boolean m48230a(a aVar) {
                int i3;
                int i4;
                int i5;
                boolean z2;
                if (!this.f54678a) {
                    return false;
                }
                if (!aVar.f54678a) {
                    return true;
                }
                AbstractC5315yf.b bVar = (AbstractC5315yf.b) AbstractC4198b1.m46368b(this.f54680c);
                AbstractC5315yf.b bVar2 = (AbstractC5315yf.b) AbstractC4198b1.m46368b(aVar.f54680c);
                return (this.f54683f == aVar.f54683f && this.f54684g == aVar.f54684g && this.f54685h == aVar.f54685h && (!this.f54686i || !aVar.f54686i || this.f54687j == aVar.f54687j) && (((i3 = this.f54681d) == (i4 = aVar.f54681d) || (i3 != 0 && i4 != 0)) && (((i5 = bVar.f60674k) != 0 || bVar2.f60674k != 0 || (this.f54690m == aVar.f54690m && this.f54691n == aVar.f54691n)) && ((i5 != 1 || bVar2.f60674k != 1 || (this.f54692o == aVar.f54692o && this.f54693p == aVar.f54693p)) && (z2 = this.f54688k) == aVar.f54688k && (!z2 || this.f54689l == aVar.f54689l))))) ? false : true;
            }

            /* JADX INFO: renamed from: a */
            public void m48232a() {
                this.f54679b = false;
                this.f54678a = false;
            }

            /* JADX INFO: renamed from: a */
            public void m48233a(int i3) {
                this.f54682e = i3;
                this.f54679b = true;
            }

            /* JADX INFO: renamed from: a */
            public void m48234a(AbstractC5315yf.b bVar, int i3, int i4, int i5, int i6, boolean z2, boolean z3, boolean z4, boolean z5, int i7, int i8, int i9, int i10, int i11) {
                this.f54680c = bVar;
                this.f54681d = i3;
                this.f54682e = i4;
                this.f54683f = i5;
                this.f54684g = i6;
                this.f54685h = z2;
                this.f54686i = z3;
                this.f54687j = z4;
                this.f54688k = z5;
                this.f54689l = i7;
                this.f54690m = i8;
                this.f54691n = i9;
                this.f54692o = i10;
                this.f54693p = i11;
                this.f54678a = true;
                this.f54679b = true;
            }

            /* JADX INFO: renamed from: b */
            public boolean m48235b() {
                int i3;
                return this.f54679b && ((i3 = this.f54682e) == 7 || i3 == 2);
            }
        }

        public b(InterfaceC4883qo interfaceC4883qo, boolean z2, boolean z3) {
            this.f54660a = interfaceC4883qo;
            this.f54661b = z2;
            this.f54662c = z3;
            this.f54672m = new a();
            this.f54673n = new a();
            byte[] bArr = new byte[128];
            this.f54666g = bArr;
            this.f54665f = new C4214bh(bArr, 0, 0);
            m48229b();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: a */
        private void m48222a(int i3) {
            long j3 = this.f54676q;
            if (j3 == C16907C.TIME_UNSET) {
                return;
            }
            boolean z2 = this.f54677r;
            this.f54660a.mo46617a(j3, z2 ? 1 : 0, (int) (this.f54669j - this.f54675p), i3, null);
        }

        /* JADX INFO: renamed from: a */
        public void m48223a(long j3, int i3, long j4) {
            this.f54668i = i3;
            this.f54671l = j4;
            this.f54669j = j3;
            if (!this.f54661b || i3 != 1) {
                if (!this.f54662c) {
                    return;
                }
                if (i3 != 5 && i3 != 1 && i3 != 2) {
                    return;
                }
            }
            a aVar = this.f54672m;
            this.f54672m = this.f54673n;
            this.f54673n = aVar;
            aVar.m48232a();
            this.f54667h = 0;
            this.f54670k = true;
        }

        /* JADX INFO: renamed from: a */
        public void m48224a(AbstractC5315yf.a aVar) {
            this.f54664e.append(aVar.f60661a, aVar);
        }

        /* JADX INFO: renamed from: a */
        public void m48225a(AbstractC5315yf.b bVar) {
            this.f54663d.append(bVar.f60667d, bVar);
        }

        /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:56:0x0103  */
        /* JADX WARN: Code duplicated, block: B:58:0x010b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x010c  */
        /* JADX WARN: Code duplicated, block: B:60:0x0115  */
        /* JADX WARN: Code duplicated, block: B:63:0x011b  */
        /* JADX WARN: Code duplicated, block: B:65:0x0125 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x0126  */
        /* JADX WARN: Code duplicated, block: B:77:0x0151  */
        /* JADX INFO: renamed from: a */
        public void m48226a(byte[] bArr, int i3, int i4) {
            boolean z2;
            boolean z3;
            boolean zM46584c;
            boolean z4;
            int iM46587f;
            int i5;
            int i6;
            int i7;
            int iM46586e;
            int iM46586e2;
            int iM46582b;
            if (this.f54670k) {
                int i8 = i4 - i3;
                byte[] bArr2 = this.f54666g;
                int length = bArr2.length;
                int i9 = this.f54667h + i8;
                if (length < i9) {
                    this.f54666g = Arrays.copyOf(bArr2, i9 * 2);
                }
                System.arraycopy(bArr, i3, this.f54666g, this.f54667h, i8);
                int i10 = this.f54667h + i8;
                this.f54667h = i10;
                this.f54665f.m46580a(this.f54666g, 0, i10);
                if (this.f54665f.m46581a(8)) {
                    this.f54665f.m46588g();
                    int iM46582b2 = this.f54665f.m46582b(2);
                    this.f54665f.m46585d(5);
                    if (this.f54665f.m46583b()) {
                        this.f54665f.m46587f();
                        if (this.f54665f.m46583b()) {
                            int iM46587f2 = this.f54665f.m46587f();
                            if (!this.f54662c) {
                                this.f54670k = false;
                                this.f54673n.m48233a(iM46587f2);
                                return;
                            }
                            if (this.f54665f.m46583b()) {
                                int iM46587f3 = this.f54665f.m46587f();
                                if (this.f54664e.indexOfKey(iM46587f3) < 0) {
                                    this.f54670k = false;
                                    return;
                                }
                                AbstractC5315yf.a aVar = (AbstractC5315yf.a) this.f54664e.get(iM46587f3);
                                AbstractC5315yf.b bVar = (AbstractC5315yf.b) this.f54663d.get(aVar.f60662b);
                                if (bVar.f60671h) {
                                    if (!this.f54665f.m46581a(2)) {
                                        return;
                                    } else {
                                        this.f54665f.m46585d(2);
                                    }
                                }
                                if (this.f54665f.m46581a(bVar.f60673j)) {
                                    int iM46582b3 = this.f54665f.m46582b(bVar.f60673j);
                                    if (!bVar.f60672i) {
                                        if (this.f54665f.m46581a(1)) {
                                            boolean zM46584c2 = this.f54665f.m46584c();
                                            if (!zM46584c2) {
                                                z2 = zM46584c2;
                                            } else {
                                                if (!this.f54665f.m46581a(1)) {
                                                    return;
                                                }
                                                z2 = zM46584c2;
                                                zM46584c = this.f54665f.m46584c();
                                                z3 = true;
                                            }
                                            if (this.f54668i == 5) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                iM46587f = 0;
                                            } else if (!this.f54665f.m46583b()) {
                                                return;
                                            } else {
                                                iM46587f = this.f54665f.m46587f();
                                            }
                                            i5 = bVar.f60674k;
                                            if (i5 != 0) {
                                                if (this.f54665f.m46581a(bVar.f60675l)) {
                                                    iM46582b = this.f54665f.m46582b(bVar.f60675l);
                                                    if (aVar.f60663c || z2) {
                                                        i6 = iM46582b;
                                                    } else {
                                                        if (!this.f54665f.m46583b()) {
                                                            return;
                                                        }
                                                        iM46586e = this.f54665f.m46586e();
                                                        i6 = iM46582b;
                                                    }
                                                    i7 = 0;
                                                    iM46586e2 = 0;
                                                    this.f54673n.m48234a(bVar, iM46582b2, iM46587f2, iM46582b3, iM46587f3, z2, z3, zM46584c, z4, iM46587f, i6, iM46586e, i7, iM46586e2);
                                                    this.f54670k = false;
                                                }
                                                return;
                                            }
                                            if (i5 == 1 || bVar.f60676m) {
                                                i6 = 0;
                                            } else {
                                                if (!this.f54665f.m46583b()) {
                                                    return;
                                                }
                                                int iM46586e3 = this.f54665f.m46586e();
                                                if (!aVar.f60663c || z2) {
                                                    i7 = iM46586e3;
                                                    i6 = 0;
                                                    iM46586e = 0;
                                                    iM46586e2 = 0;
                                                } else {
                                                    if (!this.f54665f.m46583b()) {
                                                        return;
                                                    }
                                                    iM46586e2 = this.f54665f.m46586e();
                                                    i7 = iM46586e3;
                                                    i6 = 0;
                                                    iM46586e = 0;
                                                }
                                            }
                                            this.f54673n.m48234a(bVar, iM46582b2, iM46587f2, iM46582b3, iM46587f3, z2, z3, zM46584c, z4, iM46587f, i6, iM46586e, i7, iM46586e2);
                                            this.f54670k = false;
                                            iM46586e = 0;
                                            i7 = 0;
                                            iM46586e2 = 0;
                                            this.f54673n.m48234a(bVar, iM46582b2, iM46587f2, iM46582b3, iM46587f3, z2, z3, zM46584c, z4, iM46587f, i6, iM46586e, i7, iM46586e2);
                                            this.f54670k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    zM46584c = false;
                                    if (this.f54668i == 5) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        iM46587f = 0;
                                    } else if (!this.f54665f.m46583b()) {
                                        return;
                                    } else {
                                        iM46587f = this.f54665f.m46587f();
                                    }
                                    i5 = bVar.f60674k;
                                    if (i5 != 0) {
                                        if (i5 == 1) {
                                        }
                                        i6 = 0;
                                    } else {
                                        if (this.f54665f.m46581a(bVar.f60675l)) {
                                            return;
                                        }
                                        iM46582b = this.f54665f.m46582b(bVar.f60675l);
                                        if (aVar.f60663c) {
                                        }
                                        i6 = iM46582b;
                                    }
                                    iM46586e = 0;
                                    i7 = 0;
                                    iM46586e2 = 0;
                                    this.f54673n.m48234a(bVar, iM46582b2, iM46587f2, iM46582b3, iM46587f3, z2, z3, zM46584c, z4, iM46587f, i6, iM46586e, i7, iM46586e2);
                                    this.f54670k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m48227a() {
            return this.f54662c;
        }

        /* JADX INFO: renamed from: a */
        public boolean m48228a(long j3, int i3, boolean z2, boolean z3) {
            boolean z4 = false;
            if (this.f54668i == 9 || (this.f54662c && this.f54673n.m48230a(this.f54672m))) {
                if (z2 && this.f54674o) {
                    m48222a(i3 + ((int) (j3 - this.f54669j)));
                }
                this.f54675p = this.f54669j;
                this.f54676q = this.f54671l;
                this.f54677r = false;
                this.f54674o = true;
            }
            if (this.f54661b) {
                z3 = this.f54673n.m48235b();
            }
            boolean z5 = this.f54677r;
            int i4 = this.f54668i;
            if (i4 == 5 || (z3 && i4 == 1)) {
                z4 = true;
            }
            boolean z6 = z5 | z4;
            this.f54677r = z6;
            return z6;
        }

        /* JADX INFO: renamed from: b */
        public void m48229b() {
            this.f54670k = false;
            this.f54674o = false;
            this.f54673n.m48232a();
        }
    }

    public C4393ga(C4761nj c4761nj, boolean z2, boolean z3) {
        this.f54645a = c4761nj;
        this.f54646b = z2;
        this.f54647c = z3;
    }

    /* JADX INFO: renamed from: a */
    private void m48218a(long j3, int i3, int i4, long j4) {
        if (!this.f54656l || this.f54655k.m48227a()) {
            this.f54648d.m53845a(i4);
            this.f54649e.m53845a(i4);
            if (this.f54656l) {
                if (this.f54648d.m53844a()) {
                    C5278xf c5278xf = this.f54648d;
                    this.f54655k.m48225a(AbstractC5315yf.m54165c(c5278xf.f60434d, 3, c5278xf.f60435e));
                    this.f54648d.m53846b();
                } else if (this.f54649e.m53844a()) {
                    C5278xf c5278xf2 = this.f54649e;
                    this.f54655k.m48224a(AbstractC5315yf.m54163b(c5278xf2.f60434d, 3, c5278xf2.f60435e));
                    this.f54649e.m53846b();
                }
            } else if (this.f54648d.m53844a() && this.f54649e.m53844a()) {
                ArrayList arrayList = new ArrayList();
                C5278xf c5278xf3 = this.f54648d;
                arrayList.add(Arrays.copyOf(c5278xf3.f60434d, c5278xf3.f60435e));
                C5278xf c5278xf4 = this.f54649e;
                arrayList.add(Arrays.copyOf(c5278xf4.f60434d, c5278xf4.f60435e));
                C5278xf c5278xf5 = this.f54648d;
                AbstractC5315yf.b bVarM54165c = AbstractC5315yf.m54165c(c5278xf5.f60434d, 3, c5278xf5.f60435e);
                C5278xf c5278xf6 = this.f54649e;
                AbstractC5315yf.a aVarM54163b = AbstractC5315yf.m54163b(c5278xf6.f60434d, 3, c5278xf6.f60435e);
                this.f54654j.mo46621a(new C4318e9.b().m47554c(this.f54653i).m47560f("video/avc").m47546a(AbstractC4782o3.m50358a(bVarM54165c.f60664a, bVarM54165c.f60665b, bVarM54165c.f60666c)).m47571q(bVarM54165c.f60668e).m47561g(bVarM54165c.f60669f).m47550b(bVarM54165c.f60670g).m47547a(arrayList).m47549a());
                this.f54656l = true;
                this.f54655k.m48225a(bVarM54165c);
                this.f54655k.m48224a(aVarM54163b);
                this.f54648d.m53846b();
                this.f54649e.m53846b();
            }
        }
        if (this.f54650f.m53845a(i4)) {
            C5278xf c5278xf7 = this.f54650f;
            this.f54659o.m46082a(this.f54650f.f60434d, AbstractC5315yf.m54164c(c5278xf7.f60434d, c5278xf7.f60435e));
            this.f54659o.m46093f(4);
            this.f54645a.m50284a(j4, this.f54659o);
        }
        if (this.f54655k.m48228a(j3, i3, this.f54656l, this.f54658n)) {
            this.f54658n = false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48219a(long j3, int i3, long j4) {
        if (!this.f54656l || this.f54655k.m48227a()) {
            this.f54648d.m53847b(i3);
            this.f54649e.m53847b(i3);
        }
        this.f54650f.m53847b(i3);
        this.f54655k.m48223a(j3, i3, j4);
    }

    /* JADX INFO: renamed from: a */
    private void m48220a(byte[] bArr, int i3, int i4) {
        if (!this.f54656l || this.f54655k.m48227a()) {
            this.f54648d.m53843a(bArr, i3, i4);
            this.f54649e.m53843a(bArr, i3, i4);
        }
        this.f54650f.m53843a(bArr, i3, i4);
        this.f54655k.m48226a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: c */
    private void m48221c() {
        AbstractC4198b1.m46368b(this.f54654j);
        AbstractC5288xp.m53932a(this.f54655k);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f54651g = 0L;
        this.f54658n = false;
        this.f54657m = C16907C.TIME_UNSET;
        AbstractC5315yf.m54160a(this.f54652h);
        this.f54648d.m53846b();
        this.f54649e.m53846b();
        this.f54650f.m53846b();
        b bVar = this.f54655k;
        if (bVar != null) {
            bVar.m48229b();
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f54657m = j3;
        }
        this.f54658n |= (i3 & 2) != 0;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        m48221c();
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        byte[] bArrM46087c = c4177ah.m46087c();
        this.f54651g += (long) c4177ah.m46076a();
        this.f54654j.mo46618a(c4177ah, c4177ah.m46076a());
        while (true) {
            int iM54157a = AbstractC5315yf.m54157a(bArrM46087c, iM46088d, iM46090e, this.f54652h);
            if (iM54157a == iM46090e) {
                m48220a(bArrM46087c, iM46088d, iM46090e);
                return;
            }
            int iM54162b = AbstractC5315yf.m54162b(bArrM46087c, iM54157a);
            int i3 = iM54157a - iM46088d;
            if (i3 > 0) {
                m48220a(bArrM46087c, iM46088d, iM54157a);
            }
            int i4 = iM46090e - iM54157a;
            long j3 = this.f54651g - ((long) i4);
            m48218a(j3, i4, i3 < 0 ? -i3 : 0, this.f54657m);
            m48219a(j3, iM54162b, this.f54657m);
            iM46088d = iM54157a + 3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f54653i = dVar.m47384b();
        InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 2);
        this.f54654j = interfaceC4883qoMo46151a;
        this.f54655k = new b(interfaceC4883qoMo46151a, this.f54646b, this.f54647c);
        this.f54645a.m50285a(interfaceC4575l8, dVar);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
