package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class gj0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static fj0 m136719a(@Nullable un1 un1Var) {
        String value;
        fj0 fj0Var;
        if (un1Var != null && (value = un1Var.m141560v()) != null) {
            fj0.f152427c.getClass();
            Intrinsics.m151744j(value, "value");
            fj0[] fj0VarArrValues = fj0.values();
            int length = fj0VarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    fj0Var = null;
                    break;
                }
                fj0Var = fj0VarArrValues[i3];
                if (Intrinsics.m151739e(fj0Var.m136203b(), value)) {
                    break;
                }
                i3++;
            }
            if (fj0Var != null) {
                return fj0Var;
            }
        }
        fj0.f152427c.getClass();
        return fj0.f152428d;
    }
}
