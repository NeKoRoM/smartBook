package com.yandex.mobile.ads.impl;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class yb0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ac0 f161352a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xb0 f161353b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Executor f161354c;

    public /* synthetic */ yb0() {
        ac0 ac0Var = new ac0();
        xb0 xb0Var = new xb0();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.m151743i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(ac0Var, xb0Var, executorServiceNewSingleThreadExecutor);
    }

    public yb0(@NotNull ac0 hostAccessCheckRequester, @NotNull xb0 hostAccessAdBlockerDetectionValidator, @NotNull Executor singleThreadExecutor) {
        Intrinsics.m151744j(hostAccessCheckRequester, "hostAccessCheckRequester");
        Intrinsics.m151744j(hostAccessAdBlockerDetectionValidator, "hostAccessAdBlockerDetectionValidator");
        Intrinsics.m151744j(singleThreadExecutor, "singleThreadExecutor");
        this.f161352a = hostAccessCheckRequester;
        this.f161353b = hostAccessAdBlockerDetectionValidator;
        this.f161354c = singleThreadExecutor;
    }

    /* JADX INFO: renamed from: a */
    private final Boolean m143135a(InterfaceC22335qq hostAccessChecker) {
        this.f161352a.getClass();
        Intrinsics.m151744j("yandex.ru", "host");
        Intrinsics.m151744j(hostAccessChecker, "hostAccessChecker");
        FutureTask futureTask = new FutureTask(new cc0("yandex.ru", hostAccessChecker, new ec0(hostAccessChecker)));
        new Thread(futureTask).start();
        this.f161352a.getClass();
        Intrinsics.m151744j("mobile.yandexadexchange.net", "host");
        Intrinsics.m151744j(hostAccessChecker, "hostAccessChecker");
        FutureTask futureTask2 = new FutureTask(new cc0("mobile.yandexadexchange.net", hostAccessChecker, new ec0(hostAccessChecker)));
        new Thread(futureTask2).start();
        boolean zM134314a = ((bc0) futureTask.get()).m134314a();
        boolean zM134314a2 = ((bc0) futureTask2.get()).m134314a();
        this.f161353b.getClass();
        if (!zM134314a2 && zM134314a) {
            return Boolean.TRUE;
        }
        if (zM134314a2 || zM134314a) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m143136a(yb0 this$0, InterfaceC22335qq hostAccessChecker, zb0 listener) {
        Boolean boolM143135a;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(hostAccessChecker, "$hostAccessChecker");
        Intrinsics.m151744j(listener, "$listener");
        try {
            boolM143135a = this$0.m143135a(hostAccessChecker);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            boolM143135a = null;
        }
        listener.mo137605a(boolM143135a);
    }

    /* JADX INFO: renamed from: a */
    public final void m143138a(@NotNull final zb0 listener, @NotNull final InterfaceC22335qq hostAccessChecker) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(hostAccessChecker, "hostAccessChecker");
        this.f161354c.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.my2
            @Override // java.lang.Runnable
            public final void run() {
                yb0.m143136a(this.f155752b, hostAccessChecker, listener);
            }
        });
    }
}
