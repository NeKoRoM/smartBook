package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.bl */
/* JADX INFO: loaded from: classes7.dex */
public final class C4218bl implements InterfaceC4359fd {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4570l3 f53420a;

    /* JADX INFO: renamed from: b */
    private boolean f53421b;

    /* JADX INFO: renamed from: c */
    private long f53422c;

    /* JADX INFO: renamed from: d */
    private long f53423d;

    /* JADX INFO: renamed from: f */
    private C4833ph f53424f = C4833ph.f57374d;

    public C4218bl(InterfaceC4570l3 interfaceC4570l3) {
        this.f53420a = interfaceC4570l3;
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: a */
    public C4833ph mo46657a() {
        return this.f53424f;
    }

    /* JADX INFO: renamed from: a */
    public void m46658a(long j3) {
        this.f53422c = j3;
        if (this.f53421b) {
            this.f53423d = this.f53420a.mo49376c();
        }
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: a */
    public void mo46659a(C4833ph c4833ph) {
        if (this.f53421b) {
            m46658a(mo46662p());
        }
        this.f53424f = c4833ph;
    }

    /* JADX INFO: renamed from: b */
    public void m46660b() {
        if (this.f53421b) {
            return;
        }
        this.f53423d = this.f53420a.mo49376c();
        this.f53421b = true;
    }

    /* JADX INFO: renamed from: c */
    public void m46661c() {
        if (this.f53421b) {
            m46658a(mo46662p());
            this.f53421b = false;
        }
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: p */
    public long mo46662p() {
        long j3 = this.f53422c;
        if (!this.f53421b) {
            return j3;
        }
        long jMo49376c = this.f53420a.mo49376c() - this.f53423d;
        C4833ph c4833ph = this.f53424f;
        return j3 + (c4833ph.f57376a == 1.0f ? AbstractC5117t2.m52559a(jMo49376c) : c4833ph.m50697a(jMo49376c));
    }
}
