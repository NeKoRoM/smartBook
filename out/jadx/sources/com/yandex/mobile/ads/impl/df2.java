package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class df2 implements e22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21325bd f151505a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final un1 f151506b;

    public df2(@NotNull C21325bd appMetricaAdapter, @NotNull Context context, @Nullable un1 un1Var) {
        Intrinsics.m151744j(appMetricaAdapter, "appMetricaAdapter");
        Intrinsics.m151744j(context, "context");
        this.f151505a = appMetricaAdapter;
        this.f151506b = un1Var;
    }

    @Override // com.yandex.mobile.ads.impl.e22
    public final void setExperiments(@NotNull String experiments) {
        Intrinsics.m151744j(experiments, "experiments");
        un1 un1Var = this.f151506b;
        if (un1Var == null || !un1Var.m141553p0()) {
            return;
        }
        this.f151505a.m134321b(experiments);
    }

    @Override // com.yandex.mobile.ads.impl.e22
    public final void setTriggeredTestIds(@NotNull Set<Long> testIds) {
        Intrinsics.m151744j(testIds, "testIds");
        un1 un1Var = this.f151506b;
        if (un1Var == null || !un1Var.m141553p0()) {
            return;
        }
        this.f151505a.m134320a(testIds);
    }
}
