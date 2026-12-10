package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.gl */
/* JADX INFO: loaded from: classes9.dex */
abstract class AbstractC4404gl {

    /* JADX INFO: renamed from: b */
    private InterfaceC4883qo f54748b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4575l8 f54749c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4509jg f54750d;

    /* JADX INFO: renamed from: e */
    private long f54751e;

    /* JADX INFO: renamed from: f */
    private long f54752f;

    /* JADX INFO: renamed from: g */
    private long f54753g;

    /* JADX INFO: renamed from: h */
    private int f54754h;

    /* JADX INFO: renamed from: i */
    private int f54755i;

    /* JADX INFO: renamed from: k */
    private long f54757k;

    /* JADX INFO: renamed from: l */
    private boolean f54758l;

    /* JADX INFO: renamed from: m */
    private boolean f54759m;

    /* JADX INFO: renamed from: a */
    private final C4436hg f54747a = new C4436hg();

    /* JADX INFO: renamed from: j */
    private b f54756j = new b();

    /* JADX INFO: renamed from: com.applovin.impl.gl$b */
    /* JADX INFO: loaded from: classes13.dex */
    static class b {

        /* JADX INFO: renamed from: a */
        C4318e9 f54760a;

        /* JADX INFO: renamed from: b */
        InterfaceC4509jg f54761b;

        b() {
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.gl$c */
    /* JADX INFO: loaded from: classes.dex */
    private static final class c implements InterfaceC4509jg {
        private c() {
        }

        @Override // com.applovin.impl.InterfaceC4509jg
        /* JADX INFO: renamed from: a */
        public long mo48302a(InterfaceC4538k8 interfaceC4538k8) {
            return -1L;
        }

        @Override // com.applovin.impl.InterfaceC4509jg
        /* JADX INFO: renamed from: a */
        public InterfaceC4476ij mo48303a() {
            return new InterfaceC4476ij.b(C16907C.TIME_UNSET);
        }

        @Override // com.applovin.impl.InterfaceC4509jg
        /* JADX INFO: renamed from: a */
        public void mo48304a(long j3) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48293a() {
        AbstractC4198b1.m46368b(this.f54748b);
        AbstractC5288xp.m53932a(this.f54749c);
    }

    /* JADX INFO: renamed from: a */
    private boolean m48294a(InterfaceC4538k8 interfaceC4538k8) {
        while (this.f54747a.m48548a(interfaceC4538k8)) {
            this.f54757k = interfaceC4538k8.mo45814f() - this.f54752f;
            if (!mo47700a(this.f54747a.m48549b(), this.f54752f, this.f54756j)) {
                return true;
            }
            this.f54752f = interfaceC4538k8.mo45814f();
        }
        this.f54754h = 3;
        return false;
    }

    /* JADX INFO: renamed from: b */
    private int m48295b(InterfaceC4538k8 interfaceC4538k8) {
        if (!m48294a(interfaceC4538k8)) {
            return -1;
        }
        C4318e9 c4318e9 = this.f54756j.f54760a;
        this.f54755i = c4318e9.f54128A;
        if (!this.f54759m) {
            this.f54748b.mo46621a(c4318e9);
            this.f54759m = true;
        }
        InterfaceC4509jg interfaceC4509jg = this.f54756j.f54761b;
        if (interfaceC4509jg != null) {
            this.f54750d = interfaceC4509jg;
        } else if (interfaceC4538k8.mo45801a() == -1) {
            this.f54750d = new c();
        } else {
            C4473ig c4473igM48547a = this.f54747a.m48547a();
            this.f54750d = new C4463i6(this, this.f54752f, interfaceC4538k8.mo45801a(), c4473igM48547a.f55223h + c4473igM48547a.f55224i, c4473igM48547a.f55218c, (c4473igM48547a.f55217b & 4) != 0);
        }
        this.f54754h = 2;
        this.f54747a.m48551d();
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private int m48296b(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        long jMo48302a = this.f54750d.mo48302a(interfaceC4538k8);
        if (jMo48302a >= 0) {
            c5132th.f59257a = jMo48302a;
            return 1;
        }
        if (jMo48302a < -1) {
            mo47702c(-(jMo48302a + 2));
        }
        if (!this.f54758l) {
            this.f54749c.mo46156a((InterfaceC4476ij) AbstractC4198b1.m46368b(this.f54750d.mo48303a()));
            this.f54758l = true;
        }
        if (this.f54757k <= 0 && !this.f54747a.m48548a(interfaceC4538k8)) {
            this.f54754h = 3;
            return -1;
        }
        this.f54757k = 0L;
        C4177ah c4177ahM48549b = this.f54747a.m48549b();
        long jMo47698a = mo47698a(c4177ahM48549b);
        if (jMo47698a >= 0) {
            long j3 = this.f54753g;
            if (j3 + jMo47698a >= this.f54751e) {
                long jM48298a = m48298a(j3);
                this.f54748b.mo46618a(c4177ahM48549b, c4177ahM48549b.m46090e());
                this.f54748b.mo46617a(jM48298a, 1, c4177ahM48549b.m46090e(), 0, null);
                this.f54751e = -1L;
            }
        }
        this.f54753g += jMo47698a;
        return 0;
    }

    /* JADX INFO: renamed from: a */
    final int m48297a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        m48293a();
        int i3 = this.f54754h;
        if (i3 == 0) {
            return m48295b(interfaceC4538k8);
        }
        if (i3 == 1) {
            interfaceC4538k8.mo45802a((int) this.f54752f);
            this.f54754h = 2;
            return 0;
        }
        if (i3 == 2) {
            AbstractC5288xp.m53932a(this.f54750d);
            return m48296b(interfaceC4538k8, c5132th);
        }
        if (i3 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    protected long m48298a(long j3) {
        return (j3 * 1000000) / ((long) this.f54755i);
    }

    /* JADX INFO: renamed from: a */
    protected abstract long mo47698a(C4177ah c4177ah);

    /* JADX INFO: renamed from: a */
    final void m48299a(long j3, long j4) {
        this.f54747a.m48550c();
        if (j3 == 0) {
            mo47699a(!this.f54758l);
        } else if (this.f54754h != 0) {
            this.f54751e = m48301b(j4);
            ((InterfaceC4509jg) AbstractC5288xp.m53932a(this.f54750d)).mo48304a(this.f54751e);
            this.f54754h = 2;
        }
    }

    /* JADX INFO: renamed from: a */
    void m48300a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4883qo interfaceC4883qo) {
        this.f54749c = interfaceC4575l8;
        this.f54748b = interfaceC4883qo;
        mo47699a(true);
    }

    /* JADX INFO: renamed from: a */
    protected void mo47699a(boolean z2) {
        if (z2) {
            this.f54756j = new b();
            this.f54752f = 0L;
            this.f54754h = 0;
        } else {
            this.f54754h = 1;
        }
        this.f54751e = -1L;
        this.f54753g = 0L;
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo47700a(C4177ah c4177ah, long j3, b bVar);

    /* JADX INFO: renamed from: b */
    protected long m48301b(long j3) {
        return (((long) this.f54755i) * j3) / 1000000;
    }

    /* JADX INFO: renamed from: c */
    protected void mo47702c(long j3) {
        this.f54753g = j3;
    }
}
