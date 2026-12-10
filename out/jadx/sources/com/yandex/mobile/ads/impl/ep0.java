package com.yandex.mobile.ads.impl;

import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class ep0<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Queue<T> f152041a;

    public ep0(@NotNull Queue<T> queue) {
        Intrinsics.m151744j(queue, "queue");
        this.f152041a = queue;
    }

    /* JADX INFO: renamed from: a */
    public final int m135884a() {
        return this.f152041a.size();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final T m135885b() {
        return this.f152041a.poll();
    }
}
