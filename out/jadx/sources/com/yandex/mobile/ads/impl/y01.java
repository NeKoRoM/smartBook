package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class y01 extends Exception {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161174b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y01(@NotNull String detailMessage) {
        super(detailMessage);
        Intrinsics.m151744j(detailMessage, "detailMessage");
        this.f161174b = detailMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142945a() {
        return this.f161174b;
    }
}
