package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public abstract class ex1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152197a;

    /* JADX INFO: renamed from: b */
    private final boolean f152198b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private hx1 f152199c;

    /* JADX INFO: renamed from: d */
    private long f152200d;

    public /* synthetic */ ex1(String str) {
        this(str, true);
    }

    public ex1(@NotNull String name, boolean z2) {
        Intrinsics.m151744j(name, "name");
        this.f152197a = name;
        this.f152198b = z2;
        this.f152200d = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final void m136024a(long j3) {
        this.f152200d = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m136025a(@NotNull hx1 queue) {
        Intrinsics.m151744j(queue, "queue");
        hx1 hx1Var = this.f152199c;
        if (hx1Var == queue) {
            return;
        }
        if (hx1Var != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f152199c = queue;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136026a() {
        return this.f152198b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m136027b() {
        return this.f152197a;
    }

    /* JADX INFO: renamed from: c */
    public final long m136028c() {
        return this.f152200d;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final hx1 m136029d() {
        return this.f152199c;
    }

    /* JADX INFO: renamed from: e */
    public abstract long mo135431e();

    @NotNull
    public final String toString() {
        return this.f152197a;
    }
}
