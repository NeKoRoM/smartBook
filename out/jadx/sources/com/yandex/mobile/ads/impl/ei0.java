package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class ei0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<dd1> f151945a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C22577uq f151946b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final C22577uq f151947c;

    public ei0(@NotNull ArrayList midrollItems, @Nullable C22577uq c22577uq, @Nullable C22577uq c22577uq2) {
        Intrinsics.m151744j(midrollItems, "midrollItems");
        this.f151945a = midrollItems;
        this.f151946b = c22577uq;
        this.f151947c = c22577uq2;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<dd1> m135793a() {
        return this.f151945a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C22577uq m135794b() {
        return this.f151947c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C22577uq m135795c() {
        return this.f151946b;
    }
}
