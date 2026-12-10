package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class nc2 implements sj1<List<? extends v32>> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final sj1<List<v32>> f155866a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oc2 f155867b;

    public nc2(@NotNull Context context, @NotNull v32 wrapperAd, @NotNull sj1<List<v32>> requestListener, @NotNull oc2 wrapperAdResponseConfigurator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(wrapperAd, "wrapperAd");
        Intrinsics.m151744j(requestListener, "requestListener");
        Intrinsics.m151744j(wrapperAdResponseConfigurator, "wrapperAdResponseConfigurator");
        this.f155866a = requestListener;
        this.f155867b = wrapperAdResponseConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135243a(@NotNull b42 error) {
        Intrinsics.m151744j(error, "error");
        this.f155866a.mo135243a(error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135244a(List<? extends v32> list) {
        List<? extends v32> response = list;
        Intrinsics.m151744j(response, "response");
        this.f155866a.mo135244a(this.f155867b.m139406a(response));
    }
}
