package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ol1 implements s90<nl1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f156372a;

    public ol1(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f156372a = context;
    }

    @Override // com.yandex.mobile.ads.impl.s90
    /* JADX INFO: renamed from: a */
    public final y90 mo136747a(C21976l7 adResponse, C21645g3 adConfiguration, c90 fullScreenController) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullScreenController, "fullScreenController");
        Context context = this.f156372a;
        ng1 ng1Var = new ng1();
        return new nl1(context, adResponse, adConfiguration, fullScreenController, ng1Var, new am1(ng1Var), new oc0(), new v80(), new in1(adConfiguration));
    }
}
