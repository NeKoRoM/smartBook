package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
final class v70 extends AbstractC21551ej {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v70$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class C22616a implements AbstractC21551ej.f {

        /* JADX INFO: renamed from: a */
        private final b80 f159797a;

        /* JADX INFO: renamed from: b */
        private final int f159798b;

        /* JADX INFO: renamed from: c */
        private final x70.C22734a f159799c;

        private C22616a(int i3, b80 b80Var) {
            this.f159797a = b80Var;
            this.f159798b = i3;
            this.f159799c = new x70.C22734a();
        }

        /* JADX INFO: renamed from: a */
        private long m141938a(C21435cx c21435cx) throws IOException {
            int iM135107c;
            while (c21435cx.mo135109d() < c21435cx.mo135102b() - 6) {
                b80 b80Var = this.f159797a;
                int i3 = this.f159798b;
                x70.C22734a c22734a = this.f159799c;
                long jMo135109d = c21435cx.mo135109d();
                byte[] bArr = new byte[2];
                c21435cx.mo135105b(bArr, 0, 2, false);
                if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) == i3) {
                    ca1 ca1Var = new ca1(16);
                    System.arraycopy(bArr, 0, ca1Var.m134762c(), 0, 2);
                    byte[] bArrM134762c = ca1Var.m134762c();
                    int i4 = 0;
                    for (int i5 = 2; i4 < 14 && (iM135107c = c21435cx.m135107c(bArrM134762c, i5 + i4, 14 - i4)) != -1; i5 = 2) {
                        i4 += iM135107c;
                    }
                    ca1Var.m134764d(i4);
                    c21435cx.mo135108c();
                    c21435cx.m135100a(false, (int) (jMo135109d - c21435cx.mo135097a()));
                    if (x70.m142673a(ca1Var, b80Var, i3, c22734a)) {
                        break;
                    }
                } else {
                    c21435cx.mo135108c();
                    c21435cx.m135100a(false, (int) (jMo135109d - c21435cx.mo135097a()));
                }
                c21435cx.m135100a(false, 1);
            }
            if (c21435cx.mo135109d() < c21435cx.mo135102b() - 6) {
                return this.f159799c.f160790a;
            }
            c21435cx.m135100a(false, (int) (c21435cx.mo135102b() - c21435cx.mo135109d()));
            return this.f159797a.f150243j;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.f
        /* JADX INFO: renamed from: a */
        public final AbstractC21551ej.e mo135190a(C21435cx c21435cx, long j3) throws IOException {
            long jMo135097a = c21435cx.mo135097a();
            long jM141938a = m141938a(c21435cx);
            long jMo135109d = c21435cx.mo135109d();
            c21435cx.m135100a(false, Math.max(6, this.f159797a.f150236c));
            long jM141938a2 = m141938a(c21435cx);
            long jMo135109d2 = c21435cx.mo135109d();
            if (jM141938a > j3 || jM141938a2 <= j3) {
                return jM141938a2 <= j3 ? AbstractC21551ej.e.m135825b(jM141938a2, jMo135109d2) : AbstractC21551ej.e.m135823a(jM141938a, jMo135097a);
            }
            return AbstractC21551ej.e.m135822a(jMo135109d);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.f
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo135191a() {
            vj2.m142013a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v70(final b80 b80Var, int i3, long j3, long j4) {
        super(new AbstractC21551ej.d() { // from class: com.yandex.mobile.ads.impl.gv2
            @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.d
            /* JADX INFO: renamed from: a */
            public final long mo135806a(long j5) {
                return b80Var.m134241a(j5);
            }
        }, new C22616a(i3, b80Var), b80Var.m134245b(), b80Var.f150243j, j3, j4, b80Var.m134240a(), Math.max(6, b80Var.f150236c));
        Objects.requireNonNull(b80Var);
    }
}
