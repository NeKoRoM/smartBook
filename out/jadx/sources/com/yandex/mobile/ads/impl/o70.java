package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class o70 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ms1 f156190a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21639g1 f156191b;

    /* JADX INFO: renamed from: c */
    private final Context f156192c;

    public o70(@NotNull Context context, @NotNull ms1 sizeInfo, @NotNull InterfaceC21639g1 adActivityListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        this.f156190a = sizeInfo;
        this.f156191b = adActivityListener;
        this.f156192c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m139369a() {
        int i3;
        int i4 = this.f156192c.getResources().getConfiguration().orientation;
        Context context = this.f156192c;
        Intrinsics.m151743i(context, "context");
        ms1 ms1Var = this.f156190a;
        boolean zM138501b = C21981l9.m138501b(context, ms1Var);
        boolean zM138499a = C21981l9.m138499a(context, ms1Var);
        if (zM138501b == zM138499a) {
            i3 = -1;
        } else {
            i3 = (!zM138499a ? 1 == i4 : 1 != i4) ? 6 : 7;
        }
        if (-1 != i3) {
            this.f156191b.mo136516a(i3);
        }
    }
}
