package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class cw0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Executor f151167a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Executor f151168b;

    public /* synthetic */ cw0() {
        Executor executor = new Executor() { // from class: com.yandex.mobile.ads.impl.gj2
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                cw0.m135090a(runnable);
            }
        };
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(RangesKt.m151912m(Runtime.getRuntime().availableProcessors() - 1, 2, 4));
        Intrinsics.m151743i(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        this(executor, executorServiceNewFixedThreadPool);
    }

    public cw0(@NotNull Executor mainThreadExecutor, @NotNull Executor backgroundExecutor) {
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(backgroundExecutor, "backgroundExecutor");
        this.f151167a = mainThreadExecutor;
        this.f151168b = backgroundExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m135090a(Runnable r2) {
        Intrinsics.m151744j(r2, "r");
        new Handler(Looper.getMainLooper()).post(r2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Executor m135092a() {
        return this.f151168b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Executor m135093b() {
        return this.f151167a;
    }
}
