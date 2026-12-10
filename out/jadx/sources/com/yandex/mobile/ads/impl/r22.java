package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class r22 implements sj1<List<? extends v32>> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21764i2 f157540a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final sj1<C22577uq> f157541b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final uj0 f157542c;

    public r22(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21764i2 adBreak, @NotNull sj1<C22577uq> instreamAdBreakRequestListener, @NotNull uj0 instreamVideoAdBreakCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(instreamAdBreakRequestListener, "instreamAdBreakRequestListener");
        Intrinsics.m151744j(instreamVideoAdBreakCreator, "instreamVideoAdBreakCreator");
        this.f157540a = adBreak;
        this.f157541b = instreamAdBreakRequestListener;
        this.f157542c = instreamVideoAdBreakCreator;
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135243a(@NotNull b42 error) {
        Intrinsics.m151744j(error, "error");
        this.f157541b.mo135243a(error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135244a(List<? extends v32> list) {
        List<? extends v32> result = list;
        Intrinsics.m151744j(result, "result");
        C22577uq c22577uqM141441a = this.f157542c.m141441a(this.f157540a, result);
        if (c22577uqM141441a != null) {
            this.f157541b.mo135244a(c22577uqM141441a);
            return;
        }
        Intrinsics.m151744j("Failed to parse ad break", "description");
        this.f157541b.mo135243a(new b42(1, "Failed to parse ad break"));
    }
}
