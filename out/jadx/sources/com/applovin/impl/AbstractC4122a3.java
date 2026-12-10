package com.applovin.impl;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.applovin.impl.a3 */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC4122a3 implements InterfaceC4800ol {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque f52808a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f52809b;

    /* JADX INFO: renamed from: c */
    private final PriorityQueue f52810c;

    /* JADX INFO: renamed from: d */
    private b f52811d;

    /* JADX INFO: renamed from: e */
    private long f52812e;

    /* JADX INFO: renamed from: f */
    private long f52813f;

    /* JADX INFO: renamed from: com.applovin.impl.a3$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class b extends C4917rl implements Comparable {

        /* JADX INFO: renamed from: k */
        private long f52814k;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (m49371e() != bVar.m49371e()) {
                return m49371e() ? 1 : -1;
            }
            long j3 = this.f57080f - bVar.f57080f;
            if (j3 == 0) {
                j3 = this.f52814k - bVar.f52814k;
                if (j3 == 0) {
                    return 0;
                }
            }
            return j3 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.a3$c */
    static final class c extends AbstractC5099sl {

        /* JADX INFO: renamed from: g */
        private AbstractC5316yg.a f52815g;

        public c(AbstractC5316yg.a aVar) {
            this.f52815g = aVar;
        }

        @Override // com.applovin.impl.AbstractC5316yg
        /* JADX INFO: renamed from: g */
        public final void mo45757g() {
            this.f52815g.mo48148a(this);
        }
    }

    public AbstractC4122a3() {
        for (int i3 = 0; i3 < 10; i3++) {
            this.f52808a.add(new b());
        }
        this.f52809b = new ArrayDeque();
        for (int i4 = 0; i4 < 2; i4++) {
            this.f52809b.add(new c(new AbstractC5316yg.a() { // from class: com.applovin.impl.is
                @Override // com.applovin.impl.AbstractC5316yg.a
                /* JADX INFO: renamed from: a */
                public final void mo48148a(AbstractC5316yg abstractC5316yg) {
                    this.f55302a.m45743a((AbstractC5099sl) abstractC5316yg);
                }
            }));
        }
        this.f52810c = new PriorityQueue();
    }

    /* JADX INFO: renamed from: a */
    private void m45739a(b bVar) {
        bVar.mo48190b();
        this.f52808a.add(bVar);
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: a */
    public void mo45740a() {
    }

    @Override // com.applovin.impl.InterfaceC4800ol
    /* JADX INFO: renamed from: a */
    public void mo45741a(long j3) {
        this.f52812e = j3;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo45742a(C4917rl c4917rl);

    /* JADX INFO: renamed from: a */
    protected void m45743a(AbstractC5099sl abstractC5099sl) {
        abstractC5099sl.mo48190b();
        this.f52809b.add(abstractC5099sl);
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: b */
    public void mo45745b() {
        this.f52813f = 0L;
        this.f52812e = 0L;
        while (!this.f52810c.isEmpty()) {
            m45739a((b) AbstractC5288xp.m53932a((b) this.f52810c.poll()));
        }
        b bVar = this.f52811d;
        if (bVar != null) {
            m45739a(bVar);
            this.f52811d = null;
        }
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo45744a(C4917rl c4917rl) {
        AbstractC4198b1.m46366a(c4917rl == this.f52811d);
        b bVar = (b) c4917rl;
        if (bVar.m49368d()) {
            m45739a(bVar);
        } else {
            long j3 = this.f52813f;
            this.f52813f = 1 + j3;
            bVar.f52814k = j3;
            this.f52810c.add(bVar);
        }
        this.f52811d = null;
    }

    /* JADX INFO: renamed from: e */
    protected abstract InterfaceC4763nl mo45749e();

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C4917rl mo45748d() {
        AbstractC4198b1.m46369b(this.f52811d == null);
        if (this.f52808a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.f52808a.pollFirst();
        this.f52811d = bVar;
        return bVar;
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC5099sl mo45747c() {
        if (this.f52809b.isEmpty()) {
            return null;
        }
        while (!this.f52810c.isEmpty() && ((b) AbstractC5288xp.m53932a((b) this.f52810c.peek())).f57080f <= this.f52812e) {
            b bVar = (b) AbstractC5288xp.m53932a((b) this.f52810c.poll());
            if (bVar.m49371e()) {
                AbstractC5099sl abstractC5099sl = (AbstractC5099sl) AbstractC5288xp.m53932a((AbstractC5099sl) this.f52809b.pollFirst());
                abstractC5099sl.m49365b(4);
                m45739a(bVar);
                return abstractC5099sl;
            }
            mo45742a((C4917rl) bVar);
            if (mo45754j()) {
                InterfaceC4763nl interfaceC4763nlMo45749e = mo45749e();
                AbstractC5099sl abstractC5099sl2 = (AbstractC5099sl) AbstractC5288xp.m53932a((AbstractC5099sl) this.f52809b.pollFirst());
                abstractC5099sl2.m52520a(bVar.f57080f, interfaceC4763nlMo45749e, Long.MAX_VALUE);
                m45739a(bVar);
                return abstractC5099sl2;
            }
            m45739a(bVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    protected final AbstractC5099sl m45752h() {
        return (AbstractC5099sl) this.f52809b.pollFirst();
    }

    /* JADX INFO: renamed from: i */
    protected final long m45753i() {
        return this.f52812e;
    }

    /* JADX INFO: renamed from: j */
    protected abstract boolean mo45754j();
}
