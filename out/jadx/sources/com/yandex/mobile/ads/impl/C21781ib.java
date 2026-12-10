package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ib */
/* JADX INFO: loaded from: classes9.dex */
public final class C21781ib {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Executor f153690a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21531eb f153691b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21531eb f153692c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final qa0 f153693d;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21781ib(Context context) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ez0(ez0.f152214d));
        Intrinsics.m151743i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(context, executorServiceNewSingleThreadExecutor, new sa0(context), new rb0(context), ra0.m140281a(context));
    }

    public C21781ib(@NotNull Context context, @NotNull Executor executor, @NotNull InterfaceC21531eb gmsAdvertisingInfoProvider, @NotNull InterfaceC21531eb hmsAdvertisingInfoProvider, @NotNull qa0 gmsAdvertisingIdStorage) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(gmsAdvertisingInfoProvider, "gmsAdvertisingInfoProvider");
        Intrinsics.m151744j(hmsAdvertisingInfoProvider, "hmsAdvertisingInfoProvider");
        Intrinsics.m151744j(gmsAdvertisingIdStorage, "gmsAdvertisingIdStorage");
        this.f153690a = executor;
        this.f153691b = gmsAdvertisingInfoProvider;
        this.f153692c = hmsAdvertisingInfoProvider;
        this.f153693d = gmsAdvertisingIdStorage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137401a(C21781ib this$0, InterfaceC21661gb listener) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(listener, "$listener");
        C22881za c22881zaMo135737a = this$0.f153691b.mo135737a();
        C22881za c22881zaMo135737a2 = this$0.f153692c.mo135737a();
        this$0.f153693d.m140016b(c22881zaMo135737a);
        C21320bb c21320bb = new C21320bb(c22881zaMo135737a, c22881zaMo135737a2, this$0.f153693d.m140015a(c22881zaMo135737a));
        if (c21320bb.m134283a() == null && c21320bb.m134285c() == null) {
            listener.mo134797a();
        } else {
            listener.mo134798a(c21320bb);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137403a(@NotNull final InterfaceC21661gb listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f153690a.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.nl2
            @Override // java.lang.Runnable
            public final void run() {
                C21781ib.m137401a(this.f155952b, listener);
            }
        });
    }
}
