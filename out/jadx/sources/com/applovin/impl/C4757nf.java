package com.applovin.impl;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.nf */
/* JADX INFO: loaded from: classes6.dex */
public final class C4757nf implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: u */
    public static final InterfaceC4750n8 f56914u = new InterfaceC4750n8() { // from class: com.applovin.impl.f00
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4757nf.m50262d();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: v */
    private static final C5236wa.a f56915v = new C5236wa.a() { // from class: com.applovin.impl.g00
        @Override // com.applovin.impl.C5236wa.a
        /* JADX INFO: renamed from: a */
        public final boolean mo47792a(int i3, int i4, int i5, int i6, int i7) {
            return C4757nf.m50255a(i3, i4, i5, i6, i7);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f56916a;

    /* JADX INFO: renamed from: b */
    private final long f56917b;

    /* JADX INFO: renamed from: c */
    private final C4177ah f56918c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5093sf.a f56919d;

    /* JADX INFO: renamed from: e */
    private final C5309y9 f56920e;

    /* JADX INFO: renamed from: f */
    private final C5310ya f56921f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC4883qo f56922g;

    /* JADX INFO: renamed from: h */
    private InterfaceC4575l8 f56923h;

    /* JADX INFO: renamed from: i */
    private InterfaceC4883qo f56924i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4883qo f56925j;

    /* JADX INFO: renamed from: k */
    private int f56926k;

    /* JADX INFO: renamed from: l */
    private C4175af f56927l;

    /* JADX INFO: renamed from: m */
    private long f56928m;

    /* JADX INFO: renamed from: n */
    private long f56929n;

    /* JADX INFO: renamed from: o */
    private long f56930o;

    /* JADX INFO: renamed from: p */
    private int f56931p;

    /* JADX INFO: renamed from: q */
    private InterfaceC4586lj f56932q;

    /* JADX INFO: renamed from: r */
    private boolean f56933r;

    /* JADX INFO: renamed from: s */
    private boolean f56934s;

    /* JADX INFO: renamed from: t */
    private long f56935t;

    public C4757nf() {
        this(0);
    }

    public C4757nf(int i3) {
        this(i3, C16907C.TIME_UNSET);
    }

    public C4757nf(int i3, long j3) {
        this.f56916a = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f56917b = j3;
        this.f56918c = new C4177ah(10);
        this.f56919d = new AbstractC5093sf.a();
        this.f56920e = new C5309y9();
        this.f56928m = C16907C.TIME_UNSET;
        this.f56921f = new C5310ya();
        C4427h7 c4427h7 = new C4427h7();
        this.f56922g = c4427h7;
        this.f56925j = c4427h7;
    }

    /* JADX INFO: renamed from: a */
    private static int m50250a(C4177ah c4177ah, int i3) {
        if (c4177ah.m46090e() >= i3 + 4) {
            c4177ah.m46093f(i3);
            int iM46098j = c4177ah.m46098j();
            if (iM46098j == 1483304551 || iM46098j == 1231971951) {
                return iM46098j;
            }
        }
        if (c4177ah.m46090e() < 40) {
            return 0;
        }
        c4177ah.m46093f(36);
        return c4177ah.m46098j() == 1447187017 ? 1447187017 : 0;
    }

    /* JADX INFO: renamed from: a */
    private long m50251a(long j3) {
        return this.f56928m + ((j3 * 1000000) / ((long) this.f56919d.f58705d));
    }

    /* JADX INFO: renamed from: a */
    private static long m50252a(C4175af c4175af) {
        if (c4175af == null) {
            return C16907C.TIME_UNSET;
        }
        int iM46061c = c4175af.m46061c();
        for (int i3 = 0; i3 < iM46061c; i3++) {
            C4175af.b bVarM46058a = c4175af.m46058a(i3);
            if (bVarM46058a instanceof C5360zn) {
                C5360zn c5360zn = (C5360zn) bVarM46058a;
                if (c5360zn.f60293a.equals("TLEN")) {
                    return AbstractC5117t2.m52559a(Long.parseLong(c5360zn.f60939c));
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private static C4508jf m50253a(C4175af c4175af, long j3) {
        if (c4175af == null) {
            return null;
        }
        int iM46061c = c4175af.m46061c();
        for (int i3 = 0; i3 < iM46061c; i3++) {
            C4175af.b bVarM46058a = c4175af.m46058a(i3);
            if (bVarM46058a instanceof C4472if) {
                return C4508jf.m49059a(j3, (C4472if) bVarM46058a, m50252a(c4175af));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4586lj m50254a(InterfaceC4538k8 interfaceC4538k8, boolean z2) {
        interfaceC4538k8.mo45811c(this.f56918c.m46087c(), 0, 4);
        this.f56918c.m46093f(0);
        this.f56919d.m52511a(this.f56918c.m46098j());
        return new C4820p4(interfaceC4538k8.mo45801a(), interfaceC4538k8.mo45814f(), this.f56919d, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m50255a(int i3, int i4, int i5, int i6, int i7) {
        return (i4 == 67 && i5 == 79 && i6 == 77 && (i7 == 77 || i3 == 2)) || (i4 == 77 && i5 == 76 && i6 == 76 && (i7 == 84 || i3 == 2));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m50256a(int i3, long j3) {
        return ((long) (i3 & (-128000))) == (j3 & (-128000));
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC4586lj m50257b(InterfaceC4538k8 interfaceC4538k8) {
        long jM50252a;
        long jMo47399c;
        InterfaceC4586lj interfaceC4586ljM50260c = m50260c(interfaceC4538k8);
        C4508jf c4508jfM50253a = m50253a(this.f56927l, interfaceC4538k8.mo45814f());
        if (this.f56933r) {
            return new InterfaceC4586lj.a();
        }
        if ((this.f56916a & 4) != 0) {
            if (c4508jfM50253a != null) {
                jM50252a = c4508jfM50253a.mo47400d();
                jMo47399c = c4508jfM50253a.mo47399c();
            } else if (interfaceC4586ljM50260c != null) {
                jM50252a = interfaceC4586ljM50260c.mo47400d();
                jMo47399c = interfaceC4586ljM50260c.mo47399c();
            } else {
                jM50252a = m50252a(this.f56927l);
                jMo47399c = -1;
            }
            interfaceC4586ljM50260c = new C4615mb(jM50252a, interfaceC4538k8.mo45814f(), jMo47399c);
        } else if (c4508jfM50253a != null) {
            interfaceC4586ljM50260c = c4508jfM50253a;
        } else if (interfaceC4586ljM50260c == null) {
            interfaceC4586ljM50260c = null;
        }
        if (interfaceC4586ljM50260c == null || !(interfaceC4586ljM50260c.mo47398b() || (this.f56916a & 1) == 0)) {
            return m50254a(interfaceC4538k8, (this.f56916a & 2) != 0);
        }
        return interfaceC4586ljM50260c;
    }

    /* JADX INFO: renamed from: b */
    private void m50258b() {
        AbstractC4198b1.m46368b(this.f56924i);
        AbstractC5288xp.m53932a(this.f56923h);
    }

    /* JADX INFO: renamed from: b */
    private boolean m50259b(InterfaceC4538k8 interfaceC4538k8, boolean z2) throws C4250ch, EOFException {
        int i3;
        int iMo45812d;
        int iM52501b;
        int i4 = z2 ? 32768 : 131072;
        interfaceC4538k8.mo45807b();
        if (interfaceC4538k8.mo45814f() == 0) {
            C4175af c4175afM54130a = this.f56921f.m54130a(interfaceC4538k8, (this.f56916a & 8) == 0 ? null : f56915v);
            this.f56927l = c4175afM54130a;
            if (c4175afM54130a != null) {
                this.f56920e.m54128a(c4175afM54130a);
            }
            iMo45812d = (int) interfaceC4538k8.mo45812d();
            if (!z2) {
                interfaceC4538k8.mo45802a(iMo45812d);
            }
            i3 = 0;
        } else {
            i3 = 0;
            iMo45812d = 0;
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (m50261d(interfaceC4538k8)) {
                if (i5 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f56918c.m46093f(0);
            int iM46098j = this.f56918c.m46098j();
            if ((i3 == 0 || m50256a(iM46098j, i3)) && (iM52501b = AbstractC5093sf.m52501b(iM46098j)) != -1) {
                i5++;
                if (i5 != 1) {
                    if (i5 == 4) {
                        break;
                    }
                } else {
                    this.f56919d.m52511a(iM46098j);
                    i3 = iM46098j;
                }
                interfaceC4538k8.mo45810c(iM52501b - 4);
            } else {
                int i7 = i6 + 1;
                if (i6 == i4) {
                    if (z2) {
                        return false;
                    }
                    throw C4250ch.m46849a("Searched too many bytes.", null);
                }
                if (z2) {
                    interfaceC4538k8.mo45807b();
                    interfaceC4538k8.mo45810c(iMo45812d + i7);
                } else {
                    interfaceC4538k8.mo45802a(1);
                }
                i6 = i7;
                i3 = 0;
                i5 = 0;
            }
        }
        if (z2) {
            interfaceC4538k8.mo45802a(iMo45812d + i6);
        } else {
            interfaceC4538k8.mo45807b();
        }
        this.f56926k = i3;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    /* JADX INFO: renamed from: c */
    private InterfaceC4586lj m50260c(InterfaceC4538k8 interfaceC4538k8) {
        int i3;
        C4177ah c4177ah = new C4177ah(this.f56919d.f58704c);
        interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, this.f56919d.f58704c);
        AbstractC5093sf.a aVar = this.f56919d;
        if ((aVar.f58702a & 1) != 0) {
            if (aVar.f58706e != 1) {
                i3 = 36;
            } else {
                i3 = 21;
            }
        } else if (aVar.f58706e != 1) {
            i3 = 21;
        } else {
            i3 = 13;
        }
        int iM50250a = m50250a(c4177ah, i3);
        if (iM50250a != 1483304551 && iM50250a != 1231971951) {
            if (iM50250a != 1447187017) {
                interfaceC4538k8.mo45807b();
                return null;
            }
            C4842pq c4842pqM50725a = C4842pq.m50725a(interfaceC4538k8.mo45801a(), interfaceC4538k8.mo45814f(), this.f56919d, c4177ah);
            interfaceC4538k8.mo45802a(this.f56919d.f58704c);
            return c4842pqM50725a;
        }
        C4300ds c4300dsM47395a = C4300ds.m47395a(interfaceC4538k8.mo45801a(), interfaceC4538k8.mo45814f(), this.f56919d, c4177ah);
        if (c4300dsM47395a != null && !this.f56920e.m54126a()) {
            interfaceC4538k8.mo45807b();
            interfaceC4538k8.mo45810c(i3 + 141);
            interfaceC4538k8.mo45811c(this.f56918c.m46087c(), 0, 3);
            this.f56918c.m46093f(0);
            this.f56920e.m54127a(this.f56918c.m46114z());
        }
        interfaceC4538k8.mo45802a(this.f56919d.f58704c);
        return (c4300dsM47395a == null || c4300dsM47395a.mo47398b() || iM50250a != 1231971951) ? c4300dsM47395a : m50254a(interfaceC4538k8, false);
    }

    /* JADX INFO: renamed from: d */
    private boolean m50261d(InterfaceC4538k8 interfaceC4538k8) {
        InterfaceC4586lj interfaceC4586lj = this.f56932q;
        if (interfaceC4586lj != null) {
            long jMo47399c = interfaceC4586lj.mo47399c();
            if (jMo47399c != -1 && interfaceC4538k8.mo45812d() > jMo47399c - 4) {
                return true;
            }
        }
        try {
            return !interfaceC4538k8.mo45809b(this.f56918c.m46087c(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC4501j8[] m50262d() {
        return new InterfaceC4501j8[]{new C4757nf()};
    }

    /* JADX INFO: renamed from: e */
    private int m50263e(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        if (this.f56926k == 0) {
            try {
                m50259b(interfaceC4538k8, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f56932q == null) {
            InterfaceC4586lj interfaceC4586ljM50257b = m50257b(interfaceC4538k8);
            this.f56932q = interfaceC4586ljM50257b;
            this.f56923h.mo46156a(interfaceC4586ljM50257b);
            this.f56925j.mo46621a(new C4318e9.b().m47560f(this.f56919d.f58703b).m47563i(4096).m47553c(this.f56919d.f58706e).m47568n(this.f56919d.f58705d).m47557e(this.f56920e.f60639a).m47559f(this.f56920e.f60640b).m47543a((this.f56916a & 8) != 0 ? null : this.f56927l).m47549a());
            this.f56930o = interfaceC4538k8.mo45814f();
        } else if (this.f56930o != 0) {
            long jMo45814f = interfaceC4538k8.mo45814f();
            long j3 = this.f56930o;
            if (jMo45814f < j3) {
                interfaceC4538k8.mo45802a((int) (j3 - jMo45814f));
            }
        }
        return m50265f(interfaceC4538k8);
    }

    /* JADX INFO: renamed from: f */
    private int m50265f(InterfaceC4538k8 interfaceC4538k8) {
        if (this.f56931p == 0) {
            interfaceC4538k8.mo45807b();
            if (m50261d(interfaceC4538k8)) {
                return -1;
            }
            this.f56918c.m46093f(0);
            int iM46098j = this.f56918c.m46098j();
            if (!m50256a(iM46098j, this.f56926k) || AbstractC5093sf.m52501b(iM46098j) == -1) {
                interfaceC4538k8.mo45802a(1);
                this.f56926k = 0;
                return 0;
            }
            this.f56919d.m52511a(iM46098j);
            if (this.f56928m == C16907C.TIME_UNSET) {
                this.f56928m = this.f56932q.mo47396a(interfaceC4538k8.mo45814f());
                if (this.f56917b != C16907C.TIME_UNSET) {
                    this.f56928m += this.f56917b - this.f56932q.mo47396a(0L);
                }
            }
            AbstractC5093sf.a aVar = this.f56919d;
            this.f56931p = aVar.f58704c;
            InterfaceC4586lj interfaceC4586lj = this.f56932q;
            if (interfaceC4586lj instanceof C4615mb) {
                C4615mb c4615mb = (C4615mb) interfaceC4586lj;
                c4615mb.m49684a(m50251a(this.f56929n + ((long) aVar.f58708g)), interfaceC4538k8.mo45814f() + ((long) this.f56919d.f58704c));
                if (this.f56934s && c4615mb.m49685c(this.f56935t)) {
                    this.f56934s = false;
                    this.f56925j = this.f56924i;
                }
            }
        }
        int iMo46614a = this.f56925j.mo46614a((InterfaceC4351f5) interfaceC4538k8, this.f56931p, true);
        if (iMo46614a == -1) {
            return -1;
        }
        int i3 = this.f56931p - iMo46614a;
        this.f56931p = i3;
        if (i3 > 0) {
            return 0;
        }
        this.f56925j.mo46617a(m50251a(this.f56929n), 1, this.f56919d.f58704c, 0, null);
        this.f56929n += (long) this.f56919d.f58708g;
        this.f56931p = 0;
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        m50258b();
        int iM50263e = m50263e(interfaceC4538k8);
        if (iM50263e == -1 && (this.f56932q instanceof C4615mb)) {
            long jM50251a = m50251a(this.f56929n);
            if (this.f56932q.mo47400d() != jM50251a) {
                ((C4615mb) this.f56932q).m49686d(jM50251a);
                this.f56923h.mo46156a(this.f56932q);
            }
        }
        return iM50263e;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        this.f56926k = 0;
        this.f56928m = C16907C.TIME_UNSET;
        this.f56929n = 0L;
        this.f56931p = 0;
        this.f56935t = j4;
        InterfaceC4586lj interfaceC4586lj = this.f56932q;
        if (!(interfaceC4586lj instanceof C4615mb) || ((C4615mb) interfaceC4586lj).m49685c(j4)) {
            return;
        }
        this.f56934s = true;
        this.f56925j = this.f56922g;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f56923h = interfaceC4575l8;
        InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(0, 1);
        this.f56924i = interfaceC4883qoMo46151a;
        this.f56925j = interfaceC4883qoMo46151a;
        this.f56923h.mo46164c();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        return m50259b(interfaceC4538k8, true);
    }

    /* JADX INFO: renamed from: c */
    public void m50267c() {
        this.f56933r = true;
    }
}
