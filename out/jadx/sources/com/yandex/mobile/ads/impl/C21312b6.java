package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b6 */
/* JADX INFO: loaded from: classes.dex */
public final class C21312b6 implements InterfaceC21285an {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22875z5 f150210a;

    /* JADX INFO: renamed from: b */
    private final int f150211b;

    public C21312b6(@NotNull C22875z5 adPod, int i3) {
        Intrinsics.m151744j(adPod, "adPod");
        this.f150210a = adPod;
        this.f150211b = i3;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21285an
    /* JADX INFO: renamed from: a */
    public final boolean mo134030a() {
        return this.f150210a.m143502a() <= this.f150211b;
    }
}
