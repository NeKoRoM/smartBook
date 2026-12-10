package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yl */
/* JADX INFO: loaded from: classes14.dex */
public final class C22845yl {
    /* JADX INFO: renamed from: a */
    public static void m143261a(long j3, ca1 ca1Var, ty1[] ty1VarArr) {
        int i3;
        int iM134782t;
        while (true) {
            if (ca1Var.m134753a() <= 1) {
                return;
            }
            int i4 = 0;
            while (true) {
                if (ca1Var.m134753a() == 0) {
                    i3 = -1;
                    break;
                }
                int iM134782t2 = ca1Var.m134782t();
                i4 += iM134782t2;
                if (iM134782t2 != 255) {
                    i3 = i4;
                    break;
                }
            }
            int i5 = 0;
            do {
                if (ca1Var.m134753a() == 0) {
                    i5 = -1;
                    break;
                } else {
                    iM134782t = ca1Var.m134782t();
                    i5 += iM134782t;
                }
            } while (iM134782t == 255);
            int iM134763d = ca1Var.m134763d() + i5;
            if (i5 == -1 || i5 > ca1Var.m134753a()) {
                oo0.m139506d("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM134763d = ca1Var.m134765e();
            } else if (i3 == 4 && i5 >= 8) {
                int iM134782t3 = ca1Var.m134782t();
                int iM134788z = ca1Var.m134788z();
                int iM134770h = iM134788z == 49 ? ca1Var.m134770h() : 0;
                int iM134782t4 = ca1Var.m134782t();
                if (iM134788z == 47) {
                    ca1Var.m134768f(1);
                }
                boolean z2 = iM134782t3 == 181 && (iM134788z == 49 || iM134788z == 47) && iM134782t4 == 3;
                if (iM134788z == 49) {
                    z2 &= iM134770h == 1195456820;
                }
                if (z2) {
                    m143262b(j3, ca1Var, ty1VarArr);
                }
            }
            ca1Var.m134766e(iM134763d);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m143262b(long j3, ca1 ca1Var, ty1[] ty1VarArr) {
        int iM134782t = ca1Var.m134782t();
        if ((iM134782t & 64) != 0) {
            ca1Var.m134768f(1);
            int i3 = (iM134782t & 31) * 3;
            int iM134763d = ca1Var.m134763d();
            for (ty1 ty1Var : ty1VarArr) {
                ca1Var.m134766e(iM134763d);
                ty1Var.mo136064a(i3, ca1Var);
                if (j3 != C16907C.TIME_UNSET) {
                    ty1Var.mo136065a(j3, 1, i3, 0, null);
                }
            }
        }
    }
}
