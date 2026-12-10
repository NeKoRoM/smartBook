package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class x12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b22 f160718a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wp1 f160719b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final t32 f160720c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final w12 f160721d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Context f160722e;

    public /* synthetic */ x12(Context context) {
        b22 b22Var = new b22(context);
        int i3 = wp1.f160607l;
        this(context, b22Var, wp1.C22708a.m142505a(), new t32(), new w12());
    }

    public x12(@NotNull Context context, @NotNull b22 toastPresenter, @NotNull wp1 sdkSettings, @NotNull t32 versionValidationNeedChecker, @NotNull w12 validationErrorIndicatorChecker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(toastPresenter, "toastPresenter");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        Intrinsics.m151744j(versionValidationNeedChecker, "versionValidationNeedChecker");
        Intrinsics.m151744j(validationErrorIndicatorChecker, "validationErrorIndicatorChecker");
        this.f160718a = toastPresenter;
        this.f160719b = sdkSettings;
        this.f160720c = versionValidationNeedChecker;
        this.f160721d = validationErrorIndicatorChecker;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f160722e = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public final void m142599a() {
        t32 t32Var = this.f160720c;
        Context context = this.f160722e;
        t32Var.getClass();
        Intrinsics.m151744j(context, "context");
        if (C21915k9.m138104a(context) && this.f160719b.m142504k() && this.f160721d.m142278a(this.f160722e)) {
            this.f160718a.m134176a();
        }
    }
}
