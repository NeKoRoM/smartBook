package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class mu0 implements InterfaceC22004lh {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22004lh
    /* JADX INFO: renamed from: a */
    public final int mo134035a(@NotNull Context context, int i3, @NotNull n91 orientation) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(orientation, "orientation");
        return (i3 <= 632 || 90.0f > ((float) w92.m142366a(context, orientation)) * 0.15f) ? 50 : 90;
    }
}
