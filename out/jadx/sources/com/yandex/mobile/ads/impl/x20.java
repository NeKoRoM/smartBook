package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class x20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f160723a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f160724b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f160725c;

    public x20(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f160723a = adConfiguration;
        this.f160724b = adResponse;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f160725c = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final p30 m142600a() {
        u20 u20VarM141337a = new u20.C22537b(this.f160725c).m141337a();
        is0 is0Var = new is0(this.f160725c, new hs0());
        Context context = this.f160725c;
        C21645g3 c21645g3 = this.f160723a;
        C21976l7<?> c21976l7 = this.f160724b;
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        o72 o72Var = new o72(context, c21645g3, c21976l7, C22622vb.m141970a(context, ef2Var, kd2.f154614a), new z42(c21645g3, c21976l7));
        Intrinsics.m151741g(u20VarM141337a);
        return new p30(u20VarM141337a, is0Var, o72Var, new e51(), new x72());
    }
}
