package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class fl0 extends y90<fl0> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl0(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration, @NotNull v80 fullScreenAdVisibilityValidator, @NotNull oc0 htmlAdResponseReportManager, @NotNull c90 fullScreenController) {
        super(context, adResponse, adConfiguration, fullScreenAdVisibilityValidator, fullScreenController, new C22226p4());
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullScreenController, "fullScreenController");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        Intrinsics.m151744j(fullScreenAdVisibilityValidator, "fullScreenAdVisibilityValidator");
        htmlAdResponseReportManager.m139404a((C21976l7<String>) adResponse);
        htmlAdResponseReportManager.m139403a(adConfiguration);
    }

    @Override // com.yandex.mobile.ads.impl.y90
    /* JADX INFO: renamed from: o */
    public final y90 mo136243o() {
        return this;
    }
}
