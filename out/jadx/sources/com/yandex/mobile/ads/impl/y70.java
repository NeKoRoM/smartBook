package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class y70 {
    /* JADX INFO: renamed from: a */
    public static b80.C21316a m143100a(ca1 ca1Var) {
        ca1Var.m134768f(1);
        int iM134785w = ca1Var.m134785w();
        long jM134763d = ((long) ca1Var.m134763d()) + ((long) iM134785w);
        int i3 = iM134785w / 18;
        long[] jArrCopyOf = new long[i3];
        long[] jArrCopyOf2 = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            long jM134778p = ca1Var.m134778p();
            if (jM134778p == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i4);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i4);
                break;
            }
            jArrCopyOf[i4] = jM134778p;
            jArrCopyOf2[i4] = ca1Var.m134778p();
            ca1Var.m134768f(2);
        }
        ca1Var.m134768f((int) (jM134763d - ((long) ca1Var.m134763d())));
        return new b80.C21316a(jArrCopyOf, jArrCopyOf2);
    }
}
