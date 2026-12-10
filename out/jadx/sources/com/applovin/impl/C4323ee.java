package com.applovin.impl;

import android.os.Handler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.ee */
/* JADX INFO: loaded from: classes5.dex */
final class C4323ee {

    /* JADX INFO: renamed from: d */
    private final d f54222d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC4211be.a f54223e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC5343z6.a f54224f;

    /* JADX INFO: renamed from: g */
    private final HashMap f54225g;

    /* JADX INFO: renamed from: h */
    private final Set f54226h;

    /* JADX INFO: renamed from: j */
    private boolean f54228j;

    /* JADX INFO: renamed from: k */
    private InterfaceC5287xo f54229k;

    /* JADX INFO: renamed from: i */
    private InterfaceC5245wj f54227i = new InterfaceC5245wj.a(0);

    /* JADX INFO: renamed from: b */
    private final IdentityHashMap f54220b = new IdentityHashMap();

    /* JADX INFO: renamed from: c */
    private final Map f54221c = new HashMap();

    /* JADX INFO: renamed from: a */
    private final List f54219a = new ArrayList();

    /* JADX INFO: renamed from: com.applovin.impl.ee$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class a implements InterfaceC4211be, InterfaceC5343z6 {

        /* JADX INFO: renamed from: a */
        private final c f54230a;

        /* JADX INFO: renamed from: b */
        private InterfaceC4211be.a f54231b;

        /* JADX INFO: renamed from: c */
        private InterfaceC5343z6.a f54232c;

        public a(c cVar) {
            this.f54231b = C4323ee.this.f54223e;
            this.f54232c = C4323ee.this.f54224f;
            this.f54230a = cVar;
        }

        /* JADX INFO: renamed from: f */
        private boolean m47615f(int i3, InterfaceC4174ae.a aVar) {
            InterfaceC4174ae.a aVarM47596b;
            if (aVar != null) {
                aVarM47596b = C4323ee.m47596b(this.f54230a, aVar);
                if (aVarM47596b == null) {
                    return false;
                }
            } else {
                aVarM47596b = null;
            }
            int iM47595b = C4323ee.m47595b(this.f54230a, i3);
            InterfaceC4211be.a aVar2 = this.f54231b;
            if (aVar2.f53335a != iM47595b || !AbstractC5288xp.m53949a(aVar2.f53336b, aVarM47596b)) {
                this.f54231b = C4323ee.this.f54223e.m46554a(iM47595b, aVarM47596b, 0L);
            }
            InterfaceC5343z6.a aVar3 = this.f54232c;
            if (aVar3.f60842a == iM47595b && AbstractC5288xp.m53949a(aVar3.f60843b, aVarM47596b)) {
                return true;
            }
            this.f54232c = C4323ee.this.f54224f.m54393a(iM47595b, aVarM47596b);
            return true;
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: a */
        public void mo46384a(int i3, InterfaceC4174ae.a aVar) {
            if (m47615f(i3, aVar)) {
                this.f54232c.m54398b();
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: a */
        public void mo46385a(int i3, InterfaceC4174ae.a aVar, int i4) {
            if (m47615f(i3, aVar)) {
                this.f54232c.m54395a(i4);
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: a */
        public void mo46386a(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td) {
            if (m47615f(i3, aVar)) {
                this.f54231b.m46560a(c4616mc, c5128td);
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: a */
        public void mo46387a(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td, IOException iOException, boolean z2) {
            if (m47615f(i3, aVar)) {
                this.f54231b.m46561a(c4616mc, c5128td, iOException, z2);
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: a */
        public void mo46388a(int i3, InterfaceC4174ae.a aVar, C5128td c5128td) {
            if (m47615f(i3, aVar)) {
                this.f54231b.m46562a(c5128td);
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: a */
        public void mo46389a(int i3, InterfaceC4174ae.a aVar, Exception exc) {
            if (m47615f(i3, aVar)) {
                this.f54232c.m54397a(exc);
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: b */
        public void mo46390b(int i3, InterfaceC4174ae.a aVar) {
            if (m47615f(i3, aVar)) {
                this.f54232c.m54400d();
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: b */
        public void mo46391b(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td) {
            if (m47615f(i3, aVar)) {
                this.f54231b.m46566c(c4616mc, c5128td);
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: c */
        public void mo46392c(int i3, InterfaceC4174ae.a aVar) {
            if (m47615f(i3, aVar)) {
                this.f54232c.m54399c();
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: c */
        public void mo46393c(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td) {
            if (m47615f(i3, aVar)) {
                this.f54231b.m46564b(c4616mc, c5128td);
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: d */
        public void mo46394d(int i3, InterfaceC4174ae.a aVar) {
            if (m47615f(i3, aVar)) {
                this.f54232c.m54394a();
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo46395e(int i3, InterfaceC4174ae.a aVar) {
            z90.m54422a(this, i3, aVar);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ee$b */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4174ae f54234a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4174ae.b f54235b;

        /* JADX INFO: renamed from: c */
        public final a f54236c;

        public b(InterfaceC4174ae interfaceC4174ae, InterfaceC4174ae.b bVar, a aVar) {
            this.f54234a = interfaceC4174ae;
            this.f54235b = bVar;
            this.f54236c = aVar;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ee$c */
    static final class c implements InterfaceC4286de {

        /* JADX INFO: renamed from: a */
        public final C5238wc f54237a;

        /* JADX INFO: renamed from: d */
        public int f54240d;

        /* JADX INFO: renamed from: e */
        public boolean f54241e;

        /* JADX INFO: renamed from: c */
        public final List f54239c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f54238b = new Object();

        public c(InterfaceC4174ae interfaceC4174ae, boolean z2) {
            this.f54237a = new C5238wc(interfaceC4174ae, z2);
        }

        @Override // com.applovin.impl.InterfaceC4286de
        /* JADX INFO: renamed from: a */
        public Object mo46517a() {
            return this.f54238b;
        }

        /* JADX INFO: renamed from: a */
        public void m47616a(int i3) {
            this.f54240d = i3;
            this.f54241e = false;
            this.f54239c.clear();
        }

        @Override // com.applovin.impl.InterfaceC4286de
        /* JADX INFO: renamed from: b */
        public AbstractC4370fo mo46518b() {
            return this.f54237a.m53455i();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ee$d */
    /* JADX INFO: loaded from: classes2.dex */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo47217a();
    }

    public C4323ee(d dVar, C4896r0 c4896r0, Handler handler) {
        this.f54222d = dVar;
        InterfaceC4211be.a aVar = new InterfaceC4211be.a();
        this.f54223e = aVar;
        InterfaceC5343z6.a aVar2 = new InterfaceC5343z6.a();
        this.f54224f = aVar2;
        this.f54225g = new HashMap();
        this.f54226h = new HashSet();
        if (c4896r0 != null) {
            aVar.m46556a(handler, c4896r0);
            aVar2.m54396a(handler, c4896r0);
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object m47589a(c cVar, Object obj) {
        return AbstractC4196b.m46321a(cVar.f54238b, obj);
    }

    /* JADX INFO: renamed from: a */
    private static Object m47590a(Object obj) {
        return AbstractC4196b.m46323c(obj);
    }

    /* JADX INFO: renamed from: a */
    private void m47591a(int i3, int i4) {
        while (i3 < this.f54219a.size()) {
            ((c) this.f54219a.get(i3)).f54240d += i4;
            i3++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m47592a(InterfaceC4174ae interfaceC4174ae, AbstractC4370fo abstractC4370fo) {
        this.f54222d.mo47217a();
    }

    /* JADX INFO: renamed from: a */
    private void m47593a(c cVar) {
        b bVar = (b) this.f54225g.get(cVar);
        if (bVar != null) {
            bVar.f54234a.mo46046a(bVar.f54235b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m47595b(c cVar, int i3) {
        return i3 + cVar.f54240d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static InterfaceC4174ae.a m47596b(c cVar, InterfaceC4174ae.a aVar) {
        for (int i3 = 0; i3 < cVar.f54239c.size(); i3++) {
            if (((InterfaceC4174ae.a) cVar.f54239c.get(i3)).f60425d == aVar.f60425d) {
                return aVar.m46056b(m47589a(cVar, aVar.f60422a));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static Object m47598b(Object obj) {
        return AbstractC4196b.m46324d(obj);
    }

    /* JADX INFO: renamed from: b */
    private void m47599b() {
        Iterator it = this.f54226h.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f54239c.isEmpty()) {
                m47593a(cVar);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m47600b(int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            c cVar = (c) this.f54219a.remove(i5);
            this.f54221c.remove(cVar.f54238b);
            m47591a(i5, -cVar.f54237a.m53455i().mo48072b());
            cVar.f54241e = true;
            if (this.f54228j) {
                m47602c(cVar);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m47601b(c cVar) {
        this.f54226h.add(cVar);
        b bVar = (b) this.f54225g.get(cVar);
        if (bVar != null) {
            bVar.f54234a.mo46052b(bVar.f54235b);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m47602c(c cVar) {
        if (cVar.f54241e && cVar.f54239c.isEmpty()) {
            b bVar = (b) AbstractC4198b1.m46363a((b) this.f54225g.remove(cVar));
            bVar.f54234a.mo46053c(bVar.f54235b);
            bVar.f54234a.mo46048a((InterfaceC4211be) bVar.f54236c);
            bVar.f54234a.mo46050a((InterfaceC5343z6) bVar.f54236c);
            this.f54226h.remove(cVar);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m47603d(c cVar) {
        C5238wc c5238wc = cVar.f54237a;
        InterfaceC4174ae.b bVar = new InterfaceC4174ae.b() { // from class: com.applovin.impl.dv
            @Override // com.applovin.impl.InterfaceC4174ae.b
            /* JADX INFO: renamed from: a */
            public final void mo46057a(InterfaceC4174ae interfaceC4174ae, AbstractC4370fo abstractC4370fo) {
                this.f54054a.m47592a(interfaceC4174ae, abstractC4370fo);
            }
        };
        a aVar = new a(cVar);
        this.f54225g.put(cVar, new b(c5238wc, bVar, aVar));
        c5238wc.mo46044a(AbstractC5288xp.m53965b(), (InterfaceC4211be) aVar);
        c5238wc.mo46045a(AbstractC5288xp.m53965b(), (InterfaceC5343z6) aVar);
        c5238wc.mo46047a(bVar, this.f54229k);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4370fo m47604a() {
        if (this.f54219a.isEmpty()) {
            return AbstractC4370fo.f54481a;
        }
        int iMo48072b = 0;
        for (int i3 = 0; i3 < this.f54219a.size(); i3++) {
            c cVar = (c) this.f54219a.get(i3);
            cVar.f54240d = iMo48072b;
            iMo48072b += cVar.f54237a.m53455i().mo48072b();
        }
        return new C5095sh(this.f54219a, this.f54227i);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4370fo m47605a(int i3, int i4, InterfaceC5245wj interfaceC5245wj) {
        AbstractC4198b1.m46366a(i3 >= 0 && i3 <= i4 && i4 <= m47612c());
        this.f54227i = interfaceC5245wj;
        m47600b(i3, i4);
        return m47604a();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4370fo m47606a(int i3, List list, InterfaceC5245wj interfaceC5245wj) {
        if (!list.isEmpty()) {
            this.f54227i = interfaceC5245wj;
            for (int i4 = i3; i4 < list.size() + i3; i4++) {
                c cVar = (c) list.get(i4 - i3);
                if (i4 > 0) {
                    c cVar2 = (c) this.f54219a.get(i4 - 1);
                    cVar.m47616a(cVar2.f54240d + cVar2.f54237a.m53455i().mo48072b());
                } else {
                    cVar.m47616a(0);
                }
                m47591a(i4, cVar.f54237a.m53455i().mo48072b());
                this.f54219a.add(i4, cVar);
                this.f54221c.put(cVar.f54238b, cVar);
                if (this.f54228j) {
                    m47603d(cVar);
                    if (this.f54220b.isEmpty()) {
                        this.f54226h.add(cVar);
                    } else {
                        m47593a(cVar);
                    }
                }
            }
        }
        return m47604a();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4370fo m47607a(InterfaceC5245wj interfaceC5245wj) {
        int iM47612c = m47612c();
        if (interfaceC5245wj.mo53507a() != iM47612c) {
            interfaceC5245wj = interfaceC5245wj.mo53514d().mo53512b(0, iM47612c);
        }
        this.f54227i = interfaceC5245wj;
        return m47604a();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4370fo m47608a(List list, InterfaceC5245wj interfaceC5245wj) {
        m47600b(0, this.f54219a.size());
        return m47606a(this.f54219a.size(), list, interfaceC5245wj);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC5202vd m47609a(InterfaceC4174ae.a aVar, InterfaceC4742n0 interfaceC4742n0, long j3) {
        Object objM47598b = m47598b(aVar.f60422a);
        InterfaceC4174ae.a aVarM46056b = aVar.m46056b(m47590a(aVar.f60422a));
        c cVar = (c) AbstractC4198b1.m46363a((c) this.f54221c.get(objM47598b));
        m47601b(cVar);
        cVar.f54239c.add(aVarM46056b);
        C5201vc c5201vcMo46043a = cVar.f54237a.mo46043a(aVarM46056b, interfaceC4742n0, j3);
        this.f54220b.put(c5201vcMo46043a, cVar);
        m47599b();
        return c5201vcMo46043a;
    }

    /* JADX INFO: renamed from: a */
    public void m47610a(InterfaceC5202vd interfaceC5202vd) {
        c cVar = (c) AbstractC4198b1.m46363a((c) this.f54220b.remove(interfaceC5202vd));
        cVar.f54237a.mo46049a(interfaceC5202vd);
        cVar.f54239c.remove(((C5201vc) interfaceC5202vd).f59827a);
        if (!this.f54220b.isEmpty()) {
            m47599b();
        }
        m47602c(cVar);
    }

    /* JADX INFO: renamed from: a */
    public void m47611a(InterfaceC5287xo interfaceC5287xo) {
        AbstractC4198b1.m46369b(!this.f54228j);
        this.f54229k = interfaceC5287xo;
        for (int i3 = 0; i3 < this.f54219a.size(); i3++) {
            c cVar = (c) this.f54219a.get(i3);
            m47603d(cVar);
            this.f54226h.add(cVar);
        }
        this.f54228j = true;
    }

    /* JADX INFO: renamed from: c */
    public int m47612c() {
        return this.f54219a.size();
    }

    /* JADX INFO: renamed from: d */
    public boolean m47613d() {
        return this.f54228j;
    }

    /* JADX INFO: renamed from: e */
    public void m47614e() {
        for (b bVar : this.f54225g.values()) {
            try {
                bVar.f54234a.mo46053c(bVar.f54235b);
            } catch (RuntimeException e3) {
                AbstractC4791oc.m50446a("MediaSourceList", "Failed to release child source.", e3);
            }
            bVar.f54234a.mo46048a((InterfaceC4211be) bVar.f54236c);
            bVar.f54234a.mo46050a((InterfaceC5343z6) bVar.f54236c);
        }
        this.f54225g.clear();
        this.f54226h.clear();
        this.f54228j = false;
    }
}
