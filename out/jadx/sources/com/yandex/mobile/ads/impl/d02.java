package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class d02 extends AbstractC21551ej {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d02$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class C21446a implements AbstractC21551ej.f {

        /* JADX INFO: renamed from: a */
        private final jy1 f151248a;

        /* JADX INFO: renamed from: b */
        private final ca1 f151249b = new ca1();

        /* JADX INFO: renamed from: c */
        private final int f151250c;

        /* JADX INFO: renamed from: d */
        private final int f151251d;

        public C21446a(int i3, jy1 jy1Var, int i4) {
            this.f151250c = i3;
            this.f151248a = jy1Var;
            this.f151251d = i4;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.f
        /* JADX INFO: renamed from: a */
        public final AbstractC21551ej.e mo135190a(C21435cx c21435cx, long j3) throws IOException {
            long jMo135097a = c21435cx.mo135097a();
            int iMin = (int) Math.min(this.f151251d, c21435cx.mo135102b() - jMo135097a);
            this.f151249b.m134761c(iMin);
            c21435cx.mo135105b(this.f151249b.m134762c(), 0, iMin, false);
            ca1 ca1Var = this.f151249b;
            int iM134765e = ca1Var.m134765e();
            long j4 = -1;
            long j5 = -1;
            long j6 = C16907C.TIME_UNSET;
            while (ca1Var.m134753a() >= 188) {
                byte[] bArrM134762c = ca1Var.m134762c();
                int iM134763d = ca1Var.m134763d();
                while (iM134763d < iM134765e && bArrM134762c[iM134763d] != 71) {
                    iM134763d++;
                }
                int i3 = iM134763d + 188;
                if (i3 > iM134765e) {
                    break;
                }
                long jM136871a = h02.m136871a(iM134763d, this.f151250c, ca1Var);
                if (jM136871a != C16907C.TIME_UNSET) {
                    long jM137878b = this.f151248a.m137878b(jM136871a);
                    if (jM137878b > j3) {
                        return j6 == C16907C.TIME_UNSET ? AbstractC21551ej.e.m135823a(jM137878b, jMo135097a) : AbstractC21551ej.e.m135822a(jMo135097a + j5);
                    }
                    if (100000 + jM137878b > j3) {
                        return AbstractC21551ej.e.m135822a(jMo135097a + ((long) iM134763d));
                    }
                    j6 = jM137878b;
                    j5 = iM134763d;
                }
                ca1Var.m134766e(i3);
                j4 = i3;
            }
            return j6 != C16907C.TIME_UNSET ? AbstractC21551ej.e.m135825b(j6, jMo135097a + j4) : AbstractC21551ej.e.f151978d;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.f
        /* JADX INFO: renamed from: a */
        public final void mo135191a() {
            this.f151249b.m134757a(u12.f159074f);
        }
    }

    public d02(jy1 jy1Var, long j3, long j4, int i3, int i4) {
        super(new AbstractC21551ej.b(), new C21446a(i3, jy1Var, i4), j3, j3 + 1, 0L, j4, 188L, 940);
    }
}
