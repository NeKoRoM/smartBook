package com.yandex.mobile.ads.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetrica;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.td */
/* JADX INFO: loaded from: classes2.dex */
public final class C22494td implements InterfaceC22884zc {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22884zc
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22551ud mo141051a(@NotNull Context context, @NotNull String apiKey, @NotNull jj1 reporterPolicyConfigurator, @NotNull InterfaceC22122nc appAdAnalyticsActivator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(apiKey, "apiKey");
        Intrinsics.m151744j(reporterPolicyConfigurator, "reporterPolicyConfigurator");
        Intrinsics.m151744j(appAdAnalyticsActivator, "appAdAnalyticsActivator");
        try {
            return new C22551ud(LazyKt.m150666b(new C22434sd(appAdAnalyticsActivator, context, this, apiKey, reporterPolicyConfigurator)));
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22884zc
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo141052a() {
        try {
            return AppMetrica.getLibraryVersion();
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22884zc
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo141053a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            return AppMetrica.getUuid(context);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22884zc
    /* JADX INFO: renamed from: a */
    public final void mo141054a(@NotNull Context context, @NotNull InterfaceC22366rd listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(listener, "listener");
        try {
            AppMetrica.requestStartupParams(context, new C22624vd(listener), C22685wd.m142395a());
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            listener.mo138131a(EnumC22311qd.f157259b);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22884zc
    /* JADX INFO: renamed from: a */
    public final void mo141055a(@NotNull InterfaceC21402cd listener) {
        Intrinsics.m151744j(listener, "listener");
        listener.mo134873a("AppMetrica SDK does not support autograb feature since version 6.0.0");
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22884zc
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo141056b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            return AppMetrica.getDeviceId(context);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
