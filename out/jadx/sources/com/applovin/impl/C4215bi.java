package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: renamed from: com.applovin.impl.bi */
/* JADX INFO: loaded from: classes6.dex */
public final class C4215bi extends AbstractC4235c2 implements C4178ai.b {

    /* JADX INFO: renamed from: g */
    private final C4946sd f53347g;

    /* JADX INFO: renamed from: h */
    private final C4946sd.g f53348h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC4425h5.a f53349i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC5354zh.a f53350j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC4126a7 f53351k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC4579lc f53352l;

    /* JADX INFO: renamed from: m */
    private final int f53353m;

    /* JADX INFO: renamed from: n */
    private boolean f53354n;

    /* JADX INFO: renamed from: o */
    private long f53355o;

    /* JADX INFO: renamed from: p */
    private boolean f53356p;

    /* JADX INFO: renamed from: q */
    private boolean f53357q;

    /* JADX INFO: renamed from: r */
    private InterfaceC5287xo f53358r;

    /* JADX INFO: renamed from: com.applovin.impl.bi$a */
    class a extends AbstractC4429h9 {
        a(AbstractC4370fo abstractC4370fo) {
            super(abstractC4370fo);
        }

        @Override // com.applovin.impl.AbstractC4429h9, com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public AbstractC4370fo.b mo46328a(int i3, AbstractC4370fo.b bVar, boolean z2) {
            super.mo46328a(i3, bVar, z2);
            bVar.f54489g = true;
            return bVar;
        }

        @Override // com.applovin.impl.AbstractC4429h9, com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public AbstractC4370fo.d mo46330a(int i3, AbstractC4370fo.d dVar, long j3) {
            super.mo46330a(i3, dVar, j3);
            dVar.f54510m = true;
            return dVar;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.bi$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b implements InterfaceC4247ce {

        /* JADX INFO: renamed from: a */
        private final InterfaceC4425h5.a f53360a;

        /* JADX INFO: renamed from: b */
        private InterfaceC5354zh.a f53361b;

        /* JADX INFO: renamed from: c */
        private InterfaceC4204b7 f53362c;

        /* JADX INFO: renamed from: d */
        private InterfaceC4579lc f53363d;

        /* JADX INFO: renamed from: e */
        private int f53364e;

        /* JADX INFO: renamed from: f */
        private String f53365f;

        /* JADX INFO: renamed from: g */
        private Object f53366g;

        public b(InterfaceC4425h5.a aVar) {
            this(aVar, new C4203b6());
        }

        public b(InterfaceC4425h5.a aVar, final InterfaceC4750n8 interfaceC4750n8) {
            this(aVar, new InterfaceC5354zh.a() { // from class: com.applovin.impl.du
                @Override // com.applovin.impl.InterfaceC5354zh.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC5354zh mo47401a() {
                    return C4215bi.b.m46590a(interfaceC4750n8);
                }
            });
        }

        public b(InterfaceC4425h5.a aVar, InterfaceC5354zh.a aVar2) {
            this.f53360a = aVar;
            this.f53361b = aVar2;
            this.f53362c = new C5305y5();
            this.f53363d = new C4352f6();
            this.f53364e = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC5354zh m46590a(InterfaceC4750n8 interfaceC4750n8) {
            return new C4861q2(interfaceC4750n8);
        }

        /* JADX INFO: renamed from: a */
        public C4215bi m46592a(C4946sd c4946sd) {
            AbstractC4198b1.m46363a(c4946sd.f58001b);
            C4946sd.g gVar = c4946sd.f58001b;
            boolean z2 = false;
            boolean z3 = gVar.f58060g == null && this.f53366g != null;
            if (gVar.f58058e == null && this.f53365f != null) {
                z2 = true;
            }
            if (z3 && z2) {
                c4946sd = c4946sd.m51504a().m51506a(this.f53366g).m51507a(this.f53365f).m51508a();
            } else if (z3) {
                c4946sd = c4946sd.m51504a().m51506a(this.f53366g).m51508a();
            } else if (z2) {
                c4946sd = c4946sd.m51504a().m51507a(this.f53365f).m51508a();
            }
            C4946sd c4946sd2 = c4946sd;
            return new C4215bi(c4946sd2, this.f53360a, this.f53361b, this.f53362c.mo46400a(c4946sd2), this.f53363d, this.f53364e, null);
        }
    }

    private C4215bi(C4946sd c4946sd, InterfaceC4425h5.a aVar, InterfaceC5354zh.a aVar2, InterfaceC4126a7 interfaceC4126a7, InterfaceC4579lc interfaceC4579lc, int i3) {
        this.f53348h = (C4946sd.g) AbstractC4198b1.m46363a(c4946sd.f58001b);
        this.f53347g = c4946sd;
        this.f53349i = aVar;
        this.f53350j = aVar2;
        this.f53351k = interfaceC4126a7;
        this.f53352l = interfaceC4579lc;
        this.f53353m = i3;
        this.f53354n = true;
        this.f53355o = C16907C.TIME_UNSET;
    }

    /* synthetic */ C4215bi(C4946sd c4946sd, InterfaceC4425h5.a aVar, InterfaceC5354zh.a aVar2, InterfaceC4126a7 interfaceC4126a7, InterfaceC4579lc interfaceC4579lc, int i3, a aVar3) {
        this(c4946sd, aVar, aVar2, interfaceC4126a7, interfaceC4579lc, i3);
    }

    /* JADX INFO: renamed from: i */
    private void m46589i() {
        AbstractC4370fo c4403gk = new C4403gk(this.f53355o, this.f53356p, false, this.f53357q, null, this.f53347g);
        if (this.f53354n) {
            c4403gk = new a(c4403gk);
        }
        m46754a(c4403gk);
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public C4946sd mo46042a() {
        return this.f53347g;
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public InterfaceC5202vd mo46043a(InterfaceC4174ae.a aVar, InterfaceC4742n0 interfaceC4742n0, long j3) {
        InterfaceC4425h5 interfaceC4425h5Mo46791a = this.f53349i.mo46791a();
        InterfaceC5287xo interfaceC5287xo = this.f53358r;
        if (interfaceC5287xo != null) {
            interfaceC4425h5Mo46791a.mo45733a(interfaceC5287xo);
        }
        return new C4178ai(this.f53348h.f58054a, interfaceC4425h5Mo46791a, this.f53350j.mo47401a(), this.f53351k, m46753a(aVar), this.f53352l, m46755b(aVar), this, interfaceC4742n0, this.f53348h.f58058e, this.f53353m);
    }

    @Override // com.applovin.impl.C4178ai.b
    /* JADX INFO: renamed from: a */
    public void mo46186a(long j3, boolean z2, boolean z3) {
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.f53355o;
        }
        if (!this.f53354n && this.f53355o == j3 && this.f53356p == z2 && this.f53357q == z3) {
            return;
        }
        this.f53355o = j3;
        this.f53356p = z2;
        this.f53357q = z3;
        this.f53354n = false;
        m46589i();
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public void mo46049a(InterfaceC5202vd interfaceC5202vd) {
        ((C4178ai) interfaceC5202vd).m46174t();
    }

    @Override // com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: a */
    protected void mo46376a(InterfaceC5287xo interfaceC5287xo) {
        this.f53358r = interfaceC5287xo;
        this.f53351k.mo45819b();
        m46589i();
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: b */
    public void mo46051b() {
    }

    @Override // com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: h */
    protected void mo46381h() {
        this.f53351k.mo45817a();
    }
}
