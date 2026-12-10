package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class y82 implements InterfaceC22381rm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f161324a;

    public y82(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        this.f161324a = view;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22381rm
    /* JADX INFO: renamed from: a */
    public final void mo137106a(@NotNull fn0 link, @NotNull C22508tm clickListenerCreator) {
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(clickListenerCreator, "clickListenerCreator");
        Context context = this.f161324a.getContext();
        View.OnClickListener onClickListenerM141131a = clickListenerCreator.m141131a(link);
        Intrinsics.m151741g(context);
        ViewOnTouchListenerC22011lm viewOnTouchListenerC22011lm = new ViewOnTouchListenerC22011lm(context, onClickListenerM141131a);
        int i3 = t01.f158551e;
        y11 y11Var = new y11(context, onClickListenerM141131a, viewOnTouchListenerC22011lm, t01.C22475a.m140924a());
        this.f161324a.setOnTouchListener(y11Var);
        this.f161324a.setOnClickListener(y11Var);
    }
}
