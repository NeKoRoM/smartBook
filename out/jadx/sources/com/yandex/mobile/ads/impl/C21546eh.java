package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.eh */
/* JADX INFO: loaded from: classes12.dex */
public final class C21546eh implements InterfaceC21656g8 {
    @Override // com.yandex.mobile.ads.impl.InterfaceC21656g8
    /* JADX INFO: renamed from: a */
    public final boolean mo135791a(@NotNull Context context, @NotNull ms1 sizeInfo) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        return sizeInfo.mo138967c(context) >= 0 && sizeInfo.mo138964a(context) >= 0;
    }
}
