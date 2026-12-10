package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class x81 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private static volatile w81 f160799a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f160800b = new Object();

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final w81 m142680a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        if (f160799a == null) {
            synchronized (f160800b) {
                try {
                    if (f160799a == null) {
                        int i3 = co0.f151091b;
                        Intrinsics.m151744j(context, "context");
                        f160799a = new w81(co0.m134981a(context, "YadPreferenceFile"));
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        w81 w81Var = f160799a;
        if (w81Var != null) {
            return w81Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
