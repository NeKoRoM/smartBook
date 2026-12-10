package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ra0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private static volatile qa0 f157604a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f157605b = new Object();

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final qa0 m140281a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        if (f157604a == null) {
            synchronized (f157605b) {
                try {
                    if (f157604a == null) {
                        int i3 = co0.f151091b;
                        Intrinsics.m151744j(context, "context");
                        f157604a = new qa0(co0.m134981a(context, "YadPreferenceFile"));
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        qa0 qa0Var = f157604a;
        if (qa0Var != null) {
            return qa0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
