package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class re0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final c20 f157693a;

    public re0(@NotNull c20 environmentController) {
        Intrinsics.m151744j(environmentController, "environmentController");
        this.f157693a = environmentController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final pe0 m140296a() {
        te0 te0VarM134687d = this.f157693a.m134687d();
        return new pe0(te0VarM134687d.mo140705b(), te0VarM134687d.mo140703a(), te0VarM134687d.mo140706c());
    }
}
