package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class r90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f157601a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q90 f157602b;

    public /* synthetic */ r90(lo1 lo1Var) {
        this(lo1Var, lo1Var.mo138625b(), new q90(lo1Var.mo138627d()));
    }

    @JvmOverloads
    public r90(@NotNull lo1 sdkEnvironmentModule, @NotNull hj1 reporter, @NotNull q90 intentCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(intentCreator, "intentCreator");
        this.f157601a = reporter;
        this.f157602b = intentCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object m140278a(@NotNull Context context, @NotNull C22868z0 adActivityData) {
        Object objM150685b;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adActivityData, "adActivityData");
        long jM139413a = oe0.m139413a();
        Intent intentM140005a = this.f157602b.m140005a(context, jM139413a);
        int i3 = C21235a1.f149677d;
        C21235a1 c21235a1M133670a = C21235a1.a.m133670a();
        c21235a1M133670a.m133669a(jM139413a, adActivityData);
        try {
            Result.Companion companion = Result.INSTANCE;
            context.startActivity(intentM140005a);
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            c21235a1M133670a.m133668a(jM139413a);
            tk0.m141121a("Failed to show Fullscreen Ad. Exception: " + thM150688e, new Object[0]);
            this.f157601a.reportError("Failed to show Fullscreen Ad", thM150688e);
        }
        return objM150685b;
    }
}
