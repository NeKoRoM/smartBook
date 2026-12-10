package com.yandex.mobile.ads.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oc */
/* JADX INFO: loaded from: classes4.dex */
public final class C22174oc {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final AtomicBoolean f156237a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f156238b = 0;

    /* JADX INFO: renamed from: a */
    public static void m139401a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            boolean z2 = true;
            if (f156237a.compareAndSet(false, true)) {
                int i3 = wp1.f160607l;
                un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
                if (un1VarM142488a == null || !un1VarM142488a.m141542k()) {
                    z2 = false;
                }
                if (!wo0.m142475c(context) || z2) {
                    return;
                }
                AppMetricaLibraryAdapter.activate(context);
            }
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
    }
}
