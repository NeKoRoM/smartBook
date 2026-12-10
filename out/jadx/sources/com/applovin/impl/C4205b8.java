package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.applovin.impl.b8 */
/* JADX INFO: loaded from: classes5.dex */
final class C4205b8 extends AbstractC4274d2 {

    /* JADX INFO: renamed from: A */
    private C4512jj f53257A;

    /* JADX INFO: renamed from: B */
    private InterfaceC5245wj f53258B;

    /* JADX INFO: renamed from: C */
    private boolean f53259C;

    /* JADX INFO: renamed from: D */
    private InterfaceC4876qh.b f53260D;

    /* JADX INFO: renamed from: E */
    private C5165ud f53261E;

    /* JADX INFO: renamed from: F */
    private C5165ud f53262F;

    /* JADX INFO: renamed from: G */
    private C4796oh f53263G;

    /* JADX INFO: renamed from: H */
    private int f53264H;

    /* JADX INFO: renamed from: I */
    private int f53265I;

    /* JADX INFO: renamed from: J */
    private long f53266J;

    /* JADX INFO: renamed from: b */
    final C5250wo f53267b;

    /* JADX INFO: renamed from: c */
    final InterfaceC4876qh.b f53268c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4877qi[] f53269d;

    /* JADX INFO: renamed from: e */
    private final AbstractC5213vo f53270e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC4467ia f53271f;

    /* JADX INFO: renamed from: g */
    private final C4280d8.f f53272g;

    /* JADX INFO: renamed from: h */
    private final C4280d8 f53273h;

    /* JADX INFO: renamed from: i */
    private final C4395gc f53274i;

    /* JADX INFO: renamed from: j */
    private final CopyOnWriteArraySet f53275j;

    /* JADX INFO: renamed from: k */
    private final AbstractC4370fo.b f53276k;

    /* JADX INFO: renamed from: l */
    private final List f53277l;

    /* JADX INFO: renamed from: m */
    private final boolean f53278m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC4247ce f53279n;

    /* JADX INFO: renamed from: o */
    private final C4896r0 f53280o;

    /* JADX INFO: renamed from: p */
    private final Looper f53281p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC5301y1 f53282q;

    /* JADX INFO: renamed from: r */
    private final long f53283r;

    /* JADX INFO: renamed from: s */
    private final long f53284s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC4570l3 f53285t;

    /* JADX INFO: renamed from: u */
    private int f53286u;

    /* JADX INFO: renamed from: v */
    private boolean f53287v;

    /* JADX INFO: renamed from: w */
    private int f53288w;

    /* JADX INFO: renamed from: x */
    private int f53289x;

    /* JADX INFO: renamed from: y */
    private boolean f53290y;

    /* JADX INFO: renamed from: z */
    private int f53291z;

    /* JADX INFO: renamed from: com.applovin.impl.b8$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class a implements InterfaceC4286de {

        /* JADX INFO: renamed from: a */
        private final Object f53292a;

        /* JADX INFO: renamed from: b */
        private AbstractC4370fo f53293b;

        public a(Object obj, AbstractC4370fo abstractC4370fo) {
            this.f53292a = obj;
            this.f53293b = abstractC4370fo;
        }

        @Override // com.applovin.impl.InterfaceC4286de
        /* JADX INFO: renamed from: a */
        public Object mo46517a() {
            return this.f53292a;
        }

        @Override // com.applovin.impl.InterfaceC4286de
        /* JADX INFO: renamed from: b */
        public AbstractC4370fo mo46518b() {
            return this.f53293b;
        }
    }

    public C4205b8(InterfaceC4877qi[] interfaceC4877qiArr, AbstractC5213vo abstractC5213vo, InterfaceC4247ce interfaceC4247ce, InterfaceC4542kc interfaceC4542kc, InterfaceC5301y1 interfaceC5301y1, C4896r0 c4896r0, boolean z2, C4512jj c4512jj, long j3, long j4, InterfaceC4505jc interfaceC4505jc, long j5, boolean z3, InterfaceC4570l3 interfaceC4570l3, Looper looper, InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.b bVar) {
        AbstractC4791oc.m50450c("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.15.1] [" + AbstractC5288xp.f60491e + C14170v8.i.f104248e);
        AbstractC4198b1.m46369b(interfaceC4877qiArr.length > 0);
        this.f53269d = (InterfaceC4877qi[]) AbstractC4198b1.m46363a(interfaceC4877qiArr);
        this.f53270e = (AbstractC5213vo) AbstractC4198b1.m46363a(abstractC5213vo);
        this.f53279n = interfaceC4247ce;
        this.f53282q = interfaceC5301y1;
        this.f53280o = c4896r0;
        this.f53278m = z2;
        this.f53257A = c4512jj;
        this.f53283r = j3;
        this.f53284s = j4;
        this.f53259C = z3;
        this.f53281p = looper;
        this.f53285t = interfaceC4570l3;
        this.f53286u = 0;
        final InterfaceC4876qh interfaceC4876qh2 = interfaceC4876qh != null ? interfaceC4876qh : this;
        this.f53274i = new C4395gc(looper, interfaceC4570l3, new C4395gc.b() { // from class: com.applovin.impl.jt
            @Override // com.applovin.impl.C4395gc.b
            /* JADX INFO: renamed from: a */
            public final void mo47773a(Object obj, C4128a9 c4128a9) {
                C4205b8.m46426a(interfaceC4876qh2, (InterfaceC4876qh.c) obj, c4128a9);
            }
        });
        this.f53275j = new CopyOnWriteArraySet();
        this.f53277l = new ArrayList();
        this.f53258B = new InterfaceC5245wj.a(0);
        C5250wo c5250wo = new C5250wo(new C5096si[interfaceC4877qiArr.length], new InterfaceC4391g8[interfaceC4877qiArr.length], null);
        this.f53267b = c5250wo;
        this.f53276k = new AbstractC4370fo.b();
        InterfaceC4876qh.b bVarM50867a = new InterfaceC4876qh.b.a().m50866a(1, 2, 12, 13, 14, 15, 16, 17, 18, 19).m50864a(28, abstractC5213vo.mo49406b()).m50865a(bVar).m50867a();
        this.f53268c = bVarM50867a;
        this.f53260D = new InterfaceC4876qh.b.a().m50865a(bVarM50867a).m50863a(3).m50863a(9).m50867a();
        C5165ud c5165ud = C5165ud.f59501H;
        this.f53261E = c5165ud;
        this.f53262F = c5165ud;
        this.f53264H = -1;
        this.f53271f = interfaceC4570l3.mo49374a(looper, null);
        C4280d8.f fVar = new C4280d8.f() { // from class: com.applovin.impl.kt
            @Override // com.applovin.impl.C4280d8.f
            /* JADX INFO: renamed from: a */
            public final void mo47246a(C4280d8.e eVar) {
                this.f55909a.m46437c(eVar);
            }
        };
        this.f53272g = fVar;
        this.f53263G = C4796oh.m50563a(c5250wo);
        if (c4896r0 != null) {
            c4896r0.m51058a(interfaceC4876qh2, looper);
            mo46491b((InterfaceC4876qh.e) c4896r0);
            interfaceC5301y1.mo51422a(new Handler(looper), c4896r0);
        }
        this.f53273h = new C4280d8(interfaceC4877qiArr, abstractC5213vo, c5250wo, interfaceC4542kc, interfaceC5301y1, this.f53286u, this.f53287v, c4896r0, c4512jj, interfaceC4505jc, j5, z3, looper, interfaceC4570l3, fVar);
    }

    /* JADX INFO: renamed from: R */
    private AbstractC4370fo m46405R() {
        return new C5095sh(this.f53277l, this.f53258B);
    }

    /* JADX INFO: renamed from: U */
    private int m46408U() {
        if (this.f53263G.f57229a.m48074c()) {
            return this.f53264H;
        }
        C4796oh c4796oh = this.f53263G;
        return c4796oh.f57229a.mo46329a(c4796oh.f57230b.f60422a, this.f53276k).f54486c;
    }

    /* JADX INFO: renamed from: X */
    private void m46409X() {
        InterfaceC4876qh.b bVar = this.f53260D;
        InterfaceC4876qh.b bVarM47054a = m47054a(this.f53268c);
        this.f53260D = bVarM47054a;
        if (bVarM47054a.equals(bVar)) {
            return;
        }
        this.f53274i.m48252a(13, new C4395gc.a() { // from class: com.applovin.impl.nt
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                this.f57028a.m46444d((InterfaceC4876qh.c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private long m46410a(AbstractC4370fo abstractC4370fo, InterfaceC4174ae.a aVar, long j3) {
        abstractC4370fo.mo46329a(aVar.f60422a, this.f53276k);
        return j3 + this.f53276k.m48093e();
    }

    /* JADX INFO: renamed from: a */
    private long m46411a(C4796oh c4796oh) {
        if (c4796oh.f57229a.m48074c()) {
            return AbstractC5117t2.m52559a(this.f53266J);
        }
        return c4796oh.f57230b.m53832a() ? c4796oh.f57247s : m46410a(c4796oh.f57229a, c4796oh.f57230b, c4796oh.f57247s);
    }

    /* JADX INFO: renamed from: a */
    private Pair m46412a(AbstractC4370fo abstractC4370fo, int i3, long j3) {
        if (abstractC4370fo.m48074c()) {
            this.f53264H = i3;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = 0;
            }
            this.f53266J = j3;
            this.f53265I = 0;
            return null;
        }
        if (i3 == -1 || i3 >= abstractC4370fo.mo48072b()) {
            i3 = abstractC4370fo.mo46327a(this.f53287v);
            j3 = abstractC4370fo.m48071a(i3, this.f53781a).m48102b();
        }
        return abstractC4370fo.m48068a(this.f53781a, this.f53276k, i3, AbstractC5117t2.m52559a(j3));
    }

    /* JADX INFO: renamed from: a */
    private Pair m46413a(AbstractC4370fo abstractC4370fo, AbstractC4370fo abstractC4370fo2) {
        long jMo46499g = mo46499g();
        if (abstractC4370fo.m48074c() || abstractC4370fo2.m48074c()) {
            boolean z2 = !abstractC4370fo.m48074c() && abstractC4370fo2.m48074c();
            int iM46408U = z2 ? -1 : m46408U();
            if (z2) {
                jMo46499g = -9223372036854775807L;
            }
            return m46412a(abstractC4370fo2, iM46408U, jMo46499g);
        }
        Pair pairM48068a = abstractC4370fo.m48068a(this.f53781a, this.f53276k, mo46512t(), AbstractC5117t2.m52559a(jMo46499g));
        Object obj = ((Pair) AbstractC5288xp.m53932a(pairM48068a)).first;
        if (abstractC4370fo2.mo46326a(obj) != -1) {
            return pairM48068a;
        }
        Object objM47135a = C4280d8.m47135a(this.f53781a, this.f53276k, this.f53286u, this.f53287v, obj, abstractC4370fo, abstractC4370fo2);
        if (objM47135a == null) {
            return m46412a(abstractC4370fo2, -1, C16907C.TIME_UNSET);
        }
        abstractC4370fo2.mo46329a(objM47135a, this.f53276k);
        int i3 = this.f53276k.f54486c;
        return m46412a(abstractC4370fo2, i3, abstractC4370fo2.m48071a(i3, this.f53781a).m48102b());
    }

    /* JADX INFO: renamed from: a */
    private Pair m46414a(C4796oh c4796oh, C4796oh c4796oh2, boolean z2, int i3, boolean z3) {
        AbstractC4370fo abstractC4370fo = c4796oh2.f57229a;
        AbstractC4370fo abstractC4370fo2 = c4796oh.f57229a;
        if (abstractC4370fo2.m48074c() && abstractC4370fo.m48074c()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i4 = 3;
        if (abstractC4370fo2.m48074c() != abstractC4370fo.m48074c()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (abstractC4370fo.m48071a(abstractC4370fo.mo46329a(c4796oh2.f57230b.f60422a, this.f53276k).f54486c, this.f53781a).f54499a.equals(abstractC4370fo2.m48071a(abstractC4370fo2.mo46329a(c4796oh.f57230b.f60422a, this.f53276k).f54486c, this.f53781a).f54499a)) {
            return (z2 && i3 == 0 && c4796oh2.f57230b.f60425d < c4796oh.f57230b.f60425d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        }
        if (z2 && i3 == 0) {
            i4 = 1;
        } else if (z2 && i3 == 1) {
            i4 = 2;
        } else if (!z3) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i4));
    }

    /* JADX INFO: renamed from: a */
    private C4796oh m46415a(int i3, int i4) {
        AbstractC4198b1.m46366a(i3 >= 0 && i4 >= i3 && i4 <= this.f53277l.size());
        int iMo46512t = mo46512t();
        AbstractC4370fo abstractC4370foMo46506n = mo46506n();
        int size = this.f53277l.size();
        this.f53288w++;
        m46432b(i3, i4);
        AbstractC4370fo abstractC4370foM46405R = m46405R();
        C4796oh c4796ohM46416a = m46416a(this.f53263G, abstractC4370foM46405R, m46413a(abstractC4370foMo46506n, abstractC4370foM46405R));
        int i5 = c4796ohM46416a.f57233e;
        if (i5 != 1 && i5 != 4 && i3 < i4 && i4 == size && iMo46512t >= c4796ohM46416a.f57229a.mo48072b()) {
            c4796ohM46416a = c4796ohM46416a.m50564a(4);
        }
        this.f53273h.m47227b(i3, i4, this.f53258B);
        return c4796ohM46416a;
    }

    /* JADX INFO: renamed from: a */
    private C4796oh m46416a(C4796oh c4796oh, AbstractC4370fo abstractC4370fo, Pair pair) {
        C4796oh c4796ohM50566a;
        AbstractC4198b1.m46366a(abstractC4370fo.m48074c() || pair != null);
        AbstractC4370fo abstractC4370fo2 = c4796oh.f57229a;
        C4796oh c4796ohM50567a = c4796oh.m50567a(abstractC4370fo);
        if (abstractC4370fo.m48074c()) {
            InterfaceC4174ae.a aVarM50562a = C4796oh.m50562a();
            long jM52559a = AbstractC5117t2.m52559a(this.f53266J);
            C4796oh c4796ohM50565a = c4796ohM50567a.m50566a(aVarM50562a, jM52559a, jM52559a, jM52559a, 0L, C4840po.f57407d, this.f53267b, AbstractC4283db.m47271h()).m50565a(aVarM50562a);
            c4796ohM50565a.f57245q = c4796ohM50565a.f57247s;
            return c4796ohM50565a;
        }
        Object obj = c4796ohM50567a.f57230b.f60422a;
        boolean zEquals = obj.equals(((Pair) AbstractC5288xp.m53932a(pair)).first);
        InterfaceC4174ae.a aVar = !zEquals ? new InterfaceC4174ae.a(pair.first) : c4796ohM50567a.f57230b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM52559a2 = AbstractC5117t2.m52559a(mo46499g());
        if (!abstractC4370fo2.m48074c()) {
            jM52559a2 -= abstractC4370fo2.mo46329a(obj, this.f53276k).m48093e();
        }
        if (!zEquals || jLongValue < jM52559a2) {
            AbstractC4198b1.m46369b(!aVar.m53832a());
            C4796oh c4796ohM50565a2 = c4796ohM50567a.m50566a(r0, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? C4840po.f57407d : c4796ohM50567a.f57236h, !zEquals ? this.f53267b : c4796ohM50567a.f57237i, !zEquals ? AbstractC4283db.m47271h() : c4796ohM50567a.f57238j).m50565a(aVar);
            c4796ohM50565a2.f57245q = jLongValue;
            return c4796ohM50565a2;
        }
        if (jLongValue == jM52559a2) {
            int iMo46326a = abstractC4370fo.mo46326a(c4796ohM50567a.f57239k.f60422a);
            if (iMo46326a != -1 && abstractC4370fo.m48070a(iMo46326a, this.f53276k).f54486c == abstractC4370fo.mo46329a(aVar.f60422a, this.f53276k).f54486c) {
                return c4796ohM50567a;
            }
            abstractC4370fo.mo46329a(aVar.f60422a, this.f53276k);
            long jM48082a = aVar.m53832a() ? this.f53276k.m48082a(aVar.f60423b, aVar.f60424c) : this.f53276k.f54487d;
            c4796ohM50566a = c4796ohM50567a.m50566a(aVar, c4796ohM50567a.f57247s, c4796ohM50567a.f57247s, c4796ohM50567a.f57232d, jM48082a - c4796ohM50567a.f57247s, c4796ohM50567a.f57236h, c4796ohM50567a.f57237i, c4796ohM50567a.f57238j).m50565a(aVar);
            c4796ohM50566a.f57245q = jM48082a;
        } else {
            AbstractC4198b1.m46369b(!aVar.m53832a());
            long jMax = Math.max(0L, c4796ohM50567a.f57246r - (jLongValue - jM52559a2));
            long j3 = c4796ohM50567a.f57245q;
            if (c4796ohM50567a.f57239k.equals(c4796ohM50567a.f57230b)) {
                j3 = jLongValue + jMax;
            }
            c4796ohM50566a = c4796ohM50567a.m50566a(aVar, jLongValue, jLongValue, jLongValue, jMax, c4796ohM50567a.f57236h, c4796ohM50567a.f57237i, c4796ohM50567a.f57238j);
            c4796ohM50566a.f57245q = j3;
        }
        return c4796ohM50566a;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4876qh.f m46417a(int i3, C4796oh c4796oh, int i4) {
        int i5;
        Object obj;
        C4946sd c4946sd;
        Object obj2;
        int i6;
        long jM46431b;
        long jM48082a;
        long jM46431b2;
        long j3;
        AbstractC4370fo.b bVar = new AbstractC4370fo.b();
        if (c4796oh.f57229a.m48074c()) {
            i5 = i4;
            obj = null;
            c4946sd = null;
            obj2 = null;
            i6 = -1;
        } else {
            Object obj3 = c4796oh.f57230b.f60422a;
            c4796oh.f57229a.mo46329a(obj3, bVar);
            int i7 = bVar.f54486c;
            int iMo46326a = c4796oh.f57229a.mo46326a(obj3);
            Object obj4 = c4796oh.f57229a.m48071a(i7, this.f53781a).f54499a;
            c4946sd = this.f53781a.f54501c;
            obj2 = obj3;
            i6 = iMo46326a;
            obj = obj4;
            i5 = i7;
        }
        if (i3 == 0) {
            jM46431b = bVar.f54488f + bVar.f54487d;
            if (c4796oh.f57230b.m53832a()) {
                InterfaceC4174ae.a aVar = c4796oh.f57230b;
                jM48082a = bVar.m48082a(aVar.f60423b, aVar.f60424c);
                jM46431b2 = m46431b(c4796oh);
                long j4 = jM46431b2;
                j3 = jM48082a;
                jM46431b = j4;
            } else {
                if (c4796oh.f57230b.f60426e != -1 && this.f53263G.f57230b.m53832a()) {
                    jM46431b = m46431b(this.f53263G);
                }
                j3 = jM46431b;
            }
        } else if (c4796oh.f57230b.m53832a()) {
            jM48082a = c4796oh.f57247s;
            jM46431b2 = m46431b(c4796oh);
            long j5 = jM46431b2;
            j3 = jM48082a;
            jM46431b = j5;
        } else {
            jM46431b = bVar.f54488f + c4796oh.f57247s;
            j3 = jM46431b;
        }
        long jM52560b = AbstractC5117t2.m52560b(j3);
        long jM52560b2 = AbstractC5117t2.m52560b(jM46431b);
        InterfaceC4174ae.a aVar2 = c4796oh.f57230b;
        return new InterfaceC4876qh.f(obj, i5, c4946sd, obj2, i6, jM52560b, jM52560b2, aVar2.f60423b, aVar2.f60424c);
    }

    /* JADX INFO: renamed from: a */
    private List m46418a(int i3, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            C4323ee.c cVar = new C4323ee.c((InterfaceC4174ae) list.get(i4), this.f53278m);
            arrayList.add(cVar);
            this.f53277l.add(i4 + i3, new a(cVar.f54238b, cVar.f54237a.m53455i()));
        }
        this.f53258B = this.f53258B.mo53512b(i3, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46420a(int i3, InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, InterfaceC4876qh.c cVar) {
        cVar.mo45552e(i3);
        cVar.mo45533a(fVar, fVar2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m46433b(C4280d8.e eVar) {
        long j3;
        boolean z2;
        long jM46410a;
        int i3 = this.f53288w - eVar.f53903c;
        this.f53288w = i3;
        boolean z3 = true;
        if (eVar.f53904d) {
            this.f53289x = eVar.f53905e;
            this.f53290y = true;
        }
        if (eVar.f53906f) {
            this.f53291z = eVar.f53907g;
        }
        if (i3 == 0) {
            AbstractC4370fo abstractC4370fo = eVar.f53902b.f57229a;
            if (!this.f53263G.f57229a.m48074c() && abstractC4370fo.m48074c()) {
                this.f53264H = -1;
                this.f53266J = 0L;
                this.f53265I = 0;
            }
            if (!abstractC4370fo.m48074c()) {
                List listM52514d = ((C5095sh) abstractC4370fo).m52514d();
                AbstractC4198b1.m46369b(listM52514d.size() == this.f53277l.size());
                for (int i4 = 0; i4 < listM52514d.size(); i4++) {
                    ((a) this.f53277l.get(i4)).f53293b = (AbstractC4370fo) listM52514d.get(i4);
                }
            }
            if (this.f53290y) {
                if (eVar.f53902b.f57230b.equals(this.f53263G.f57230b) && eVar.f53902b.f57232d == this.f53263G.f57247s) {
                    z3 = false;
                }
                if (z3) {
                    if (abstractC4370fo.m48074c() || eVar.f53902b.f57230b.m53832a()) {
                        jM46410a = eVar.f53902b.f57232d;
                    } else {
                        C4796oh c4796oh = eVar.f53902b;
                        jM46410a = m46410a(abstractC4370fo, c4796oh.f57230b, c4796oh.f57232d);
                    }
                    j3 = jM46410a;
                } else {
                    j3 = -9223372036854775807L;
                }
                z2 = z3;
            } else {
                j3 = -9223372036854775807L;
                z2 = false;
            }
            this.f53290y = false;
            m46422a(eVar.f53902b, 1, this.f53291z, false, z2, this.f53289x, j3, -1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m46422a(final C4796oh c4796oh, final int i3, final int i4, boolean z2, boolean z3, final int i5, long j3, int i6) {
        C4796oh c4796oh2 = this.f53263G;
        this.f53263G = c4796oh;
        Pair pairM46414a = m46414a(c4796oh, c4796oh2, z3, i5, !c4796oh2.f57229a.equals(c4796oh.f57229a));
        boolean zBooleanValue = ((Boolean) pairM46414a.first).booleanValue();
        final int iIntValue = ((Integer) pairM46414a.second).intValue();
        C5165ud c5165udM52971a = this.f53261E;
        final C4946sd c4946sd = null;
        if (zBooleanValue) {
            if (!c4796oh.f57229a.m48074c()) {
                c4946sd = c4796oh.f57229a.m48071a(c4796oh.f57229a.mo46329a(c4796oh.f57230b.f60422a, this.f53276k).f54486c, this.f53781a).f54501c;
            }
            c5165udM52971a = c4946sd != null ? c4946sd.f58003d : C5165ud.f59501H;
        }
        if (!c4796oh2.f57238j.equals(c4796oh.f57238j)) {
            c5165udM52971a = c5165udM52971a.m52929a().m52968a(c4796oh.f57238j).m52971a();
        }
        boolean zEquals = c5165udM52971a.equals(this.f53261E);
        this.f53261E = c5165udM52971a;
        if (!c4796oh2.f57229a.equals(c4796oh.f57229a)) {
            this.f53274i.m48252a(0, new C4395gc.a() { // from class: com.applovin.impl.qt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46434b(c4796oh, i3, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (z3) {
            final InterfaceC4876qh.f fVarM46417a = m46417a(i5, c4796oh2, i6);
            final InterfaceC4876qh.f fVarM46441d = m46441d(j3);
            this.f53274i.m48252a(11, new C4395gc.a() { // from class: com.applovin.impl.wt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46420a(i5, fVarM46417a, fVarM46441d, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f53274i.m48252a(1, new C4395gc.a() { // from class: com.applovin.impl.xt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    ((InterfaceC4876qh.c) obj).mo45535a(c4946sd, iIntValue);
                }
            });
        }
        if (c4796oh2.f57234f != c4796oh.f57234f) {
            this.f53274i.m48252a(10, new C4395gc.a() { // from class: com.applovin.impl.bt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46424a(c4796oh, (InterfaceC4876qh.c) obj);
                }
            });
            if (c4796oh.f57234f != null) {
                this.f53274i.m48252a(10, new C4395gc.a() { // from class: com.applovin.impl.ct
                    @Override // com.applovin.impl.C4395gc.a
                    /* JADX INFO: renamed from: a */
                    public final void mo45758a(Object obj) {
                        C4205b8.m46435b(c4796oh, (InterfaceC4876qh.c) obj);
                    }
                });
            }
        }
        C5250wo c5250wo = c4796oh2.f57237i;
        C5250wo c5250wo2 = c4796oh.f57237i;
        if (c5250wo != c5250wo2) {
            this.f53270e.mo51496a(c5250wo2.f60145d);
            final C5139to c5139to = new C5139to(c4796oh.f57237i.f60144c);
            this.f53274i.m48252a(2, new C4395gc.a() { // from class: com.applovin.impl.dt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46425a(c4796oh, c5139to, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (!zEquals) {
            final C5165ud c5165ud = this.f53261E;
            this.f53274i.m48252a(14, new C4395gc.a() { // from class: com.applovin.impl.et
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    ((InterfaceC4876qh.c) obj).mo45536a(c5165ud);
                }
            });
        }
        if (c4796oh2.f57235g != c4796oh.f57235g) {
            this.f53274i.m48252a(3, new C4395gc.a() { // from class: com.applovin.impl.ft
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46438c(c4796oh, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (c4796oh2.f57233e != c4796oh.f57233e || c4796oh2.f57240l != c4796oh.f57240l) {
            this.f53274i.m48252a(-1, new C4395gc.a() { // from class: com.applovin.impl.gt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46442d(c4796oh, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (c4796oh2.f57233e != c4796oh.f57233e) {
            this.f53274i.m48252a(4, new C4395gc.a() { // from class: com.applovin.impl.ht
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46445e(c4796oh, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (c4796oh2.f57240l != c4796oh.f57240l) {
            this.f53274i.m48252a(5, new C4395gc.a() { // from class: com.applovin.impl.rt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46423a(c4796oh, i4, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (c4796oh2.f57241m != c4796oh.f57241m) {
            this.f53274i.m48252a(6, new C4395gc.a() { // from class: com.applovin.impl.st
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46446f(c4796oh, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (m46440c(c4796oh2) != m46440c(c4796oh)) {
            this.f53274i.m48252a(7, new C4395gc.a() { // from class: com.applovin.impl.tt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46447g(c4796oh, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (!c4796oh2.f57242n.equals(c4796oh.f57242n)) {
            this.f53274i.m48252a(12, new C4395gc.a() { // from class: com.applovin.impl.ut
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46448h(c4796oh, (InterfaceC4876qh.c) obj);
                }
            });
        }
        if (z2) {
            this.f53274i.m48252a(-1, new C4395gc.a() { // from class: com.applovin.impl.vt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    ((InterfaceC4876qh.c) obj).mo45541b();
                }
            });
        }
        m46409X();
        this.f53274i.m48251a();
        if (c4796oh2.f57243o != c4796oh.f57243o) {
            Iterator it = this.f53275j.iterator();
            while (it.hasNext()) {
                ((InterfaceC4127a8) it.next()).mo45821f(c4796oh.f57243o);
            }
        }
        if (c4796oh2.f57244p != c4796oh.f57244p) {
            Iterator it2 = this.f53275j.iterator();
            while (it2.hasNext()) {
                ((InterfaceC4127a8) it2.next()).mo45822g(c4796oh.f57244p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46423a(C4796oh c4796oh, int i3, InterfaceC4876qh.c cVar) {
        cVar.mo45540a(c4796oh.f57240l, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46424a(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45544b(c4796oh.f57234f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46425a(C4796oh c4796oh, C5139to c5139to, InterfaceC4876qh.c cVar) {
        cVar.mo45530a(c4796oh.f57236h, c5139to);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46426a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.c cVar, C4128a9 c4128a9) {
        cVar.mo45534a(interfaceC4876qh, new InterfaceC4876qh.d(c4128a9));
    }

    /* JADX INFO: renamed from: a */
    private void m46429a(List list, int i3, long j3, boolean z2) {
        int i4;
        long j4;
        int iM46408U = m46408U();
        long currentPosition = getCurrentPosition();
        this.f53288w++;
        if (!this.f53277l.isEmpty()) {
            m46432b(0, this.f53277l.size());
        }
        List listM46418a = m46418a(0, list);
        AbstractC4370fo abstractC4370foM46405R = m46405R();
        if (!abstractC4370foM46405R.m48074c() && i3 >= abstractC4370foM46405R.mo48072b()) {
            throw new C4130ab(abstractC4370foM46405R, i3, j3);
        }
        if (z2) {
            int iMo46327a = abstractC4370foM46405R.mo46327a(this.f53287v);
            j4 = C16907C.TIME_UNSET;
            i4 = iMo46327a;
        } else if (i3 == -1) {
            i4 = iM46408U;
            j4 = currentPosition;
        } else {
            i4 = i3;
            j4 = j3;
        }
        C4796oh c4796ohM46416a = m46416a(this.f53263G, abstractC4370foM46405R, m46412a(abstractC4370foM46405R, i4, j4));
        int i5 = c4796ohM46416a.f57233e;
        if (i4 != -1 && i5 != 1) {
            i5 = (abstractC4370foM46405R.m48074c() || i4 >= abstractC4370foM46405R.mo48072b()) ? 4 : 2;
        }
        C4796oh c4796ohM50564a = c4796ohM46416a.m50564a(i5);
        this.f53273h.m47225a(listM46418a, i4, AbstractC5117t2.m52559a(j4), this.f53258B);
        m46422a(c4796ohM50564a, 0, 1, false, (this.f53263G.f57230b.f60422a.equals(c4796ohM50564a.f57230b.f60422a) || this.f53263G.f57229a.m48074c()) ? false : true, 4, m46411a(c4796ohM50564a), -1);
    }

    /* JADX INFO: renamed from: b */
    private static long m46431b(C4796oh c4796oh) {
        AbstractC4370fo.d dVar = new AbstractC4370fo.d();
        AbstractC4370fo.b bVar = new AbstractC4370fo.b();
        c4796oh.f57229a.mo46329a(c4796oh.f57230b.f60422a, bVar);
        return c4796oh.f57231c == C16907C.TIME_UNSET ? c4796oh.f57229a.m48071a(bVar.f54486c, dVar).m48103c() : bVar.m48093e() + c4796oh.f57231c;
    }

    /* JADX INFO: renamed from: b */
    private void m46432b(int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            this.f53277l.remove(i5);
        }
        this.f53258B = this.f53258B.mo53509a(i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m46434b(C4796oh c4796oh, int i3, InterfaceC4876qh.c cVar) {
        cVar.mo45527a(c4796oh.f57229a, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m46435b(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45528a(c4796oh.f57234f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m46436b(InterfaceC4876qh.c cVar) {
        cVar.mo45536a(this.f53261E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m46437c(final C4280d8.e eVar) {
        this.f53271f.mo48762a(new Runnable() { // from class: com.applovin.impl.ot
            @Override // java.lang.Runnable
            public final void run() {
                this.f57312b.m46433b(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m46438c(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45553e(c4796oh.f57235g);
        cVar.mo45549c(c4796oh.f57235g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m46439c(InterfaceC4876qh.c cVar) {
        cVar.mo45528a(C5344z7.m54404a(new C4354f8(1), 1003));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m46440c(C4796oh c4796oh) {
        return c4796oh.f57233e == 3 && c4796oh.f57240l && c4796oh.f57241m == 0;
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC4876qh.f m46441d(long j3) {
        Object obj;
        C4946sd c4946sd;
        Object obj2;
        int iMo46326a;
        int iMo46512t = mo46512t();
        if (this.f53263G.f57229a.m48074c()) {
            obj = null;
            c4946sd = null;
            obj2 = null;
            iMo46326a = -1;
        } else {
            C4796oh c4796oh = this.f53263G;
            Object obj3 = c4796oh.f57230b.f60422a;
            c4796oh.f57229a.mo46329a(obj3, this.f53276k);
            iMo46326a = this.f53263G.f57229a.mo46326a(obj3);
            obj2 = obj3;
            obj = this.f53263G.f57229a.m48071a(iMo46512t, this.f53781a).f54499a;
            c4946sd = this.f53781a.f54501c;
        }
        long jM52560b = AbstractC5117t2.m52560b(j3);
        long jM52560b2 = this.f53263G.f57230b.m53832a() ? AbstractC5117t2.m52560b(m46431b(this.f53263G)) : jM52560b;
        InterfaceC4174ae.a aVar = this.f53263G.f57230b;
        return new InterfaceC4876qh.f(obj, iMo46512t, c4946sd, obj2, iMo46326a, jM52560b, jM52560b2, aVar.f60423b, aVar.f60424c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m46442d(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45546b(c4796oh.f57240l, c4796oh.f57233e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m46444d(InterfaceC4876qh.c cVar) {
        cVar.mo45532a(this.f53260D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m46445e(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45542b(c4796oh.f57233e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m46446f(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45524a(c4796oh.f57241m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m46447g(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45551d(m46440c(c4796oh));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m46448h(C4796oh c4796oh, InterfaceC4876qh.c cVar) {
        cVar.mo45529a(c4796oh.f57242n);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: A */
    public C5139to mo46464A() {
        return new C5139to(this.f53263G.f57237i.f60144c);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: C */
    public C5165ud mo46465C() {
        return this.f53261E;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: E */
    public int mo46466E() {
        if (mo46495d()) {
            return this.f53263G.f57230b.f60423b;
        }
        return -1;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: F */
    public long mo46467F() {
        return this.f53283r;
    }

    /* JADX INFO: renamed from: S */
    public boolean m46468S() {
        return this.f53263G.f57244p;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public AbstractC4283db mo46514x() {
        return AbstractC4283db.m47271h();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public C5344z7 mo46493c() {
        return this.f53263G.f57234f;
    }

    /* JADX INFO: renamed from: W */
    public void m46471W() {
        AbstractC4791oc.m50450c("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.15.1] [" + AbstractC5288xp.f60491e + "] [" + AbstractC4317e8.m47499a() + C14170v8.i.f104248e);
        if (!this.f53273h.m47232x()) {
            this.f53274i.m48255b(10, new C4395gc.a() { // from class: com.applovin.impl.pt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    C4205b8.m46439c((InterfaceC4876qh.c) obj);
                }
            });
        }
        this.f53274i.m48254b();
        this.f53271f.mo48758a((Object) null);
        C4896r0 c4896r0 = this.f53280o;
        if (c4896r0 != null) {
            this.f53282q.mo51425a(c4896r0);
        }
        C4796oh c4796ohM50564a = this.f53263G.m50564a(1);
        this.f53263G = c4796ohM50564a;
        C4796oh c4796ohM50565a = c4796ohM50564a.m50565a(c4796ohM50564a.f57230b);
        this.f53263G = c4796ohM50565a;
        c4796ohM50565a.f57245q = c4796ohM50565a.f57247s;
        this.f53263G.f57246r = 0L;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public C4833ph mo46472a() {
        return this.f53263G.f57242n;
    }

    /* JADX INFO: renamed from: a */
    public C4913rh m46473a(C4913rh.b bVar) {
        return new C4913rh(this.f53273h, bVar, this.f53263G.f57229a, mo46512t(), this.f53285t, this.f53273h.m47230g());
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46474a(final int i3) {
        if (this.f53286u != i3) {
            this.f53286u = i3;
            this.f53273h.m47218a(i3);
            this.f53274i.m48252a(8, new C4395gc.a() { // from class: com.applovin.impl.at
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    ((InterfaceC4876qh.c) obj).mo45548c(i3);
                }
            });
            m46409X();
            this.f53274i.m48251a();
        }
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46475a(int i3, long j3) {
        AbstractC4370fo abstractC4370fo = this.f53263G.f57229a;
        if (i3 < 0 || (!abstractC4370fo.m48074c() && i3 >= abstractC4370fo.mo48072b())) {
            throw new C4130ab(abstractC4370fo, i3, j3);
        }
        this.f53288w++;
        if (mo46495d()) {
            AbstractC4791oc.m50452d("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            C4280d8.e eVar = new C4280d8.e(this.f53263G);
            eVar.m47242a(1);
            this.f53272g.mo47246a(eVar);
            return;
        }
        int i4 = mo46507o() != 1 ? 2 : 1;
        int iMo46512t = mo46512t();
        C4796oh c4796ohM46416a = m46416a(this.f53263G.m50564a(i4), abstractC4370fo, m46412a(abstractC4370fo, i3, j3));
        this.f53273h.m47220a(abstractC4370fo, i3, AbstractC5117t2.m52559a(j3));
        m46422a(c4796ohM46416a, 0, 1, true, true, 1, m46411a(c4796ohM46416a), iMo46512t);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46476a(SurfaceView surfaceView) {
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46477a(TextureView textureView) {
    }

    /* JADX INFO: renamed from: a */
    public void m46478a(InterfaceC4127a8 interfaceC4127a8) {
        this.f53275j.add(interfaceC4127a8);
    }

    /* JADX INFO: renamed from: a */
    public void m46479a(InterfaceC4174ae interfaceC4174ae) {
        m46483a(Collections.singletonList(interfaceC4174ae));
    }

    /* JADX INFO: renamed from: a */
    public void m46480a(C4175af c4175af) {
        C5165ud c5165udM52971a = this.f53261E.m52929a().m52963a(c4175af).m52971a();
        if (c5165udM52971a.equals(this.f53261E)) {
            return;
        }
        this.f53261E = c5165udM52971a;
        this.f53274i.m48255b(14, new C4395gc.a() { // from class: com.applovin.impl.lt
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                this.f56173a.m46436b((InterfaceC4876qh.c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m46481a(InterfaceC4876qh.c cVar) {
        this.f53274i.m48253a(cVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46482a(InterfaceC4876qh.e eVar) {
        m46497e(eVar);
    }

    /* JADX INFO: renamed from: a */
    public void m46483a(List list) {
        m46484a(list, true);
    }

    /* JADX INFO: renamed from: a */
    public void m46484a(List list, boolean z2) {
        m46429a(list, -1, C16907C.TIME_UNSET, z2);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46485a(boolean z2) {
        m46486a(z2, 0, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m46486a(boolean z2, int i3, int i4) {
        C4796oh c4796oh = this.f53263G;
        if (c4796oh.f57240l == z2 && c4796oh.f57241m == i3) {
            return;
        }
        this.f53288w++;
        C4796oh c4796ohM50571a = c4796oh.m50571a(z2, i3);
        this.f53273h.m47226a(z2, i3);
        m46422a(c4796ohM50571a, 0, i4, false, false, 5, C16907C.TIME_UNSET, -1);
    }

    /* JADX INFO: renamed from: a */
    public void m46487a(boolean z2, C5344z7 c5344z7) {
        C4796oh c4796ohM50565a;
        if (z2) {
            c4796ohM50565a = m46415a(0, this.f53277l.size()).m50569a((C5344z7) null);
        } else {
            C4796oh c4796oh = this.f53263G;
            c4796ohM50565a = c4796oh.m50565a(c4796oh.f57230b);
            c4796ohM50565a.f57245q = c4796ohM50565a.f57247s;
            c4796ohM50565a.f57246r = 0L;
        }
        C4796oh c4796ohM50564a = c4796ohM50565a.m50564a(1);
        if (c5344z7 != null) {
            c4796ohM50564a = c4796ohM50564a.m50569a(c5344z7);
        }
        C4796oh c4796oh2 = c4796ohM50564a;
        this.f53288w++;
        this.f53273h.m47216G();
        m46422a(c4796oh2, 0, 1, false, c4796oh2.f57229a.m48074c() && !this.f53263G.f57229a.m48074c(), 4, m46411a(c4796oh2), -1);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46488b() {
        C4796oh c4796oh = this.f53263G;
        if (c4796oh.f57233e != 1) {
            return;
        }
        C4796oh c4796ohM50569a = c4796oh.m50569a((C5344z7) null);
        C4796oh c4796ohM50564a = c4796ohM50569a.m50564a(c4796ohM50569a.f57229a.m48074c() ? 4 : 2);
        this.f53288w++;
        this.f53273h.m47231v();
        m46422a(c4796ohM50564a, 1, 1, false, false, 5, C16907C.TIME_UNSET, -1);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46489b(SurfaceView surfaceView) {
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46490b(TextureView textureView) {
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46491b(InterfaceC4876qh.e eVar) {
        m46481a((InterfaceC4876qh.c) eVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46492b(final boolean z2) {
        if (this.f53287v != z2) {
            this.f53287v = z2;
            this.f53273h.m47229f(z2);
            this.f53274i.m48252a(9, new C4395gc.a() { // from class: com.applovin.impl.mt
                @Override // com.applovin.impl.C4395gc.a
                /* JADX INFO: renamed from: a */
                public final void mo45758a(Object obj) {
                    ((InterfaceC4876qh.c) obj).mo45545b(z2);
                }
            });
            m46409X();
            this.f53274i.m48251a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m46494c(long j3) {
        this.f53273h.m47219a(j3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: d */
    public boolean mo46495d() {
        return this.f53263G.f57230b.m53832a();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: e */
    public long mo46496e() {
        return this.f53284s;
    }

    /* JADX INFO: renamed from: e */
    public void m46497e(InterfaceC4876qh.c cVar) {
        this.f53274i.m48256b(cVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: f */
    public int mo46498f() {
        if (mo46495d()) {
            return this.f53263G.f57230b.f60424c;
        }
        return -1;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: g */
    public long mo46499g() {
        if (!mo46495d()) {
            return getCurrentPosition();
        }
        C4796oh c4796oh = this.f53263G;
        c4796oh.f57229a.mo46329a(c4796oh.f57230b.f60422a, this.f53276k);
        C4796oh c4796oh2 = this.f53263G;
        return c4796oh2.f57231c == C16907C.TIME_UNSET ? c4796oh2.f57229a.m48071a(mo46512t(), this.f53781a).m48102b() : this.f53276k.m48092d() + AbstractC5117t2.m52560b(this.f53263G.f57231c);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    public long getCurrentPosition() {
        return AbstractC5117t2.m52560b(m46411a(this.f53263G));
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    public long getDuration() {
        if (!mo46495d()) {
            return m47044G();
        }
        C4796oh c4796oh = this.f53263G;
        InterfaceC4174ae.a aVar = c4796oh.f57230b;
        c4796oh.f57229a.mo46329a(aVar.f60422a, this.f53276k);
        return AbstractC5117t2.m52560b(this.f53276k.m48082a(aVar.f60423b, aVar.f60424c));
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: h */
    public long mo46500h() {
        return AbstractC5117t2.m52560b(this.f53263G.f57246r);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: i */
    public InterfaceC4876qh.b mo46501i() {
        return this.f53260D;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: j */
    public int mo46502j() {
        return this.f53263G.f57241m;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: k */
    public C4840po mo46503k() {
        return this.f53263G.f57236h;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: l */
    public boolean mo46504l() {
        return this.f53263G.f57240l;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: m */
    public int mo46505m() {
        return this.f53286u;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: n */
    public AbstractC4370fo mo46506n() {
        return this.f53263G.f57229a;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: o */
    public int mo46507o() {
        return this.f53263G.f57233e;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: p */
    public Looper mo46508p() {
        return this.f53281p;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: q */
    public long mo46509q() {
        return 3000L;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: r */
    public boolean mo46510r() {
        return this.f53287v;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: s */
    public long mo46511s() {
        if (this.f53263G.f57229a.m48074c()) {
            return this.f53266J;
        }
        C4796oh c4796oh = this.f53263G;
        if (c4796oh.f57239k.f60425d != c4796oh.f57230b.f60425d) {
            return c4796oh.f57229a.m48071a(mo46512t(), this.f53781a).m48104d();
        }
        long j3 = c4796oh.f57245q;
        if (this.f53263G.f57239k.m53832a()) {
            C4796oh c4796oh2 = this.f53263G;
            AbstractC4370fo.b bVarMo46329a = c4796oh2.f57229a.mo46329a(c4796oh2.f57239k.f60422a, this.f53276k);
            long jM48088b = bVarMo46329a.m48088b(this.f53263G.f57239k.f60423b);
            j3 = jM48088b == Long.MIN_VALUE ? bVarMo46329a.f54487d : jM48088b;
        }
        C4796oh c4796oh3 = this.f53263G;
        return AbstractC5117t2.m52560b(m46410a(c4796oh3.f57229a, c4796oh3.f57239k, j3));
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: t */
    public int mo46512t() {
        int iM46408U = m46408U();
        if (iM46408U == -1) {
            return 0;
        }
        return iM46408U;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: v */
    public int mo46513v() {
        if (this.f53263G.f57229a.m48074c()) {
            return this.f53265I;
        }
        C4796oh c4796oh = this.f53263G;
        return c4796oh.f57229a.mo46326a(c4796oh.f57230b.f60422a);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: z */
    public C5289xq mo46515z() {
        return C5289xq.f60502f;
    }
}
