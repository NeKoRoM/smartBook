package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class mc2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f155451a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final s52 f155452b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n42 f155453c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc2(Context context, C21645g3 c21645g3, s52 s52Var) {
        this(context, c21645g3, s52Var, n42.C22108a.m139034a(context));
        int i3 = n42.f155797d;
    }

    public mc2(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull s52 reportParametersProvider, @NotNull n42 videoAdLoadNetwork) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(videoAdLoadNetwork, "videoAdLoadNetwork");
        this.f155451a = adConfiguration;
        this.f155452b = reportParametersProvider;
        this.f155453c = videoAdLoadNetwork;
    }

    /* JADX INFO: renamed from: a */
    public final void m138841a(@NotNull Context context, @NotNull v32 wrapperAd, @NotNull sj1<List<v32>> listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(wrapperAd, "wrapperAd");
        Intrinsics.m151744j(listener, "listener");
        this.f155453c.m139033a(context, this.f155451a, wrapperAd, this.f155452b, new nc2(context, wrapperAd, listener, new oc2(context, wrapperAd)));
    }
}
