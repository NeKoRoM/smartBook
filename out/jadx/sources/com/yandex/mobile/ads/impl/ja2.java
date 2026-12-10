package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ja2 implements rs1 {
    @Override // com.yandex.mobile.ads.impl.rs1
    /* JADX INFO: renamed from: a */
    public final void mo137720a(@NotNull View skipView) {
        Intrinsics.m151744j(skipView, "skipView");
        skipView.setVisibility(0);
        skipView.setAlpha(0.4f);
        skipView.setEnabled(false);
    }

    @Override // com.yandex.mobile.ads.impl.rs1
    /* JADX INFO: renamed from: b */
    public final void mo137721b(@NotNull View skipView) {
        Intrinsics.m151744j(skipView, "skipView");
        skipView.setVisibility(0);
        skipView.animate().alpha(1.0f).setDuration(200L);
        skipView.setEnabled(true);
    }
}
