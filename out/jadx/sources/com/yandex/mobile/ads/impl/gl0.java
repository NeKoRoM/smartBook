package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class gl0 implements s90<fl0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f152837a;

    public gl0(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f152837a = context;
    }

    @Override // com.yandex.mobile.ads.impl.s90
    /* JADX INFO: renamed from: a */
    public final y90 mo136747a(C21976l7 adResponse, C21645g3 adConfiguration, c90 fullScreenController) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullScreenController, "fullScreenController");
        return new fl0(this.f152837a, adResponse, adConfiguration, new v80(), new oc0(), fullScreenController);
    }
}
