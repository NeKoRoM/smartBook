package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.gi */
/* JADX INFO: loaded from: classes13.dex */
final class C4401gi extends AbstractC4459i2 {

    /* JADX INFO: renamed from: com.applovin.impl.gi$b */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class b implements AbstractC4459i2.f {

        /* JADX INFO: renamed from: a */
        private final C4444ho f54730a;

        /* JADX INFO: renamed from: b */
        private final C4177ah f54731b;

        private b(C4444ho c4444ho) {
            this.f54730a = c4444ho;
            this.f54731b = new C4177ah();
        }

        /* JADX INFO: renamed from: a */
        private AbstractC4459i2.e m48291a(C4177ah c4177ah, long j3, long j4) {
            int iM46088d = -1;
            long j5 = -9223372036854775807L;
            int iM46088d2 = -1;
            while (c4177ah.m46076a() >= 4) {
                if (C4401gi.m48290b(c4177ah.m46087c(), c4177ah.m46088d()) != 442) {
                    c4177ah.m46095g(1);
                } else {
                    c4177ah.m46095g(4);
                    long jM48560c = C4438hi.m48560c(c4177ah);
                    if (jM48560c != C16907C.TIME_UNSET) {
                        long jM48597b = this.f54730a.m48597b(jM48560c);
                        if (jM48597b > j3) {
                            return j5 == C16907C.TIME_UNSET ? AbstractC4459i2.e.m48676a(jM48597b, j4) : AbstractC4459i2.e.m48675a(j4 + ((long) iM46088d2));
                        }
                        if (100000 + jM48597b > j3) {
                            return AbstractC4459i2.e.m48675a(j4 + ((long) c4177ah.m46088d()));
                        }
                        iM46088d2 = c4177ah.m46088d();
                        j5 = jM48597b;
                    }
                    m48292a(c4177ah);
                    iM46088d = c4177ah.m46088d();
                }
            }
            return j5 != C16907C.TIME_UNSET ? AbstractC4459i2.e.m48678b(j5, j4 + ((long) iM46088d)) : AbstractC4459i2.e.f55081d;
        }

        /* JADX INFO: renamed from: a */
        private static void m48292a(C4177ah c4177ah) {
            int iM48290b;
            int iM46090e = c4177ah.m46090e();
            if (c4177ah.m46076a() < 10) {
                c4177ah.m46093f(iM46090e);
                return;
            }
            c4177ah.m46095g(9);
            int iM46111w = c4177ah.m46111w() & 7;
            if (c4177ah.m46076a() < iM46111w) {
                c4177ah.m46093f(iM46090e);
                return;
            }
            c4177ah.m46095g(iM46111w);
            if (c4177ah.m46076a() < 4) {
                c4177ah.m46093f(iM46090e);
                return;
            }
            if (C4401gi.m48290b(c4177ah.m46087c(), c4177ah.m46088d()) == 443) {
                c4177ah.m46095g(4);
                int iM46074C = c4177ah.m46074C();
                if (c4177ah.m46076a() < iM46074C) {
                    c4177ah.m46093f(iM46090e);
                    return;
                }
                c4177ah.m46095g(iM46074C);
            }
            while (c4177ah.m46076a() >= 4 && (iM48290b = C4401gi.m48290b(c4177ah.m46087c(), c4177ah.m46088d())) != 442 && iM48290b != 441 && (iM48290b >>> 8) == 1) {
                c4177ah.m46095g(4);
                if (c4177ah.m46076a() < 2) {
                    c4177ah.m46093f(iM46090e);
                    return;
                }
                c4177ah.m46093f(Math.min(c4177ah.m46090e(), c4177ah.m46088d() + c4177ah.m46074C()));
            }
        }

        @Override // com.applovin.impl.AbstractC4459i2.f
        /* JADX INFO: renamed from: a */
        public AbstractC4459i2.e mo46237a(InterfaceC4538k8 interfaceC4538k8, long j3) {
            long jMo45814f = interfaceC4538k8.mo45814f();
            int iMin = (int) Math.min(20000L, interfaceC4538k8.mo45801a() - jMo45814f);
            this.f54731b.m46089d(iMin);
            interfaceC4538k8.mo45811c(this.f54731b.m46087c(), 0, iMin);
            return m48291a(this.f54731b, j3, jMo45814f);
        }

        @Override // com.applovin.impl.AbstractC4459i2.f
        /* JADX INFO: renamed from: a */
        public void mo46238a() {
            this.f54731b.m46081a(AbstractC5288xp.f60492f);
        }
    }

    public C4401gi(C4444ho c4444ho, long j3, long j4) {
        super(new AbstractC4459i2.b(), new b(c4444ho), j3, 0L, j3 + 1, 0L, j4, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m48290b(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }
}
