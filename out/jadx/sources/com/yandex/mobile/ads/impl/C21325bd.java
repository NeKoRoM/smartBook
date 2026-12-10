package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.varioqub.appmetricaadapter.AppMetricaAdapter;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bd */
/* JADX INFO: loaded from: classes5.dex */
public final class C21325bd {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final AppMetricaAdapter f150317a;

    public C21325bd(@NotNull Context context) {
        AppMetricaAdapter appMetricaAdapter;
        Intrinsics.m151744j(context, "context");
        try {
            appMetricaAdapter = new AppMetricaAdapter(context);
        } catch (Throwable th) {
            th.toString();
            dl0.m135497b(new Object[0]);
            appMetricaAdapter = null;
        }
        this.f150317a = appMetricaAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final void m134319a(@NotNull String apiKey) {
        Intrinsics.m151744j(apiKey, "apiKey");
        try {
            AppMetricaAdapter appMetricaAdapter = this.f150317a;
            if (appMetricaAdapter != null) {
                appMetricaAdapter.m143667a(apiKey);
            }
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134320a(@NotNull Set<Long> testIds) {
        Intrinsics.m151744j(testIds, "testIds");
        try {
            AppMetricaAdapter appMetricaAdapter = this.f150317a;
            if (appMetricaAdapter != null) {
                appMetricaAdapter.setTriggeredTestIds(testIds);
            }
        } catch (Throwable unused) {
            testIds.toString();
            dl0.m135498c(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m134321b(@NotNull String experiments) {
        Intrinsics.m151744j(experiments, "experiments");
        try {
            AppMetricaAdapter appMetricaAdapter = this.f150317a;
            if (appMetricaAdapter != null) {
                appMetricaAdapter.setExperiments(experiments);
            }
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }
}
