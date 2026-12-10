package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class qm0<V extends ViewGroup> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private InterfaceC21823iy<V> f157351a;

    /* JADX INFO: renamed from: a */
    public final void m140097a(@NotNull ViewGroup container) {
        Intrinsics.m151744j(container, "container");
        container.removeAllViews();
        InterfaceC21823iy<V> interfaceC21823iy = this.f157351a;
        if (interfaceC21823iy != null) {
            interfaceC21823iy.mo133663c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140098a(@NotNull ViewGroup container, @NotNull V designView, @NotNull pm0<V> layoutDesign) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(designView, "designView");
        Intrinsics.m151744j(layoutDesign, "layoutDesign");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        container.removeAllViews();
        container.addView(designView, layoutParams);
        InterfaceC21823iy<V> interfaceC21823iyM139838a = layoutDesign.m139838a();
        this.f157351a = interfaceC21823iyM139838a;
        if (interfaceC21823iyM139838a != null) {
            interfaceC21823iyM139838a.mo133662a(designView);
        }
    }
}
