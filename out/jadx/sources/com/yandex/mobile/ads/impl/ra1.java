package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class ra1 {
    private ra1() {
    }

    /* JADX INFO: renamed from: a */
    public static oa1 m140282a() {
        Handler handler = new Handler(Looper.getMainLooper());
        Intrinsics.m151744j(handler, "handler");
        int i3 = oa1.f156222a;
        Intrinsics.m151744j(handler, "handler");
        return new pa1(true, handler);
    }
}
