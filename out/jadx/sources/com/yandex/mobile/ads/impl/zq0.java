package com.yandex.mobile.ads.impl;

import android.util.Base64;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class zq0 {
    /* JADX INFO: renamed from: a */
    public static byte[] m143603a(cr0 cr0Var, String str, int i3, String str2) {
        cr0Var.getClass();
        byte[] bArrDecode = Base64.decode(str, i3);
        Intrinsics.m151743i(bArrDecode, str2);
        return bArrDecode;
    }
}
