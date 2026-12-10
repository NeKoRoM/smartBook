package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.g6 */
/* JADX INFO: loaded from: classes9.dex */
final class C4389g6 implements InterfaceC4359fd {

    /* JADX INFO: renamed from: a */
    private final C4218bl f54621a;

    /* JADX INFO: renamed from: b */
    private final a f54622b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4877qi f54623c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4359fd f54624d;

    /* JADX INFO: renamed from: f */
    private boolean f54625f = true;

    /* JADX INFO: renamed from: g */
    private boolean f54626g;

    /* JADX INFO: renamed from: com.applovin.impl.g6$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo47221a(C4833ph c4833ph);
    }

    public C4389g6(a aVar, InterfaceC4570l3 interfaceC4570l3) {
        this.f54622b = aVar;
        this.f54621a = new C4218bl(interfaceC4570l3);
    }

    /* JADX INFO: renamed from: a */
    private boolean m48200a(boolean z2) {
        InterfaceC4877qi interfaceC4877qi = this.f54623c;
        return interfaceC4877qi == null || interfaceC4877qi.mo46708c() || (!this.f54623c.mo46709d() && (z2 || this.f54623c.mo47440j()));
    }

    /* JADX INFO: renamed from: c */
    private void m48201c(boolean z2) {
        if (m48200a(z2)) {
            this.f54625f = true;
            if (this.f54626g) {
                this.f54621a.m46660b();
                return;
            }
            return;
        }
        InterfaceC4359fd interfaceC4359fd = (InterfaceC4359fd) AbstractC4198b1.m46363a(this.f54624d);
        long jMo46662p = interfaceC4359fd.mo46662p();
        if (this.f54625f) {
            if (jMo46662p < this.f54621a.mo46662p()) {
                this.f54621a.m46661c();
                return;
            } else {
                this.f54625f = false;
                if (this.f54626g) {
                    this.f54621a.m46660b();
                }
            }
        }
        this.f54621a.m46658a(jMo46662p);
        C4833ph c4833phMo46657a = interfaceC4359fd.mo46657a();
        if (c4833phMo46657a.equals(this.f54621a.mo46657a())) {
            return;
        }
        this.f54621a.mo46659a(c4833phMo46657a);
        this.f54622b.mo47221a(c4833phMo46657a);
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: a */
    public C4833ph mo46657a() {
        InterfaceC4359fd interfaceC4359fd = this.f54624d;
        return interfaceC4359fd != null ? interfaceC4359fd.mo46657a() : this.f54621a.mo46657a();
    }

    /* JADX INFO: renamed from: a */
    public void m48202a(long j3) {
        this.f54621a.m46658a(j3);
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: a */
    public void mo46659a(C4833ph c4833ph) {
        InterfaceC4359fd interfaceC4359fd = this.f54624d;
        if (interfaceC4359fd != null) {
            interfaceC4359fd.mo46659a(c4833ph);
            c4833ph = this.f54624d.mo46657a();
        }
        this.f54621a.mo46659a(c4833ph);
    }

    /* JADX INFO: renamed from: a */
    public void m48203a(InterfaceC4877qi interfaceC4877qi) {
        if (interfaceC4877qi == this.f54623c) {
            this.f54624d = null;
            this.f54623c = null;
            this.f54625f = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public long m48204b(boolean z2) {
        m48201c(z2);
        return mo46662p();
    }

    /* JADX INFO: renamed from: b */
    public void m48205b() {
        this.f54626g = true;
        this.f54621a.m46660b();
    }

    /* JADX INFO: renamed from: b */
    public void m48206b(InterfaceC4877qi interfaceC4877qi) throws C5344z7 {
        InterfaceC4359fd interfaceC4359fd;
        InterfaceC4359fd interfaceC4359fdMo47442l = interfaceC4877qi.mo47442l();
        if (interfaceC4359fdMo47442l == null || interfaceC4359fdMo47442l == (interfaceC4359fd = this.f54624d)) {
            return;
        }
        if (interfaceC4359fd != null) {
            throw C5344z7.m54403a(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f54624d = interfaceC4359fdMo47442l;
        this.f54623c = interfaceC4877qi;
        interfaceC4359fdMo47442l.mo46659a(this.f54621a.mo46657a());
    }

    /* JADX INFO: renamed from: c */
    public void m48207c() {
        this.f54626g = false;
        this.f54621a.m46661c();
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: p */
    public long mo46662p() {
        return this.f54625f ? this.f54621a.mo46662p() : ((InterfaceC4359fd) AbstractC4198b1.m46363a(this.f54624d)).mo46662p();
    }
}
