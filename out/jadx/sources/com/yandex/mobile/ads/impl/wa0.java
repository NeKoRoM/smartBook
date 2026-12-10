package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class wa0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Object f160464a = new Object();

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile fa0 f160465b;

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final fa0 m142378a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        if (f160465b == null) {
            synchronized (f160464a) {
                try {
                    if (f160465b == null) {
                        f160465b = new fa0(context, "com.google.android.gms.location.LocationServices");
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        fa0 fa0Var = f160465b;
        if (fa0Var != null) {
            return fa0Var;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
