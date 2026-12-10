package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ux */
/* JADX INFO: loaded from: classes13.dex */
public final class C22591ux implements rs1 {
    @Override // com.yandex.mobile.ads.impl.rs1
    /* JADX INFO: renamed from: a */
    public final void mo137720a(@NotNull View skipView) {
        Intrinsics.m151744j(skipView, "skipView");
        skipView.setVisibility(8);
        skipView.setEnabled(false);
    }

    @Override // com.yandex.mobile.ads.impl.rs1
    /* JADX INFO: renamed from: b */
    public final void mo137721b(@NotNull View skipView) {
        Intrinsics.m151744j(skipView, "skipView");
        skipView.setVisibility(0);
        skipView.setEnabled(true);
    }
}
