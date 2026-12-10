package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class qw0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f157467a = 0;

    static {
        new qw0();
    }

    private qw0() {
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m140172a(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull InterfaceC22393rq initializationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(initializationListener, "initializationListener");
        if (new C22129ng().m139123a()) {
            return;
        }
        int i3 = x02.f160712c;
        x02.m142596a(context, sdkEnvironmentModule.mo138625b());
        C21858jc.m137729a(context, sdkEnvironmentModule.mo138625b());
        new sb2(new ff1()).m140677a();
        new vo0(context).m142103a();
        int i4 = gw0.f153001h;
        gw0.C21700a.m136850a(sdkEnvironmentModule).m136849a(context, initializationListener);
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m140173a(boolean z2) {
        dl0.m135494a(z2);
        tk0.m141122a(z2);
        if (z2) {
            return;
        }
        int i3 = vw0.f160338d;
        vw0.C22660a.m142255a().m142253c();
        int i4 = nw0.f156046d;
        nw0.C22149a.m139259a().m139257c();
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final void m140174b(boolean z2) {
        int i3 = wp1.f160607l;
        wp1.C22708a.m142505a().m142493c(z2);
    }
}
