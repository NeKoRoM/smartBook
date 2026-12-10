package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class t00 {

    /* JADX INFO: renamed from: a */
    public final String f158548a;

    private t00(String str) {
        this.f158548a = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static t00 m140916a(ca1 ca1Var) {
        String str;
        ca1Var.m134768f(2);
        int iM134782t = ca1Var.m134782t();
        int i3 = iM134782t >> 1;
        int iM134782t2 = ((ca1Var.m134782t() >> 3) & 31) | ((iM134782t & 1) << 5);
        if (i3 == 4 || i3 == 5 || i3 == 7) {
            str = "dvhe";
        } else if (i3 == 8) {
            str = "hev1";
        } else {
            if (i3 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i3);
        sb.append(iM134782t2 >= 10 ? "." : ".0");
        sb.append(iM134782t2);
        return new t00(sb.toString());
    }
}
