package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24120g2 {
    /* JADX INFO: renamed from: a */
    public static final boolean m145158a(Throwable th) {
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23390Ca m145159a(@NotNull Context context, @NotNull AppMetricaConfig appMetricaConfig, @NotNull InterfaceC23728Qa interfaceC23728Qa) {
        return new C23853Vg(new C23800Tb(interfaceC23728Qa, appMetricaConfig), new InterfaceC24257l6() { // from class: io.appmetrica.analytics.impl.vo
            @Override // io.appmetrica.analytics.impl.InterfaceC24257l6
            /* JADX INFO: renamed from: a */
            public final boolean mo145433a(Throwable th) {
                return C24120g2.m145158a(th);
            }
        }, appMetricaConfig.crashTransformer, new C23559J9(context));
    }
}
