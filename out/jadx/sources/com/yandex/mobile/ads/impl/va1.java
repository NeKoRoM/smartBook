package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class va1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159837a;

    public va1(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f159837a = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141967a() {
        try {
            return this.f159837a.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m141968b() {
        try {
            return this.f159837a.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
        } catch (Throwable unused) {
        }
    }
}
