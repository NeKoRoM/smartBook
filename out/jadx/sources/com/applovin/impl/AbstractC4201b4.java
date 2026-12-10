package com.applovin.impl;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.applovin.impl.b4 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC4201b4 extends AbstractC4235c2 {

    /* JADX INFO: renamed from: g */
    private final HashMap f53226g = new HashMap();

    /* JADX INFO: renamed from: h */
    private Handler f53227h;

    /* JADX INFO: renamed from: i */
    private InterfaceC5287xo f53228i;

    /* JADX INFO: renamed from: com.applovin.impl.b4$a */
    /* JADX INFO: loaded from: classes6.dex */
    private final class a implements InterfaceC4211be, InterfaceC5343z6 {

        /* JADX INFO: renamed from: a */
        private final Object f53229a;

        /* JADX INFO: renamed from: b */
        private InterfaceC4211be.a f53230b;

        /* JADX INFO: renamed from: c */
        private InterfaceC5343z6.a f53231c;

        public a(Object obj) {
            this.f53230b = AbstractC4201b4.this.m46755b((InterfaceC4174ae.a) null);
            this.f53231c = AbstractC4201b4.this.m46753a((InterfaceC4174ae.a) null);
            this.f53229a = obj;
        }

        /* JADX INFO: renamed from: a */
        private C5128td m46382a(C5128td c5128td) {
            long jM46374a = AbstractC4201b4.this.m46374a(this.f53229a, c5128td.f59241f);
            long jM46374a2 = AbstractC4201b4.this.m46374a(this.f53229a, c5128td.f59242g);
            return (jM46374a == c5128td.f59241f && jM46374a2 == c5128td.f59242g) ? c5128td : new C5128td(c5128td.f59236a, c5128td.f59237b, c5128td.f59238c, c5128td.f59239d, c5128td.f59240e, jM46374a, jM46374a2);
        }

        /* JADX INFO: renamed from: f */
        private boolean m46383f(int i3, InterfaceC4174ae.a aVar) {
            InterfaceC4174ae.a aVarMo46375a;
            if (aVar != null) {
                aVarMo46375a = AbstractC4201b4.this.mo46375a(this.f53229a, aVar);
                if (aVarMo46375a == null) {
                    return false;
                }
            } else {
                aVarMo46375a = null;
            }
            int iM46373a = AbstractC4201b4.this.m46373a(this.f53229a, i3);
            InterfaceC4211be.a aVar2 = this.f53230b;
            if (aVar2.f53335a != iM46373a || !AbstractC5288xp.m53949a(aVar2.f53336b, aVarMo46375a)) {
                this.f53230b = AbstractC4201b4.this.m46751a(iM46373a, aVarMo46375a, 0L);
            }
            InterfaceC5343z6.a aVar3 = this.f53231c;
            if (aVar3.f60842a == iM46373a && AbstractC5288xp.m53949a(aVar3.f60843b, aVarMo46375a)) {
                return true;
            }
            this.f53231c = AbstractC4201b4.this.m46752a(iM46373a, aVarMo46375a);
            return true;
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: a */
        public void mo46384a(int i3, InterfaceC4174ae.a aVar) {
            if (m46383f(i3, aVar)) {
                this.f53231c.m54398b();
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: a */
        public void mo46385a(int i3, InterfaceC4174ae.a aVar, int i4) {
            if (m46383f(i3, aVar)) {
                this.f53231c.m54395a(i4);
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: a */
        public void mo46386a(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td) {
            if (m46383f(i3, aVar)) {
                this.f53230b.m46560a(c4616mc, m46382a(c5128td));
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: a */
        public void mo46387a(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td, IOException iOException, boolean z2) {
            if (m46383f(i3, aVar)) {
                this.f53230b.m46561a(c4616mc, m46382a(c5128td), iOException, z2);
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: a */
        public void mo46388a(int i3, InterfaceC4174ae.a aVar, C5128td c5128td) {
            if (m46383f(i3, aVar)) {
                this.f53230b.m46562a(m46382a(c5128td));
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: a */
        public void mo46389a(int i3, InterfaceC4174ae.a aVar, Exception exc) {
            if (m46383f(i3, aVar)) {
                this.f53231c.m54397a(exc);
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: b */
        public void mo46390b(int i3, InterfaceC4174ae.a aVar) {
            if (m46383f(i3, aVar)) {
                this.f53231c.m54400d();
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: b */
        public void mo46391b(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td) {
            if (m46383f(i3, aVar)) {
                this.f53230b.m46566c(c4616mc, m46382a(c5128td));
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: c */
        public void mo46392c(int i3, InterfaceC4174ae.a aVar) {
            if (m46383f(i3, aVar)) {
                this.f53231c.m54399c();
            }
        }

        @Override // com.applovin.impl.InterfaceC4211be
        /* JADX INFO: renamed from: c */
        public void mo46393c(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td) {
            if (m46383f(i3, aVar)) {
                this.f53230b.m46564b(c4616mc, m46382a(c5128td));
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: d */
        public void mo46394d(int i3, InterfaceC4174ae.a aVar) {
            if (m46383f(i3, aVar)) {
                this.f53231c.m54394a();
            }
        }

        @Override // com.applovin.impl.InterfaceC5343z6
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo46395e(int i3, InterfaceC4174ae.a aVar) {
            z90.m54422a(this, i3, aVar);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.b4$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4174ae f53233a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4174ae.b f53234b;

        /* JADX INFO: renamed from: c */
        public final a f53235c;

        public b(InterfaceC4174ae interfaceC4174ae, InterfaceC4174ae.b bVar, a aVar) {
            this.f53233a = interfaceC4174ae;
            this.f53234b = bVar;
            this.f53235c = aVar;
        }
    }

    protected AbstractC4201b4() {
    }

    /* JADX INFO: renamed from: a */
    protected int m46373a(Object obj, int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: a */
    protected long m46374a(Object obj, long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: a */
    protected abstract InterfaceC4174ae.a mo46375a(Object obj, InterfaceC4174ae.a aVar);

    @Override // com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: a */
    protected void mo46376a(InterfaceC5287xo interfaceC5287xo) {
        this.f53228i = interfaceC5287xo;
        this.f53227h = AbstractC5288xp.m53928a();
    }

    /* JADX INFO: renamed from: a */
    protected final void m46377a(final Object obj, InterfaceC4174ae interfaceC4174ae) {
        AbstractC4198b1.m46366a(!this.f53226g.containsKey(obj));
        InterfaceC4174ae.b bVar = new InterfaceC4174ae.b() { // from class: com.applovin.impl.zs
            @Override // com.applovin.impl.InterfaceC4174ae.b
            /* JADX INFO: renamed from: a */
            public final void mo46057a(InterfaceC4174ae interfaceC4174ae2, AbstractC4370fo abstractC4370fo) {
                this.f60956a.m46371a(obj, interfaceC4174ae2, abstractC4370fo);
            }
        };
        a aVar = new a(obj);
        this.f53226g.put(obj, new b(interfaceC4174ae, bVar, aVar));
        interfaceC4174ae.mo46044a((Handler) AbstractC4198b1.m46363a(this.f53227h), (InterfaceC4211be) aVar);
        interfaceC4174ae.mo46045a((Handler) AbstractC4198b1.m46363a(this.f53227h), (InterfaceC5343z6) aVar);
        interfaceC4174ae.mo46047a(bVar, this.f53228i);
        if (m46756g()) {
            return;
        }
        interfaceC4174ae.mo46046a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract void m46371a(Object obj, InterfaceC4174ae interfaceC4174ae, AbstractC4370fo abstractC4370fo);

    @Override // com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: e */
    protected void mo46379e() {
        for (b bVar : this.f53226g.values()) {
            bVar.f53233a.mo46046a(bVar.f53234b);
        }
    }

    @Override // com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: f */
    protected void mo46380f() {
        for (b bVar : this.f53226g.values()) {
            bVar.f53233a.mo46052b(bVar.f53234b);
        }
    }

    @Override // com.applovin.impl.AbstractC4235c2
    /* JADX INFO: renamed from: h */
    protected void mo46381h() {
        for (b bVar : this.f53226g.values()) {
            bVar.f53233a.mo46053c(bVar.f53234b);
            bVar.f53233a.mo46048a((InterfaceC4211be) bVar.f53235c);
            bVar.f53233a.mo46050a((InterfaceC5343z6) bVar.f53235c);
        }
        this.f53226g.clear();
    }
}
