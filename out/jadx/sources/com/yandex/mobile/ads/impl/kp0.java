package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class kp0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22344qy f154745a;

    public /* synthetic */ kp0() {
        this(new C22344qy(0));
    }

    public kp0(@NotNull C22344qy deviceInfoProvider) {
        Intrinsics.m151744j(deviceInfoProvider, "deviceInfoProvider");
        this.f154745a = deviceInfoProvider;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m138299a() {
        this.f154745a.getClass();
        return StringsKt.m157954A("Xiaomi", C22344qy.m140198a(), true);
    }
}
