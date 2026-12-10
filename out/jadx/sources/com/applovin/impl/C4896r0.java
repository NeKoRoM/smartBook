package com.applovin.impl;

import android.os.Looper;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Objects;
import com.json.C14244x8;
import com.json.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.r0 */
/* JADX INFO: loaded from: classes10.dex */
public class C4896r0 implements InterfaceC4876qh.e, InterfaceC4860q1, InterfaceC5252wq, InterfaceC4211be, InterfaceC5301y1.a, InterfaceC5343z6 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4570l3 f57630a;

    /* JADX INFO: renamed from: b */
    private final AbstractC4370fo.b f57631b;

    /* JADX INFO: renamed from: c */
    private final AbstractC4370fo.d f57632c;

    /* JADX INFO: renamed from: d */
    private final a f57633d;

    /* JADX INFO: renamed from: f */
    private final SparseArray f57634f;

    /* JADX INFO: renamed from: g */
    private C4395gc f57635g;

    /* JADX INFO: renamed from: h */
    private InterfaceC4876qh f57636h;

    /* JADX INFO: renamed from: i */
    private InterfaceC4467ia f57637i;

    /* JADX INFO: renamed from: j */
    private boolean f57638j;

    /* JADX INFO: renamed from: com.applovin.impl.r0$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final AbstractC4370fo.b f57639a;

        /* JADX INFO: renamed from: b */
        private AbstractC4283db f57640b = AbstractC4283db.m47271h();

        /* JADX INFO: renamed from: c */
        private AbstractC4357fb f57641c = AbstractC4357fb.m47805h();

        /* JADX INFO: renamed from: d */
        private InterfaceC4174ae.a f57642d;

        /* JADX INFO: renamed from: e */
        private InterfaceC4174ae.a f57643e;

        /* JADX INFO: renamed from: f */
        private InterfaceC4174ae.a f57644f;

        public a(AbstractC4370fo.b bVar) {
            this.f57639a = bVar;
        }

        /* JADX INFO: renamed from: a */
        private static InterfaceC4174ae.a m51064a(InterfaceC4876qh interfaceC4876qh, AbstractC4283db abstractC4283db, InterfaceC4174ae.a aVar, AbstractC4370fo.b bVar) {
            AbstractC4370fo abstractC4370foMo46506n = interfaceC4876qh.mo46506n();
            int iMo46513v = interfaceC4876qh.mo46513v();
            Object objMo46334b = abstractC4370foMo46506n.m48074c() ? null : abstractC4370foMo46506n.mo46334b(iMo46513v);
            int iM48081a = (interfaceC4876qh.mo46495d() || abstractC4370foMo46506n.m48074c()) ? -1 : abstractC4370foMo46506n.m48070a(iMo46513v, bVar).m48081a(AbstractC5117t2.m52559a(interfaceC4876qh.getCurrentPosition()) - bVar.m48093e());
            for (int i3 = 0; i3 < abstractC4283db.size(); i3++) {
                InterfaceC4174ae.a aVar2 = (InterfaceC4174ae.a) abstractC4283db.get(i3);
                if (m51068a(aVar2, objMo46334b, interfaceC4876qh.mo46495d(), interfaceC4876qh.mo46466E(), interfaceC4876qh.mo46498f(), iM48081a)) {
                    return aVar2;
                }
            }
            if (abstractC4283db.isEmpty() && aVar != null) {
                if (m51068a(aVar, objMo46334b, interfaceC4876qh.mo46495d(), interfaceC4876qh.mo46466E(), interfaceC4876qh.mo46498f(), iM48081a)) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        private void m51066a(AbstractC4357fb.a aVar, InterfaceC4174ae.a aVar2, AbstractC4370fo abstractC4370fo) {
            if (aVar2 == null) {
                return;
            }
            if (abstractC4370fo.mo46326a(aVar2.f60422a) != -1) {
                aVar.m47815a(aVar2, abstractC4370fo);
                return;
            }
            AbstractC4370fo abstractC4370fo2 = (AbstractC4370fo) this.f57641c.get(aVar2);
            if (abstractC4370fo2 != null) {
                aVar.m47815a(aVar2, abstractC4370fo2);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m51067a(AbstractC4370fo abstractC4370fo) {
            AbstractC4357fb.a aVarM47802a = AbstractC4357fb.m47802a();
            if (this.f57640b.isEmpty()) {
                m51066a(aVarM47802a, this.f57643e, abstractC4370fo);
                if (!Objects.equal(this.f57644f, this.f57643e)) {
                    m51066a(aVarM47802a, this.f57644f, abstractC4370fo);
                }
                if (!Objects.equal(this.f57642d, this.f57643e) && !Objects.equal(this.f57642d, this.f57644f)) {
                    m51066a(aVarM47802a, this.f57642d, abstractC4370fo);
                }
            } else {
                for (int i3 = 0; i3 < this.f57640b.size(); i3++) {
                    m51066a(aVarM47802a, (InterfaceC4174ae.a) this.f57640b.get(i3), abstractC4370fo);
                }
                if (!this.f57640b.contains(this.f57642d)) {
                    m51066a(aVarM47802a, this.f57642d, abstractC4370fo);
                }
            }
            this.f57641c = aVarM47802a.m47817a();
        }

        /* JADX INFO: renamed from: a */
        private static boolean m51068a(InterfaceC4174ae.a aVar, Object obj, boolean z2, int i3, int i4, int i5) {
            if (aVar.f60422a.equals(obj)) {
                return (z2 && aVar.f60423b == i3 && aVar.f60424c == i4) || (!z2 && aVar.f60423b == -1 && aVar.f60426e == i5);
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC4174ae.a m51069a() {
            return this.f57642d;
        }

        /* JADX INFO: renamed from: a */
        public AbstractC4370fo m51070a(InterfaceC4174ae.a aVar) {
            return (AbstractC4370fo) this.f57641c.get(aVar);
        }

        /* JADX INFO: renamed from: a */
        public void m51071a(InterfaceC4876qh interfaceC4876qh) {
            this.f57642d = m51064a(interfaceC4876qh, this.f57640b, this.f57643e, this.f57639a);
        }

        /* JADX INFO: renamed from: a */
        public void m51072a(List list, InterfaceC4174ae.a aVar, InterfaceC4876qh interfaceC4876qh) {
            this.f57640b = AbstractC4283db.m47264a((Collection) list);
            if (!list.isEmpty()) {
                this.f57643e = (InterfaceC4174ae.a) list.get(0);
                this.f57644f = (InterfaceC4174ae.a) AbstractC4198b1.m46363a(aVar);
            }
            if (this.f57642d == null) {
                this.f57642d = m51064a(interfaceC4876qh, this.f57640b, this.f57643e, this.f57639a);
            }
            m51067a(interfaceC4876qh.mo46506n());
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC4174ae.a m51073b() {
            if (this.f57640b.isEmpty()) {
                return null;
            }
            return (InterfaceC4174ae.a) AbstractC5200vb.m53146b(this.f57640b);
        }

        /* JADX INFO: renamed from: b */
        public void m51074b(InterfaceC4876qh interfaceC4876qh) {
            this.f57642d = m51064a(interfaceC4876qh, this.f57640b, this.f57643e, this.f57639a);
            m51067a(interfaceC4876qh.mo46506n());
        }

        /* JADX INFO: renamed from: c */
        public InterfaceC4174ae.a m51075c() {
            return this.f57643e;
        }

        /* JADX INFO: renamed from: d */
        public InterfaceC4174ae.a m51076d() {
            return this.f57644f;
        }
    }

    public C4896r0(InterfaceC4570l3 interfaceC4570l3) {
        this.f57630a = (InterfaceC4570l3) AbstractC4198b1.m46363a(interfaceC4570l3);
        this.f57635g = new C4395gc(AbstractC5288xp.m53985d(), interfaceC4570l3, new C4395gc.b() { // from class: com.applovin.impl.x30
            @Override // com.applovin.impl.C4395gc.b
            /* JADX INFO: renamed from: a */
            public final void mo47773a(Object obj, C4128a9 c4128a9) {
                C4896r0.m50993a((InterfaceC4933s0) obj, c4128a9);
            }
        });
        AbstractC4370fo.b bVar = new AbstractC4370fo.b();
        this.f57631b = bVar;
        this.f57632c = new AbstractC4370fo.d();
        this.f57633d = new a(bVar);
        this.f57634f = new SparseArray();
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4933s0.a m50963a(InterfaceC4174ae.a aVar) {
        AbstractC4198b1.m46363a(this.f57636h);
        AbstractC4370fo abstractC4370foM51070a = aVar == null ? null : this.f57633d.m51070a(aVar);
        if (aVar != null && abstractC4370foM51070a != null) {
            return m51056a(abstractC4370foM51070a, abstractC4370foM51070a.mo46329a(aVar.f60422a, this.f57631b).f54486c, aVar);
        }
        int iMo46512t = this.f57636h.mo46512t();
        AbstractC4370fo abstractC4370foMo46506n = this.f57636h.mo46506n();
        if (iMo46512t >= abstractC4370foMo46506n.mo48072b()) {
            abstractC4370foMo46506n = AbstractC4370fo.f54481a;
        }
        return m51056a(abstractC4370foMo46506n, iMo46512t, (InterfaceC4174ae.a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50964a(InterfaceC4876qh interfaceC4876qh, InterfaceC4933s0 interfaceC4933s0, C4128a9 c4128a9) {
        interfaceC4933s0.m51329a(interfaceC4876qh, new InterfaceC4933s0.b(c4128a9, this.f57634f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50969a(InterfaceC4933s0.a aVar, int i3, InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51332a(aVar, i3);
        interfaceC4933s0.m51352a(aVar, fVar, fVar2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50970a(InterfaceC4933s0.a aVar, int i3, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51392f(aVar);
        interfaceC4933s0.m51365b(aVar, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50974a(InterfaceC4933s0.a aVar, C4318e9 c4318e9, C4821p5 c4821p5, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51368b(aVar, c4318e9);
        interfaceC4933s0.m51369b(aVar, c4318e9, c4821p5);
        interfaceC4933s0.m51337a(aVar, 1, c4318e9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50975a(InterfaceC4933s0.a aVar, C4609m5 c4609m5, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51380c(aVar, c4609m5);
        interfaceC4933s0.m51367b(aVar, 1, c4609m5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50986a(InterfaceC4933s0.a aVar, C5289xq c5289xq, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51356a(aVar, c5289xq);
        interfaceC4933s0.m51334a(aVar, c5289xq.f60504a, c5289xq.f60505b, c5289xq.f60506c, c5289xq.f60507d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50989a(InterfaceC4933s0.a aVar, String str, long j3, long j4, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51360a(aVar, str, j3);
        interfaceC4933s0.m51375b(aVar, str, j4, j3);
        interfaceC4933s0.m51339a(aVar, 1, str, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50992a(InterfaceC4933s0.a aVar, boolean z2, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51383c(aVar, z2);
        interfaceC4933s0.m51391e(aVar, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50993a(InterfaceC4933s0 interfaceC4933s0, C4128a9 c4128a9) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m50997b(InterfaceC4933s0.a aVar, C4318e9 c4318e9, C4821p5 c4821p5, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51343a(aVar, c4318e9);
        interfaceC4933s0.m51344a(aVar, c4318e9, c4821p5);
        interfaceC4933s0.m51337a(aVar, 2, c4318e9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m50998b(InterfaceC4933s0.a aVar, C4609m5 c4609m5, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51370b(aVar, c4609m5);
        interfaceC4933s0.m51338a(aVar, 1, c4609m5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m51002b(InterfaceC4933s0.a aVar, String str, long j3, long j4, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51374b(aVar, str, j3);
        interfaceC4933s0.m51361a(aVar, str, j4, j3);
        interfaceC4933s0.m51339a(aVar, 2, str, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m51008c(InterfaceC4933s0.a aVar, C4609m5 c4609m5, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51386d(aVar, c4609m5);
        interfaceC4933s0.m51367b(aVar, 2, c4609m5);
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC4933s0.a m51014d() {
        return m50963a(this.f57633d.m51073b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m51016d(InterfaceC4933s0.a aVar, C4609m5 c4609m5, InterfaceC4933s0 interfaceC4933s0) {
        interfaceC4933s0.m51345a(aVar, c4609m5);
        interfaceC4933s0.m51338a(aVar, 2, c4609m5);
    }

    /* JADX INFO: renamed from: e */
    private InterfaceC4933s0.a m51021e() {
        return m50963a(this.f57633d.m51075c());
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC4933s0.a m51025f() {
        return m50963a(this.f57633d.m51076d());
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC4933s0.a m51026f(int i3, InterfaceC4174ae.a aVar) {
        AbstractC4198b1.m46363a(this.f57636h);
        if (aVar != null) {
            return this.f57633d.m51070a(aVar) != null ? m50963a(aVar) : m51056a(AbstractC4370fo.f54481a, i3, aVar);
        }
        AbstractC4370fo abstractC4370foMo46506n = this.f57636h.mo46506n();
        if (i3 >= abstractC4370foMo46506n.mo48072b()) {
            abstractC4370foMo46506n = AbstractC4370fo.f54481a;
        }
        return m51056a(abstractC4370foMo46506n, i3, (InterfaceC4174ae.a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m51029g() {
        this.f57635g.m48254b();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX INFO: renamed from: a */
    protected final InterfaceC4933s0.a m51056a(AbstractC4370fo abstractC4370fo, int i3, InterfaceC4174ae.a aVar) {
        long jM48102b;
        InterfaceC4174ae.a aVar2 = abstractC4370fo.m48074c() ? null : aVar;
        long jMo49376c = this.f57630a.mo49376c();
        boolean z2 = abstractC4370fo.equals(this.f57636h.mo46506n()) && i3 == this.f57636h.mo46512t();
        if (aVar2 == null || !aVar2.m53832a()) {
            if (z2) {
                jM48102b = this.f57636h.mo46499g();
            } else if (abstractC4370fo.m48074c()) {
                jM48102b = 0;
            } else {
                jM48102b = abstractC4370fo.m48071a(i3, this.f57632c).m48102b();
            }
        } else if (z2 && this.f57636h.mo46466E() == aVar2.f60423b && this.f57636h.mo46498f() == aVar2.f60424c) {
            jM48102b = this.f57636h.getCurrentPosition();
        } else {
            jM48102b = 0;
        }
        return new InterfaceC4933s0.a(jMo49376c, abstractC4370fo, i3, aVar2, jM48102b, this.f57636h.mo46506n(), this.f57636h.mo46512t(), this.f57633d.m51069a(), this.f57636h.getCurrentPosition(), this.f57636h.mo46500h());
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45521a() {
        v10.m53082a(this);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public final void mo45522a(final float f3) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1019, new C4395gc.a() { // from class: com.applovin.impl.g30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51331a(aVarM51025f, f3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45524a(final int i3) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 6, new C4395gc.a() { // from class: com.applovin.impl.l30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51390e(aVarM51061c, i3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public void mo45525a(final int i3, final int i4) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new C4395gc.a() { // from class: com.applovin.impl.b40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51333a(aVarM51025f, i3, i4);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: a */
    public final void mo46933a(final int i3, final long j3) {
        final InterfaceC4933s0.a aVarM51021e = m51021e();
        m51059a(aVarM51021e, 1023, new C4395gc.a() { // from class: com.applovin.impl.p30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51335a(aVarM51021e, i3, j3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5301y1.a
    /* JADX INFO: renamed from: a */
    public final void mo51057a(final int i3, final long j3, final long j4) {
        final InterfaceC4933s0.a aVarM51014d = m51014d();
        m51059a(aVarM51014d, 1006, new C4395gc.a() { // from class: com.applovin.impl.e30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51366b(aVarM51014d, i3, j3, j4);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5343z6
    /* JADX INFO: renamed from: a */
    public final void mo46384a(int i3, InterfaceC4174ae.a aVar) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK, new C4395gc.a() { // from class: com.applovin.impl.j30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51395h(aVarM51026f);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5343z6
    /* JADX INFO: renamed from: a */
    public final void mo46385a(int i3, InterfaceC4174ae.a aVar, final int i4) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new C4395gc.a() { // from class: com.applovin.impl.n30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50970a(aVarM51026f, i4, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4211be
    /* JADX INFO: renamed from: a */
    public final void mo46386a(int i3, InterfaceC4174ae.a aVar, final C4616mc c4616mc, final C5128td c5128td) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, 1002, new C4395gc.a() { // from class: com.applovin.impl.k20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51371b(aVarM51026f, c4616mc, c5128td);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4211be
    /* JADX INFO: renamed from: a */
    public final void mo46387a(int i3, InterfaceC4174ae.a aVar, final C4616mc c4616mc, final C5128td c5128td, final IOException iOException, final boolean z2) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, 1003, new C4395gc.a() { // from class: com.applovin.impl.k40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51347a(aVarM51026f, c4616mc, c5128td, iOException, z2);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4211be
    /* JADX INFO: renamed from: a */
    public final void mo46388a(int i3, InterfaceC4174ae.a aVar, final C5128td c5128td) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, 1004, new C4395gc.a() { // from class: com.applovin.impl.b30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51354a(aVarM51026f, c5128td);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5343z6
    /* JADX INFO: renamed from: a */
    public final void mo46389a(int i3, InterfaceC4174ae.a aVar, final Exception exc) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new C4395gc.a() { // from class: com.applovin.impl.u20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51382c(aVarM51026f, exc);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: a */
    public final void mo46935a(final long j3) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1011, new C4395gc.a() { // from class: com.applovin.impl.c30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51340a(aVarM51025f, j3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: a */
    public final void mo46936a(final long j3, final int i3) {
        final InterfaceC4933s0.a aVarM51021e = m51021e();
        m51059a(aVarM51021e, IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new C4395gc.a() { // from class: com.applovin.impl.i40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51341a(aVarM51021e, j3, i3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public final void mo45526a(final C4175af c4175af) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 1007, new C4395gc.a() { // from class: com.applovin.impl.c40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51342a(aVarM51061c, c4175af);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo46939a(C4318e9 c4318e9) {
        k80.m49234a(this, c4318e9);
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: a */
    public final void mo46940a(final C4318e9 c4318e9, final C4821p5 c4821p5) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1022, new C4395gc.a() { // from class: com.applovin.impl.o30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50997b(aVarM51025f, c4318e9, c4821p5, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45527a(AbstractC4370fo abstractC4370fo, final int i3) {
        this.f57633d.m51074b((InterfaceC4876qh) AbstractC4198b1.m46363a(this.f57636h));
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 0, new C4395gc.a() { // from class: com.applovin.impl.i20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51385d(aVarM51061c, i3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: a */
    public final void mo46941a(final C4609m5 c4609m5) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1008, new C4395gc.a() { // from class: com.applovin.impl.x20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50998b(aVarM51025f, c4609m5, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45528a(final C4759nh c4759nh) {
        C5276xd c5276xd;
        final InterfaceC4933s0.a aVarM50963a = (!(c4759nh instanceof C5344z7) || (c5276xd = ((C5344z7) c4759nh).f60854j) == null) ? null : m50963a(new InterfaceC4174ae.a(c5276xd));
        if (aVarM50963a == null) {
            aVarM50963a = m51061c();
        }
        m51059a(aVarM50963a, 10, new C4395gc.a() { // from class: com.applovin.impl.g40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51348a(aVarM50963a, c4759nh);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45529a(final C4833ph c4833ph) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 12, new C4395gc.a() { // from class: com.applovin.impl.t30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51349a(aVarM51061c, c4833ph);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45530a(final C4840po c4840po, final C5139to c5139to) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 2, new C4395gc.a() { // from class: com.applovin.impl.z30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51350a(aVarM51061c, c4840po, c5139to);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45531a(C4865q6 c4865q6) {
        v10.m53091j(this, c4865q6);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public void mo45532a(final InterfaceC4876qh.b bVar) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 13, new C4395gc.a() { // from class: com.applovin.impl.p20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51351a(aVarM51061c, bVar);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45533a(final InterfaceC4876qh.f fVar, final InterfaceC4876qh.f fVar2, final int i3) {
        if (i3 == 1) {
            this.f57638j = false;
        }
        this.f57633d.m51071a((InterfaceC4876qh) AbstractC4198b1.m46363a(this.f57636h));
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 11, new C4395gc.a() { // from class: com.applovin.impl.k30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50969a(aVarM51061c, i3, fVar, fVar2, (InterfaceC4933s0) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m51058a(final InterfaceC4876qh interfaceC4876qh, Looper looper) {
        AbstractC4198b1.m46369b(this.f57636h == null || this.f57633d.f57640b.isEmpty());
        this.f57636h = (InterfaceC4876qh) AbstractC4198b1.m46363a(interfaceC4876qh);
        this.f57637i = this.f57630a.mo49374a(looper, null);
        this.f57635g = this.f57635g.m48250a(looper, new C4395gc.b() { // from class: com.applovin.impl.f30
            @Override // com.applovin.impl.C4395gc.b
            /* JADX INFO: renamed from: a */
            public final void mo47773a(Object obj, C4128a9 c4128a9) {
                this.f54372a.m50964a(interfaceC4876qh, (InterfaceC4933s0) obj, c4128a9);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45534a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.d dVar) {
        v10.m53094m(this, interfaceC4876qh, dVar);
    }

    /* JADX INFO: renamed from: a */
    protected final void m51059a(InterfaceC4933s0.a aVar, int i3, C4395gc.a aVar2) {
        this.f57634f.put(i3, aVar);
        this.f57635g.m48255b(i3, aVar2);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45535a(final C4946sd c4946sd, final int i3) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 1, new C4395gc.a() { // from class: com.applovin.impl.r30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51353a(aVarM51061c, c4946sd, i3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public void mo45536a(final C5165ud c5165ud) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 14, new C4395gc.a() { // from class: com.applovin.impl.f40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51355a(aVarM51061c, c5165ud);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public final void mo45537a(final C5289xq c5289xq) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new C4395gc.a() { // from class: com.applovin.impl.s30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50986a(aVarM51025f, c5289xq, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: a */
    public final void mo46943a(final Exception exc) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1018, new C4395gc.a() { // from class: com.applovin.impl.s20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51387d(aVarM51025f, exc);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: a */
    public final void mo46944a(final Object obj, final long j3) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new C4395gc.a() { // from class: com.applovin.impl.d30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj2) {
                ((InterfaceC4933s0) obj2).m51358a(aVarM51025f, obj, j3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: a */
    public final void mo46945a(final String str) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1024, new C4395gc.a() { // from class: com.applovin.impl.w30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51359a(aVarM51025f, str);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: a */
    public final void mo46946a(final String str, final long j3, final long j4) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1009, new C4395gc.a() { // from class: com.applovin.impl.u30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50989a(aVarM51025f, str, j4, j3, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo45538a(List list) {
        v10.m53098q(this, list);
    }

    /* JADX INFO: renamed from: a */
    public final void m51060a(List list, InterfaceC4174ae.a aVar) {
        this.f57633d.m51072a(list, aVar, (InterfaceC4876qh) AbstractC4198b1.m46363a(this.f57636h));
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: a */
    public final void mo45539a(final boolean z2) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1017, new C4395gc.a() { // from class: com.applovin.impl.r20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51388d(aVarM51025f, z2);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: a */
    public final void mo45540a(final boolean z2, final int i3) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 5, new C4395gc.a() { // from class: com.applovin.impl.y30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51377b(aVarM51061c, z2, i3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public final void mo45541b() {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, -1, new C4395gc.a() { // from class: com.applovin.impl.a40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51389e(aVarM51061c);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public final void mo45542b(final int i3) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 4, new C4395gc.a() { // from class: com.applovin.impl.h30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51379c(aVarM51061c, i3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: b */
    public final void mo46949b(final int i3, final long j3, final long j4) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1012, new C4395gc.a() { // from class: com.applovin.impl.n20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51336a(aVarM51025f, i3, j3, j4);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5343z6
    /* JADX INFO: renamed from: b */
    public final void mo46390b(int i3, InterfaceC4174ae.a aVar) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, new C4395gc.a() { // from class: com.applovin.impl.y20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51394g(aVarM51026f);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4211be
    /* JADX INFO: renamed from: b */
    public final void mo46391b(int i3, InterfaceC4174ae.a aVar, final C4616mc c4616mc, final C5128td c5128td) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, 1000, new C4395gc.a() { // from class: com.applovin.impl.j40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51346a(aVarM51026f, c4616mc, c5128td);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45543b(int i3, boolean z2) {
        v10.m53102u(this, i3, z2);
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo46951b(C4318e9 c4318e9) {
        g10.m48187a(this, c4318e9);
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: b */
    public final void mo46952b(final C4318e9 c4318e9, final C4821p5 c4821p5) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1010, new C4395gc.a() { // from class: com.applovin.impl.o20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50974a(aVarM51025f, c4318e9, c4821p5, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: b */
    public final void mo46953b(final C4609m5 c4609m5) {
        final InterfaceC4933s0.a aVarM51021e = m51021e();
        m51059a(aVarM51021e, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, new C4395gc.a() { // from class: com.applovin.impl.v30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m51008c(aVarM51021e, c4609m5, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo45544b(C4759nh c4759nh) {
        v10.m53103v(this, c4759nh);
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: b */
    public final void mo46954b(final Exception exc) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, IronSourceError.ERROR_RV_SHOW_EXCEPTION, new C4395gc.a() { // from class: com.applovin.impl.a30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51372b(aVarM51025f, exc);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: b */
    public final void mo46955b(final String str) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, C14244x8.f104564i, new C4395gc.a() { // from class: com.applovin.impl.z20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51373b(aVarM51025f, str);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: b */
    public final void mo46956b(final String str, final long j3, final long j4) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1021, new C4395gc.a() { // from class: com.applovin.impl.g20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m51002b(aVarM51025f, str, j4, j3, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public final void mo45545b(final boolean z2) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 9, new C4395gc.a() { // from class: com.applovin.impl.d40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51362a(aVarM51061c, z2);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: b */
    public final void mo45546b(final boolean z2, final int i3) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, -1, new C4395gc.a() { // from class: com.applovin.impl.m30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51363a(aVarM51061c, z2, i3);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    protected final InterfaceC4933s0.a m51061c() {
        return m50963a(this.f57633d.m51069a());
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: c */
    public final void mo45548c(final int i3) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 8, new C4395gc.a() { // from class: com.applovin.impl.i30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51393f(aVarM51061c, i3);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5343z6
    /* JADX INFO: renamed from: c */
    public final void mo46392c(int i3, InterfaceC4174ae.a aVar) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, new C4395gc.a() { // from class: com.applovin.impl.h40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51378c(aVarM51026f);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4211be
    /* JADX INFO: renamed from: c */
    public final void mo46393c(int i3, InterfaceC4174ae.a aVar, final C4616mc c4616mc, final C5128td c5128td) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, 1001, new C4395gc.a() { // from class: com.applovin.impl.q30
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51381c(aVarM51026f, c4616mc, c5128td);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: c */
    public final void mo46958c(final C4609m5 c4609m5) {
        final InterfaceC4933s0.a aVarM51021e = m51021e();
        m51059a(aVarM51021e, C14244x8.f104565j, new C4395gc.a() { // from class: com.applovin.impl.v20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50975a(aVarM51021e, c4609m5, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4860q1
    /* JADX INFO: renamed from: c */
    public final void mo46959c(final Exception exc) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, IronSourceError.ERROR_IS_LOAD_DURING_SHOW, new C4395gc.a() { // from class: com.applovin.impl.q20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51357a(aVarM51025f, exc);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: c */
    public final void mo45549c(final boolean z2) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 3, new C4395gc.a() { // from class: com.applovin.impl.e40
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m50992a(aVarM51061c, z2, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5343z6
    /* JADX INFO: renamed from: d */
    public final void mo46394d(int i3, InterfaceC4174ae.a aVar) {
        final InterfaceC4933s0.a aVarM51026f = m51026f(i3, aVar);
        m51059a(aVarM51026f, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new C4395gc.a() { // from class: com.applovin.impl.w20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51364b(aVarM51026f);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5252wq
    /* JADX INFO: renamed from: d */
    public final void mo46961d(final C4609m5 c4609m5) {
        final InterfaceC4933s0.a aVarM51025f = m51025f();
        m51059a(aVarM51025f, 1020, new C4395gc.a() { // from class: com.applovin.impl.t20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                C4896r0.m51016d(aVarM51025f, c4609m5, (InterfaceC4933s0) obj);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: d */
    public void mo45551d(final boolean z2) {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        m51059a(aVarM51061c, 7, new C4395gc.a() { // from class: com.applovin.impl.h20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51376b(aVarM51061c, z2);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo45552e(int i3) {
        u10.m52810s(this, i3);
    }

    @Override // com.applovin.impl.InterfaceC5343z6
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo46395e(int i3, InterfaceC4174ae.a aVar) {
        z90.m54422a(this, i3, aVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh.c
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo45553e(boolean z2) {
        u10.m52811t(this, z2);
    }

    /* JADX INFO: renamed from: h */
    public final void m51062h() {
        if (this.f57638j) {
            return;
        }
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        this.f57638j = true;
        m51059a(aVarM51061c, -1, new C4395gc.a() { // from class: com.applovin.impl.j20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51330a(aVarM51061c);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m51063i() {
        final InterfaceC4933s0.a aVarM51061c = m51061c();
        this.f57634f.put(IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, aVarM51061c);
        m51059a(aVarM51061c, IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, new C4395gc.a() { // from class: com.applovin.impl.l20
            @Override // com.applovin.impl.C4395gc.a
            /* JADX INFO: renamed from: a */
            public final void mo45758a(Object obj) {
                ((InterfaceC4933s0) obj).m51384d(aVarM51061c);
            }
        });
        ((InterfaceC4467ia) AbstractC4198b1.m46368b(this.f57637i)).mo48762a(new Runnable() { // from class: com.applovin.impl.m20
            @Override // java.lang.Runnable
            public final void run() {
                this.f56215b.m51029g();
            }
        });
    }
}
