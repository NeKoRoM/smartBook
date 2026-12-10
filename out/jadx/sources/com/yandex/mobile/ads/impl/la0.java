package com.yandex.mobile.ads.impl;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class la0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21628fv f155027a;

    public la0(@NotNull InterfaceC21628fv repo) {
        Intrinsics.m151744j(repo, "repo");
        this.f155027a = repo;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m138505a(@NotNull Continuation<? super yg0> continuation) {
        return this.f155027a.mo136466a(continuation);
    }
}
