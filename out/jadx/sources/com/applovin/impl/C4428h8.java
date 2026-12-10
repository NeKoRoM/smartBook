package com.applovin.impl;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.h8 */
/* JADX INFO: loaded from: classes5.dex */
public final class C4428h8 implements InterfaceC4800ol {

    /* JADX INFO: renamed from: a */
    private final C4202b5 f54887a = new C4202b5();

    /* JADX INFO: renamed from: b */
    private final C4917rl f54888b = new C4917rl();

    /* JADX INFO: renamed from: c */
    private final Deque f54889c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private int f54890d;

    /* JADX INFO: renamed from: e */
    private boolean f54891e;

    /* JADX INFO: renamed from: com.applovin.impl.h8$a */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class a implements InterfaceC4763nl {

        /* JADX INFO: renamed from: a */
        private final long f54892a;

        /* JADX INFO: renamed from: b */
        private final AbstractC4283db f54893b;

        public a(long j3, AbstractC4283db abstractC4283db) {
            this.f54892a = j3;
            this.f54893b = abstractC4283db;
        }

        @Override // com.applovin.impl.InterfaceC4763nl
        /* JADX INFO: renamed from: a */
        public int mo46228a() {
            return 1;
        }

        @Override // com.applovin.impl.InterfaceC4763nl
        /* JADX INFO: renamed from: a */
        public int mo46229a(long j3) {
            return this.f54892a > j3 ? 0 : -1;
        }

        @Override // com.applovin.impl.InterfaceC4763nl
        /* JADX INFO: renamed from: a */
        public long mo46230a(int i3) {
            AbstractC4198b1.m46366a(i3 == 0);
            return this.f54892a;
        }

        @Override // com.applovin.impl.InterfaceC4763nl
        /* JADX INFO: renamed from: b */
        public List mo46231b(long j3) {
            return j3 >= this.f54892a ? this.f54893b : AbstractC4283db.m47271h();
        }
    }

    public C4428h8() {
        for (int i3 = 0; i3 < 2; i3++) {
            this.f54889c.addFirst(new C4366fk(new AbstractC5316yg.a() { // from class: com.applovin.impl.zx
                @Override // com.applovin.impl.AbstractC5316yg.a
                /* JADX INFO: renamed from: a */
                public final void mo48148a(AbstractC5316yg abstractC5316yg) {
                    this.f60967a.m48447a((AbstractC5099sl) abstractC5316yg);
                }
            }));
        }
        this.f54890d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48447a(AbstractC5099sl abstractC5099sl) {
        AbstractC4198b1.m46369b(this.f54889c.size() < 2);
        AbstractC4198b1.m46366a(!this.f54889c.contains(abstractC5099sl));
        abstractC5099sl.mo48190b();
        this.f54889c.addFirst(abstractC5099sl);
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: a */
    public void mo45740a() {
        this.f54891e = true;
    }

    @Override // com.applovin.impl.InterfaceC4800ol
    /* JADX INFO: renamed from: a */
    public void mo45741a(long j3) {
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo45744a(C4917rl c4917rl) {
        AbstractC4198b1.m46369b(!this.f54891e);
        AbstractC4198b1.m46369b(this.f54890d == 1);
        AbstractC4198b1.m46366a(this.f54888b == c4917rl);
        this.f54890d = 2;
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: b */
    public void mo45745b() {
        AbstractC4198b1.m46369b(!this.f54891e);
        this.f54888b.mo48190b();
        this.f54890d = 0;
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C4917rl mo45748d() {
        AbstractC4198b1.m46369b(!this.f54891e);
        if (this.f54890d != 0) {
            return null;
        }
        this.f54890d = 1;
        return this.f54888b;
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC5099sl mo45747c() {
        AbstractC4198b1.m46369b(!this.f54891e);
        if (this.f54890d != 2 || this.f54889c.isEmpty()) {
            return null;
        }
        AbstractC5099sl abstractC5099sl = (AbstractC5099sl) this.f54889c.removeFirst();
        if (this.f54888b.m49371e()) {
            abstractC5099sl.m49365b(4);
        } else {
            C4917rl c4917rl = this.f54888b;
            abstractC5099sl.m52520a(this.f54888b.f57080f, new a(c4917rl.f57080f, this.f54887a.m46396a(((ByteBuffer) AbstractC4198b1.m46363a(c4917rl.f57078c)).array())), 0L);
        }
        this.f54888b.mo48190b();
        this.f54890d = 0;
        return abstractC5099sl;
    }
}
