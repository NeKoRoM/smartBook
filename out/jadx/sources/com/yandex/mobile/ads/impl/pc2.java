package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class pc2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f156674a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final s52 f156675b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f156676c;

    /* JADX INFO: renamed from: d */
    private int f156677d;

    public pc2(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull k22 reportParametersProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        this.f156674a = adConfiguration;
        this.f156675b = reportParametersProvider;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f156676c = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public final void m139773a(@NotNull Context context, @NotNull List<v32> wrapperAds, @NotNull sj1<List<v32>> listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(wrapperAds, "wrapperAds");
        Intrinsics.m151744j(listener, "listener");
        int i3 = this.f156677d + 1;
        this.f156677d = i3;
        if (i3 > 5) {
            Intrinsics.m151744j("Maximum count of VAST wrapper requests exceeded.", "description");
            listener.mo135243a(new b42(1, "Maximum count of VAST wrapper requests exceeded."));
        } else {
            Context context2 = this.f156676c;
            C21645g3 c21645g3 = this.f156674a;
            s52 s52Var = this.f156675b;
            new qc2(context2, c21645g3, s52Var, new mc2(context2, c21645g3, s52Var)).m140036a(context, wrapperAds, listener);
        }
    }
}
