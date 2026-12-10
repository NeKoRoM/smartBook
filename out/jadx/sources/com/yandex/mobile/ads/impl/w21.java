package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class w21<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final y21 f160399a;

    public /* synthetic */ w21(c41 c41Var, s62 s62Var) {
        this(c41Var, s62Var, new x21(s62Var, c41Var));
    }

    public w21(@NotNull c41 nativeMediaContent, @NotNull s62 videoEventController, @NotNull x21 contentCompleteControllerFactory) {
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        Intrinsics.m151744j(contentCompleteControllerFactory, "contentCompleteControllerFactory");
        this.f160399a = contentCompleteControllerFactory.m142601a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        y21 y21Var = this.f160399a;
        if (y21Var != null) {
            y21Var.m143074d();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        y21 y21Var = this.f160399a;
        if (y21Var != null) {
            y21Var.m143073c();
        }
    }
}
