package com.yandex.mobile.ads.impl;

import android.view.View;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class bb2 {

    /* JADX INFO: renamed from: a */
    private final int f150303a;

    /* JADX INFO: renamed from: b */
    private final int f150304b;

    public bb2(int i3, int i4) {
        this.f150303a = i3;
        this.f150304b = i4;
    }

    /* JADX INFO: renamed from: a */
    public final void m134306a(@NotNull View volumeControl, boolean z2) {
        Intrinsics.m151744j(volumeControl, "volumeControl");
        volumeControl.setBackground(ContextCompat.getDrawable(volumeControl.getContext(), z2 ? this.f150303a : this.f150304b));
    }
}
