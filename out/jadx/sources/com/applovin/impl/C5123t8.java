package com.applovin.impl;

import java.util.Objects;

/* JADX INFO: renamed from: com.applovin.impl.t8 */
/* JADX INFO: loaded from: classes4.dex */
final class C5123t8 extends AbstractC4459i2 {

    /* JADX INFO: renamed from: com.applovin.impl.t8$b */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class b implements AbstractC4459i2.f {

        /* JADX INFO: renamed from: a */
        private final C5345z8 f59184a;

        /* JADX INFO: renamed from: b */
        private final int f59185b;

        /* JADX INFO: renamed from: c */
        private final AbstractC5197v8.a f59186c;

        private b(C5345z8 c5345z8, int i3) {
            this.f59184a = c5345z8;
            this.f59185b = i3;
            this.f59186c = new AbstractC5197v8.a();
        }

        /* JADX INFO: renamed from: a */
        private long m52581a(InterfaceC4538k8 interfaceC4538k8) {
            while (interfaceC4538k8.mo45812d() < interfaceC4538k8.mo45801a() - 6 && !AbstractC5197v8.m53129a(interfaceC4538k8, this.f59184a, this.f59185b, this.f59186c)) {
                interfaceC4538k8.mo45810c(1);
            }
            if (interfaceC4538k8.mo45812d() < interfaceC4538k8.mo45801a() - 6) {
                return this.f59186c.f59819a;
            }
            interfaceC4538k8.mo45810c((int) (interfaceC4538k8.mo45801a() - interfaceC4538k8.mo45812d()));
            return this.f59184a.f60865j;
        }

        @Override // com.applovin.impl.AbstractC4459i2.f
        /* JADX INFO: renamed from: a */
        public AbstractC4459i2.e mo46237a(InterfaceC4538k8 interfaceC4538k8, long j3) {
            long jMo45814f = interfaceC4538k8.mo45814f();
            long jM52581a = m52581a(interfaceC4538k8);
            long jMo45812d = interfaceC4538k8.mo45812d();
            interfaceC4538k8.mo45810c(Math.max(6, this.f59184a.f60858c));
            long jM52581a2 = m52581a(interfaceC4538k8);
            long jMo45812d2 = interfaceC4538k8.mo45812d();
            if (jM52581a > j3 || jM52581a2 <= j3) {
                return jM52581a2 <= j3 ? AbstractC4459i2.e.m48678b(jM52581a2, jMo45812d2) : AbstractC4459i2.e.m48676a(jM52581a, jMo45814f);
            }
            return AbstractC4459i2.e.m48675a(jMo45812d);
        }

        @Override // com.applovin.impl.AbstractC4459i2.f
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo46238a() {
            AbstractC4380fy.m48149a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5123t8(final C5345z8 c5345z8, int i3, long j3, long j4) {
        super(new AbstractC4459i2.d() { // from class: com.applovin.impl.z50
            @Override // com.applovin.impl.AbstractC4459i2.d
            /* JADX INFO: renamed from: a */
            public final long mo48657a(long j5) {
                return c5345z8.m54413a(j5);
            }
        }, new b(c5345z8, i3), c5345z8.m54418b(), 0L, c5345z8.f60865j, j3, j4, c5345z8.m54412a(), Math.max(6, c5345z8.f60858c));
        Objects.requireNonNull(c5345z8);
    }
}
