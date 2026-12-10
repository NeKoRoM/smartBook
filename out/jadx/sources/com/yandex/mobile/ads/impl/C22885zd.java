package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zd */
/* JADX INFO: loaded from: classes8.dex */
public final class C22885zd implements s90<C22826yd> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f161869a;

    public C22885zd(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f161869a = context;
    }

    @Override // com.yandex.mobile.ads.impl.s90
    /* JADX INFO: renamed from: a */
    public final y90 mo136747a(C21976l7 adResponse, C21645g3 adConfiguration, c90 fullScreenController) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullScreenController, "fullScreenController");
        return new C22826yd(this.f161869a, adResponse, adConfiguration, new v80(), new oc0(), fullScreenController);
    }
}
