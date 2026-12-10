package com.applovin.impl;

import android.net.Uri;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.ai */
/* JADX INFO: loaded from: classes3.dex */
final class C4178ai implements InterfaceC5202vd, InterfaceC4575l8, C4754nc.b, C4754nc.f, C4216bj.d {

    /* JADX INFO: renamed from: N */
    private static final Map f53057N = m46136l();

    /* JADX INFO: renamed from: O */
    private static final C4318e9 f53058O = new C4318e9.b().m47554c("icy").m47560f("application/x-icy").m47549a();

    /* JADX INFO: renamed from: B */
    private boolean f53060B;

    /* JADX INFO: renamed from: D */
    private boolean f53062D;

    /* JADX INFO: renamed from: E */
    private boolean f53063E;

    /* JADX INFO: renamed from: F */
    private int f53064F;

    /* JADX INFO: renamed from: H */
    private long f53066H;

    /* JADX INFO: renamed from: J */
    private boolean f53068J;

    /* JADX INFO: renamed from: K */
    private int f53069K;

    /* JADX INFO: renamed from: L */
    private boolean f53070L;

    /* JADX INFO: renamed from: M */
    private boolean f53071M;

    /* JADX INFO: renamed from: a */
    private final Uri f53072a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4425h5 f53073b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4126a7 f53074c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4579lc f53075d;

    /* JADX INFO: renamed from: f */
    private final InterfaceC4211be.a f53076f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC5343z6.a f53077g;

    /* JADX INFO: renamed from: h */
    private final b f53078h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC4742n0 f53079i;

    /* JADX INFO: renamed from: j */
    private final String f53080j;

    /* JADX INFO: renamed from: k */
    private final long f53081k;

    /* JADX INFO: renamed from: m */
    private final InterfaceC5354zh f53083m;

    /* JADX INFO: renamed from: r */
    private InterfaceC5202vd.a f53088r;

    /* JADX INFO: renamed from: s */
    private C5162ua f53089s;

    /* JADX INFO: renamed from: v */
    private boolean f53092v;

    /* JADX INFO: renamed from: w */
    private boolean f53093w;

    /* JADX INFO: renamed from: x */
    private boolean f53094x;

    /* JADX INFO: renamed from: y */
    private e f53095y;

    /* JADX INFO: renamed from: z */
    private InterfaceC4476ij f53096z;

    /* JADX INFO: renamed from: l */
    private final C4754nc f53082l = new C4754nc("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: n */
    private final C4237c4 f53084n = new C4237c4();

    /* JADX INFO: renamed from: o */
    private final Runnable f53085o = new Runnable() { // from class: com.applovin.impl.qs
        @Override // java.lang.Runnable
        public final void run() {
            this.f57612b.m46141r();
        }
    };

    /* JADX INFO: renamed from: p */
    private final Runnable f53086p = new Runnable() { // from class: com.applovin.impl.rs
        @Override // java.lang.Runnable
        public final void run() {
            this.f57890b.m46140q();
        }
    };

    /* JADX INFO: renamed from: q */
    private final Handler f53087q = AbstractC5288xp.m53928a();

    /* JADX INFO: renamed from: u */
    private d[] f53091u = new d[0];

    /* JADX INFO: renamed from: t */
    private C4216bj[] f53090t = new C4216bj[0];

    /* JADX INFO: renamed from: I */
    private long f53067I = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: G */
    private long f53065G = -1;

    /* JADX INFO: renamed from: A */
    private long f53059A = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: C */
    private int f53061C = 1;

    /* JADX INFO: renamed from: com.applovin.impl.ai$a */
    /* JADX INFO: loaded from: classes7.dex */
    final class a implements C4754nc.e, C4943sa.a {

        /* JADX INFO: renamed from: b */
        private final Uri f53098b;

        /* JADX INFO: renamed from: c */
        private final C4367fl f53099c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC5354zh f53100d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC4575l8 f53101e;

        /* JADX INFO: renamed from: f */
        private final C4237c4 f53102f;

        /* JADX INFO: renamed from: h */
        private volatile boolean f53104h;

        /* JADX INFO: renamed from: j */
        private long f53106j;

        /* JADX INFO: renamed from: m */
        private InterfaceC4883qo f53109m;

        /* JADX INFO: renamed from: n */
        private boolean f53110n;

        /* JADX INFO: renamed from: g */
        private final C5132th f53103g = new C5132th();

        /* JADX INFO: renamed from: i */
        private boolean f53105i = true;

        /* JADX INFO: renamed from: l */
        private long f53108l = -1;

        /* JADX INFO: renamed from: a */
        private final long f53097a = C4616mc.m49687a();

        /* JADX INFO: renamed from: k */
        private C4535k5 f53107k = m46176a(0);

        public a(Uri uri, InterfaceC4425h5 interfaceC4425h5, InterfaceC5354zh interfaceC5354zh, InterfaceC4575l8 interfaceC4575l8, C4237c4 c4237c4) {
            this.f53098b = uri;
            this.f53099c = new C4367fl(interfaceC4425h5);
            this.f53100d = interfaceC5354zh;
            this.f53101e = interfaceC4575l8;
            this.f53102f = c4237c4;
        }

        /* JADX INFO: renamed from: a */
        private C4535k5 m46176a(long j3) {
            return new C4535k5.b().m49227a(this.f53098b).m49226a(j3).m49228a(C4178ai.this.f53080j).m49225a(6).m49229a(C4178ai.f53057N).m49231a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m46177a(long j3, long j4) {
            this.f53103g.f59257a = j3;
            this.f53106j = j4;
            this.f53105i = true;
            this.f53110n = false;
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x0027 */
        @Override // com.applovin.impl.C4754nc.e
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo46183a() {
            int iMo50801a = 0;
            while (iMo50801a == 0 && !this.f53104h) {
                long j3 = this.f53103g.f59257a;
                C4535k5 c4535k5M46176a = m46176a(j3);
                this.f53107k = c4535k5M46176a;
                long jMo46749a = this.f53099c.mo46749a(c4535k5M46176a);
                this.f53108l = jMo46749a;
                if (jMo46749a != -1) {
                    this.f53108l = jMo46749a + j3;
                }
                C4178ai.this.f53089s = C5162ua.m52900a(this.f53099c.mo45737e());
                InterfaceC4351f5 c4943sa = this.f53099c;
                if (C4178ai.this.f53089s != null && C4178ai.this.f53089s.f59490g != -1) {
                    c4943sa = new C4943sa(this.f53099c, C4178ai.this.f53089s.f59490g, this);
                    InterfaceC4883qo interfaceC4883qoM46172o = C4178ai.this.m46172o();
                    this.f53109m = interfaceC4883qoM46172o;
                    interfaceC4883qoM46172o.mo46621a(C4178ai.f53058O);
                }
                long jMo50805b = j3;
                this.f53100d.mo50804a(c4943sa, this.f53098b, this.f53099c.mo45737e(), j3, this.f53108l, this.f53101e);
                if (C4178ai.this.f53089s != null) {
                    this.f53100d.mo50806c();
                }
                if (this.f53105i) {
                    this.f53100d.mo50803a(jMo50805b, this.f53106j);
                    this.f53105i = false;
                }
                while (true) {
                    long j4 = jMo50805b;
                    while (true) {
                        if (iMo50801a != 0 || this.f53104h) {
                            break;
                        }
                        try {
                            this.f53102f.m46760a();
                            iMo50801a = this.f53100d.mo50801a(this.f53103g);
                            jMo50805b = this.f53100d.mo50805b();
                            if (jMo50805b > C4178ai.this.f53081k + j4) {
                                this.f53102f.m46762c();
                                C4178ai.this.f53087q.post(C4178ai.this.f53086p);
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                }
                if (iMo50801a == 1) {
                    iMo50801a = 0;
                } else if (this.f53100d.mo50805b() != -1) {
                    this.f53103g.f59257a = this.f53100d.mo50805b();
                }
                AbstractC5288xp.m53942a((InterfaceC4425h5) this.f53099c);
            }
        }

        @Override // com.applovin.impl.C4943sa.a
        /* JADX INFO: renamed from: a */
        public void mo46184a(C4177ah c4177ah) {
            long jMax = !this.f53110n ? this.f53106j : Math.max(C4178ai.this.m46138n(), this.f53106j);
            int iM46076a = c4177ah.m46076a();
            InterfaceC4883qo interfaceC4883qo = (InterfaceC4883qo) AbstractC4198b1.m46363a(this.f53109m);
            interfaceC4883qo.mo46618a(c4177ah, iM46076a);
            interfaceC4883qo.mo46617a(jMax, 1, iM46076a, 0, null);
            this.f53110n = true;
        }

        @Override // com.applovin.impl.C4754nc.e
        /* JADX INFO: renamed from: b */
        public void mo46185b() {
            this.f53104h = true;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ai$b */
    /* JADX INFO: loaded from: classes11.dex */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo46186a(long j3, boolean z2, boolean z3);
    }

    /* JADX INFO: renamed from: com.applovin.impl.ai$c */
    private final class c implements InterfaceC4252cj {

        /* JADX INFO: renamed from: a */
        private final int f53112a;

        public c(int i3) {
            this.f53112a = i3;
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: a */
        public int mo46188a(long j3) {
            return C4178ai.this.m46144a(this.f53112a, j3);
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: a */
        public int mo46189a(C4355f9 c4355f9, C4784o5 c4784o5, int i3) {
            return C4178ai.this.m46145a(this.f53112a, c4355f9, c4784o5, i3);
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: a */
        public void mo46190a() throws IOException {
            C4178ai.this.m46167d(this.f53112a);
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: d */
        public boolean mo46191d() {
            return C4178ai.this.m46161a(this.f53112a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ai$d */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class d {

        /* JADX INFO: renamed from: a */
        public final int f53114a;

        /* JADX INFO: renamed from: b */
        public final boolean f53115b;

        public d(int i3, boolean z2) {
            this.f53114a = i3;
            this.f53115b = z2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f53114a == dVar.f53114a && this.f53115b == dVar.f53115b;
        }

        public int hashCode() {
            return (this.f53114a * 31) + (this.f53115b ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ai$e */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class e {

        /* JADX INFO: renamed from: a */
        public final C4840po f53116a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f53117b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f53118c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f53119d;

        public e(C4840po c4840po, boolean[] zArr) {
            this.f53116a = c4840po;
            this.f53117b = zArr;
            int i3 = c4840po.f57409a;
            this.f53118c = new boolean[i3];
            this.f53119d = new boolean[i3];
        }
    }

    public C4178ai(Uri uri, InterfaceC4425h5 interfaceC4425h5, InterfaceC5354zh interfaceC5354zh, InterfaceC4126a7 interfaceC4126a7, InterfaceC5343z6.a aVar, InterfaceC4579lc interfaceC4579lc, InterfaceC4211be.a aVar2, b bVar, InterfaceC4742n0 interfaceC4742n0, String str, int i3) {
        this.f53072a = uri;
        this.f53073b = interfaceC4425h5;
        this.f53074c = interfaceC4126a7;
        this.f53077g = aVar;
        this.f53075d = interfaceC4579lc;
        this.f53076f = aVar2;
        this.f53078h = bVar;
        this.f53079i = interfaceC4742n0;
        this.f53080j = str;
        this.f53081k = i3;
        this.f53083m = interfaceC5354zh;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4883qo m46115a(d dVar) {
        int length = this.f53090t.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (dVar.equals(this.f53091u[i3])) {
                return this.f53090t[i3];
            }
        }
        C4216bj c4216bjM46598a = C4216bj.m46598a(this.f53079i, this.f53087q.getLooper(), this.f53074c, this.f53077g);
        c4216bjM46598a.m46620a(this);
        int i4 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f53091u, i4);
        dVarArr[length] = dVar;
        this.f53091u = (d[]) AbstractC5288xp.m53951a((Object[]) dVarArr);
        C4216bj[] c4216bjArr = (C4216bj[]) Arrays.copyOf(this.f53090t, i4);
        c4216bjArr[length] = c4216bjM46598a;
        this.f53090t = (C4216bj[]) AbstractC5288xp.m53951a((Object[]) c4216bjArr);
        return c4216bjM46598a;
    }

    /* JADX INFO: renamed from: a */
    private void m46118a(a aVar) {
        if (this.f53065G == -1) {
            this.f53065G = aVar.f53108l;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m46120a(a aVar, int i3) {
        InterfaceC4476ij interfaceC4476ij;
        if (this.f53065G != -1 || ((interfaceC4476ij = this.f53096z) != null && interfaceC4476ij.mo47400d() != C16907C.TIME_UNSET)) {
            this.f53069K = i3;
            return true;
        }
        if (this.f53093w && !m46143v()) {
            this.f53068J = true;
            return false;
        }
        this.f53063E = this.f53093w;
        this.f53066H = 0L;
        this.f53069K = 0;
        for (C4216bj c4216bj : this.f53090t) {
            c4216bj.m46639n();
        }
        aVar.m46177a(0L, 0L);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m46121a(boolean[] zArr, long j3) {
        int length = this.f53090t.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (!this.f53090t[i3].m46627b(j3, false) && (zArr[i3] || !this.f53094x)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m46123b(int i3) {
        m46135k();
        e eVar = this.f53095y;
        boolean[] zArr = eVar.f53119d;
        if (zArr[i3]) {
            return;
        }
        C4318e9 c4318e9M50595a = eVar.f53116a.m50723a(i3).m50595a(0);
        this.f53076f.m46555a(AbstractC4435hf.m48539e(c4318e9M50595a.f54146m), c4318e9M50595a, 0, (Object) null, this.f53066H);
        zArr[i3] = true;
    }

    /* JADX INFO: renamed from: c */
    private void m46126c(int i3) {
        m46135k();
        boolean[] zArr = this.f53095y.f53117b;
        if (this.f53068J && zArr[i3]) {
            if (this.f53090t[i3].m46622a(false)) {
                return;
            }
            this.f53067I = 0L;
            this.f53068J = false;
            this.f53063E = true;
            this.f53066H = 0L;
            this.f53069K = 0;
            for (C4216bj c4216bj : this.f53090t) {
                c4216bj.m46639n();
            }
            ((InterfaceC5202vd.a) AbstractC4198b1.m46363a(this.f53088r)).mo47222a((InterfaceC4835pj) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void m46124b(InterfaceC4476ij interfaceC4476ij) {
        this.f53096z = this.f53089s == null ? interfaceC4476ij : new InterfaceC4476ij.b(C16907C.TIME_UNSET);
        this.f53059A = interfaceC4476ij.mo47400d();
        boolean z2 = this.f53065G == -1 && interfaceC4476ij.mo47400d() == C16907C.TIME_UNSET;
        this.f53060B = z2;
        this.f53061C = z2 ? 7 : 1;
        this.f53078h.mo46186a(this.f53059A, interfaceC4476ij.mo47398b(), this.f53060B);
        if (this.f53093w) {
            return;
        }
        m46141r();
    }

    /* JADX INFO: renamed from: k */
    private void m46135k() {
        AbstractC4198b1.m46369b(this.f53093w);
        AbstractC4198b1.m46363a(this.f53095y);
        AbstractC4198b1.m46363a(this.f53096z);
    }

    /* JADX INFO: renamed from: l */
    private static Map m46136l() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: m */
    private int m46137m() {
        int iM46634g = 0;
        for (C4216bj c4216bj : this.f53090t) {
            iM46634g += c4216bj.m46634g();
        }
        return iM46634g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public long m46138n() {
        long jMax = Long.MIN_VALUE;
        for (C4216bj c4216bj : this.f53090t) {
            jMax = Math.max(jMax, c4216bj.m46628c());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: p */
    private boolean m46139p() {
        return this.f53067I != C16907C.TIME_UNSET;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void m46140q() {
        if (this.f53071M) {
            return;
        }
        ((InterfaceC5202vd.a) AbstractC4198b1.m46363a(this.f53088r)).mo47222a((InterfaceC4835pj) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m46141r() {
        if (this.f53071M || this.f53093w || !this.f53092v || this.f53096z == null) {
            return;
        }
        for (C4216bj c4216bj : this.f53090t) {
            if (c4216bj.m46632f() == null) {
                return;
            }
        }
        this.f53084n.m46762c();
        int length = this.f53090t.length;
        C4803oo[] c4803ooArr = new C4803oo[length];
        boolean[] zArr = new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            C4318e9 c4318e9M47549a = (C4318e9) AbstractC4198b1.m46363a(this.f53090t[i3].m46632f());
            String str = c4318e9M47549a.f54146m;
            boolean zM48541g = AbstractC4435hf.m48541g(str);
            boolean z2 = zM48541g || AbstractC4435hf.m48543i(str);
            zArr[i3] = z2;
            this.f53094x = z2 | this.f53094x;
            C5162ua c5162ua = this.f53089s;
            if (c5162ua != null) {
                if (zM48541g || this.f53091u[i3].f53115b) {
                    C4175af c4175af = c4318e9M47549a.f54144k;
                    c4318e9M47549a = c4318e9M47549a.m47506a().m47543a(c4175af == null ? new C4175af(c5162ua) : c4175af.m46060a(c5162ua)).m47549a();
                }
                if (zM48541g && c4318e9M47549a.f54140g == -1 && c4318e9M47549a.f54141h == -1 && c5162ua.f59485a != -1) {
                    c4318e9M47549a = c4318e9M47549a.m47506a().m47551b(c5162ua.f59485a).m47549a();
                }
            }
            c4803ooArr[i3] = new C4803oo(c4318e9M47549a.m47507a(this.f53074c.mo45815a(c4318e9M47549a)));
        }
        this.f53095y = new e(new C4840po(c4803ooArr), zArr);
        this.f53093w = true;
        ((InterfaceC5202vd.a) AbstractC4198b1.m46363a(this.f53088r)).mo47224a((InterfaceC5202vd) this);
    }

    /* JADX INFO: renamed from: u */
    private void m46142u() {
        a aVar = new a(this.f53072a, this.f53073b, this.f53083m, this, this.f53084n);
        if (this.f53093w) {
            AbstractC4198b1.m46369b(m46139p());
            long j3 = this.f53059A;
            if (j3 != C16907C.TIME_UNSET && this.f53067I > j3) {
                this.f53070L = true;
                this.f53067I = C16907C.TIME_UNSET;
                return;
            }
            aVar.m46177a(((InterfaceC4476ij) AbstractC4198b1.m46363a(this.f53096z)).mo47397b(this.f53067I).f55259a.f55887b, this.f53067I);
            for (C4216bj c4216bj : this.f53090t) {
                c4216bj.m46629c(this.f53067I);
            }
            this.f53067I = C16907C.TIME_UNSET;
        }
        this.f53069K = m46137m();
        this.f53076f.m46565c(new C4616mc(aVar.f53097a, aVar.f53107k, this.f53082l.m50234a(aVar, this, this.f53075d.mo47775a(this.f53061C))), 1, -1, null, 0, null, aVar.f53106j, this.f53059A);
    }

    /* JADX INFO: renamed from: v */
    private boolean m46143v() {
        return this.f53063E || m46139p();
    }

    /* JADX INFO: renamed from: a */
    int m46144a(int i3, long j3) {
        if (m46143v()) {
            return 0;
        }
        m46123b(i3);
        C4216bj c4216bj = this.f53090t[i3];
        int iM46613a = c4216bj.m46613a(j3, this.f53070L);
        c4216bj.m46633f(iM46613a);
        if (iM46613a == 0) {
            m46126c(i3);
        }
        return iM46613a;
    }

    /* JADX INFO: renamed from: a */
    int m46145a(int i3, C4355f9 c4355f9, C4784o5 c4784o5, int i4) {
        if (m46143v()) {
            return -3;
        }
        m46123b(i3);
        int iM46616a = this.f53090t[i3].m46616a(c4355f9, c4784o5, i4, this.f53070L);
        if (iM46616a == -3) {
            m46126c(i3);
        }
        return iM46616a;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46146a(long j3) {
        m46135k();
        boolean[] zArr = this.f53095y.f53117b;
        if (!this.f53096z.mo47398b()) {
            j3 = 0;
        }
        int i3 = 0;
        this.f53063E = false;
        this.f53066H = j3;
        if (m46139p()) {
            this.f53067I = j3;
            return j3;
        }
        if (this.f53061C != 7 && m46121a(zArr, j3)) {
            return j3;
        }
        this.f53068J = false;
        this.f53067I = j3;
        this.f53070L = false;
        if (this.f53082l.m50240d()) {
            C4216bj[] c4216bjArr = this.f53090t;
            int length = c4216bjArr.length;
            while (i3 < length) {
                c4216bjArr[i3].m46624b();
                i3++;
            }
            this.f53082l.m50235a();
        } else {
            this.f53082l.m50238b();
            C4216bj[] c4216bjArr2 = this.f53090t;
            int length2 = c4216bjArr2.length;
            while (i3 < length2) {
                c4216bjArr2[i3].m46639n();
                i3++;
            }
        }
        return j3;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46147a(long j3, C4512jj c4512jj) {
        m46135k();
        if (!this.f53096z.mo47398b()) {
            return 0L;
        }
        InterfaceC4476ij.a aVarMo47397b = this.f53096z.mo47397b(j3);
        return c4512jj.m49080a(j3, aVarMo47397b.f55259a.f55886a, aVarMo47397b.f55260b.f55886a);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46148a(InterfaceC4391g8[] interfaceC4391g8Arr, boolean[] zArr, InterfaceC4252cj[] interfaceC4252cjArr, boolean[] zArr2, long j3) {
        InterfaceC4391g8 interfaceC4391g8;
        m46135k();
        e eVar = this.f53095y;
        C4840po c4840po = eVar.f53116a;
        boolean[] zArr3 = eVar.f53118c;
        int i3 = this.f53064F;
        int i4 = 0;
        for (int i5 = 0; i5 < interfaceC4391g8Arr.length; i5++) {
            InterfaceC4252cj interfaceC4252cj = interfaceC4252cjArr[i5];
            if (interfaceC4252cj != null && (interfaceC4391g8Arr[i5] == null || !zArr[i5])) {
                int i6 = ((c) interfaceC4252cj).f53112a;
                AbstractC4198b1.m46369b(zArr3[i6]);
                this.f53064F--;
                zArr3[i6] = false;
                interfaceC4252cjArr[i5] = null;
            }
        }
        boolean z2 = !this.f53062D ? j3 == 0 : i3 != 0;
        for (int i7 = 0; i7 < interfaceC4391g8Arr.length; i7++) {
            if (interfaceC4252cjArr[i7] == null && (interfaceC4391g8 = interfaceC4391g8Arr[i7]) != null) {
                AbstractC4198b1.m46369b(interfaceC4391g8.mo47763b() == 1);
                AbstractC4198b1.m46369b(interfaceC4391g8.mo47764b(0) == 0);
                int iM50722a = c4840po.m50722a(interfaceC4391g8.mo47760a());
                AbstractC4198b1.m46369b(!zArr3[iM50722a]);
                this.f53064F++;
                zArr3[iM50722a] = true;
                interfaceC4252cjArr[i7] = new c(iM50722a);
                zArr2[i7] = true;
                if (!z2) {
                    C4216bj c4216bj = this.f53090t[iM50722a];
                    z2 = (c4216bj.m46627b(j3, true) || c4216bj.m46631e() == 0) ? false : true;
                }
            }
        }
        if (this.f53064F == 0) {
            this.f53068J = false;
            this.f53063E = false;
            if (this.f53082l.m50240d()) {
                C4216bj[] c4216bjArr = this.f53090t;
                int length = c4216bjArr.length;
                while (i4 < length) {
                    c4216bjArr[i4].m46624b();
                    i4++;
                }
                this.f53082l.m50235a();
            } else {
                C4216bj[] c4216bjArr2 = this.f53090t;
                int length2 = c4216bjArr2.length;
                while (i4 < length2) {
                    c4216bjArr2[i4].m46639n();
                    i4++;
                }
            }
        } else if (z2) {
            j3 = mo46146a(j3);
            while (i4 < interfaceC4252cjArr.length) {
                if (interfaceC4252cjArr[i4] != null) {
                    zArr2[i4] = true;
                }
                i4++;
            }
        }
        this.f53062D = true;
        return j3;
    }

    @Override // com.applovin.impl.C4754nc.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C4754nc.c mo46150a(a aVar, long j3, long j4, IOException iOException, int i3) {
        C4754nc.c cVarM50229a;
        m46118a(aVar);
        C4367fl c4367fl = aVar.f53099c;
        C4616mc c4616mc = new C4616mc(aVar.f53097a, aVar.f53107k, c4367fl.m48046h(), c4367fl.m48047i(), j3, j4, c4367fl.m48045g());
        long jMo47776a = this.f53075d.mo47776a(new InterfaceC4579lc.a(c4616mc, new C5128td(1, -1, null, 0, null, AbstractC5117t2.m52560b(aVar.f53106j), AbstractC5117t2.m52560b(this.f53059A)), iOException, i3));
        if (jMo47776a == C16907C.TIME_UNSET) {
            cVarM50229a = C4754nc.f56894g;
        } else {
            int iM46137m = m46137m();
            cVarM50229a = m46120a(aVar, iM46137m) ? C4754nc.m50229a(iM46137m > this.f53069K, jMo47776a) : C4754nc.f56893f;
        }
        boolean zM50243a = cVarM50229a.m50243a();
        this.f53076f.m46559a(c4616mc, 1, -1, null, 0, null, aVar.f53106j, this.f53059A, iOException, !zM50243a);
        if (!zM50243a) {
            this.f53075d.mo47777a(aVar.f53097a);
        }
        return cVarM50229a;
    }

    @Override // com.applovin.impl.InterfaceC4575l8
    /* JADX INFO: renamed from: a */
    public InterfaceC4883qo mo46151a(int i3, int i4) {
        return m46115a(new d(i3, false));
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public void mo46152a(long j3, boolean z2) {
        m46135k();
        if (m46139p()) {
            return;
        }
        boolean[] zArr = this.f53095y.f53118c;
        int length = this.f53090t.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f53090t[i3].m46625b(j3, z2, zArr[i3]);
        }
    }

    @Override // com.applovin.impl.C4754nc.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo46157a(a aVar, long j3, long j4) {
        InterfaceC4476ij interfaceC4476ij;
        if (this.f53059A == C16907C.TIME_UNSET && (interfaceC4476ij = this.f53096z) != null) {
            boolean zMo47398b = interfaceC4476ij.mo47398b();
            long jM46138n = m46138n();
            long j5 = jM46138n == Long.MIN_VALUE ? 0L : jM46138n + 10000;
            this.f53059A = j5;
            this.f53078h.mo46186a(j5, zMo47398b, this.f53060B);
        }
        C4367fl c4367fl = aVar.f53099c;
        C4616mc c4616mc = new C4616mc(aVar.f53097a, aVar.f53107k, c4367fl.m48046h(), c4367fl.m48047i(), j3, j4, c4367fl.m48045g());
        this.f53075d.mo47777a(aVar.f53097a);
        this.f53076f.m46563b(c4616mc, 1, -1, null, 0, null, aVar.f53106j, this.f53059A);
        m46118a(aVar);
        this.f53070L = true;
        ((InterfaceC5202vd.a) AbstractC4198b1.m46363a(this.f53088r)).mo47222a((InterfaceC4835pj) this);
    }

    @Override // com.applovin.impl.C4754nc.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo46158a(a aVar, long j3, long j4, boolean z2) {
        C4367fl c4367fl = aVar.f53099c;
        C4616mc c4616mc = new C4616mc(aVar.f53097a, aVar.f53107k, c4367fl.m48046h(), c4367fl.m48047i(), j3, j4, c4367fl.m48045g());
        this.f53075d.mo47777a(aVar.f53097a);
        this.f53076f.m46558a(c4616mc, 1, -1, null, 0, null, aVar.f53106j, this.f53059A);
        if (z2) {
            return;
        }
        m46118a(aVar);
        for (C4216bj c4216bj : this.f53090t) {
            c4216bj.m46639n();
        }
        if (this.f53064F > 0) {
            ((InterfaceC5202vd.a) AbstractC4198b1.m46363a(this.f53088r)).mo47222a((InterfaceC4835pj) this);
        }
    }

    @Override // com.applovin.impl.C4216bj.d
    /* JADX INFO: renamed from: a */
    public void mo46155a(C4318e9 c4318e9) {
        this.f53087q.post(this.f53085o);
    }

    @Override // com.applovin.impl.InterfaceC4575l8
    /* JADX INFO: renamed from: a */
    public void mo46156a(final InterfaceC4476ij interfaceC4476ij) {
        this.f53087q.post(new Runnable() { // from class: com.applovin.impl.ss
            @Override // java.lang.Runnable
            public final void run() {
                this.f59127b.m46124b(interfaceC4476ij);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public void mo46159a(InterfaceC5202vd.a aVar, long j3) {
        this.f53088r = aVar;
        this.f53084n.m46764e();
        m46142u();
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public boolean mo46160a() {
        return this.f53082l.m50240d() && this.f53084n.m46763d();
    }

    /* JADX INFO: renamed from: a */
    boolean m46161a(int i3) {
        return !m46143v() && this.f53090t[i3].m46622a(this.f53070L);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: b */
    public C4840po mo46162b() {
        m46135k();
        return this.f53095y.f53116a;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: b */
    public boolean mo46163b(long j3) {
        if (this.f53070L || this.f53082l.m50239c() || this.f53068J) {
            return false;
        }
        if (this.f53093w && this.f53064F == 0) {
            return false;
        }
        boolean zM46764e = this.f53084n.m46764e();
        if (this.f53082l.m50240d()) {
            return zM46764e;
        }
        m46142u();
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4575l8
    /* JADX INFO: renamed from: c */
    public void mo46164c() {
        this.f53092v = true;
        this.f53087q.post(this.f53085o);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: c */
    public void mo46165c(long j3) {
    }

    @Override // com.applovin.impl.C4754nc.f
    /* JADX INFO: renamed from: d */
    public void mo46166d() {
        for (C4216bj c4216bj : this.f53090t) {
            c4216bj.m46638l();
        }
        this.f53083m.mo50802a();
    }

    /* JADX INFO: renamed from: d */
    void m46167d(int i3) throws IOException {
        this.f53090t[i3].m46636j();
        m46173s();
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: e */
    public long mo46168e() {
        long jM46138n;
        m46135k();
        boolean[] zArr = this.f53095y.f53117b;
        if (this.f53070L) {
            return Long.MIN_VALUE;
        }
        if (m46139p()) {
            return this.f53067I;
        }
        if (this.f53094x) {
            int length = this.f53090t.length;
            jM46138n = Long.MAX_VALUE;
            for (int i3 = 0; i3 < length; i3++) {
                if (zArr[i3] && !this.f53090t[i3].m46635i()) {
                    jM46138n = Math.min(jM46138n, this.f53090t[i3].m46628c());
                }
            }
        } else {
            jM46138n = Long.MAX_VALUE;
        }
        if (jM46138n == Long.MAX_VALUE) {
            jM46138n = m46138n();
        }
        return jM46138n == Long.MIN_VALUE ? this.f53066H : jM46138n;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: f */
    public void mo46169f() throws IOException {
        m46173s();
        if (this.f53070L && !this.f53093w) {
            throw C4250ch.m46849a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: g */
    public long mo46170g() {
        if (this.f53064F == 0) {
            return Long.MIN_VALUE;
        }
        return mo46168e();
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: h */
    public long mo46171h() {
        if (!this.f53063E) {
            return C16907C.TIME_UNSET;
        }
        if (!this.f53070L && m46137m() <= this.f53069K) {
            return C16907C.TIME_UNSET;
        }
        this.f53063E = false;
        return this.f53066H;
    }

    /* JADX INFO: renamed from: o */
    InterfaceC4883qo m46172o() {
        return m46115a(new d(0, true));
    }

    /* JADX INFO: renamed from: s */
    void m46173s() throws IOException {
        this.f53082l.m50236a(this.f53075d.mo47775a(this.f53061C));
    }

    /* JADX INFO: renamed from: t */
    public void m46174t() {
        if (this.f53093w) {
            for (C4216bj c4216bj : this.f53090t) {
                c4216bj.m46637k();
            }
        }
        this.f53082l.m50237a(this);
        this.f53087q.removeCallbacksAndMessages(null);
        this.f53088r = null;
        this.f53071M = true;
    }
}
