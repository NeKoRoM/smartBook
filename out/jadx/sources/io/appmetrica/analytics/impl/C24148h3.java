package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateObserver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24148h3 implements ApplicationStateObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24175i3 f164941a;

    public C24148h3(C24175i3 c24175i3) {
        this.f164941a = c24175i3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateObserver
    public final void onApplicationStateChanged(ApplicationState applicationState) {
        C24175i3 c24175i3 = this.f164941a;
        c24175i3.getClass();
        if (applicationState == ApplicationState.VISIBLE) {
            try {
                BillingMonitor billingMonitor = c24175i3.f165011a;
                if (billingMonitor != null) {
                    billingMonitor.onSessionResumed();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
