package com.applovin.impl;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.applovin.impl.i6 */
/* JADX INFO: loaded from: classes8.dex */
final class C4463i6 implements InterfaceC4509jg {

    /* JADX INFO: renamed from: a */
    private final C4473ig f55112a;

    /* JADX INFO: renamed from: b */
    private final long f55113b;

    /* JADX INFO: renamed from: c */
    private final long f55114c;

    /* JADX INFO: renamed from: d */
    private final AbstractC4404gl f55115d;

    /* JADX INFO: renamed from: e */
    private int f55116e;

    /* JADX INFO: renamed from: f */
    private long f55117f;

    /* JADX INFO: renamed from: g */
    private long f55118g;

    /* JADX INFO: renamed from: h */
    private long f55119h;

    /* JADX INFO: renamed from: i */
    private long f55120i;

    /* JADX INFO: renamed from: j */
    private long f55121j;

    /* JADX INFO: renamed from: k */
    private long f55122k;

    /* JADX INFO: renamed from: l */
    private long f55123l;

    /* JADX INFO: renamed from: com.applovin.impl.i6$b */
    /* JADX INFO: loaded from: classes9.dex */
    private final class b implements InterfaceC4476ij {
        private b() {
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public InterfaceC4476ij.a mo47397b(long j3) {
            return new InterfaceC4476ij.a(new C4549kj(j3, AbstractC5288xp.m53964b((C4463i6.this.f55113b + ((C4463i6.this.f55115d.m48301b(j3) * (C4463i6.this.f55114c - C4463i6.this.f55113b)) / C4463i6.this.f55117f)) - 30000, C4463i6.this.f55113b, C4463i6.this.f55114c - 1)));
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public boolean mo47398b() {
            return true;
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: d */
        public long mo47400d() {
            return C4463i6.this.f55115d.m48298a(C4463i6.this.f55117f);
        }
    }

    public C4463i6(AbstractC4404gl abstractC4404gl, long j3, long j4, long j5, long j6, boolean z2) {
        AbstractC4198b1.m46366a(j3 >= 0 && j4 > j3);
        this.f55115d = abstractC4404gl;
        this.f55113b = j3;
        this.f55114c = j4;
        if (j5 == j4 - j3 || z2) {
            this.f55117f = j6;
            this.f55116e = 4;
        } else {
            this.f55116e = 0;
        }
        this.f55112a = new C4473ig();
    }

    /* JADX INFO: renamed from: b */
    private long m48698b(InterfaceC4538k8 interfaceC4538k8) throws IOException {
        if (this.f55120i == this.f55121j) {
            return -1L;
        }
        long jMo45814f = interfaceC4538k8.mo45814f();
        if (!this.f55112a.m48817a(interfaceC4538k8, this.f55121j)) {
            long j3 = this.f55120i;
            if (j3 != jMo45814f) {
                return j3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f55112a.m48818a(interfaceC4538k8, false);
        interfaceC4538k8.mo45807b();
        long j4 = this.f55119h;
        C4473ig c4473ig = this.f55112a;
        long j5 = c4473ig.f55218c;
        long j6 = j4 - j5;
        int i3 = c4473ig.f55223h + c4473ig.f55224i;
        if (0 <= j6 && j6 < 72000) {
            return -1L;
        }
        if (j6 < 0) {
            this.f55121j = jMo45814f;
            this.f55123l = j5;
        } else {
            this.f55120i = interfaceC4538k8.mo45814f() + ((long) i3);
            this.f55122k = this.f55112a.f55218c;
        }
        long j7 = this.f55121j;
        long j8 = this.f55120i;
        if (j7 - j8 < 100000) {
            this.f55121j = j8;
            return j8;
        }
        long jMo45814f2 = interfaceC4538k8.mo45814f() - (((long) i3) * (j6 <= 0 ? 2L : 1L));
        long j9 = this.f55121j;
        long j10 = this.f55120i;
        return AbstractC5288xp.m53964b(jMo45814f2 + ((j6 * (j9 - j10)) / (this.f55123l - this.f55122k)), j10, j9 - 1);
    }

    /* JADX INFO: renamed from: d */
    private void m48701d(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        while (true) {
            this.f55112a.m48816a(interfaceC4538k8);
            this.f55112a.m48818a(interfaceC4538k8, false);
            C4473ig c4473ig = this.f55112a;
            if (c4473ig.f55218c > this.f55119h) {
                interfaceC4538k8.mo45807b();
                return;
            } else {
                interfaceC4538k8.mo45802a(c4473ig.f55223h + c4473ig.f55224i);
                this.f55120i = interfaceC4538k8.mo45814f();
                this.f55122k = this.f55112a.f55218c;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4509jg
    /* JADX INFO: renamed from: a */
    public long mo48302a(InterfaceC4538k8 interfaceC4538k8) throws IOException {
        int i3 = this.f55116e;
        if (i3 == 0) {
            long jMo45814f = interfaceC4538k8.mo45814f();
            this.f55118g = jMo45814f;
            this.f55116e = 1;
            long j3 = this.f55114c - 65307;
            if (j3 > jMo45814f) {
                return j3;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                long jM48698b = m48698b(interfaceC4538k8);
                if (jM48698b != -1) {
                    return jM48698b;
                }
                this.f55116e = 3;
            } else if (i3 != 3) {
                if (i3 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m48701d(interfaceC4538k8);
            this.f55116e = 4;
            return -(this.f55122k + 2);
        }
        this.f55117f = m48703c(interfaceC4538k8);
        this.f55116e = 4;
        return this.f55118g;
    }

    @Override // com.applovin.impl.InterfaceC4509jg
    /* JADX INFO: renamed from: a */
    public void mo48304a(long j3) {
        this.f55119h = AbstractC5288xp.m53964b(j3, 0L, this.f55117f - 1);
        this.f55116e = 2;
        this.f55120i = this.f55113b;
        this.f55121j = this.f55114c;
        this.f55122k = 0L;
        this.f55123l = this.f55117f;
    }

    @Override // com.applovin.impl.InterfaceC4509jg
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b mo48303a() {
        if (this.f55117f != 0) {
            return new b();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    long m48703c(InterfaceC4538k8 interfaceC4538k8) throws C4250ch, EOFException {
        this.f55112a.m48815a();
        if (!this.f55112a.m48816a(interfaceC4538k8)) {
            throw new EOFException();
        }
        this.f55112a.m48818a(interfaceC4538k8, false);
        C4473ig c4473ig = this.f55112a;
        interfaceC4538k8.mo45802a(c4473ig.f55223h + c4473ig.f55224i);
        long j3 = this.f55112a.f55218c;
        while (true) {
            C4473ig c4473ig2 = this.f55112a;
            if ((c4473ig2.f55217b & 4) == 4 || !c4473ig2.m48816a(interfaceC4538k8) || interfaceC4538k8.mo45814f() >= this.f55114c || !this.f55112a.m48818a(interfaceC4538k8, true)) {
                break;
            }
            C4473ig c4473ig3 = this.f55112a;
            if (!AbstractC4612m8.m49678a(interfaceC4538k8, c4473ig3.f55223h + c4473ig3.f55224i)) {
                break;
            }
            j3 = this.f55112a.f55218c;
        }
        return j3;
    }
}
