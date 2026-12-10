package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class n71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Object f155826a = new Object();

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile wj1 f155827b;

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final wj1 m139058a(@NotNull Context context) {
        wj1 wj1VarM142794a;
        Intrinsics.m151744j(context, "context");
        wj1 wj1Var = f155827b;
        if (wj1Var != null) {
            return wj1Var;
        }
        synchronized (f155826a) {
            wj1 wj1Var2 = f155827b;
            if (wj1Var2 == null) {
                wj1VarM142794a = xj1.m142794a(context, 1);
                f155827b = wj1VarM142794a;
                wj1VarM142794a.m142442a();
            } else {
                wj1VarM142794a = wj1Var2;
            }
        }
        return wj1VarM142794a;
    }
}
