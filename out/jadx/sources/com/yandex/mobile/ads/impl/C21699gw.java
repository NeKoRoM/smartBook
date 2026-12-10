package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gw */
/* JADX INFO: loaded from: classes8.dex */
public final class C21699gw implements InterfaceC22867z<C21629fw> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21816iw f152998a;

    public C21699gw(@NotNull C21816iw deeplinkRenderer) {
        Intrinsics.m151744j(deeplinkRenderer, "deeplinkRenderer");
        this.f152998a = deeplinkRenderer;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22867z
    /* JADX INFO: renamed from: a */
    public final void mo134624a(View view, InterfaceC22723x interfaceC22723x) {
        C21629fw action = (C21629fw) interfaceC22723x;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        Context context = view.getContext();
        C21816iw c21816iw = this.f152998a;
        Intrinsics.m151741g(context);
        c21816iw.m137601a(context, action);
    }
}
