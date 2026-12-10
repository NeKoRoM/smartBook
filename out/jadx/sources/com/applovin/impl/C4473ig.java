package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.ig */
/* JADX INFO: loaded from: classes.dex */
final class C4473ig {

    /* JADX INFO: renamed from: a */
    public int f55216a;

    /* JADX INFO: renamed from: b */
    public int f55217b;

    /* JADX INFO: renamed from: c */
    public long f55218c;

    /* JADX INFO: renamed from: d */
    public long f55219d;

    /* JADX INFO: renamed from: e */
    public long f55220e;

    /* JADX INFO: renamed from: f */
    public long f55221f;

    /* JADX INFO: renamed from: g */
    public int f55222g;

    /* JADX INFO: renamed from: h */
    public int f55223h;

    /* JADX INFO: renamed from: i */
    public int f55224i;

    /* JADX INFO: renamed from: j */
    public final int[] f55225j = new int[255];

    /* JADX INFO: renamed from: k */
    private final C4177ah f55226k = new C4177ah(255);

    C4473ig() {
    }

    /* JADX INFO: renamed from: a */
    public void m48815a() {
        this.f55216a = 0;
        this.f55217b = 0;
        this.f55218c = 0L;
        this.f55219d = 0L;
        this.f55220e = 0L;
        this.f55221f = 0L;
        this.f55222g = 0;
        this.f55223h = 0;
        this.f55224i = 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m48816a(InterfaceC4538k8 interfaceC4538k8) {
        return m48817a(interfaceC4538k8, -1L);
    }

    /* JADX INFO: renamed from: a */
    public boolean m48817a(InterfaceC4538k8 interfaceC4538k8, long j3) {
        AbstractC4198b1.m46366a(interfaceC4538k8.mo45814f() == interfaceC4538k8.mo45812d());
        this.f55226k.m46089d(4);
        while (true) {
            if ((j3 != -1 && interfaceC4538k8.mo45814f() + 4 >= j3) || !AbstractC4612m8.m49679a(interfaceC4538k8, this.f55226k.m46087c(), 0, 4, true)) {
                break;
            }
            this.f55226k.m46093f(0);
            if (this.f55226k.m46113y() == 1332176723) {
                interfaceC4538k8.mo45807b();
                return true;
            }
            interfaceC4538k8.mo45802a(1);
        }
        do {
            if (j3 != -1 && interfaceC4538k8.mo45814f() >= j3) {
                break;
            }
        } while (interfaceC4538k8.mo45805b(1) != -1);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m48818a(InterfaceC4538k8 interfaceC4538k8, boolean z2) throws C4250ch {
        m48815a();
        this.f55226k.m46089d(27);
        if (!AbstractC4612m8.m49679a(interfaceC4538k8, this.f55226k.m46087c(), 0, 27, z2) || this.f55226k.m46113y() != 1332176723) {
            return false;
        }
        int iM46111w = this.f55226k.m46111w();
        this.f55216a = iM46111w;
        if (iM46111w != 0) {
            if (z2) {
                return false;
            }
            throw C4250ch.m46848a("unsupported bit stream revision");
        }
        this.f55217b = this.f55226k.m46111w();
        this.f55218c = this.f55226k.m46102n();
        this.f55219d = this.f55226k.m46104p();
        this.f55220e = this.f55226k.m46104p();
        this.f55221f = this.f55226k.m46104p();
        int iM46111w2 = this.f55226k.m46111w();
        this.f55222g = iM46111w2;
        this.f55223h = iM46111w2 + 27;
        this.f55226k.m46089d(iM46111w2);
        if (!AbstractC4612m8.m49679a(interfaceC4538k8, this.f55226k.m46087c(), 0, this.f55222g, z2)) {
            return false;
        }
        for (int i3 = 0; i3 < this.f55222g; i3++) {
            this.f55225j[i3] = this.f55226k.m46111w();
            this.f55224i += this.f55225j[i3];
        }
        return true;
    }
}
