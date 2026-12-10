package com.applovin.impl;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.wc */
/* JADX INFO: loaded from: classes5.dex */
public final class C5238wc extends AbstractC4201b4 {

    /* JADX INFO: renamed from: j */
    private final InterfaceC4174ae f60047j;

    /* JADX INFO: renamed from: k */
    private final boolean f60048k;

    /* JADX INFO: renamed from: l */
    private final AbstractC4370fo.d f60049l;

    /* JADX INFO: renamed from: m */
    private final AbstractC4370fo.b f60050m;

    /* JADX INFO: renamed from: n */
    private a f60051n;

    /* JADX INFO: renamed from: o */
    private C5201vc f60052o;

    /* JADX INFO: renamed from: p */
    private boolean f60053p;

    /* JADX INFO: renamed from: q */
    private boolean f60054q;

    /* JADX INFO: renamed from: r */
    private boolean f60055r;

    /* JADX INFO: renamed from: com.applovin.impl.wc$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class a extends AbstractC4429h9 {

        /* JADX INFO: renamed from: g */
        public static final Object f60056g = new Object();

        /* JADX INFO: renamed from: d */
        private final Object f60057d;

        /* JADX INFO: renamed from: f */
        private final Object f60058f;

        private a(AbstractC4370fo abstractC4370fo, Object obj, Object obj2) {
            super(abstractC4370fo);
            this.f60057d = obj;
            this.f60058f = obj2;
        }

        /* JADX INFO: renamed from: a */
        public static a m53456a(AbstractC4370fo abstractC4370fo, Object obj, Object obj2) {
            return new a(abstractC4370fo, obj, obj2);
        }

        /* JADX INFO: renamed from: a */
        public static a m53457a(C4946sd c4946sd) {
            return new a(new b(c4946sd), AbstractC4370fo.d.f54495s, f60056g);
        }

        @Override // com.applovin.impl.AbstractC4429h9, com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo46326a(Object obj) {
            Object obj2;
            AbstractC4370fo abstractC4370fo = this.f54895c;
            if (f60056g.equals(obj) && (obj2 = this.f60058f) != null) {
                obj = obj2;
            }
            return abstractC4370fo.mo46326a(obj);
        }

        @Override // com.applovin.impl.AbstractC4429h9, com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public AbstractC4370fo.b mo46328a(int i3, AbstractC4370fo.b bVar, boolean z2) {
            this.f54895c.mo46328a(i3, bVar, z2);
            if (AbstractC5288xp.m53949a(bVar.f54485b, this.f60058f) && z2) {
                bVar.f54485b = f60056g;
            }
            return bVar;
        }

        @Override // com.applovin.impl.AbstractC4429h9, com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public AbstractC4370fo.d mo46330a(int i3, AbstractC4370fo.d dVar, long j3) {
            this.f54895c.mo46330a(i3, dVar, j3);
            if (AbstractC5288xp.m53949a(dVar.f54499a, this.f60057d)) {
                dVar.f54499a = AbstractC4370fo.d.f54495s;
            }
            return dVar;
        }

        /* JADX INFO: renamed from: a */
        public a m53459a(AbstractC4370fo abstractC4370fo) {
            return new a(abstractC4370fo, this.f60057d, this.f60058f);
        }

        @Override // com.applovin.impl.AbstractC4429h9, com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public Object mo46334b(int i3) {
            Object objMo46334b = this.f54895c.mo46334b(i3);
            return AbstractC5288xp.m53949a(objMo46334b, this.f60058f) ? f60056g : objMo46334b;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.wc$b */
    public static final class b extends AbstractC4370fo {

        /* JADX INFO: renamed from: c */
        private final C4946sd f60059c;

        public b(C4946sd c4946sd) {
            this.f60059c = c4946sd;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo48066a() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo46326a(Object obj) {
            return obj == a.f60056g ? 0 : -1;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public AbstractC4370fo.b mo46328a(int i3, AbstractC4370fo.b bVar, boolean z2) {
            bVar.m48084a(z2 ? 0 : null, z2 ? a.f60056g : null, 0, C16907C.TIME_UNSET, 0L, C5151u.f59315h, true);
            return bVar;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public AbstractC4370fo.d mo46330a(int i3, AbstractC4370fo.d dVar, long j3) {
            dVar.m48101a(AbstractC4370fo.d.f54495s, this.f60059c, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, false, true, null, 0L, C16907C.TIME_UNSET, 0, 0, 0L);
            dVar.f54510m = true;
            return dVar;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public int mo48072b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public Object mo46334b(int i3) {
            return a.f60056g;
        }
    }

    public C5238wc(InterfaceC4174ae interfaceC4174ae, boolean z2) {
        this.f60047j = interfaceC4174ae;
        this.f60048k = z2 && interfaceC4174ae.mo46054c();
        this.f60049l = new AbstractC4370fo.d();
        this.f60050m = new AbstractC4370fo.b();
        AbstractC4370fo abstractC4370foMo46055d = interfaceC4174ae.mo46055d();
        if (abstractC4370foMo46055d == null) {
            this.f60051n = a.m53457a(interfaceC4174ae.mo46042a());
        } else {
            this.f60051n = a.m53456a(abstractC4370foMo46055d, (Object) null, (Object) null);
            this.f60055r = true;
        }
    }

    /* JADX INFO: renamed from: a */
    private Object m53449a(Object obj) {
        return (this.f60051n.f60058f == null || !this.f60051n.f60058f.equals(obj)) ? obj : a.f60056g;
    }

    /* JADX INFO: renamed from: a */
    private void m53450a(long j3) {
        C5201vc c5201vc = this.f60052o;
        int iMo46326a = this.f60051n.mo46326a(c5201vc.f59827a.f60422a);
        if (iMo46326a == -1) {
            return;
        }
        long j4 = this.f60051n.m48070a(iMo46326a, this.f60050m).f54487d;
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            j3 = Math.max(0L, j4 - 1);
        }
        c5201vc.m53155e(j3);
    }

    /* JADX INFO: renamed from: b */
    private Object m53451b(Object obj) {
        return (this.f60051n.f60058f == null || !obj.equals(a.f60056g)) ? obj : this.f60051n.f60058f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.impl.AbstractC4201b4
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC4174ae.a mo46375a(Void r2, InterfaceC4174ae.a aVar) {
        return aVar.m46056b(m53449a(aVar.f60422a));
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public C4946sd mo46042a() {
        return this.f60047j.mo46042a();
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public void mo46049a(InterfaceC5202vd interfaceC5202vd) {
        ((C5201vc) interfaceC5202vd).m53156i();
        if (interfaceC5202vd == this.f60052o) {
            this.f60052o = null;
        }
    }

    @Override // com.applovin.impl.AbstractC4201b4, com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: a */
    public void mo46376a(InterfaceC5287xo interfaceC5287xo) {
        super.mo46376a(interfaceC5287xo);
        if (this.f60048k) {
            return;
        }
        this.f60053p = true;
        m46377a((Object) null, this.f60047j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // com.applovin.impl.AbstractC4201b4
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m46371a(Void r13, InterfaceC4174ae interfaceC4174ae, AbstractC4370fo abstractC4370fo) {
        long j3;
        InterfaceC4174ae.a aVarM46056b;
        if (this.f60054q) {
            this.f60051n = this.f60051n.m53459a(abstractC4370fo);
            C5201vc c5201vc = this.f60052o;
            if (c5201vc != null) {
                m53450a(c5201vc.m53153c());
            }
        } else {
            if (!abstractC4370fo.m48074c()) {
                abstractC4370fo.m48071a(0, this.f60049l);
                long jM48103c = this.f60049l.m48103c();
                Object obj = this.f60049l.f54499a;
                C5201vc c5201vc2 = this.f60052o;
                if (c5201vc2 != null) {
                    long jM53154d = c5201vc2.m53154d();
                    this.f60051n.mo46329a(this.f60052o.f59827a.f60422a, this.f60050m);
                    long jM48093e = this.f60050m.m48093e() + jM53154d;
                    if (jM48093e != this.f60051n.m48071a(0, this.f60049l).m48103c()) {
                        j3 = jM48093e;
                    } else {
                        j3 = jM48103c;
                    }
                } else {
                    j3 = jM48103c;
                }
                Pair pairM48068a = abstractC4370fo.m48068a(this.f60049l, this.f60050m, 0, j3);
                Object obj2 = pairM48068a.first;
                long jLongValue = ((Long) pairM48068a.second).longValue();
                this.f60051n = this.f60055r ? this.f60051n.m53459a(abstractC4370fo) : a.m53456a(abstractC4370fo, obj, obj2);
                C5201vc c5201vc3 = this.f60052o;
                if (c5201vc3 != null) {
                    m53450a(jLongValue);
                    InterfaceC4174ae.a aVar = c5201vc3.f59827a;
                    aVarM46056b = aVar.m46056b(m53451b(aVar.f60422a));
                }
                this.f60055r = true;
                this.f60054q = true;
                m46754a((AbstractC4370fo) this.f60051n);
                if (aVarM46056b != null) {
                    ((C5201vc) AbstractC4198b1.m46363a(this.f60052o)).m53150a(aVarM46056b);
                }
            }
            this.f60051n = this.f60055r ? this.f60051n.m53459a(abstractC4370fo) : a.m53456a(abstractC4370fo, AbstractC4370fo.d.f54495s, a.f60056g);
        }
        aVarM46056b = null;
        this.f60055r = true;
        this.f60054q = true;
        m46754a((AbstractC4370fo) this.f60051n);
        if (aVarM46056b != null) {
            ((C5201vc) AbstractC4198b1.m46363a(this.f60052o)).m53150a(aVarM46056b);
        }
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5201vc mo46043a(InterfaceC4174ae.a aVar, InterfaceC4742n0 interfaceC4742n0, long j3) {
        C5201vc c5201vc = new C5201vc(aVar, interfaceC4742n0, j3);
        c5201vc.m53151a(this.f60047j);
        if (this.f60054q) {
            c5201vc.m53150a(aVar.m46056b(m53451b(aVar.f60422a)));
        } else {
            this.f60052o = c5201vc;
            if (!this.f60053p) {
                this.f60053p = true;
                m46377a((Object) null, this.f60047j);
            }
        }
        return c5201vc;
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: b */
    public void mo46051b() {
    }

    @Override // com.applovin.impl.AbstractC4201b4, com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: h */
    public void mo46381h() {
        this.f60054q = false;
        this.f60053p = false;
        super.mo46381h();
    }

    /* JADX INFO: renamed from: i */
    public AbstractC4370fo m53455i() {
        return this.f60051n;
    }
}
