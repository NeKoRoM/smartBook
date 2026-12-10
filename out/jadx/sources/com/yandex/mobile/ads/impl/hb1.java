package com.yandex.mobile.ads.impl;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class hb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153134a;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ hb1(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, applicationContext);
    }

    public hb1(@NotNull Context context, @NotNull Context appContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appContext, "appContext");
        this.f153134a = appContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final fb1 m136945a() {
        Object systemService = this.f153134a.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        Boolean boolValueOf = powerManager != null ? Boolean.valueOf(powerManager.isInteractive()) : null;
        if (boolValueOf != null && !boolValueOf.booleanValue()) {
            return fb1.f152342c;
        }
        Object systemService2 = this.f153134a.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null;
        return (keyguardManager == null || !keyguardManager.isKeyguardLocked()) ? fb1.f152343d : fb1.f152341b;
    }
}
