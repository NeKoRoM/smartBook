package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class z62 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final z72 f161827a;

    /* JADX INFO: renamed from: b */
    private final boolean f161828b;

    /* JADX INFO: renamed from: c */
    private final boolean f161829c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final Double f161830d;

    public z62(@Nullable z72 z72Var, boolean z2, boolean z3, @Nullable Double d3) {
        this.f161827a = z72Var;
        this.f161828b = z2;
        this.f161829c = z3;
        this.f161830d = d3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Double m143510a() {
        return this.f161830d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m143511b() {
        return this.f161829c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final z72 m143512c() {
        return this.f161827a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m143513d() {
        return this.f161828b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m143514e() {
        return Intrinsics.m151735a(this.f161830d, 0.0d) || this.f161830d == null;
    }
}
