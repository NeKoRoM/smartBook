package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class da2 implements InterfaceC21559en {
    @Override // com.yandex.mobile.ads.impl.InterfaceC21559en
    /* JADX INFO: renamed from: a */
    public final void mo135308a(@NotNull View closeView) {
        Intrinsics.m151744j(closeView, "closeView");
        closeView.setVisibility(8);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21559en
    /* JADX INFO: renamed from: b */
    public final void mo135309b(@NotNull View closeView) {
        Intrinsics.m151744j(closeView, "closeView");
        closeView.setVisibility(0);
    }
}
