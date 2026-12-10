package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
public final class h02 {
    /* JADX INFO: renamed from: a */
    public static long m136871a(int i3, int i4, ca1 ca1Var) {
        ca1Var.m134766e(i3);
        if (ca1Var.m134753a() < 5) {
            return C16907C.TIME_UNSET;
        }
        int iM134770h = ca1Var.m134770h();
        if ((8388608 & iM134770h) != 0 || ((2096896 & iM134770h) >> 8) != i4 || (iM134770h & 32) == 0 || ca1Var.m134782t() < 7 || ca1Var.m134753a() < 7 || (ca1Var.m134782t() & 16) != 16) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        ca1Var.m134758a(bArr, 0, 6);
        return ((255 & ((long) bArr[4])) >> 7) | ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1);
    }
}
