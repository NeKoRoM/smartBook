package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ie */
/* JADX INFO: loaded from: classes8.dex */
public final class C21787ie {
    /* JADX INFO: renamed from: a */
    public static void m137431a(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        int i3 = x02.f160712c;
        x02.m142596a(context, sdkEnvironmentModule.mo138625b());
        C21858jc.m137729a(context, sdkEnvironmentModule.mo138625b());
        wo0 wo0Var = new wo0();
        Boolean boolM142474b = wo0.m142474b(context);
        if (boolM142474b != null) {
            qw0.m140174b(boolM142474b.booleanValue());
        }
        Boolean boolM142477e = wo0.m142477e(context);
        if (boolM142477e != null) {
            qw0.m140173a(boolM142477e.booleanValue());
        }
        if (C21915k9.m138104a(context)) {
            new iw0();
            iw0.InterfaceC21817a interfaceC21817aM137602a = iw0.m137602a(context);
            if (interfaceC21817aM137602a instanceof iw0.InterfaceC21817a.b) {
                tk0.m141121a(new uk0().m141450a((iw0.InterfaceC21817a.b) interfaceC21817aM137602a), new Object[0]);
            } else if (interfaceC21817aM137602a instanceof iw0.InterfaceC21817a.a) {
                tk0.m141123b("Yandex Mobile Ads 7.6.0 integrated successfully", new Object[0]);
            }
            new aw0().m137098a();
            uu0 uu0Var = new uu0();
            int i4 = pu0.f156961d;
            fv0.m136467a(new gv0(uu0Var).m136829a(new dv0().m135583a(pu0.C22271a.m139900a())));
        }
        xp1 xp1Var = new xp1(new so0(), wo0Var, sdkEnvironmentModule);
        C22219p0.m139723a(context);
        xp1Var.m142816a(context);
    }
}
