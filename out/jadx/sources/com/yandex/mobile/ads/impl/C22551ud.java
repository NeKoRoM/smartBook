package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.IReporter;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ud */
/* JADX INFO: loaded from: classes12.dex */
public final class C22551ud implements hj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Lazy f159181a;

    public C22551ud(@NotNull Lazy<? extends IReporter> lazyReporter) {
        Intrinsics.m151744j(lazyReporter, "lazyReporter");
        this.f159181a = lazyReporter;
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    /* JADX INFO: renamed from: a */
    public final void mo137040a(@NotNull dj1 report) {
        Intrinsics.m151744j(report, "report");
        try {
            ((IReporter) this.f159181a.getValue()).reportEvent(report.m135478c(), report.m135477b());
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    /* JADX INFO: renamed from: a */
    public final void mo137041a(@NotNull String message, @NotNull Throwable error) {
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(error, "error");
        try {
            ((IReporter) this.f159181a.getValue()).reportError("[ANR] " + message, "[ANR]", error);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    /* JADX INFO: renamed from: a */
    public final void mo137042a(boolean z2) {
        try {
            ((IReporter) this.f159181a.getValue()).setDataSendingEnabled(z2);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    public final void reportError(@NotNull String message, @NotNull Throwable error) {
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(error, "error");
        try {
            ((IReporter) this.f159181a.getValue()).reportError(message, error);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.hj1
    public final void reportUnhandledException(@NotNull Throwable throwable) {
        Intrinsics.m151744j(throwable, "throwable");
        try {
            ((IReporter) this.f159181a.getValue()).reportUnhandledException(throwable);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }
}
