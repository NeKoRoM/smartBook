package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k22 implements s52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22732x6 f154379a;

    @JvmOverloads
    public k22(@NotNull u22 configuration, @NotNull C22732x6 adRequestParametersProvider) {
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(adRequestParametersProvider, "adRequestParametersProvider");
        this.f154379a = adRequestParametersProvider;
    }

    @Override // com.yandex.mobile.ads.impl.s52
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo137912a() {
        String strM142667d = this.f154379a.m142667d();
        return (strM142667d == null || strM142667d.length() == 0) ? "undefined" : strM142667d;
    }

    @Override // com.yandex.mobile.ads.impl.s52
    @NotNull
    /* JADX INFO: renamed from: b */
    public final String mo137913b() {
        String strM142666c = this.f154379a.m142666c();
        return (strM142666c == null || strM142666c.length() == 0) ? "undefined" : strM142666c;
    }
}
