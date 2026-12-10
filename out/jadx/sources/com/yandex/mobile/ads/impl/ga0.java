package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ga0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f152730a;

    public ga0(@NotNull Object fusedLocationProviderObject) {
        Intrinsics.m151744j(fusedLocationProviderObject, "fusedLocationProviderObject");
        this.f152730a = fusedLocationProviderObject;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final mo0 m136628a() {
        Object objM143251a = yh1.C22841a.m143251a(this.f152730a, "getLastLocation", new Object[0]);
        if (objM143251a != null) {
            return new mo0(objM143251a);
        }
        return null;
    }
}
