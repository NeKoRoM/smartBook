package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
final class pg1 extends AbstractC21551ej {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pg1$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class C22246a implements AbstractC21551ej.f {

        /* JADX INFO: renamed from: a */
        private final jy1 f156720a;

        /* JADX INFO: renamed from: b */
        private final ca1 f156721b;

        private C22246a(jy1 jy1Var) {
            this.f156720a = jy1Var;
            this.f156721b = new ca1();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00e8  */
        @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.f
        /* JADX INFO: renamed from: a */
        public final AbstractC21551ej.e mo135190a(C21435cx c21435cx, long j3) throws IOException {
            int iM139797a;
            long jMo135097a = c21435cx.mo135097a();
            int iMin = (int) Math.min(20000L, c21435cx.mo135102b() - jMo135097a);
            this.f156721b.m134761c(iMin);
            c21435cx.mo135105b(this.f156721b.m134762c(), 0, iMin, false);
            ca1 ca1Var = this.f156721b;
            int iM134763d = -1;
            long j4 = -9223372036854775807L;
            int iM134763d2 = -1;
            while (ca1Var.m134753a() >= 4) {
                if (pg1.m139797a(ca1Var.m134763d(), ca1Var.m134762c()) != 442) {
                    ca1Var.m134768f(1);
                } else {
                    ca1Var.m134768f(4);
                    long jM140064a = qg1.m140064a(ca1Var);
                    if (jM140064a != C16907C.TIME_UNSET) {
                        long jM137878b = this.f156720a.m137878b(jM140064a);
                        if (jM137878b > j3) {
                            return j4 == C16907C.TIME_UNSET ? AbstractC21551ej.e.m135823a(jM137878b, jMo135097a) : AbstractC21551ej.e.m135822a(jMo135097a + ((long) iM134763d2));
                        }
                        if (100000 + jM137878b > j3) {
                            return AbstractC21551ej.e.m135822a(jMo135097a + ((long) ca1Var.m134763d()));
                        }
                        iM134763d2 = ca1Var.m134763d();
                        j4 = jM137878b;
                    }
                    int iM134765e = ca1Var.m134765e();
                    if (ca1Var.m134753a() >= 10) {
                        ca1Var.m134768f(9);
                        int iM134782t = ca1Var.m134782t() & 7;
                        if (ca1Var.m134753a() >= iM134782t) {
                            ca1Var.m134768f(iM134782t);
                            if (ca1Var.m134753a() >= 4) {
                                if (pg1.m139797a(ca1Var.m134763d(), ca1Var.m134762c()) != 443) {
                                    while (ca1Var.m134753a() >= 4) {
                                        iM139797a = pg1.m139797a(ca1Var.m134763d(), ca1Var.m134762c());
                                        if (iM139797a == 442) {
                                            break;
                                        }
                                        break;
                                    }
                                }
                                ca1Var.m134768f(4);
                                int iM134788z = ca1Var.m134788z();
                                if (ca1Var.m134753a() < iM134788z) {
                                    ca1Var.m134766e(iM134765e);
                                } else {
                                    ca1Var.m134768f(iM134788z);
                                    while (ca1Var.m134753a() >= 4) {
                                        iM139797a = pg1.m139797a(ca1Var.m134763d(), ca1Var.m134762c());
                                        if (iM139797a == 442 || iM139797a == 441 || (iM139797a >>> 8) != 1) {
                                            break;
                                        }
                                        ca1Var.m134768f(4);
                                        if (ca1Var.m134753a() < 2) {
                                            ca1Var.m134766e(iM134765e);
                                            break;
                                        }
                                        ca1Var.m134766e(Math.min(ca1Var.m134765e(), ca1Var.m134763d() + ca1Var.m134788z()));
                                    }
                                }
                            } else {
                                ca1Var.m134766e(iM134765e);
                            }
                        } else {
                            ca1Var.m134766e(iM134765e);
                        }
                    } else {
                        ca1Var.m134766e(iM134765e);
                    }
                    iM134763d = ca1Var.m134763d();
                }
            }
            return j4 != C16907C.TIME_UNSET ? AbstractC21551ej.e.m135825b(j4, jMo135097a + ((long) iM134763d)) : AbstractC21551ej.e.f151978d;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.f
        /* JADX INFO: renamed from: a */
        public final void mo135191a() {
            this.f156721b.m134757a(u12.f159074f);
        }
    }

    public pg1(jy1 jy1Var, long j3, long j4) {
        super(new AbstractC21551ej.b(), new C22246a(jy1Var), j3, j3 + 1, 0L, j4, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m139797a(int i3, byte[] bArr) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }
}
