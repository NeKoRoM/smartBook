package com.applovin.impl;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Supplier;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.d8 */
/* JADX INFO: loaded from: classes12.dex */
final class C4280d8 implements Handler.Callback, InterfaceC5202vd.a, AbstractC5213vo.a, C4323ee.d, C4389g6.a, C4913rh.a {

    /* JADX INFO: renamed from: A */
    private boolean f53850A;

    /* JADX INFO: renamed from: B */
    private boolean f53851B;

    /* JADX INFO: renamed from: C */
    private boolean f53852C;

    /* JADX INFO: renamed from: D */
    private boolean f53853D;

    /* JADX INFO: renamed from: E */
    private boolean f53854E;

    /* JADX INFO: renamed from: F */
    private int f53855F;

    /* JADX INFO: renamed from: G */
    private boolean f53856G;

    /* JADX INFO: renamed from: H */
    private boolean f53857H;

    /* JADX INFO: renamed from: I */
    private boolean f53858I;

    /* JADX INFO: renamed from: J */
    private boolean f53859J;

    /* JADX INFO: renamed from: K */
    private int f53860K;

    /* JADX INFO: renamed from: L */
    private h f53861L;

    /* JADX INFO: renamed from: M */
    private long f53862M;

    /* JADX INFO: renamed from: N */
    private int f53863N;

    /* JADX INFO: renamed from: O */
    private boolean f53864O;

    /* JADX INFO: renamed from: P */
    private C5344z7 f53865P;

    /* JADX INFO: renamed from: Q */
    private long f53866Q;

    /* JADX INFO: renamed from: a */
    private final InterfaceC4877qi[] f53867a;

    /* JADX INFO: renamed from: b */
    private final Set f53868b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4914ri[] f53869c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5213vo f53870d;

    /* JADX INFO: renamed from: f */
    private final C5250wo f53871f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC4542kc f53872g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC5301y1 f53873h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC4467ia f53874i;

    /* JADX INFO: renamed from: j */
    private final HandlerThread f53875j;

    /* JADX INFO: renamed from: k */
    private final Looper f53876k;

    /* JADX INFO: renamed from: l */
    private final AbstractC4370fo.d f53877l;

    /* JADX INFO: renamed from: m */
    private final AbstractC4370fo.b f53878m;

    /* JADX INFO: renamed from: n */
    private final long f53879n;

    /* JADX INFO: renamed from: o */
    private final boolean f53880o;

    /* JADX INFO: renamed from: p */
    private final C4389g6 f53881p;

    /* JADX INFO: renamed from: q */
    private final ArrayList f53882q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC4570l3 f53883r;

    /* JADX INFO: renamed from: s */
    private final f f53884s;

    /* JADX INFO: renamed from: t */
    private final C5350zd f53885t;

    /* JADX INFO: renamed from: u */
    private final C4323ee f53886u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC4505jc f53887v;

    /* JADX INFO: renamed from: w */
    private final long f53888w;

    /* JADX INFO: renamed from: x */
    private C4512jj f53889x;

    /* JADX INFO: renamed from: y */
    private C4796oh f53890y;

    /* JADX INFO: renamed from: z */
    private e f53891z;

    /* JADX INFO: renamed from: com.applovin.impl.d8$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements InterfaceC4877qi.a {
        a() {
        }

        @Override // com.applovin.impl.InterfaceC4877qi.a
        /* JADX INFO: renamed from: a */
        public void mo47233a() {
            C4280d8.this.f53874i.mo48764c(2);
        }

        @Override // com.applovin.impl.InterfaceC4877qi.a
        /* JADX INFO: renamed from: a */
        public void mo47234a(long j3) {
            if (j3 >= 2000) {
                C4280d8.this.f53858I = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d8$b */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final List f53893a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC5245wj f53894b;

        /* JADX INFO: renamed from: c */
        private final int f53895c;

        /* JADX INFO: renamed from: d */
        private final long f53896d;

        private b(List list, InterfaceC5245wj interfaceC5245wj, int i3, long j3) {
            this.f53893a = list;
            this.f53894b = interfaceC5245wj;
            this.f53895c = i3;
            this.f53896d = j3;
        }

        /* synthetic */ b(List list, InterfaceC5245wj interfaceC5245wj, int i3, long j3, a aVar) {
            this(list, interfaceC5245wj, i3, j3);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d8$c */
    /* JADX INFO: loaded from: classes13.dex */
    private static class c {
    }

    /* JADX INFO: renamed from: com.applovin.impl.d8$d */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a */
        public final C4913rh f53897a;

        /* JADX INFO: renamed from: b */
        public int f53898b;

        /* JADX INFO: renamed from: c */
        public long f53899c;

        /* JADX INFO: renamed from: d */
        public Object f53900d;

        public d(C4913rh c4913rh) {
            this.f53897a = c4913rh;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f53900d;
            if ((obj == null) != (dVar.f53900d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i3 = this.f53898b - dVar.f53898b;
            return i3 != 0 ? i3 : AbstractC5288xp.m53914a(this.f53899c, dVar.f53899c);
        }

        /* JADX INFO: renamed from: a */
        public void m47240a(int i3, long j3, Object obj) {
            this.f53898b = i3;
            this.f53899c = j3;
            this.f53900d = obj;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d8$e */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class e {

        /* JADX INFO: renamed from: a */
        private boolean f53901a;

        /* JADX INFO: renamed from: b */
        public C4796oh f53902b;

        /* JADX INFO: renamed from: c */
        public int f53903c;

        /* JADX INFO: renamed from: d */
        public boolean f53904d;

        /* JADX INFO: renamed from: e */
        public int f53905e;

        /* JADX INFO: renamed from: f */
        public boolean f53906f;

        /* JADX INFO: renamed from: g */
        public int f53907g;

        public e(C4796oh c4796oh) {
            this.f53902b = c4796oh;
        }

        /* JADX INFO: renamed from: a */
        public void m47242a(int i3) {
            this.f53901a |= i3 > 0;
            this.f53903c += i3;
        }

        /* JADX INFO: renamed from: a */
        public void m47243a(C4796oh c4796oh) {
            this.f53901a |= this.f53902b != c4796oh;
            this.f53902b = c4796oh;
        }

        /* JADX INFO: renamed from: b */
        public void m47244b(int i3) {
            this.f53901a = true;
            this.f53906f = true;
            this.f53907g = i3;
        }

        /* JADX INFO: renamed from: c */
        public void m47245c(int i3) {
            if (this.f53904d && this.f53905e != 5) {
                AbstractC4198b1.m46366a(i3 == 5);
                return;
            }
            this.f53901a = true;
            this.f53904d = true;
            this.f53905e = i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d8$f */
    /* JADX INFO: loaded from: classes13.dex */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo47246a(e eVar);
    }

    /* JADX INFO: renamed from: com.applovin.impl.d8$g */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class g {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4174ae.a f53908a;

        /* JADX INFO: renamed from: b */
        public final long f53909b;

        /* JADX INFO: renamed from: c */
        public final long f53910c;

        /* JADX INFO: renamed from: d */
        public final boolean f53911d;

        /* JADX INFO: renamed from: e */
        public final boolean f53912e;

        /* JADX INFO: renamed from: f */
        public final boolean f53913f;

        public g(InterfaceC4174ae.a aVar, long j3, long j4, boolean z2, boolean z3, boolean z4) {
            this.f53908a = aVar;
            this.f53909b = j3;
            this.f53910c = j4;
            this.f53911d = z2;
            this.f53912e = z3;
            this.f53913f = z4;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d8$h */
    private static final class h {

        /* JADX INFO: renamed from: a */
        public final AbstractC4370fo f53914a;

        /* JADX INFO: renamed from: b */
        public final int f53915b;

        /* JADX INFO: renamed from: c */
        public final long f53916c;

        public h(AbstractC4370fo abstractC4370fo, int i3, long j3) {
            this.f53914a = abstractC4370fo;
            this.f53915b = i3;
            this.f53916c = j3;
        }
    }

    public C4280d8(InterfaceC4877qi[] interfaceC4877qiArr, AbstractC5213vo abstractC5213vo, C5250wo c5250wo, InterfaceC4542kc interfaceC4542kc, InterfaceC5301y1 interfaceC5301y1, int i3, boolean z2, C4896r0 c4896r0, C4512jj c4512jj, InterfaceC4505jc interfaceC4505jc, long j3, boolean z3, Looper looper, InterfaceC4570l3 interfaceC4570l3, f fVar) {
        this.f53884s = fVar;
        this.f53867a = interfaceC4877qiArr;
        this.f53870d = abstractC5213vo;
        this.f53871f = c5250wo;
        this.f53872g = interfaceC4542kc;
        this.f53873h = interfaceC5301y1;
        this.f53855F = i3;
        this.f53856G = z2;
        this.f53889x = c4512jj;
        this.f53887v = interfaceC4505jc;
        this.f53888w = j3;
        this.f53866Q = j3;
        this.f53851B = z3;
        this.f53883r = interfaceC4570l3;
        this.f53879n = interfaceC4542kc.mo47489d();
        this.f53880o = interfaceC4542kc.mo47484a();
        C4796oh c4796ohM50563a = C4796oh.m50563a(c5250wo);
        this.f53890y = c4796ohM50563a;
        this.f53891z = new e(c4796ohM50563a);
        this.f53869c = new InterfaceC4914ri[interfaceC4877qiArr.length];
        for (int i4 = 0; i4 < interfaceC4877qiArr.length; i4++) {
            interfaceC4877qiArr[i4].mo47434b(i4);
            this.f53869c[i4] = interfaceC4877qiArr[i4].mo47444n();
        }
        this.f53881p = new C4389g6(this, interfaceC4570l3);
        this.f53882q = new ArrayList();
        this.f53868b = AbstractC4915rj.m51284b();
        this.f53877l = new AbstractC4370fo.d();
        this.f53878m = new AbstractC4370fo.b();
        abstractC5213vo.m53224a(this, interfaceC5301y1);
        this.f53864O = true;
        Handler handler = new Handler(looper);
        this.f53885t = new C5350zd(c4896r0, handler);
        this.f53886u = new C4323ee(this, c4896r0, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f53875j = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f53876k = looper2;
        this.f53874i = interfaceC4570l3.mo49374a(looper2, this);
    }

    /* JADX INFO: renamed from: A */
    private void m47116A() throws C5344z7 {
        float f3 = this.f53881p.mo46657a().f57376a;
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        boolean z2 = true;
        for (C5239wd c5239wdM54454e = this.f53885t.m54454e(); c5239wdM54454e != null && c5239wdM54454e.f60063d; c5239wdM54454e = c5239wdM54454e.m53477d()) {
            C5250wo c5250woM53472b = c5239wdM54454e.m53472b(f3, this.f53890y.f57229a);
            if (!c5250woM53472b.m53597a(c5239wdM54454e.m53483i())) {
                if (z2) {
                    C5239wd c5239wdM54454e2 = this.f53885t.m54454e();
                    boolean zM54450a = this.f53885t.m54450a(c5239wdM54454e2);
                    boolean[] zArr = new boolean[this.f53867a.length];
                    long jM53468a = c5239wdM54454e2.m53468a(c5250woM53472b, this.f53890y.f57247s, zM54450a, zArr);
                    C4796oh c4796oh = this.f53890y;
                    boolean z3 = (c4796oh.f57233e == 4 || jM53468a == c4796oh.f57247s) ? false : true;
                    C4796oh c4796oh2 = this.f53890y;
                    this.f53890y = m47134a(c4796oh2.f57230b, jM53468a, c4796oh2.f57231c, c4796oh2.f57232d, z3, 5);
                    if (z3) {
                        m47181c(jM53468a);
                    }
                    boolean[] zArr2 = new boolean[this.f53867a.length];
                    int i3 = 0;
                    while (true) {
                        InterfaceC4877qi[] interfaceC4877qiArr = this.f53867a;
                        if (i3 >= interfaceC4877qiArr.length) {
                            break;
                        }
                        InterfaceC4877qi interfaceC4877qi = interfaceC4877qiArr[i3];
                        boolean zM47187c = m47187c(interfaceC4877qi);
                        zArr2[i3] = zM47187c;
                        InterfaceC4252cj interfaceC4252cj = c5239wdM54454e2.f60062c[i3];
                        if (zM47187c) {
                            if (interfaceC4252cj != interfaceC4877qi.mo47445o()) {
                                m47152a(interfaceC4877qi);
                            } else if (zArr[i3]) {
                                interfaceC4877qi.mo47428a(this.f53862M);
                            }
                        }
                        i3++;
                    }
                    m47161a(zArr2);
                } else {
                    this.f53885t.m54450a(c5239wdM54454e);
                    if (c5239wdM54454e.f60063d) {
                        c5239wdM54454e.m53467a(c5250woM53472b, Math.max(c5239wdM54454e.f60065f.f60648b, c5239wdM54454e.m53476d(this.f53862M)), false);
                    }
                }
                m47156a(true);
                if (this.f53890y.f57233e != 4) {
                    m47204m();
                    m47125K();
                    this.f53874i.mo48764c(2);
                    return;
                }
                return;
            }
            if (c5239wdM54454e == c5239wdM54455f) {
                z2 = false;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private void m47117B() {
        C5239wd c5239wdM54454e = this.f53885t.m54454e();
        this.f53852C = c5239wdM54454e != null && c5239wdM54454e.f60065f.f60654h && this.f53851B;
    }

    /* JADX INFO: renamed from: C */
    private boolean m47118C() {
        C5239wd c5239wdM54454e;
        C5239wd c5239wdM53477d;
        return m47120E() && !this.f53852C && (c5239wdM54454e = this.f53885t.m54454e()) != null && (c5239wdM53477d = c5239wdM54454e.m53477d()) != null && this.f53862M >= c5239wdM53477d.m53481g() && c5239wdM53477d.f60066g;
    }

    /* JADX INFO: renamed from: D */
    private boolean m47119D() {
        if (!m47201j()) {
            return false;
        }
        C5239wd c5239wdM54453d = this.f53885t.m54453d();
        return this.f53872g.mo47486a(c5239wdM54453d == this.f53885t.m54454e() ? c5239wdM54453d.m53476d(this.f53862M) : c5239wdM54453d.m53476d(this.f53862M) - c5239wdM54453d.f60065f.f60648b, m47169b(c5239wdM54453d.m53478e()), this.f53881p.mo46657a().f57376a);
    }

    /* JADX INFO: renamed from: E */
    private boolean m47120E() {
        C4796oh c4796oh = this.f53890y;
        return c4796oh.f57240l && c4796oh.f57241m == 0;
    }

    /* JADX INFO: renamed from: F */
    private void m47121F() {
        this.f53853D = false;
        this.f53881p.m48205b();
        for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
            if (m47187c(interfaceC4877qi)) {
                interfaceC4877qi.start();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private void m47122H() {
        this.f53881p.m48207c();
        for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
            if (m47187c(interfaceC4877qi)) {
                m47175b(interfaceC4877qi);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private void m47123I() {
        C5239wd c5239wdM54453d = this.f53885t.m54453d();
        boolean z2 = this.f53854E || (c5239wdM54453d != null && c5239wdM54453d.f60060a.mo46160a());
        C4796oh c4796oh = this.f53890y;
        if (z2 != c4796oh.f57235g) {
            this.f53890y = c4796oh.m50570a(z2);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m47124J() throws C5344z7 {
        if (this.f53890y.f57229a.m48074c() || !this.f53886u.m47613d()) {
            return;
        }
        m47206o();
        m47208q();
        m47209r();
        m47207p();
    }

    /* JADX INFO: renamed from: K */
    private void m47125K() {
        C5239wd c5239wdM54454e = this.f53885t.m54454e();
        if (c5239wdM54454e == null) {
            return;
        }
        long jMo46171h = c5239wdM54454e.f60063d ? c5239wdM54454e.f60060a.mo46171h() : -9223372036854775807L;
        if (jMo46171h != C16907C.TIME_UNSET) {
            m47181c(jMo46171h);
            if (jMo46171h != this.f53890y.f57247s) {
                C4796oh c4796oh = this.f53890y;
                this.f53890y = m47134a(c4796oh.f57230b, jMo46171h, c4796oh.f57231c, jMo46171h, true, 5);
            }
        } else {
            long jM48204b = this.f53881p.m48204b(c5239wdM54454e != this.f53885t.m54455f());
            this.f53862M = jM48204b;
            long jM53476d = c5239wdM54454e.m53476d(jM48204b);
            m47173b(this.f53890y.f57247s, jM53476d);
            this.f53890y.f57247s = jM53476d;
        }
        this.f53890y.f57245q = this.f53885t.m54453d().m53474c();
        this.f53890y.f57246r = m47198h();
        C4796oh c4796oh2 = this.f53890y;
        if (c4796oh2.f57240l && c4796oh2.f57233e == 3 && m47165a(c4796oh2.f57229a, c4796oh2.f57230b) && this.f53890y.f57242n.f57376a == 1.0f) {
            float fMo47107a = this.f53887v.mo47107a(m47192e(), m47198h());
            if (this.f53881p.mo46657a().f57376a != fMo47107a) {
                this.f53881p.mo46659a(this.f53890y.f57242n.m50698a(fMo47107a));
                m47149a(this.f53890y.f57242n, this.f53881p.mo46657a().f57376a, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private long m47126a(InterfaceC4174ae.a aVar, long j3, boolean z2) {
        return m47127a(aVar, j3, this.f53885t.m54454e() != this.f53885t.m54455f(), z2);
    }

    /* JADX INFO: renamed from: a */
    private long m47127a(InterfaceC4174ae.a aVar, long j3, boolean z2, boolean z3) throws C5344z7 {
        m47122H();
        this.f53853D = false;
        if (z3 || this.f53890y.f57233e == 3) {
            m47180c(2);
        }
        C5239wd c5239wdM54454e = this.f53885t.m54454e();
        C5239wd c5239wdM53477d = c5239wdM54454e;
        while (c5239wdM53477d != null && !aVar.equals(c5239wdM53477d.f60065f.f60647a)) {
            c5239wdM53477d = c5239wdM53477d.m53477d();
        }
        if (z2 || c5239wdM54454e != c5239wdM53477d || (c5239wdM53477d != null && c5239wdM53477d.m53479e(j3) < 0)) {
            for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
                m47152a(interfaceC4877qi);
            }
            if (c5239wdM53477d != null) {
                while (this.f53885t.m54454e() != c5239wdM53477d) {
                    this.f53885t.m54441a();
                }
                this.f53885t.m54450a(c5239wdM53477d);
                c5239wdM53477d.m53475c(0L);
                m47188d();
            }
        }
        if (c5239wdM53477d != null) {
            this.f53885t.m54450a(c5239wdM53477d);
            if (!c5239wdM53477d.f60063d) {
                c5239wdM53477d.f60065f = c5239wdM53477d.f60065f.m54151b(j3);
            } else if (c5239wdM53477d.f60064e) {
                j3 = c5239wdM53477d.f60060a.mo46146a(j3);
                c5239wdM53477d.f60060a.mo46152a(j3 - this.f53879n, this.f53880o);
            }
            m47181c(j3);
            m47204m();
        } else {
            this.f53885t.m54452c();
            m47181c(j3);
        }
        m47156a(false);
        this.f53874i.mo48764c(2);
        return j3;
    }

    /* JADX INFO: renamed from: a */
    private long m47128a(AbstractC4370fo abstractC4370fo, Object obj, long j3) {
        abstractC4370fo.m48071a(abstractC4370fo.mo46329a(obj, this.f53878m).f54486c, this.f53877l);
        AbstractC4370fo.d dVar = this.f53877l;
        if (dVar.f54504g != C16907C.TIME_UNSET && dVar.m48105e()) {
            AbstractC4370fo.d dVar2 = this.f53877l;
            if (dVar2.f54507j) {
                return AbstractC5117t2.m52559a(dVar2.m48100a() - this.f53877l.f54504g) - (j3 + this.f53878m.m48093e());
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private Pair m47129a(AbstractC4370fo abstractC4370fo) {
        long jM48087b = 0;
        if (abstractC4370fo.m48074c()) {
            return Pair.create(C4796oh.m50562a(), 0L);
        }
        Pair pairM48068a = abstractC4370fo.m48068a(this.f53877l, this.f53878m, abstractC4370fo.mo46327a(this.f53856G), C16907C.TIME_UNSET);
        InterfaceC4174ae.a aVarM54440a = this.f53885t.m54440a(abstractC4370fo, pairM48068a.first, 0L);
        long jLongValue = ((Long) pairM48068a.second).longValue();
        if (aVarM54440a.m53832a()) {
            abstractC4370fo.mo46329a(aVarM54440a.f60422a, this.f53878m);
            if (aVarM54440a.f60424c == this.f53878m.m48091d(aVarM54440a.f60423b)) {
                jM48087b = this.f53878m.m48087b();
            }
        } else {
            jM48087b = jLongValue;
        }
        return Pair.create(aVarM54440a, Long.valueOf(jM48087b));
    }

    /* JADX INFO: renamed from: a */
    private static Pair m47130a(AbstractC4370fo abstractC4370fo, h hVar, boolean z2, int i3, boolean z3, AbstractC4370fo.d dVar, AbstractC4370fo.b bVar) {
        Object objM47135a;
        AbstractC4370fo abstractC4370fo2 = hVar.f53914a;
        if (abstractC4370fo.m48074c()) {
            return null;
        }
        AbstractC4370fo abstractC4370fo3 = abstractC4370fo2.m48074c() ? abstractC4370fo : abstractC4370fo2;
        try {
            Pair pairM48068a = abstractC4370fo3.m48068a(dVar, bVar, hVar.f53915b, hVar.f53916c);
            if (abstractC4370fo.equals(abstractC4370fo3)) {
                return pairM48068a;
            }
            if (abstractC4370fo.mo46326a(pairM48068a.first) != -1) {
                return (abstractC4370fo3.mo46329a(pairM48068a.first, bVar).f54489g && abstractC4370fo3.m48071a(bVar.f54486c, dVar).f54513p == abstractC4370fo3.mo46326a(pairM48068a.first)) ? abstractC4370fo.m48068a(dVar, bVar, abstractC4370fo.mo46329a(pairM48068a.first, bVar).f54486c, hVar.f53916c) : pairM48068a;
            }
            if (z2 && (objM47135a = m47135a(dVar, bVar, i3, z3, pairM48068a.first, abstractC4370fo3, abstractC4370fo)) != null) {
                return abstractC4370fo.m48068a(dVar, bVar, abstractC4370fo.mo46329a(objM47135a, bVar).f54486c, C16907C.TIME_UNSET);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static g m47131a(AbstractC4370fo abstractC4370fo, C4796oh c4796oh, h hVar, C5350zd c5350zd, int i3, boolean z2, AbstractC4370fo.d dVar, AbstractC4370fo.b bVar) {
        InterfaceC4174ae.a aVar;
        int i4;
        int iMo46327a;
        int iMo46327a2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iMo46327a3;
        boolean z6;
        long j3;
        int i5;
        boolean z7;
        if (abstractC4370fo.m48074c()) {
            return new g(C4796oh.m50562a(), 0L, C16907C.TIME_UNSET, false, true, false);
        }
        InterfaceC4174ae.a aVar2 = c4796oh.f57230b;
        Object obj = aVar2.f60422a;
        boolean zM47166a = m47166a(c4796oh, bVar);
        long jLongValue = (c4796oh.f57230b.m53832a() || zM47166a) ? c4796oh.f57231c : c4796oh.f57247s;
        boolean z8 = false;
        if (hVar != null) {
            aVar = aVar2;
            i4 = -1;
            Pair pairM47130a = m47130a(abstractC4370fo, hVar, true, i3, z2, dVar, bVar);
            if (pairM47130a == null) {
                iMo46327a2 = abstractC4370fo.mo46327a(z2);
                aVar = aVar;
                z3 = false;
                z4 = true;
                z5 = false;
            } else {
                if (hVar.f53916c == C16907C.TIME_UNSET) {
                    iMo46327a2 = abstractC4370fo.mo46329a(pairM47130a.first, bVar).f54486c;
                    jLongValue = jLongValue;
                    z7 = false;
                } else {
                    obj = pairM47130a.first;
                    jLongValue = ((Long) pairM47130a.second).longValue();
                    z7 = true;
                    iMo46327a2 = -1;
                }
                z5 = z7;
                z3 = c4796oh.f57233e == 4;
                z4 = false;
            }
        } else {
            aVar = aVar2;
            i4 = -1;
            if (c4796oh.f57229a.m48074c()) {
                iMo46327a3 = abstractC4370fo.mo46327a(z2);
            } else {
                if (abstractC4370fo.mo46326a(obj) == -1) {
                    Object objM47135a = m47135a(dVar, bVar, i3, z2, obj, c4796oh.f57229a, abstractC4370fo);
                    if (objM47135a == null) {
                        iMo46327a = abstractC4370fo.mo46327a(z2);
                        aVar = aVar;
                        z6 = true;
                    } else {
                        iMo46327a = abstractC4370fo.mo46329a(objM47135a, bVar).f54486c;
                    }
                    iMo46327a2 = iMo46327a;
                    z4 = z6;
                    z3 = false;
                    z5 = false;
                } else if (jLongValue == C16907C.TIME_UNSET) {
                    iMo46327a3 = abstractC4370fo.mo46329a(obj, bVar).f54486c;
                } else if (zM47166a) {
                    aVar = aVar;
                    c4796oh.f57229a.mo46329a(aVar.f60422a, bVar);
                    if (c4796oh.f57229a.m48071a(bVar.f54486c, dVar).f54513p == c4796oh.f57229a.mo46326a(aVar.f60422a)) {
                        Pair pairM48068a = abstractC4370fo.m48068a(dVar, bVar, abstractC4370fo.mo46329a(obj, bVar).f54486c, jLongValue + bVar.m48093e());
                        obj = pairM48068a.first;
                        jLongValue = ((Long) pairM48068a.second).longValue();
                    } else {
                        jLongValue = jLongValue;
                    }
                    iMo46327a2 = -1;
                    z3 = false;
                    z4 = false;
                    z5 = true;
                } else {
                    iMo46327a = -1;
                }
                z6 = false;
                iMo46327a2 = iMo46327a;
                z4 = z6;
                z3 = false;
                z5 = false;
            }
            iMo46327a2 = iMo46327a3;
            aVar = aVar;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if (iMo46327a2 != i4) {
            Pair pairM48068a2 = abstractC4370fo.m48068a(dVar, bVar, iMo46327a2, C16907C.TIME_UNSET);
            obj = pairM48068a2.first;
            jLongValue = ((Long) pairM48068a2.second).longValue();
            j3 = -9223372036854775807L;
        } else {
            j3 = jLongValue;
        }
        InterfaceC4174ae.a aVarM54440a = c5350zd.m54440a(abstractC4370fo, obj, jLongValue);
        boolean z9 = aVarM54440a.f60426e == i4 || ((i5 = aVar.f60426e) != i4 && aVarM54440a.f60423b >= i5);
        boolean zEquals = aVar.f60422a.equals(obj);
        boolean z10 = zEquals && !aVar.m53832a() && !aVarM54440a.m53832a() && z9;
        abstractC4370fo.mo46329a(obj, bVar);
        if (zEquals && !zM47166a && jLongValue == j3 && ((aVarM54440a.m53832a() && bVar.m48096f(aVarM54440a.f60423b)) || (aVar.m53832a() && bVar.m48096f(aVar.f60423b)))) {
            z8 = true;
        }
        if (z10 || z8) {
            aVarM54440a = aVar;
        }
        if (aVarM54440a.m53832a()) {
            if (aVarM54440a.equals(aVar)) {
                jLongValue = c4796oh.f57247s;
            } else {
                abstractC4370fo.mo46329a(aVarM54440a.f60422a, bVar);
                jLongValue = aVarM54440a.f60424c == bVar.m48091d(aVarM54440a.f60423b) ? bVar.m48087b() : 0L;
            }
        }
        return new g(aVarM54440a, jLongValue, j3, z3, z4, z5);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4283db m47132a(InterfaceC4391g8[] interfaceC4391g8Arr) {
        AbstractC4283db.a aVar = new AbstractC4283db.a();
        boolean z2 = false;
        for (InterfaceC4391g8 interfaceC4391g8 : interfaceC4391g8Arr) {
            if (interfaceC4391g8 != null) {
                C4175af c4175af = interfaceC4391g8.mo47759a(0).f54144k;
                if (c4175af == null) {
                    aVar.m47277b(new C4175af(new C4175af.b[0]));
                } else {
                    aVar.m47277b(c4175af);
                    z2 = true;
                }
            }
        }
        return z2 ? aVar.m47276a() : AbstractC4283db.m47271h();
    }

    /* JADX INFO: renamed from: a */
    private C4796oh m47134a(InterfaceC4174ae.a aVar, long j3, long j4, long j5, boolean z2, int i3) {
        List listM47271h;
        C4840po c4840po;
        C5250wo c5250wo;
        this.f53864O = (!this.f53864O && j3 == this.f53890y.f57247s && aVar.equals(this.f53890y.f57230b)) ? false : true;
        m47117B();
        C4796oh c4796oh = this.f53890y;
        C4840po c4840po2 = c4796oh.f57236h;
        C5250wo c5250wo2 = c4796oh.f57237i;
        List list = c4796oh.f57238j;
        if (this.f53886u.m47613d()) {
            C5239wd c5239wdM54454e = this.f53885t.m54454e();
            C4840po c4840poM53482h = c5239wdM54454e == null ? C4840po.f57407d : c5239wdM54454e.m53482h();
            C5250wo c5250woM53483i = c5239wdM54454e == null ? this.f53871f : c5239wdM54454e.m53483i();
            AbstractC4283db abstractC4283dbM47132a = m47132a(c5250woM53483i.f60144c);
            if (c5239wdM54454e != null) {
                C5313yd c5313yd = c5239wdM54454e.f60065f;
                if (c5313yd.f60649c != j4) {
                    c5239wdM54454e.f60065f = c5313yd.m54150a(j4);
                }
            }
            c4840po = c4840poM53482h;
            c5250wo = c5250woM53483i;
            listM47271h = abstractC4283dbM47132a;
        } else if (aVar.equals(this.f53890y.f57230b)) {
            listM47271h = list;
            c4840po = c4840po2;
            c5250wo = c5250wo2;
        } else {
            c4840po = C4840po.f57407d;
            c5250wo = this.f53871f;
            listM47271h = AbstractC4283db.m47271h();
        }
        if (z2) {
            this.f53891z.m47245c(i3);
        }
        return this.f53890y.m50566a(aVar, j3, j4, j5, m47198h(), c4840po, c5250wo, listM47271h);
    }

    /* JADX INFO: renamed from: a */
    static Object m47135a(AbstractC4370fo.d dVar, AbstractC4370fo.b bVar, int i3, boolean z2, Object obj, AbstractC4370fo abstractC4370fo, AbstractC4370fo abstractC4370fo2) {
        int iMo46326a = abstractC4370fo.mo46326a(obj);
        int iMo48066a = abstractC4370fo.mo48066a();
        int iM48067a = iMo46326a;
        int iMo46326a2 = -1;
        for (int i4 = 0; i4 < iMo48066a && iMo46326a2 == -1; i4++) {
            iM48067a = abstractC4370fo.m48067a(iM48067a, bVar, dVar, i3, z2);
            if (iM48067a == -1) {
                break;
            }
            iMo46326a2 = abstractC4370fo2.mo46326a(abstractC4370fo.mo46334b(iM48067a));
        }
        if (iMo46326a2 == -1) {
            return null;
        }
        return abstractC4370fo2.mo46334b(iMo46326a2);
    }

    /* JADX INFO: renamed from: a */
    private void m47136a(float f3) {
        for (C5239wd c5239wdM54454e = this.f53885t.m54454e(); c5239wdM54454e != null; c5239wdM54454e = c5239wdM54454e.m53477d()) {
            for (InterfaceC4391g8 interfaceC4391g8 : c5239wdM54454e.m53483i().f60144c) {
                if (interfaceC4391g8 != null) {
                    interfaceC4391g8.mo47761a(f3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47137a(int i3, int i4, InterfaceC5245wj interfaceC5245wj) throws Throwable {
        this.f53891z.m47242a(1);
        m47147a(this.f53886u.m47605a(i3, i4, interfaceC5245wj), false);
    }

    /* JADX INFO: renamed from: a */
    private void m47138a(int i3, boolean z2) throws C5344z7 {
        InterfaceC4877qi interfaceC4877qi = this.f53867a[i3];
        if (m47187c(interfaceC4877qi)) {
            return;
        }
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        boolean z3 = c5239wdM54455f == this.f53885t.m54454e();
        C5250wo c5250woM53483i = c5239wdM54455f.m53483i();
        C5096si c5096si = c5250woM53483i.f60143b[i3];
        C4318e9[] c4318e9ArrM47168a = m47168a(c5250woM53483i.f60144c[i3]);
        boolean z4 = m47120E() && this.f53890y.f57233e == 3;
        boolean z5 = !z2 && z4;
        this.f53860K++;
        this.f53868b.add(interfaceC4877qi);
        interfaceC4877qi.mo47429a(c5096si, c4318e9ArrM47168a, c5239wdM54455f.f60062c[i3], this.f53862M, z5, z3, c5239wdM54455f.m53481g(), c5239wdM54455f.m53480f());
        interfaceC4877qi.mo46964a(11, new a());
        this.f53881p.m48206b(interfaceC4877qi);
        if (z4) {
            interfaceC4877qi.start();
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m47139a(Supplier supplier, long j3) {
        long jMo49376c = this.f53883r.mo49376c() + j3;
        boolean z2 = false;
        while (!((Boolean) supplier.get()).booleanValue() && j3 > 0) {
            try {
                this.f53883r.mo49375b();
                wait(j3);
            } catch (InterruptedException unused) {
                z2 = true;
            }
            j3 = jMo49376c - this.f53883r.mo49376c();
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47140a(b bVar) throws Throwable {
        this.f53891z.m47242a(1);
        if (bVar.f53895c != -1) {
            this.f53861L = new h(new C5095sh(bVar.f53893a, bVar.f53894b), bVar.f53895c, bVar.f53896d);
        }
        m47147a(this.f53886u.m47608a(bVar.f53893a, bVar.f53894b), false);
    }

    /* JADX INFO: renamed from: a */
    private void m47141a(b bVar, int i3) throws Throwable {
        this.f53891z.m47242a(1);
        C4323ee c4323ee = this.f53886u;
        if (i3 == -1) {
            i3 = c4323ee.m47612c();
        }
        m47147a(c4323ee.m47606a(i3, bVar.f53893a, bVar.f53894b), false);
    }

    /* JADX INFO: renamed from: a */
    private void m47142a(c cVar) {
        this.f53891z.m47242a(1);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    private void m47143a(h hVar) throws Throwable {
        long j3;
        long j4;
        boolean z2;
        InterfaceC4174ae.a aVar;
        long j5;
        long jMo46147a;
        long j6;
        C4796oh c4796oh;
        int i3;
        this.f53891z.m47242a(1);
        Pair pairM47130a = m47130a(this.f53890y.f57229a, hVar, true, this.f53855F, this.f53856G, this.f53877l, this.f53878m);
        if (pairM47130a == null) {
            Pair pairM47129a = m47129a(this.f53890y.f57229a);
            aVar = (InterfaceC4174ae.a) pairM47129a.first;
            long jLongValue = ((Long) pairM47129a.second).longValue();
            z2 = !this.f53890y.f57229a.m48074c();
            j4 = jLongValue;
            j3 = -9223372036854775807L;
        } else {
            Object obj = pairM47130a.first;
            long jLongValue2 = ((Long) pairM47130a.second).longValue();
            j3 = hVar.f53916c == C16907C.TIME_UNSET ? -9223372036854775807L : jLongValue2;
            InterfaceC4174ae.a aVarM54440a = this.f53885t.m54440a(this.f53890y.f57229a, obj, jLongValue2);
            if (aVarM54440a.m53832a()) {
                this.f53890y.f57229a.mo46329a(aVarM54440a.f60422a, this.f53878m);
                jLongValue2 = this.f53878m.m48091d(aVarM54440a.f60423b) == aVarM54440a.f60424c ? this.f53878m.m48087b() : 0L;
            } else {
                if (hVar.f53916c != C16907C.TIME_UNSET) {
                    j4 = jLongValue2;
                    z2 = false;
                }
                aVar = aVarM54440a;
            }
            j4 = jLongValue2;
            z2 = true;
            aVar = aVarM54440a;
        }
        try {
            if (!this.f53890y.f57229a.m48074c()) {
                if (pairM47130a == null) {
                    if (this.f53890y.f57233e != 1) {
                        m47180c(4);
                    }
                    m47160a(false, true, false, true);
                } else {
                    if (aVar.equals(this.f53890y.f57230b)) {
                        C5239wd c5239wdM54454e = this.f53885t.m54454e();
                        jMo46147a = (c5239wdM54454e == null || !c5239wdM54454e.f60063d || j4 == 0) ? j4 : c5239wdM54454e.f60060a.mo46147a(j4, this.f53889x);
                        if (AbstractC5117t2.m52560b(jMo46147a) == AbstractC5117t2.m52560b(this.f53890y.f57247s) && ((i3 = (c4796oh = this.f53890y).f57233e) == 2 || i3 == 3)) {
                            long j7 = c4796oh.f57247s;
                            this.f53890y = m47134a(aVar, j7, j3, j7, z2, 2);
                            return;
                        }
                    } else {
                        jMo46147a = j4;
                    }
                    long jM47126a = m47126a(aVar, jMo46147a, this.f53890y.f57233e == 4);
                    boolean z3 = (j4 != jM47126a) | z2;
                    try {
                        C4796oh c4796oh2 = this.f53890y;
                        AbstractC4370fo abstractC4370fo = c4796oh2.f57229a;
                        m47144a(abstractC4370fo, aVar, abstractC4370fo, c4796oh2.f57230b, j3);
                        z2 = z3;
                        j6 = jM47126a;
                    } catch (Throwable th) {
                        th = th;
                        z2 = z3;
                        j5 = jM47126a;
                        this.f53890y = m47134a(aVar, j5, j3, j5, z2, 2);
                        throw th;
                    }
                }
                this.f53890y = m47134a(aVar, j6, j3, j6, z2, 2);
            }
            this.f53861L = hVar;
            j6 = j4;
            this.f53890y = m47134a(aVar, j6, j3, j6, z2, 2);
        } catch (Throwable th2) {
            th = th2;
            j5 = j4;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47144a(AbstractC4370fo abstractC4370fo, InterfaceC4174ae.a aVar, AbstractC4370fo abstractC4370fo2, InterfaceC4174ae.a aVar2, long j3) {
        if (abstractC4370fo.m48074c() || !m47165a(abstractC4370fo, aVar)) {
            float f3 = this.f53881p.mo46657a().f57376a;
            C4833ph c4833ph = this.f53890y.f57242n;
            if (f3 != c4833ph.f57376a) {
                this.f53881p.mo46659a(c4833ph);
                return;
            }
            return;
        }
        abstractC4370fo.m48071a(abstractC4370fo.mo46329a(aVar.f60422a, this.f53878m).f54486c, this.f53877l);
        this.f53887v.mo47110a((C4946sd.f) AbstractC5288xp.m53932a(this.f53877l.f54509l));
        if (j3 != C16907C.TIME_UNSET) {
            this.f53887v.mo47109a(m47128a(abstractC4370fo, aVar.f60422a, j3));
            return;
        }
        if (AbstractC5288xp.m53949a(!abstractC4370fo2.m48074c() ? abstractC4370fo2.m48071a(abstractC4370fo2.mo46329a(aVar2.f60422a, this.f53878m).f54486c, this.f53877l).f54499a : null, this.f53877l.f54499a)) {
            return;
        }
        this.f53887v.mo47109a(C16907C.TIME_UNSET);
    }

    /* JADX INFO: renamed from: a */
    private static void m47145a(AbstractC4370fo abstractC4370fo, d dVar, AbstractC4370fo.d dVar2, AbstractC4370fo.b bVar) {
        int i3 = abstractC4370fo.m48071a(abstractC4370fo.mo46329a(dVar.f53900d, bVar).f54486c, dVar2).f54514q;
        Object obj = abstractC4370fo.mo46328a(i3, bVar, true).f54485b;
        long j3 = bVar.f54487d;
        dVar.m47240a(i3, j3 != C16907C.TIME_UNSET ? j3 - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX INFO: renamed from: a */
    private void m47146a(AbstractC4370fo abstractC4370fo, AbstractC4370fo abstractC4370fo2) {
        if (abstractC4370fo.m48074c() && abstractC4370fo2.m48074c()) {
            return;
        }
        for (int size = this.f53882q.size() - 1; size >= 0; size--) {
            if (!m47163a((d) this.f53882q.get(size), abstractC4370fo, abstractC4370fo2, this.f53855F, this.f53856G, this.f53877l, this.f53878m)) {
                ((d) this.f53882q.get(size)).f53897a.m51265a(false);
                this.f53882q.remove(size);
            }
        }
        Collections.sort(this.f53882q);
    }

    /* JADX INFO: renamed from: a */
    private void m47147a(AbstractC4370fo abstractC4370fo, boolean z2) throws Throwable {
        boolean z3;
        g gVarM47131a = m47131a(abstractC4370fo, this.f53890y, this.f53861L, this.f53885t, this.f53855F, this.f53856G, this.f53877l, this.f53878m);
        InterfaceC4174ae.a aVar = gVarM47131a.f53908a;
        long j3 = gVarM47131a.f53910c;
        boolean z4 = gVarM47131a.f53911d;
        long jM47126a = gVarM47131a.f53909b;
        boolean z5 = (this.f53890y.f57230b.equals(aVar) && jM47126a == this.f53890y.f57247s) ? false : true;
        h hVar = null;
        long j4 = C16907C.TIME_UNSET;
        try {
            if (gVarM47131a.f53912e) {
                if (this.f53890y.f57233e != 1) {
                    m47180c(4);
                }
                m47160a(false, false, false, true);
            }
            try {
                if (z5) {
                    z3 = false;
                    if (!abstractC4370fo.m48074c()) {
                        for (C5239wd c5239wdM54454e = this.f53885t.m54454e(); c5239wdM54454e != null; c5239wdM54454e = c5239wdM54454e.m53477d()) {
                            if (c5239wdM54454e.f60065f.f60647a.equals(aVar)) {
                                c5239wdM54454e.f60065f = this.f53885t.m54444a(abstractC4370fo, c5239wdM54454e.f60065f);
                                c5239wdM54454e.m53486m();
                            }
                        }
                        jM47126a = m47126a(aVar, jM47126a, z4);
                    }
                } else {
                    try {
                        z3 = false;
                        if (!this.f53885t.m54447a(abstractC4370fo, this.f53862M, m47195f())) {
                            m47186c(false);
                        }
                    } catch (Throwable th) {
                        th = th;
                        hVar = null;
                        C4796oh c4796oh = this.f53890y;
                        AbstractC4370fo abstractC4370fo2 = c4796oh.f57229a;
                        InterfaceC4174ae.a aVar2 = c4796oh.f57230b;
                        if (gVarM47131a.f53913f) {
                            j4 = jM47126a;
                        }
                        h hVar2 = hVar;
                        m47144a(abstractC4370fo, aVar, abstractC4370fo2, aVar2, j4);
                        if (z5 || j3 != this.f53890y.f57231c) {
                            C4796oh c4796oh2 = this.f53890y;
                            Object obj = c4796oh2.f57230b.f60422a;
                            AbstractC4370fo abstractC4370fo3 = c4796oh2.f57229a;
                            this.f53890y = m47134a(aVar, jM47126a, j3, this.f53890y.f57232d, z5 && z2 && !abstractC4370fo3.m48074c() && !abstractC4370fo3.mo46329a(obj, this.f53878m).f54489g, abstractC4370fo.mo46326a(obj) == -1 ? 4 : 3);
                        }
                        m47117B();
                        m47146a(abstractC4370fo, this.f53890y.f57229a);
                        this.f53890y = this.f53890y.m50567a(abstractC4370fo);
                        if (!abstractC4370fo.m48074c()) {
                            this.f53861L = hVar2;
                        }
                        m47156a(false);
                        throw th;
                    }
                }
                C4796oh c4796oh3 = this.f53890y;
                m47144a(abstractC4370fo, aVar, c4796oh3.f57229a, c4796oh3.f57230b, gVarM47131a.f53913f ? jM47126a : -9223372036854775807L);
                if (z5 || j3 != this.f53890y.f57231c) {
                    C4796oh c4796oh4 = this.f53890y;
                    Object obj2 = c4796oh4.f57230b.f60422a;
                    AbstractC4370fo abstractC4370fo4 = c4796oh4.f57229a;
                    this.f53890y = m47134a(aVar, jM47126a, j3, this.f53890y.f57232d, z5 && z2 && !abstractC4370fo4.m48074c() && !abstractC4370fo4.mo46329a(obj2, this.f53878m).f54489g, abstractC4370fo.mo46326a(obj2) == -1 ? 4 : 3);
                }
                m47117B();
                m47146a(abstractC4370fo, this.f53890y.f57229a);
                this.f53890y = this.f53890y.m50567a(abstractC4370fo);
                if (!abstractC4370fo.m48074c()) {
                    this.f53861L = null;
                }
                m47156a(z3);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47148a(C4512jj c4512jj) {
        this.f53889x = c4512jj;
    }

    /* JADX INFO: renamed from: a */
    private void m47149a(C4833ph c4833ph, float f3, boolean z2, boolean z3) {
        if (z2) {
            if (z3) {
                this.f53891z.m47242a(1);
            }
            this.f53890y = this.f53890y.m50568a(c4833ph);
        }
        m47136a(c4833ph.f57376a);
        for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
            if (interfaceC4877qi != null) {
                interfaceC4877qi.mo47427a(f3, c4833ph.f57376a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47150a(C4833ph c4833ph, boolean z2) {
        m47149a(c4833ph, c4833ph.f57376a, true, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m47151a(C4840po c4840po, C5250wo c5250wo) {
        this.f53872g.mo47483a(this.f53867a, c4840po, c5250wo.f60144c);
    }

    /* JADX INFO: renamed from: a */
    private void m47152a(InterfaceC4877qi interfaceC4877qi) {
        if (m47187c(interfaceC4877qi)) {
            this.f53881p.m48203a(interfaceC4877qi);
            m47175b(interfaceC4877qi);
            interfaceC4877qi.mo47436f();
            this.f53860K--;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47153a(InterfaceC4877qi interfaceC4877qi, long j3) {
        interfaceC4877qi.mo47437g();
        if (interfaceC4877qi instanceof C4221bo) {
            ((C4221bo) interfaceC4877qi).m46707c(j3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47154a(InterfaceC5245wj interfaceC5245wj) throws Throwable {
        this.f53891z.m47242a(1);
        m47147a(this.f53886u.m47607a(interfaceC5245wj), false);
    }

    /* JADX INFO: renamed from: a */
    private void m47155a(IOException iOException, int i3) {
        C5344z7 c5344z7M54402a = C5344z7.m54402a(iOException, i3);
        C5239wd c5239wdM54454e = this.f53885t.m54454e();
        if (c5239wdM54454e != null) {
            c5344z7M54402a = c5344z7M54402a.m54408a(c5239wdM54454e.f60065f.f60647a);
        }
        AbstractC4791oc.m50446a("ExoPlayerImplInternal", "Playback error", c5344z7M54402a);
        m47159a(false, false);
        this.f53890y = this.f53890y.m50569a(c5344z7M54402a);
    }

    /* JADX INFO: renamed from: a */
    private void m47156a(boolean z2) {
        C5239wd c5239wdM54453d = this.f53885t.m54453d();
        InterfaceC4174ae.a aVar = c5239wdM54453d == null ? this.f53890y.f57230b : c5239wdM54453d.f60065f.f60647a;
        boolean zEquals = this.f53890y.f57239k.equals(aVar);
        if (!zEquals) {
            this.f53890y = this.f53890y.m50565a(aVar);
        }
        C4796oh c4796oh = this.f53890y;
        c4796oh.f57245q = c5239wdM54453d == null ? c4796oh.f57247s : c5239wdM54453d.m53474c();
        this.f53890y.f57246r = m47198h();
        if ((!zEquals || z2) && c5239wdM54453d != null && c5239wdM54453d.f60063d) {
            m47151a(c5239wdM54453d.m53482h(), c5239wdM54453d.m53483i());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47157a(boolean z2, int i3, boolean z3, int i4) {
        this.f53891z.m47242a(z3 ? 1 : 0);
        this.f53891z.m47244b(i4);
        this.f53890y = this.f53890y.m50571a(z2, i3);
        this.f53853D = false;
        m47178b(z2);
        if (!m47120E()) {
            m47122H();
            m47125K();
            return;
        }
        int i5 = this.f53890y.f57233e;
        if (i5 == 3) {
            m47121F();
            this.f53874i.mo48764c(2);
        } else if (i5 == 2) {
            this.f53874i.mo48764c(2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47158a(boolean z2, AtomicBoolean atomicBoolean) {
        if (this.f53857H != z2) {
            this.f53857H = z2;
            if (!z2) {
                for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
                    if (!m47187c(interfaceC4877qi) && this.f53868b.remove(interfaceC4877qi)) {
                        interfaceC4877qi.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47159a(boolean z2, boolean z3) {
        m47160a(z2 || !this.f53857H, false, true, false);
        this.f53891z.m47242a(z3 ? 1 : 0);
        this.f53872g.mo47488c();
        m47180c(1);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a3 A[PHI: r4 r5 r7
      0x00a3: PHI (r4v3 com.applovin.impl.ae$a) = (r4v2 com.applovin.impl.ae$a), (r4v8 com.applovin.impl.ae$a) binds: [B:30:0x0076, B:32:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r5v2 long) = (r5v1 long), (r5v4 long) binds: [B:30:0x0076, B:32:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0076, B:32:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    private void m47160a(boolean z2, boolean z3, boolean z4, boolean z5) {
        InterfaceC4174ae.a aVar;
        long j3;
        boolean z6;
        this.f53874i.mo48763b(2);
        this.f53865P = null;
        this.f53853D = false;
        this.f53881p.m48207c();
        this.f53862M = 0L;
        for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
            try {
                m47152a(interfaceC4877qi);
            } catch (C5344z7 | RuntimeException e3) {
                AbstractC4791oc.m50446a("ExoPlayerImplInternal", "Disable failed.", e3);
            }
        }
        if (z2) {
            for (InterfaceC4877qi interfaceC4877qi2 : this.f53867a) {
                if (this.f53868b.remove(interfaceC4877qi2)) {
                    try {
                        interfaceC4877qi2.reset();
                    } catch (RuntimeException e4) {
                        AbstractC4791oc.m50446a("ExoPlayerImplInternal", "Reset failed.", e4);
                    }
                }
            }
        }
        this.f53860K = 0;
        C4796oh c4796oh = this.f53890y;
        InterfaceC4174ae.a aVar2 = c4796oh.f57230b;
        long jLongValue = c4796oh.f57247s;
        long j4 = (this.f53890y.f57230b.m53832a() || m47166a(this.f53890y, this.f53878m)) ? this.f53890y.f57231c : this.f53890y.f57247s;
        if (z3) {
            this.f53861L = null;
            Pair pairM47129a = m47129a(this.f53890y.f57229a);
            aVar2 = (InterfaceC4174ae.a) pairM47129a.first;
            jLongValue = ((Long) pairM47129a.second).longValue();
            boolean zEquals = aVar2.equals(this.f53890y.f57230b);
            j4 = C16907C.TIME_UNSET;
            if (zEquals) {
                aVar = aVar2;
                j3 = jLongValue;
                z6 = false;
            } else {
                z6 = true;
                aVar = aVar2;
                j3 = jLongValue;
            }
        } else {
            aVar = aVar2;
            j3 = jLongValue;
            z6 = false;
        }
        this.f53885t.m54452c();
        this.f53854E = false;
        C4796oh c4796oh2 = this.f53890y;
        AbstractC4370fo abstractC4370fo = c4796oh2.f57229a;
        int i3 = c4796oh2.f57233e;
        C5344z7 c5344z7 = z5 ? null : c4796oh2.f57234f;
        C4840po c4840po = z6 ? C4840po.f57407d : c4796oh2.f57236h;
        C5250wo c5250wo = z6 ? this.f53871f : c4796oh2.f57237i;
        List listM47271h = z6 ? AbstractC4283db.m47271h() : c4796oh2.f57238j;
        C4796oh c4796oh3 = this.f53890y;
        this.f53890y = new C4796oh(abstractC4370fo, aVar, j4, j3, i3, c5344z7, false, c4840po, c5250wo, listM47271h, aVar, c4796oh3.f57240l, c4796oh3.f57241m, c4796oh3.f57242n, j3, 0L, j3, this.f53859J, false);
        if (z4) {
            this.f53886u.m47614e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47161a(boolean[] zArr) throws C5344z7 {
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        C5250wo c5250woM53483i = c5239wdM54455f.m53483i();
        for (int i3 = 0; i3 < this.f53867a.length; i3++) {
            if (!c5250woM53483i.m53596a(i3) && this.f53868b.remove(this.f53867a[i3])) {
                this.f53867a[i3].reset();
            }
        }
        for (int i4 = 0; i4 < this.f53867a.length; i4++) {
            if (c5250woM53483i.m53596a(i4)) {
                m47138a(i4, zArr[i4]);
            }
        }
        c5239wdM54455f.f60066g = true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m47162a(long j3, long j4) {
        if (this.f53859J && this.f53858I) {
            return false;
        }
        m47182c(j3, j4);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m47163a(d dVar, AbstractC4370fo abstractC4370fo, AbstractC4370fo abstractC4370fo2, int i3, boolean z2, AbstractC4370fo.d dVar2, AbstractC4370fo.b bVar) {
        Object obj = dVar.f53900d;
        if (obj == null) {
            Pair pairM47130a = m47130a(abstractC4370fo, new h(dVar.f53897a.m51272f(), dVar.f53897a.m51274h(), dVar.f53897a.m51270d() == Long.MIN_VALUE ? C16907C.TIME_UNSET : AbstractC5117t2.m52559a(dVar.f53897a.m51270d())), false, i3, z2, dVar2, bVar);
            if (pairM47130a == null) {
                return false;
            }
            dVar.m47240a(abstractC4370fo.mo46326a(pairM47130a.first), ((Long) pairM47130a.second).longValue(), pairM47130a.first);
            if (dVar.f53897a.m51270d() == Long.MIN_VALUE) {
                m47145a(abstractC4370fo, dVar, dVar2, bVar);
            }
            return true;
        }
        int iMo46326a = abstractC4370fo.mo46326a(obj);
        if (iMo46326a == -1) {
            return false;
        }
        if (dVar.f53897a.m51270d() == Long.MIN_VALUE) {
            m47145a(abstractC4370fo, dVar, dVar2, bVar);
            return true;
        }
        dVar.f53898b = iMo46326a;
        abstractC4370fo2.mo46329a(dVar.f53900d, bVar);
        if (bVar.f54489g && abstractC4370fo2.m48071a(bVar.f54486c, dVar2).f54513p == abstractC4370fo2.mo46326a(dVar.f53900d)) {
            Pair pairM48068a = abstractC4370fo.m48068a(dVar2, bVar, abstractC4370fo.mo46329a(dVar.f53900d, bVar).f54486c, dVar.f53899c + bVar.m48093e());
            dVar.m47240a(abstractC4370fo.mo46326a(pairM48068a.first), ((Long) pairM48068a.second).longValue(), pairM48068a.first);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m47165a(AbstractC4370fo abstractC4370fo, InterfaceC4174ae.a aVar) {
        if (aVar.m53832a() || abstractC4370fo.m48074c()) {
            return false;
        }
        abstractC4370fo.m48071a(abstractC4370fo.mo46329a(aVar.f60422a, this.f53878m).f54486c, this.f53877l);
        if (!this.f53877l.m48105e()) {
            return false;
        }
        AbstractC4370fo.d dVar = this.f53877l;
        return dVar.f54507j && dVar.f54504g != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m47166a(C4796oh c4796oh, AbstractC4370fo.b bVar) {
        InterfaceC4174ae.a aVar = c4796oh.f57230b;
        AbstractC4370fo abstractC4370fo = c4796oh.f57229a;
        return abstractC4370fo.m48074c() || abstractC4370fo.mo46329a(aVar.f60422a, bVar).f54489g;
    }

    /* JADX INFO: renamed from: a */
    private boolean m47167a(InterfaceC4877qi interfaceC4877qi, C5239wd c5239wd) {
        C5239wd c5239wdM53477d = c5239wd.m53477d();
        return c5239wd.f60065f.f60652f && c5239wdM53477d.f60063d && ((interfaceC4877qi instanceof C4221bo) || interfaceC4877qi.mo47439i() >= c5239wdM53477d.m53481g());
    }

    /* JADX INFO: renamed from: a */
    private static C4318e9[] m47168a(InterfaceC4391g8 interfaceC4391g8) {
        int iMo47763b = interfaceC4391g8 != null ? interfaceC4391g8.mo47763b() : 0;
        C4318e9[] c4318e9Arr = new C4318e9[iMo47763b];
        for (int i3 = 0; i3 < iMo47763b; i3++) {
            c4318e9Arr[i3] = interfaceC4391g8.mo47759a(i3);
        }
        return c4318e9Arr;
    }

    /* JADX INFO: renamed from: b */
    private long m47169b(long j3) {
        C5239wd c5239wdM54453d = this.f53885t.m54453d();
        if (c5239wdM54453d == null) {
            return 0L;
        }
        return Math.max(0L, j3 - c5239wdM54453d.m53476d(this.f53862M));
    }

    /* JADX INFO: renamed from: b */
    private void m47171b() throws C5344z7 {
        m47186c(true);
    }

    /* JADX INFO: renamed from: b */
    private void m47172b(int i3) throws C5344z7 {
        this.f53855F = i3;
        if (!this.f53885t.m54446a(this.f53890y.f57229a, i3)) {
            m47186c(true);
        }
        m47156a(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m47173b(long j3, long j4) {
        if (this.f53882q.isEmpty() || this.f53890y.f57230b.m53832a()) {
            return;
        }
        if (this.f53864O) {
            j3--;
            this.f53864O = false;
        }
        C4796oh c4796oh = this.f53890y;
        int iMo46326a = c4796oh.f57229a.mo46326a(c4796oh.f57230b.f60422a);
        int iMin = Math.min(this.f53863N, this.f53882q.size());
        d dVar = iMin > 0 ? (d) this.f53882q.get(iMin - 1) : null;
        while (dVar != null) {
            int i3 = dVar.f53898b;
            if (i3 <= iMo46326a && (i3 != iMo46326a || dVar.f53899c <= j3)) {
                break;
            }
            int i4 = iMin - 1;
            dVar = i4 > 0 ? (d) this.f53882q.get(iMin - 2) : null;
            iMin = i4;
        }
        if (iMin < this.f53882q.size()) {
            d dVar2 = (d) this.f53882q.get(iMin);
            while (dVar2 != null && dVar2.f53900d != null) {
                int i5 = dVar2.f53898b;
                if (i5 >= iMo46326a && (i5 != iMo46326a || dVar2.f53899c > j3)) {
                    break;
                }
                iMin++;
                dVar2 = iMin < this.f53882q.size() ? (d) this.f53882q.get(iMin) : null;
            }
            while (dVar2 != null && dVar2.f53900d != null && dVar2.f53898b == iMo46326a) {
                long j5 = dVar2.f53899c;
                if (j5 <= j3 || j5 > j4) {
                    break;
                }
                try {
                    m47193e(dVar2.f53897a);
                    if (dVar2.f53897a.m51266a() || dVar2.f53897a.m51275i()) {
                        this.f53882q.remove(iMin);
                    } else {
                        iMin++;
                    }
                    dVar2 = iMin < this.f53882q.size() ? (d) this.f53882q.get(iMin) : null;
                } catch (Throwable th) {
                    if (dVar2.f53897a.m51266a() || dVar2.f53897a.m51275i()) {
                        this.f53882q.remove(iMin);
                    }
                    throw th;
                }
            }
            this.f53863N = iMin;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m47174b(C4833ph c4833ph) {
        this.f53881p.mo46659a(c4833ph);
        m47150a(this.f53881p.mo46657a(), true);
    }

    /* JADX INFO: renamed from: b */
    private void m47175b(InterfaceC4877qi interfaceC4877qi) {
        if (interfaceC4877qi.mo47432b() == 2) {
            interfaceC4877qi.stop();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m47176b(C4913rh c4913rh) {
        if (c4913rh.m51275i()) {
            return;
        }
        try {
            c4913rh.m51271e().mo46964a(c4913rh.m51273g(), c4913rh.m51269c());
        } finally {
            c4913rh.m51265a(true);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m47177b(InterfaceC5202vd interfaceC5202vd) {
        if (this.f53885t.m54449a(interfaceC5202vd)) {
            this.f53885t.m54445a(this.f53862M);
            m47204m();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m47178b(boolean z2) {
        for (C5239wd c5239wdM54454e = this.f53885t.m54454e(); c5239wdM54454e != null; c5239wdM54454e = c5239wdM54454e.m53477d()) {
            for (InterfaceC4391g8 interfaceC4391g8 : c5239wdM54454e.m53483i().f60144c) {
                if (interfaceC4391g8 != null) {
                    interfaceC4391g8.mo47762a(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m47179c() throws C5344z7 {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        long jMo49373a = this.f53883r.mo49373a();
        m47124J();
        int i4 = this.f53890y.f57233e;
        if (i4 == 1 || i4 == 4) {
            this.f53874i.mo48763b(2);
            return;
        }
        C5239wd c5239wdM54454e = this.f53885t.m54454e();
        if (c5239wdM54454e == null) {
            m47182c(jMo49373a, 10L);
            return;
        }
        AbstractC4554ko.m49326a("doSomeWork");
        m47125K();
        if (c5239wdM54454e.f60063d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            c5239wdM54454e.f60060a.mo46152a(this.f53890y.f57247s - this.f53879n, this.f53880o);
            int i5 = 0;
            z2 = true;
            z3 = true;
            while (true) {
                InterfaceC4877qi[] interfaceC4877qiArr = this.f53867a;
                if (i5 >= interfaceC4877qiArr.length) {
                    break;
                }
                InterfaceC4877qi interfaceC4877qi = interfaceC4877qiArr[i5];
                if (m47187c(interfaceC4877qi)) {
                    interfaceC4877qi.mo46704a(this.f53862M, jElapsedRealtime);
                    z2 = z2 && interfaceC4877qi.mo46708c();
                    boolean z5 = c5239wdM54454e.f60062c[i5] != interfaceC4877qi.mo47445o();
                    boolean z6 = z5 || (!z5 && interfaceC4877qi.mo47440j()) || interfaceC4877qi.mo46709d() || interfaceC4877qi.mo46708c();
                    z3 = z3 && z6;
                    if (!z6) {
                        interfaceC4877qi.mo47438h();
                    }
                }
                i5++;
            }
        } else {
            c5239wdM54454e.f60060a.mo46169f();
            z2 = true;
            z3 = true;
        }
        long j3 = c5239wdM54454e.f60065f.f60651e;
        boolean z7 = z2 && c5239wdM54454e.f60063d && (j3 == C16907C.TIME_UNSET || j3 <= this.f53890y.f57247s);
        if (z7 && this.f53852C) {
            this.f53852C = false;
            m47157a(false, this.f53890y.f57241m, false, 5);
        }
        if (z7 && c5239wdM54454e.f60065f.f60655i) {
            m47180c(4);
            m47122H();
        } else if (this.f53890y.f57233e == 2 && m47199h(z3)) {
            m47180c(3);
            this.f53865P = null;
            if (m47120E()) {
                m47121F();
            }
        } else if (this.f53890y.f57233e == 3 && (this.f53860K != 0 ? !z3 : !m47202k())) {
            this.f53853D = m47120E();
            m47180c(2);
            if (this.f53853D) {
                m47212u();
                this.f53887v.mo47108a();
            }
            m47122H();
        }
        if (this.f53890y.f57233e == 2) {
            int i6 = 0;
            while (true) {
                InterfaceC4877qi[] interfaceC4877qiArr2 = this.f53867a;
                if (i6 >= interfaceC4877qiArr2.length) {
                    break;
                }
                if (m47187c(interfaceC4877qiArr2[i6]) && this.f53867a[i6].mo47445o() == c5239wdM54454e.f60062c[i6]) {
                    this.f53867a[i6].mo47438h();
                }
                i6++;
            }
            C4796oh c4796oh = this.f53890y;
            if (!c4796oh.f57235g && c4796oh.f57246r < 500000 && m47201j()) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        }
        boolean z8 = this.f53859J;
        C4796oh c4796oh2 = this.f53890y;
        if (z8 != c4796oh2.f57243o) {
            this.f53890y = c4796oh2.m50572b(z8);
        }
        if ((m47120E() && this.f53890y.f57233e == 3) || (i3 = this.f53890y.f57233e) == 2) {
            z4 = !m47162a(jMo49373a, 10L);
        } else {
            if (this.f53860K == 0 || i3 == 4) {
                this.f53874i.mo48763b(2);
            } else {
                m47182c(jMo49373a, 1000L);
            }
            z4 = false;
        }
        C4796oh c4796oh3 = this.f53890y;
        if (c4796oh3.f57244p != z4) {
            this.f53890y = c4796oh3.m50573c(z4);
        }
        this.f53858I = false;
        AbstractC4554ko.m49325a();
    }

    /* JADX INFO: renamed from: c */
    private void m47180c(int i3) {
        C4796oh c4796oh = this.f53890y;
        if (c4796oh.f57233e != i3) {
            this.f53890y = c4796oh.m50564a(i3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m47181c(long j3) {
        C5239wd c5239wdM54454e = this.f53885t.m54454e();
        if (c5239wdM54454e != null) {
            j3 = c5239wdM54454e.m53479e(j3);
        }
        this.f53862M = j3;
        this.f53881p.m48202a(j3);
        for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
            if (m47187c(interfaceC4877qi)) {
                interfaceC4877qi.mo47428a(this.f53862M);
            }
        }
        m47211t();
    }

    /* JADX INFO: renamed from: c */
    private void m47182c(long j3, long j4) {
        this.f53874i.mo48763b(2);
        this.f53874i.mo48760a(2, j3 + j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m47184c(C4913rh c4913rh) {
        try {
            m47176b(c4913rh);
        } catch (C5344z7 e3) {
            AbstractC4791oc.m50446a("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e3);
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m47185c(InterfaceC5202vd interfaceC5202vd) throws C5344z7 {
        if (this.f53885t.m54449a(interfaceC5202vd)) {
            C5239wd c5239wdM54453d = this.f53885t.m54453d();
            c5239wdM54453d.m53469a(this.f53881p.mo46657a().f57376a, this.f53890y.f57229a);
            m47151a(c5239wdM54453d.m53482h(), c5239wdM54453d.m53483i());
            if (c5239wdM54453d == this.f53885t.m54454e()) {
                m47181c(c5239wdM54453d.f60065f.f60648b);
                m47188d();
                C4796oh c4796oh = this.f53890y;
                InterfaceC4174ae.a aVar = c4796oh.f57230b;
                long j3 = c5239wdM54453d.f60065f.f60648b;
                this.f53890y = m47134a(aVar, j3, c4796oh.f57231c, j3, false, 5);
            }
            m47204m();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m47186c(boolean z2) throws C5344z7 {
        InterfaceC4174ae.a aVar = this.f53885t.m54454e().f60065f.f60647a;
        long jM47127a = m47127a(aVar, this.f53890y.f57247s, true, false);
        if (jM47127a != this.f53890y.f57247s) {
            C4796oh c4796oh = this.f53890y;
            this.f53890y = m47134a(aVar, jM47127a, c4796oh.f57231c, c4796oh.f57232d, z2, 5);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m47187c(InterfaceC4877qi interfaceC4877qi) {
        return interfaceC4877qi.mo47432b() != 0;
    }

    /* JADX INFO: renamed from: d */
    private void m47188d() throws C5344z7 {
        m47161a(new boolean[this.f53867a.length]);
    }

    /* JADX INFO: renamed from: d */
    private void m47189d(long j3) {
        for (InterfaceC4877qi interfaceC4877qi : this.f53867a) {
            if (interfaceC4877qi.mo47445o() != null) {
                m47153a(interfaceC4877qi, j3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m47190d(C4913rh c4913rh) {
        if (c4913rh.m51270d() == C16907C.TIME_UNSET) {
            m47193e(c4913rh);
            return;
        }
        if (this.f53890y.f57229a.m48074c()) {
            this.f53882q.add(new d(c4913rh));
            return;
        }
        d dVar = new d(c4913rh);
        AbstractC4370fo abstractC4370fo = this.f53890y.f57229a;
        if (!m47163a(dVar, abstractC4370fo, abstractC4370fo, this.f53855F, this.f53856G, this.f53877l, this.f53878m)) {
            c4913rh.m51265a(false);
        } else {
            this.f53882q.add(dVar);
            Collections.sort(this.f53882q);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m47191d(boolean z2) {
        if (z2 == this.f53859J) {
            return;
        }
        this.f53859J = z2;
        C4796oh c4796oh = this.f53890y;
        int i3 = c4796oh.f57233e;
        if (z2 || i3 == 4 || i3 == 1) {
            this.f53890y = c4796oh.m50572b(z2);
        } else {
            this.f53874i.mo48764c(2);
        }
    }

    /* JADX INFO: renamed from: e */
    private long m47192e() {
        C4796oh c4796oh = this.f53890y;
        return m47128a(c4796oh.f57229a, c4796oh.f57230b.f60422a, c4796oh.f57247s);
    }

    /* JADX INFO: renamed from: e */
    private void m47193e(C4913rh c4913rh) {
        if (c4913rh.m51268b() != this.f53876k) {
            this.f53874i.mo48757a(15, c4913rh).mo48766a();
            return;
        }
        m47176b(c4913rh);
        int i3 = this.f53890y.f57233e;
        if (i3 == 3 || i3 == 2) {
            this.f53874i.mo48764c(2);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m47194e(boolean z2) throws C5344z7 {
        this.f53851B = z2;
        m47117B();
        if (!this.f53852C || this.f53885t.m54455f() == this.f53885t.m54454e()) {
            return;
        }
        m47186c(true);
        m47156a(false);
    }

    /* JADX INFO: renamed from: f */
    private long m47195f() {
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        if (c5239wdM54455f == null) {
            return 0L;
        }
        long jM53480f = c5239wdM54455f.m53480f();
        if (!c5239wdM54455f.f60063d) {
            return jM53480f;
        }
        int i3 = 0;
        while (true) {
            InterfaceC4877qi[] interfaceC4877qiArr = this.f53867a;
            if (i3 >= interfaceC4877qiArr.length) {
                return jM53480f;
            }
            if (m47187c(interfaceC4877qiArr[i3]) && this.f53867a[i3].mo47445o() == c5239wdM54455f.f60062c[i3]) {
                long jMo47439i = this.f53867a[i3].mo47439i();
                if (jMo47439i == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM53480f = Math.max(jMo47439i, jM53480f);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m47196f(final C4913rh c4913rh) {
        Looper looperM51268b = c4913rh.m51268b();
        if (looperM51268b.getThread().isAlive()) {
            this.f53883r.mo49374a(looperM51268b, null).mo48762a(new Runnable() { // from class: com.applovin.impl.vu
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59917b.m47184c(c4913rh);
                }
            });
        } else {
            AbstractC4791oc.m50452d("TAG", "Trying to send message on a dead thread.");
            c4913rh.m51265a(false);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m47197g(boolean z2) throws C5344z7 {
        this.f53856G = z2;
        if (!this.f53885t.m54448a(this.f53890y.f57229a, z2)) {
            m47186c(true);
        }
        m47156a(false);
    }

    /* JADX INFO: renamed from: h */
    private long m47198h() {
        return m47169b(this.f53890y.f57245q);
    }

    /* JADX INFO: renamed from: h */
    private boolean m47199h(boolean z2) {
        if (this.f53860K == 0) {
            return m47202k();
        }
        if (!z2) {
            return false;
        }
        C4796oh c4796oh = this.f53890y;
        if (!c4796oh.f57235g) {
            return true;
        }
        long jMo47111b = m47165a(c4796oh.f57229a, this.f53885t.m54454e().f60065f.f60647a) ? this.f53887v.mo47111b() : C16907C.TIME_UNSET;
        C5239wd c5239wdM54453d = this.f53885t.m54453d();
        return (c5239wdM54453d.m53484j() && c5239wdM54453d.f60065f.f60655i) || (c5239wdM54453d.f60065f.f60647a.m53832a() && !c5239wdM54453d.f60063d) || this.f53872g.mo47485a(m47198h(), this.f53881p.mo46657a().f57376a, this.f53853D, jMo47111b);
    }

    /* JADX INFO: renamed from: i */
    private boolean m47200i() {
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        if (!c5239wdM54455f.f60063d) {
            return false;
        }
        int i3 = 0;
        while (true) {
            InterfaceC4877qi[] interfaceC4877qiArr = this.f53867a;
            if (i3 >= interfaceC4877qiArr.length) {
                return true;
            }
            InterfaceC4877qi interfaceC4877qi = interfaceC4877qiArr[i3];
            InterfaceC4252cj interfaceC4252cj = c5239wdM54455f.f60062c[i3];
            if (interfaceC4877qi.mo47445o() != interfaceC4252cj || (interfaceC4252cj != null && !interfaceC4877qi.mo47440j() && !m47167a(interfaceC4877qi, c5239wdM54455f))) {
                return false;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m47201j() {
        C5239wd c5239wdM54453d = this.f53885t.m54453d();
        return (c5239wdM54453d == null || c5239wdM54453d.m53478e() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m47202k() {
        C5239wd c5239wdM54454e = this.f53885t.m54454e();
        long j3 = c5239wdM54454e.f60065f.f60651e;
        return c5239wdM54454e.f60063d && (j3 == C16907C.TIME_UNSET || this.f53890y.f57247s < j3 || !m47120E());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ Boolean m47203l() {
        return Boolean.valueOf(this.f53850A);
    }

    /* JADX INFO: renamed from: m */
    private void m47204m() {
        boolean zM47119D = m47119D();
        this.f53854E = zM47119D;
        if (zM47119D) {
            this.f53885t.m54453d().m53470a(this.f53862M);
        }
        m47123I();
    }

    /* JADX INFO: renamed from: n */
    private void m47205n() {
        this.f53891z.m47243a(this.f53890y);
        if (this.f53891z.f53901a) {
            this.f53884s.mo47246a(this.f53891z);
            this.f53891z = new e(this.f53890y);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m47206o() {
        C5313yd c5313ydM54443a;
        this.f53885t.m54445a(this.f53862M);
        if (this.f53885t.m54456h() && (c5313ydM54443a = this.f53885t.m54443a(this.f53862M, this.f53890y)) != null) {
            C5239wd c5239wdM54442a = this.f53885t.m54442a(this.f53869c, this.f53870d, this.f53872g.mo47487b(), this.f53886u, c5313ydM54443a, this.f53871f);
            c5239wdM54442a.f60060a.mo46159a(this, c5313ydM54443a.f60648b);
            if (this.f53885t.m54454e() == c5239wdM54442a) {
                m47181c(c5239wdM54442a.m53481g());
            }
            m47156a(false);
        }
        if (!this.f53854E) {
            m47204m();
        } else {
            this.f53854E = m47201j();
            m47123I();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m47207p() {
        boolean z2 = false;
        while (m47118C()) {
            if (z2) {
                m47205n();
            }
            C5239wd c5239wdM54454e = this.f53885t.m54454e();
            C5239wd c5239wdM54441a = this.f53885t.m54441a();
            C5313yd c5313yd = c5239wdM54441a.f60065f;
            InterfaceC4174ae.a aVar = c5313yd.f60647a;
            long j3 = c5313yd.f60648b;
            C4796oh c4796ohM47134a = m47134a(aVar, j3, c5313yd.f60649c, j3, true, 0);
            this.f53890y = c4796ohM47134a;
            AbstractC4370fo abstractC4370fo = c4796ohM47134a.f57229a;
            m47144a(abstractC4370fo, c5239wdM54441a.f60065f.f60647a, abstractC4370fo, c5239wdM54454e.f60065f.f60647a, C16907C.TIME_UNSET);
            m47117B();
            m47125K();
            z2 = true;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m47208q() {
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        if (c5239wdM54455f == null) {
            return;
        }
        int i3 = 0;
        if (c5239wdM54455f.m53477d() != null && !this.f53852C) {
            if (m47200i()) {
                if (c5239wdM54455f.m53477d().f60063d || this.f53862M >= c5239wdM54455f.m53477d().m53481g()) {
                    C5250wo c5250woM53483i = c5239wdM54455f.m53483i();
                    C5239wd c5239wdM54451b = this.f53885t.m54451b();
                    C5250wo c5250woM53483i2 = c5239wdM54451b.m53483i();
                    if (c5239wdM54451b.f60063d && c5239wdM54451b.f60060a.mo46171h() != C16907C.TIME_UNSET) {
                        m47189d(c5239wdM54451b.m53481g());
                        return;
                    }
                    for (int i4 = 0; i4 < this.f53867a.length; i4++) {
                        boolean zM53596a = c5250woM53483i.m53596a(i4);
                        boolean zM53596a2 = c5250woM53483i2.m53596a(i4);
                        if (zM53596a && !this.f53867a[i4].mo47441k()) {
                            boolean z2 = this.f53869c[i4].mo47435e() == -2;
                            C5096si c5096si = c5250woM53483i.f60143b[i4];
                            C5096si c5096si2 = c5250woM53483i2.f60143b[i4];
                            if (!zM53596a2 || !c5096si2.equals(c5096si) || z2) {
                                m47153a(this.f53867a[i4], c5239wdM54451b.m53481g());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!c5239wdM54455f.f60065f.f60655i && !this.f53852C) {
            return;
        }
        while (true) {
            InterfaceC4877qi[] interfaceC4877qiArr = this.f53867a;
            if (i3 >= interfaceC4877qiArr.length) {
                return;
            }
            InterfaceC4877qi interfaceC4877qi = interfaceC4877qiArr[i3];
            InterfaceC4252cj interfaceC4252cj = c5239wdM54455f.f60062c[i3];
            if (interfaceC4252cj != null && interfaceC4877qi.mo47445o() == interfaceC4252cj && interfaceC4877qi.mo47440j()) {
                long j3 = c5239wdM54455f.f60065f.f60651e;
                m47153a(interfaceC4877qi, (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? -9223372036854775807L : c5239wdM54455f.m53480f() + c5239wdM54455f.f60065f.f60651e);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m47209r() throws C5344z7 {
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        if (c5239wdM54455f == null || this.f53885t.m54454e() == c5239wdM54455f || c5239wdM54455f.f60066g || !m47215z()) {
            return;
        }
        m47188d();
    }

    /* JADX INFO: renamed from: s */
    private void m47210s() throws Throwable {
        m47147a(this.f53886u.m47604a(), true);
    }

    /* JADX INFO: renamed from: t */
    private void m47211t() {
        for (C5239wd c5239wdM54454e = this.f53885t.m54454e(); c5239wdM54454e != null; c5239wdM54454e = c5239wdM54454e.m53477d()) {
            for (InterfaceC4391g8 interfaceC4391g8 : c5239wdM54454e.m53483i().f60144c) {
                if (interfaceC4391g8 != null) {
                    interfaceC4391g8.mo47768j();
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private void m47212u() {
        for (C5239wd c5239wdM54454e = this.f53885t.m54454e(); c5239wdM54454e != null; c5239wdM54454e = c5239wdM54454e.m53477d()) {
            for (InterfaceC4391g8 interfaceC4391g8 : c5239wdM54454e.m53483i().f60144c) {
                if (interfaceC4391g8 != null) {
                    interfaceC4391g8.mo47769k();
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private void m47213w() {
        this.f53891z.m47242a(1);
        m47160a(false, false, false, true);
        this.f53872g.mo47491f();
        m47180c(this.f53890y.f57229a.m48074c() ? 4 : 2);
        this.f53886u.m47611a(this.f53873h.mo51421a());
        this.f53874i.mo48764c(2);
    }

    /* JADX INFO: renamed from: y */
    private void m47214y() {
        m47160a(true, false, true, false);
        this.f53872g.mo47490e();
        m47180c(1);
        this.f53875j.quit();
        synchronized (this) {
            this.f53850A = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: z */
    private boolean m47215z() {
        C5239wd c5239wdM54455f = this.f53885t.m54455f();
        C5250wo c5250woM53483i = c5239wdM54455f.m53483i();
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            InterfaceC4877qi[] interfaceC4877qiArr = this.f53867a;
            if (i3 >= interfaceC4877qiArr.length) {
                return !z2;
            }
            InterfaceC4877qi interfaceC4877qi = interfaceC4877qiArr[i3];
            if (m47187c(interfaceC4877qi)) {
                boolean z3 = interfaceC4877qi.mo47445o() != c5239wdM54455f.f60062c[i3];
                if (!c5250woM53483i.m53596a(i3) || z3) {
                    if (!interfaceC4877qi.mo47441k()) {
                        interfaceC4877qi.mo47431a(m47168a(c5250woM53483i.f60144c[i3]), c5239wdM54455f.f60062c[i3], c5239wdM54455f.m53481g(), c5239wdM54455f.m53480f());
                    } else if (interfaceC4877qi.mo46708c()) {
                        m47152a(interfaceC4877qi);
                    } else {
                        z2 = true;
                    }
                }
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: G */
    public void m47216G() {
        this.f53874i.mo48765d(6).mo48766a();
    }

    @Override // com.applovin.impl.C4323ee.d
    /* JADX INFO: renamed from: a */
    public void mo47217a() {
        this.f53874i.mo48764c(22);
    }

    /* JADX INFO: renamed from: a */
    public void m47218a(int i3) {
        this.f53874i.mo48755a(11, i3, 0).mo48766a();
    }

    /* JADX INFO: renamed from: a */
    public void m47219a(long j3) {
        this.f53866Q = j3;
    }

    /* JADX INFO: renamed from: a */
    public void m47220a(AbstractC4370fo abstractC4370fo, int i3, long j3) {
        this.f53874i.mo48757a(3, new h(abstractC4370fo, i3, j3)).mo48766a();
    }

    @Override // com.applovin.impl.C4389g6.a
    /* JADX INFO: renamed from: a */
    public void mo47221a(C4833ph c4833ph) {
        this.f53874i.mo48757a(16, c4833ph).mo48766a();
    }

    @Override // com.applovin.impl.C4913rh.a
    /* JADX INFO: renamed from: a */
    public synchronized void mo47223a(C4913rh c4913rh) {
        if (!this.f53850A && this.f53875j.isAlive()) {
            this.f53874i.mo48757a(14, c4913rh).mo48766a();
            return;
        }
        AbstractC4791oc.m50452d("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c4913rh.m51265a(false);
    }

    @Override // com.applovin.impl.InterfaceC5202vd.a
    /* JADX INFO: renamed from: a */
    public void mo47224a(InterfaceC5202vd interfaceC5202vd) {
        this.f53874i.mo48757a(8, interfaceC5202vd).mo48766a();
    }

    /* JADX INFO: renamed from: a */
    public void m47225a(List list, int i3, long j3, InterfaceC5245wj interfaceC5245wj) {
        this.f53874i.mo48757a(17, new b(list, interfaceC5245wj, i3, j3, null)).mo48766a();
    }

    /* JADX INFO: renamed from: a */
    public void m47226a(boolean z2, int i3) {
        this.f53874i.mo48755a(1, z2 ? 1 : 0, i3).mo48766a();
    }

    /* JADX INFO: renamed from: b */
    public void m47227b(int i3, int i4, InterfaceC5245wj interfaceC5245wj) {
        this.f53874i.mo48756a(20, i3, i4, interfaceC5245wj).mo48766a();
    }

    @Override // com.applovin.impl.InterfaceC4835pj.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo47222a(InterfaceC5202vd interfaceC5202vd) {
        this.f53874i.mo48757a(9, interfaceC5202vd).mo48766a();
    }

    /* JADX INFO: renamed from: f */
    public void m47229f(boolean z2) {
        this.f53874i.mo48755a(12, z2 ? 1 : 0, 0).mo48766a();
    }

    /* JADX INFO: renamed from: g */
    public Looper m47230g() {
        return this.f53876k;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        C5239wd c5239wdM54455f;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 0:
                    m47213w();
                    break;
                case 1:
                    m47157a(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m47179c();
                    break;
                case 3:
                    m47143a((h) message.obj);
                    break;
                case 4:
                    m47174b((C4833ph) message.obj);
                    break;
                case 5:
                    m47148a((C4512jj) message.obj);
                    break;
                case 6:
                    m47159a(false, true);
                    break;
                case 7:
                    m47214y();
                    return true;
                case 8:
                    m47185c((InterfaceC5202vd) message.obj);
                    break;
                case 9:
                    m47177b((InterfaceC5202vd) message.obj);
                    break;
                case 10:
                    m47116A();
                    break;
                case 11:
                    m47172b(message.arg1);
                    break;
                case 12:
                    m47197g(message.arg1 != 0);
                    break;
                case 13:
                    m47158a(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m47190d((C4913rh) message.obj);
                    break;
                case 15:
                    m47196f((C4913rh) message.obj);
                    break;
                case 16:
                    m47150a((C4833ph) message.obj, false);
                    break;
                case 17:
                    m47140a((b) message.obj);
                    break;
                case 18:
                    m47141a((b) message.obj, message.arg1);
                    break;
                case 19:
                    AbstractC4241c8.m46799a(message.obj);
                    m47142a((c) null);
                    break;
                case 20:
                    m47137a(message.arg1, message.arg2, (InterfaceC5245wj) message.obj);
                    break;
                case 21:
                    m47154a((InterfaceC5245wj) message.obj);
                    break;
                case 22:
                    m47210s();
                    break;
                case 23:
                    m47194e(message.arg1 != 0);
                    break;
                case 24:
                    m47191d(message.arg1 == 1);
                    break;
                case 25:
                    m47171b();
                    break;
                default:
                    return false;
            }
        } catch (C4250ch e3) {
            int i4 = e3.f53620b;
            if (i4 == 1) {
                i3 = e3.f53619a ? 3001 : 3003;
            } else if (i4 == 4) {
                i3 = e3.f53619a ? 3002 : 3004;
            }
            m47155a(e3, i3);
        } catch (C4462i5 e4) {
            m47155a(e4, e4.f55106a);
        } catch (InterfaceC5306y6.a e5) {
            m47155a(e5, e5.f60626a);
        } catch (C5344z7 e6) {
            e = e6;
            if (e.f60849d == 1 && (c5239wdM54455f = this.f53885t.m54455f()) != null) {
                e = e.m54408a(c5239wdM54455f.f60065f.f60647a);
            }
            if (e.f60855k && this.f53865P == null) {
                AbstractC4791oc.m50451c("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f53865P = e;
                InterfaceC4467ia interfaceC4467ia = this.f53874i;
                interfaceC4467ia.mo48761a(interfaceC4467ia.mo48757a(25, e));
            } else {
                C5344z7 c5344z7 = this.f53865P;
                if (c5344z7 != null) {
                    c5344z7.addSuppressed(e);
                    e = this.f53865P;
                }
                AbstractC4791oc.m50446a("ExoPlayerImplInternal", "Playback error", e);
                m47159a(true, false);
                this.f53890y = this.f53890y.m50569a(e);
            }
        } catch (IOException e7) {
            m47155a(e7, 2000);
        } catch (RuntimeException e8) {
            C5344z7 c5344z7M54404a = C5344z7.m54404a(e8, ((e8 instanceof IllegalStateException) || (e8 instanceof IllegalArgumentException)) ? 1004 : 1000);
            AbstractC4791oc.m50446a("ExoPlayerImplInternal", "Playback error", c5344z7M54404a);
            m47159a(true, false);
            this.f53890y = this.f53890y.m50569a(c5344z7M54404a);
        }
        m47205n();
        return true;
    }

    /* JADX INFO: renamed from: v */
    public void m47231v() {
        this.f53874i.mo48765d(0).mo48766a();
    }

    /* JADX INFO: renamed from: x */
    public synchronized boolean m47232x() {
        if (!this.f53850A && this.f53875j.isAlive()) {
            this.f53874i.mo48764c(7);
            m47139a(new Supplier() { // from class: com.applovin.impl.uu
                @Override // com.applovin.exoplayer2.common.base.Supplier
                public final Object get() {
                    return this.f59769b.m47203l();
                }
            }, this.f53888w);
            return this.f53850A;
        }
        return true;
    }
}
