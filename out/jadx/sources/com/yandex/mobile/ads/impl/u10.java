package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class u10 implements InterfaceC21559en {
    @Override // com.yandex.mobile.ads.impl.InterfaceC21559en
    /* JADX INFO: renamed from: a */
    public final void mo135308a(@NotNull View closeView) {
        Intrinsics.m151744j(closeView, "closeView");
        closeView.setAlpha(0.4f);
        closeView.setEnabled(false);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21559en
    /* JADX INFO: renamed from: b */
    public final void mo135309b(@NotNull View closeView) {
        Intrinsics.m151744j(closeView, "closeView");
        closeView.animate().alpha(1.0f).setDuration(200L);
        closeView.setEnabled(true);
    }
}
