package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.AppMetricaLibraryAdapter;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class qv0 implements InterfaceC22365rc {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f157462b = new Object();

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Executor f157463a;

    public qv0(@NotNull Executor executor) {
        Intrinsics.m151744j(executor, "executor");
        this.f157463a = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140166a(qv0 this$0, C22237pc report) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(report, "$report");
        try {
            this$0.getClass();
            m140167b(report);
            AppMetricaLibraryAdapter.reportEvent("ads_sdk", report.m139770a(), report.m139771b());
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m140167b(C22237pc c22237pc) {
        c22237pc.m139770a();
        c22237pc.m139771b();
        dl0.m135495a(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22365rc
    /* JADX INFO: renamed from: a */
    public final void mo140169a(@NotNull final C22237pc report) {
        Intrinsics.m151744j(report, "report");
        this.f157463a.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.as2
            @Override // java.lang.Runnable
            public final void run() {
                qv0.m140166a(this.f150065b, report);
            }
        });
    }
}
