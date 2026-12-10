package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.hj */
/* JADX INFO: loaded from: classes14.dex */
public final class C4439hj implements InterfaceC4297dp {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4402gj f54964a;

    /* JADX INFO: renamed from: b */
    private final C4177ah f54965b = new C4177ah(32);

    /* JADX INFO: renamed from: c */
    private int f54966c;

    /* JADX INFO: renamed from: d */
    private int f54967d;

    /* JADX INFO: renamed from: e */
    private boolean f54968e;

    /* JADX INFO: renamed from: f */
    private boolean f54969f;

    public C4439hj(InterfaceC4402gj interfaceC4402gj) {
        this.f54964a = interfaceC4402gj;
    }

    @Override // com.applovin.impl.InterfaceC4297dp
    /* JADX INFO: renamed from: a */
    public void mo47377a() {
        this.f54969f = true;
    }

    @Override // com.applovin.impl.InterfaceC4297dp
    /* JADX INFO: renamed from: a */
    public void mo47378a(C4177ah c4177ah, int i3) {
        int iM46088d;
        boolean z2 = (i3 & 1) != 0;
        if (z2) {
            iM46088d = c4177ah.m46088d() + c4177ah.m46111w();
        } else {
            iM46088d = -1;
        }
        if (this.f54969f) {
            if (!z2) {
                return;
            }
            this.f54969f = false;
            c4177ah.m46093f(iM46088d);
            this.f54967d = 0;
        }
        while (c4177ah.m46076a() > 0) {
            int i4 = this.f54967d;
            if (i4 < 3) {
                if (i4 == 0) {
                    int iM46111w = c4177ah.m46111w();
                    c4177ah.m46093f(c4177ah.m46088d() - 1);
                    if (iM46111w == 255) {
                        this.f54969f = true;
                        return;
                    }
                }
                int iMin = Math.min(c4177ah.m46076a(), 3 - this.f54967d);
                c4177ah.m46083a(this.f54965b.m46087c(), this.f54967d, iMin);
                int i5 = this.f54967d + iMin;
                this.f54967d = i5;
                if (i5 == 3) {
                    this.f54965b.m46093f(0);
                    this.f54965b.m46091e(3);
                    this.f54965b.m46095g(1);
                    int iM46111w2 = this.f54965b.m46111w();
                    int iM46111w3 = this.f54965b.m46111w();
                    this.f54968e = (iM46111w2 & 128) != 0;
                    this.f54966c = (((iM46111w2 & 15) << 8) | iM46111w3) + 3;
                    int iM46084b = this.f54965b.m46084b();
                    int i6 = this.f54966c;
                    if (iM46084b < i6) {
                        this.f54965b.m46079a(Math.min(4098, Math.max(i6, this.f54965b.m46084b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c4177ah.m46076a(), this.f54966c - this.f54967d);
                c4177ah.m46083a(this.f54965b.m46087c(), this.f54967d, iMin2);
                int i7 = this.f54967d + iMin2;
                this.f54967d = i7;
                int i8 = this.f54966c;
                if (i7 != i8) {
                    continue;
                } else {
                    if (!this.f54968e) {
                        this.f54965b.m46091e(i8);
                    } else {
                        if (AbstractC5288xp.m53920a(this.f54965b.m46087c(), 0, this.f54966c, -1) != 0) {
                            this.f54969f = true;
                            return;
                        }
                        this.f54965b.m46091e(this.f54966c - 4);
                    }
                    this.f54965b.m46093f(0);
                    this.f54964a.mo47014a(this.f54965b);
                    this.f54967d = 0;
                }
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4297dp
    /* JADX INFO: renamed from: a */
    public void mo47379a(C4444ho c4444ho, InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        this.f54964a.mo47015a(c4444ho, interfaceC4575l8, dVar);
        this.f54969f = true;
    }
}
