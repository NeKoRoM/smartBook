package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.ap */
/* JADX INFO: loaded from: classes5.dex */
final class C4185ap extends AbstractC4459i2 {

    /* JADX INFO: renamed from: com.applovin.impl.ap$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a implements AbstractC4459i2.f {

        /* JADX INFO: renamed from: a */
        private final C4444ho f53150a;

        /* JADX INFO: renamed from: b */
        private final C4177ah f53151b = new C4177ah();

        /* JADX INFO: renamed from: c */
        private final int f53152c;

        /* JADX INFO: renamed from: d */
        private final int f53153d;

        public a(int i3, C4444ho c4444ho, int i4) {
            this.f53152c = i3;
            this.f53150a = c4444ho;
            this.f53153d = i4;
        }

        /* JADX INFO: renamed from: a */
        private AbstractC4459i2.e m46236a(C4177ah c4177ah, long j3, long j4) {
            int iM47683a;
            int iM47683a2;
            int iM46090e = c4177ah.m46090e();
            long j5 = -1;
            long j6 = -1;
            long j7 = -9223372036854775807L;
            while (c4177ah.m46076a() >= 188 && (iM47683a2 = (iM47683a = AbstractC4334ep.m47683a(c4177ah.m46087c(), c4177ah.m46088d(), iM46090e)) + 188) <= iM46090e) {
                long jM47684a = AbstractC4334ep.m47684a(c4177ah, iM47683a, this.f53152c);
                if (jM47684a != C16907C.TIME_UNSET) {
                    long jM48597b = this.f53150a.m48597b(jM47684a);
                    if (jM48597b > j3) {
                        return j7 == C16907C.TIME_UNSET ? AbstractC4459i2.e.m48676a(jM48597b, j4) : AbstractC4459i2.e.m48675a(j4 + j6);
                    }
                    if (100000 + jM48597b > j3) {
                        return AbstractC4459i2.e.m48675a(j4 + ((long) iM47683a));
                    }
                    j6 = iM47683a;
                    j7 = jM48597b;
                }
                c4177ah.m46093f(iM47683a2);
                j5 = iM47683a2;
            }
            return j7 != C16907C.TIME_UNSET ? AbstractC4459i2.e.m48678b(j7, j4 + j5) : AbstractC4459i2.e.f55081d;
        }

        @Override // com.applovin.impl.AbstractC4459i2.f
        /* JADX INFO: renamed from: a */
        public AbstractC4459i2.e mo46237a(InterfaceC4538k8 interfaceC4538k8, long j3) {
            long jMo45814f = interfaceC4538k8.mo45814f();
            int iMin = (int) Math.min(this.f53153d, interfaceC4538k8.mo45801a() - jMo45814f);
            this.f53151b.m46089d(iMin);
            interfaceC4538k8.mo45811c(this.f53151b.m46087c(), 0, iMin);
            return m46236a(this.f53151b, j3, jMo45814f);
        }

        @Override // com.applovin.impl.AbstractC4459i2.f
        /* JADX INFO: renamed from: a */
        public void mo46238a() {
            this.f53151b.m46081a(AbstractC5288xp.f60492f);
        }
    }

    public C4185ap(C4444ho c4444ho, long j3, long j4, int i3, int i4) {
        super(new AbstractC4459i2.b(), new a(i3, c4444ho, i4), j3, 0L, j3 + 1, 0L, j4, 188L, 940);
    }
}
