package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jr */
/* JADX INFO: loaded from: classes6.dex */
@MainThread
public final class C21882jr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f154269a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f154270b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final c11 f154271c;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21882jr(Context context, ze2 ze2Var) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, ze2Var, applicationContext, new c11(applicationContext, ze2Var));
    }

    @JvmOverloads
    public C21882jr(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull Context appContext, @NotNull c11 adLoadingController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(adLoadingController, "adLoadingController");
        this.f154269a = sdkEnvironmentModule;
        this.f154270b = appContext;
        this.f154271c = adLoadingController;
    }

    /* JADX INFO: renamed from: a */
    public final void m137820a() {
        this.f154271c.m134674a();
    }

    /* JADX INFO: renamed from: a */
    public final void m137821a(@Nullable cf2 cf2Var) {
        this.f154271c.m134675a(cf2Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m137822a(@Nullable InterfaceC21812ir interfaceC21812ir) {
        this.f154271c.m134677a(interfaceC21812ir);
    }

    /* JADX INFO: renamed from: a */
    public final void m137823a(@NotNull C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        p11 p11Var = new p11(this.f154270b, this.f154269a.mo138625b());
        c11 c11Var = this.f154271c;
        p41 p41Var = p41.f156587c;
        s41 s41Var = s41.f158193c;
        c11Var.m134678a(adRequestData, p11Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m137824a(@NotNull C22422s6 adRequestData, int i3) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        p11 p11Var = new p11(this.f154270b, this.f154269a.mo138625b());
        c11 c11Var = this.f154271c;
        p41 p41Var = p41.f156587c;
        s41 s41Var = s41.f158193c;
        c11Var.m134679a(adRequestData, p11Var, i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m137825a(@Nullable te2 te2Var) {
        this.f154271c.m134680a(te2Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m137826b(@NotNull C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        p11 p11Var = new p11(this.f154270b, this.f154269a.mo138625b());
        c11 c11Var = this.f154271c;
        p41 p41Var = p41.f156587c;
        s41 s41Var = s41.f158193c;
        c11Var.m134681b(adRequestData, p11Var);
    }
}
