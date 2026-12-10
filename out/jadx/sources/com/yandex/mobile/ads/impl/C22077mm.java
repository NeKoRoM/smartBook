package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mm */
/* JADX INFO: loaded from: classes7.dex */
public final class C22077mm {

    /* JADX INFO: renamed from: a */
    @Nullable
    private C22367re f155570a;

    /* JADX INFO: renamed from: a */
    public final void m138909a(@NotNull View view, @NotNull String assetName) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(assetName, "assetName");
        C22367re c22367re = this.f155570a;
        if (c22367re != null) {
            c22367re.m140295a(view, assetName);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138910a(@NotNull C22367re listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f155570a = listener;
    }
}
