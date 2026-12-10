package com.yandex.mobile.ads.impl;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class jp0 implements zc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zh0 f154261a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22577uq f154262b;

    public jp0(@NotNull zh0 instreamAdPlayerController, @NotNull C22577uq instreamAdBreak) {
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(instreamAdBreak, "instreamAdBreak");
        this.f154261a = instreamAdPlayerController;
        this.f154262b = instreamAdBreak;
    }

    @Override // com.yandex.mobile.ads.impl.zc1
    public final float getVolume() {
        tj0 tj0Var = (tj0) CollectionsKt.m151152w0(this.f154262b.m141654g());
        if (tj0Var != null) {
            return this.f154261a.m143567c(tj0Var);
        }
        return 0.0f;
    }
}
