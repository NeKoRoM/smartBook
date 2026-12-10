package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class nk0 extends RuntimeException {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f155940b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f155941c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public nk0(@NotNull String message, @NotNull String displayMessage) {
        super(message);
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(displayMessage, "displayMessage");
        this.f155940b = message;
        this.f155941c = displayMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139187a() {
        return this.f155941c;
    }

    @Override // java.lang.Throwable
    @NotNull
    public final String getMessage() {
        return this.f155940b;
    }
}
