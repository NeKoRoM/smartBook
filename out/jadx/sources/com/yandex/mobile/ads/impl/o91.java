package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class o91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f156217a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21639g1 f156218b;

    /* JADX INFO: renamed from: c */
    private final Context f156219c;

    public o91(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C22157o1 adActivityListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        this.f156217a = adResponse;
        this.f156218b = adActivityListener;
        this.f156219c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m139389a() {
        if (this.f156217a.m138409O()) {
            return;
        }
        ms1 ms1VarM138403I = this.f156217a.m138403I();
        Context context = this.f156219c;
        Intrinsics.m151743i(context, "context");
        new o70(context, ms1VarM138403I, this.f156218b).m139369a();
    }
}
