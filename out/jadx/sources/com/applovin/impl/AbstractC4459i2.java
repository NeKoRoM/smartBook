package com.applovin.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.i2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4459i2 {

    /* JADX INFO: renamed from: a */
    protected final a f55062a;

    /* JADX INFO: renamed from: b */
    protected final f f55063b;

    /* JADX INFO: renamed from: c */
    protected c f55064c;

    /* JADX INFO: renamed from: d */
    private final int f55065d;

    /* JADX INFO: renamed from: com.applovin.impl.i2$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static class a implements InterfaceC4476ij {

        /* JADX INFO: renamed from: a */
        private final d f55066a;

        /* JADX INFO: renamed from: b */
        private final long f55067b;

        /* JADX INFO: renamed from: c */
        private final long f55068c;

        /* JADX INFO: renamed from: d */
        private final long f55069d;

        /* JADX INFO: renamed from: e */
        private final long f55070e;

        /* JADX INFO: renamed from: f */
        private final long f55071f;

        /* JADX INFO: renamed from: g */
        private final long f55072g;

        public a(d dVar, long j3, long j4, long j5, long j6, long j7, long j8) {
            this.f55066a = dVar;
            this.f55067b = j3;
            this.f55068c = j4;
            this.f55069d = j5;
            this.f55070e = j6;
            this.f55071f = j7;
            this.f55072g = j8;
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public InterfaceC4476ij.a mo47397b(long j3) {
            return new InterfaceC4476ij.a(new C4549kj(j3, c.m48659a(this.f55066a.mo48657a(j3), this.f55068c, this.f55069d, this.f55070e, this.f55071f, this.f55072g)));
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public boolean mo47398b() {
            return true;
        }

        /* JADX INFO: renamed from: c */
        public long m48656c(long j3) {
            return this.f55066a.mo48657a(j3);
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: d */
        public long mo47400d() {
            return this.f55067b;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.i2$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b implements d {
        @Override // com.applovin.impl.AbstractC4459i2.d
        /* JADX INFO: renamed from: a */
        public long mo48657a(long j3) {
            return j3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.i2$c */
    /* JADX INFO: loaded from: classes14.dex */
    protected static class c {

        /* JADX INFO: renamed from: a */
        private final long f55073a;

        /* JADX INFO: renamed from: b */
        private final long f55074b;

        /* JADX INFO: renamed from: c */
        private final long f55075c;

        /* JADX INFO: renamed from: d */
        private long f55076d;

        /* JADX INFO: renamed from: e */
        private long f55077e;

        /* JADX INFO: renamed from: f */
        private long f55078f;

        /* JADX INFO: renamed from: g */
        private long f55079g;

        /* JADX INFO: renamed from: h */
        private long f55080h;

        protected c(long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
            this.f55073a = j3;
            this.f55074b = j4;
            this.f55076d = j5;
            this.f55077e = j6;
            this.f55078f = j7;
            this.f55079g = j8;
            this.f55075c = j9;
            this.f55080h = m48659a(j4, j5, j6, j7, j8, j9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public long m48658a() {
            return this.f55079g;
        }

        /* JADX INFO: renamed from: a */
        protected static long m48659a(long j3, long j4, long j5, long j6, long j7, long j8) {
            if (j6 + 1 >= j7 || j4 + 1 >= j5) {
                return j6;
            }
            long j9 = (long) ((j3 - j4) * ((j7 - j6) / (j5 - j4)));
            return AbstractC5288xp.m53964b(((j9 + j6) - j8) - (j9 / 20), j6, j7 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m48661a(long j3, long j4) {
            this.f55077e = j3;
            this.f55079g = j4;
            m48673f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public long m48663b() {
            return this.f55078f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m48665b(long j3, long j4) {
            this.f55076d = j3;
            this.f55078f = j4;
            m48673f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public long m48667c() {
            return this.f55080h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public long m48669d() {
            return this.f55073a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public long m48671e() {
            return this.f55074b;
        }

        /* JADX INFO: renamed from: f */
        private void m48673f() {
            this.f55080h = m48659a(this.f55074b, this.f55076d, this.f55077e, this.f55078f, this.f55079g, this.f55075c);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.i2$d */
    /* JADX INFO: loaded from: classes14.dex */
    protected interface d {
        /* JADX INFO: renamed from: a */
        long mo48657a(long j3);
    }

    /* JADX INFO: renamed from: com.applovin.impl.i2$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f55081d = new e(-3, C16907C.TIME_UNSET, -1);

        /* JADX INFO: renamed from: a */
        private final int f55082a;

        /* JADX INFO: renamed from: b */
        private final long f55083b;

        /* JADX INFO: renamed from: c */
        private final long f55084c;

        private e(int i3, long j3, long j4) {
            this.f55082a = i3;
            this.f55083b = j3;
            this.f55084c = j4;
        }

        /* JADX INFO: renamed from: a */
        public static e m48675a(long j3) {
            return new e(0, C16907C.TIME_UNSET, j3);
        }

        /* JADX INFO: renamed from: a */
        public static e m48676a(long j3, long j4) {
            return new e(-1, j3, j4);
        }

        /* JADX INFO: renamed from: b */
        public static e m48678b(long j3, long j4) {
            return new e(-2, j3, j4);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.i2$f */
    /* JADX INFO: loaded from: classes9.dex */
    protected interface f {
        /* JADX INFO: renamed from: a */
        e mo46237a(InterfaceC4538k8 interfaceC4538k8, long j3);

        /* JADX INFO: renamed from: a */
        void mo46238a();
    }

    protected AbstractC4459i2(d dVar, f fVar, long j3, long j4, long j5, long j6, long j7, long j8, int i3) {
        this.f55063b = fVar;
        this.f55065d = i3;
        this.f55062a = new a(dVar, j3, j4, j5, j6, j7, j8);
    }

    /* JADX INFO: renamed from: a */
    protected final int m48642a(InterfaceC4538k8 interfaceC4538k8, long j3, C5132th c5132th) {
        if (j3 == interfaceC4538k8.mo45814f()) {
            return 0;
        }
        c5132th.f59257a = j3;
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public int m48643a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        while (true) {
            c cVar = (c) AbstractC4198b1.m46368b(this.f55064c);
            long jM48663b = cVar.m48663b();
            long jM48658a = cVar.m48658a();
            long jM48667c = cVar.m48667c();
            if (jM48658a - jM48663b <= this.f55065d) {
                m48646a(false, jM48663b);
                return m48642a(interfaceC4538k8, jM48663b, c5132th);
            }
            if (!m48647a(interfaceC4538k8, jM48667c)) {
                return m48642a(interfaceC4538k8, jM48667c, c5132th);
            }
            interfaceC4538k8.mo45807b();
            e eVarMo46237a = this.f55063b.mo46237a(interfaceC4538k8, cVar.m48671e());
            int i3 = eVarMo46237a.f55082a;
            if (i3 == -3) {
                m48646a(false, jM48667c);
                return m48642a(interfaceC4538k8, jM48667c, c5132th);
            }
            if (i3 == -2) {
                cVar.m48665b(eVarMo46237a.f55083b, eVarMo46237a.f55084c);
            } else {
                if (i3 != -1) {
                    if (i3 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m48647a(interfaceC4538k8, eVarMo46237a.f55084c);
                    m48646a(true, eVarMo46237a.f55084c);
                    return m48642a(interfaceC4538k8, eVarMo46237a.f55084c, c5132th);
                }
                cVar.m48661a(eVarMo46237a.f55083b, eVarMo46237a.f55084c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected c m48644a(long j3) {
        return new c(j3, this.f55062a.m48656c(j3), this.f55062a.f55068c, this.f55062a.f55069d, this.f55062a.f55070e, this.f55062a.f55071f, this.f55062a.f55072g);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4476ij m48645a() {
        return this.f55062a;
    }

    /* JADX INFO: renamed from: a */
    protected final void m48646a(boolean z2, long j3) {
        this.f55064c = null;
        this.f55063b.mo46238a();
        m48649b(z2, j3);
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m48647a(InterfaceC4538k8 interfaceC4538k8, long j3) {
        long jMo45814f = j3 - interfaceC4538k8.mo45814f();
        if (jMo45814f < 0 || jMo45814f > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        interfaceC4538k8.mo45802a((int) jMo45814f);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m48648b(long j3) {
        c cVar = this.f55064c;
        if (cVar == null || cVar.m48669d() != j3) {
            this.f55064c = m48644a(j3);
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m48649b(boolean z2, long j3) {
    }

    /* JADX INFO: renamed from: b */
    public final boolean m48650b() {
        return this.f55064c != null;
    }
}
