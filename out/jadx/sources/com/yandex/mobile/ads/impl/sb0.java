package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class sb0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Object f158278a = new Object();

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile fa0 f158279b;

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final fa0 m140675a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        if (f158279b == null) {
            synchronized (f158278a) {
                try {
                    if (f158279b == null) {
                        f158279b = new fa0(context, "com.huawei.hms.location.LocationServices");
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        fa0 fa0Var = f158279b;
        if (fa0Var != null) {
            return fa0Var;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
