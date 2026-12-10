package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class z12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final t32 f161751a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final y12 f161752b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f161753c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final a22 f161754d;

    public /* synthetic */ z12(Context context) {
        this(context, new t32(), new y12());
    }

    public z12(@NotNull Context context, @NotNull t32 versionValidationNeedChecker, @NotNull y12 validationErrorLogChecker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(versionValidationNeedChecker, "versionValidationNeedChecker");
        Intrinsics.m151744j(validationErrorLogChecker, "validationErrorLogChecker");
        this.f161751a = versionValidationNeedChecker;
        this.f161752b = validationErrorLogChecker;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f161753c = applicationContext;
        this.f161754d = new a22();
    }

    /* JADX INFO: renamed from: a */
    public final void m143483a() {
        t32 t32Var = this.f161751a;
        Context context = this.f161753c;
        t32Var.getClass();
        Intrinsics.m151744j(context, "context");
        if (C21915k9.m138104a(context) && this.f161752b.m142954a(this.f161753c)) {
            this.f161754d.getClass();
            a22.m133702b();
        }
    }
}
