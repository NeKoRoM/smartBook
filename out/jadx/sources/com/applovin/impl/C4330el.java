package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.el */
/* JADX INFO: loaded from: classes11.dex */
public final class C4330el implements InterfaceC4575l8 {

    /* JADX INFO: renamed from: a */
    private final long f54276a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4575l8 f54277b;

    /* JADX INFO: renamed from: com.applovin.impl.el$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements InterfaceC4476ij {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4476ij f54278a;

        a(InterfaceC4476ij interfaceC4476ij) {
            this.f54278a = interfaceC4476ij;
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public InterfaceC4476ij.a mo47397b(long j3) {
            InterfaceC4476ij.a aVarMo47397b = this.f54278a.mo47397b(j3);
            C4549kj c4549kj = aVarMo47397b.f55259a;
            C4549kj c4549kj2 = new C4549kj(c4549kj.f55886a, c4549kj.f55887b + C4330el.this.f54276a);
            C4549kj c4549kj3 = aVarMo47397b.f55260b;
            return new InterfaceC4476ij.a(c4549kj2, new C4549kj(c4549kj3.f55886a, c4549kj3.f55887b + C4330el.this.f54276a));
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public boolean mo47398b() {
            return this.f54278a.mo47398b();
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: d */
        public long mo47400d() {
            return this.f54278a.mo47400d();
        }
    }

    public C4330el(long j3, InterfaceC4575l8 interfaceC4575l8) {
        this.f54276a = j3;
        this.f54277b = interfaceC4575l8;
    }

    @Override // com.applovin.impl.InterfaceC4575l8
    /* JADX INFO: renamed from: a */
    public InterfaceC4883qo mo46151a(int i3, int i4) {
        return this.f54277b.mo46151a(i3, i4);
    }

    @Override // com.applovin.impl.InterfaceC4575l8
    /* JADX INFO: renamed from: a */
    public void mo46156a(InterfaceC4476ij interfaceC4476ij) {
        this.f54277b.mo46156a(new a(interfaceC4476ij));
    }

    @Override // com.applovin.impl.InterfaceC4575l8
    /* JADX INFO: renamed from: c */
    public void mo46164c() {
        this.f54277b.mo46164c();
    }
}
