package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u60 implements InterfaceC22867z<t60> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final d70 f159134a;

    public u60(@NotNull d70 feedbackRenderer) {
        Intrinsics.m151744j(feedbackRenderer, "feedbackRenderer");
        this.f159134a = feedbackRenderer;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22867z
    /* JADX INFO: renamed from: a */
    public final void mo134624a(View view, InterfaceC22723x interfaceC22723x) {
        t60 action = (t60) interfaceC22723x;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        Context context = view.getContext();
        d70 d70Var = this.f159134a;
        Intrinsics.m151741g(context);
        d70Var.m135246a(context, action);
    }
}
