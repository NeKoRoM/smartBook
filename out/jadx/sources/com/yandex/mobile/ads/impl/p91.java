package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class p91 implements InterfaceC21891jy {

    /* JADX INFO: renamed from: a */
    private final int f156633a;

    public p91(int i3) {
        this.f156633a = i3;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21891jy
    /* JADX INFO: renamed from: a */
    public final boolean mo136505a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f156633a == context.getResources().getConfiguration().orientation;
    }
}
