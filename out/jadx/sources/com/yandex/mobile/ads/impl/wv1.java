package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class wv1 extends IOException {

    /* JADX INFO: renamed from: b */
    @JvmField
    @NotNull
    public final g20 f160672b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv1(@NotNull g20 errorCode) {
        super("stream was reset: " + errorCode);
        Intrinsics.m151744j(errorCode, "errorCode");
        this.f160672b = errorCode;
    }
}
