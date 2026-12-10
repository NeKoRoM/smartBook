package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class hx0 implements InterfaceC22381rm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vx0 f153357a;

    public hx0(@NotNull vx0 mraidWebView) {
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
        this.f153357a = mraidWebView;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22381rm
    /* JADX INFO: renamed from: a */
    public final void mo137106a(@NotNull fn0 link, @NotNull C22508tm clickListenerCreator) {
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(clickListenerCreator, "clickListenerCreator");
        this.f153357a.setClickListener(new gx0(link, clickListenerCreator));
    }
}
