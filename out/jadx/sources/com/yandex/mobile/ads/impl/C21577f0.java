package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C21577f0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21234a0 f152221a;

    public C21577f0(@NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull C22634vm reporter, @NotNull g41 nativeOpenUrlHandlerCreator, @NotNull a21 nativeAdViewAdapter, @NotNull k01 nativeAdEventController, @NotNull C21234a0 actionHandlerProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeOpenUrlHandlerCreator, "nativeOpenUrlHandlerCreator");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        Intrinsics.m151744j(actionHandlerProvider, "actionHandlerProvider");
        this.f152221a = actionHandlerProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m136038a(@NotNull View view, @Nullable List<? extends InterfaceC22723x> list) {
        Intrinsics.m151744j(view, "view");
        if (list == null || list.isEmpty()) {
            return;
        }
        for (InterfaceC22723x interfaceC22723x : list) {
            Context context = view.getContext();
            C21234a0 c21234a0 = this.f152221a;
            Intrinsics.m151741g(context);
            InterfaceC22867z<? extends InterfaceC22723x> interfaceC22867zM133661a = c21234a0.m133661a(context, interfaceC22723x);
            if (!(interfaceC22867zM133661a instanceof InterfaceC22867z)) {
                interfaceC22867zM133661a = null;
            }
            if (interfaceC22867zM133661a != null) {
                interfaceC22867zM133661a.mo134624a(view, interfaceC22723x);
            }
        }
    }
}
