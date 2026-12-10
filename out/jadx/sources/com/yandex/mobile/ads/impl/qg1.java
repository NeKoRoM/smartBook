package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class qg1 {

    /* JADX INFO: renamed from: c */
    private boolean f157301c;

    /* JADX INFO: renamed from: d */
    private boolean f157302d;

    /* JADX INFO: renamed from: e */
    private boolean f157303e;

    /* JADX INFO: renamed from: a */
    private final jy1 f157299a = new jy1(0);

    /* JADX INFO: renamed from: f */
    private long f157304f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private long f157305g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f157306h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: b */
    private final ca1 f157300b = new ca1();

    qg1() {
    }

    /* JADX INFO: renamed from: a */
    public static long m140064a(ca1 ca1Var) {
        int iM134763d = ca1Var.m134763d();
        if (ca1Var.m134753a() < 9) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        ca1Var.m134758a(bArr, 0, 9);
        ca1Var.m134766e(iM134763d);
        byte b3 = bArr[0];
        if ((b3 & 196) == 68) {
            byte b4 = bArr[2];
            if ((b4 & 4) == 4) {
                byte b5 = bArr[4];
                if ((b5 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j3 = b3;
                    long j4 = b4;
                    return ((j4 & 3) << 13) | ((j3 & 3) << 28) | (((56 & j3) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j4 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b5) & 248) >> 3);
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    public final int m140065a(C21435cx c21435cx, od1 od1Var) throws IOException {
        boolean z2 = this.f157303e;
        long j3 = C16907C.TIME_UNSET;
        if (!z2) {
            long jMo135102b = c21435cx.mo135102b();
            int iMin = (int) Math.min(20000L, jMo135102b);
            long j4 = jMo135102b - ((long) iMin);
            if (c21435cx.mo135097a() != j4) {
                od1Var.f156251a = j4;
                return 1;
            }
            this.f157300b.m134761c(iMin);
            c21435cx.mo135108c();
            c21435cx.mo135105b(this.f157300b.m134762c(), 0, iMin, false);
            ca1 ca1Var = this.f157300b;
            int iM134763d = ca1Var.m134763d();
            for (int iM134765e = ca1Var.m134765e() - 4; iM134765e >= iM134763d; iM134765e--) {
                byte[] bArrM134762c = ca1Var.m134762c();
                if (((bArrM134762c[iM134765e + 3] & 255) | ((bArrM134762c[iM134765e] & 255) << 24) | ((bArrM134762c[iM134765e + 1] & 255) << 16) | ((bArrM134762c[iM134765e + 2] & 255) << 8)) == 442) {
                    ca1Var.m134766e(iM134765e + 4);
                    long jM140064a = m140064a(ca1Var);
                    if (jM140064a != C16907C.TIME_UNSET) {
                        j3 = jM140064a;
                        break;
                    }
                }
            }
            this.f157305g = j3;
            this.f157303e = true;
            return 0;
        }
        if (this.f157305g == C16907C.TIME_UNSET) {
            this.f157300b.m134757a(u12.f159074f);
            this.f157301c = true;
            c21435cx.mo135108c();
            return 0;
        }
        if (this.f157302d) {
            long j5 = this.f157304f;
            if (j5 == C16907C.TIME_UNSET) {
                this.f157300b.m134757a(u12.f159074f);
                this.f157301c = true;
                c21435cx.mo135108c();
                return 0;
            }
            long jM137878b = this.f157299a.m137878b(this.f157305g) - this.f157299a.m137878b(j5);
            this.f157306h = jM137878b;
            if (jM137878b < 0) {
                oo0.m139506d("PsDurationReader", "Invalid duration: " + this.f157306h + ". Using TIME_UNSET instead.");
                this.f157306h = C16907C.TIME_UNSET;
            }
            this.f157300b.m134757a(u12.f159074f);
            this.f157301c = true;
            c21435cx.mo135108c();
            return 0;
        }
        int iMin2 = (int) Math.min(20000L, c21435cx.mo135102b());
        long j6 = 0;
        if (c21435cx.mo135097a() != j6) {
            od1Var.f156251a = j6;
            return 1;
        }
        this.f157300b.m134761c(iMin2);
        c21435cx.mo135108c();
        c21435cx.mo135105b(this.f157300b.m134762c(), 0, iMin2, false);
        ca1 ca1Var2 = this.f157300b;
        int iM134763d2 = ca1Var2.m134763d();
        int iM134765e2 = ca1Var2.m134765e();
        while (iM134763d2 < iM134765e2 - 3) {
            byte[] bArrM134762c2 = ca1Var2.m134762c();
            int i3 = iM134763d2 + 1;
            if (((bArrM134762c2[iM134763d2 + 3] & 255) | ((bArrM134762c2[iM134763d2] & 255) << 24) | ((bArrM134762c2[i3] & 255) << 16) | ((bArrM134762c2[iM134763d2 + 2] & 255) << 8)) == 442) {
                ca1Var2.m134766e(iM134763d2 + 4);
                long jM140064a2 = m140064a(ca1Var2);
                if (jM140064a2 != C16907C.TIME_UNSET) {
                    j3 = jM140064a2;
                    break;
                }
            }
            iM134763d2 = i3;
        }
        this.f157304f = j3;
        this.f157302d = true;
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final long m140066a() {
        return this.f157306h;
    }

    /* JADX INFO: renamed from: b */
    public final jy1 m140067b() {
        return this.f157299a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m140068c() {
        return this.f157301c;
    }
}
