package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class i62 implements InterfaceC22381rm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final j61 f153487a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C21625fs f153488b;

    public i62(@NotNull j61 nativeVideoView, @Nullable C21625fs c21625fs) {
        Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
        this.f153487a = nativeVideoView;
        this.f153488b = c21625fs;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22381rm
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: a */
    public final void mo137106a(@NotNull fn0 link, @NotNull C22508tm clickListenerCreator) {
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(clickListenerCreator, "clickListenerCreator");
        Context context = this.f153487a.getContext();
        h62 h62Var = new h62(link, clickListenerCreator, this.f153488b);
        Intrinsics.m151741g(context);
        ViewOnTouchListenerC22011lm viewOnTouchListenerC22011lm = new ViewOnTouchListenerC22011lm(context, h62Var);
        this.f153487a.setOnTouchListener(viewOnTouchListenerC22011lm);
        this.f153487a.setOnClickListener(viewOnTouchListenerC22011lm);
    }
}
