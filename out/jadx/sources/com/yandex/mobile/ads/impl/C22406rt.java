package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rt */
/* JADX INFO: loaded from: classes14.dex */
public final class C22406rt {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22339qt f157977a;

    public C22406rt(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull ej1 debugParams) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(debugParams, "debugParams");
        adConfiguration.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        adConfiguration.m136573q().getClass();
        this.f157977a = new C22339qt(C22622vb.m141970a(context, ef2Var, kd2.f154614a), debugParams);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22339qt m140493a() {
        return this.f157977a;
    }
}
