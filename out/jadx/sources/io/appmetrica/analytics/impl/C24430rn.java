package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateObserver;
import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rn */
/* JADX INFO: loaded from: classes5.dex */
public final class C24430rn extends SimpleThreadSafeToggle implements ApplicationStateObserver {
    public C24430rn() {
        super(false, "[VisibleAppStateOnlyTrackingStatusToggle]");
        synchronized (this) {
            m145780a(C24235ka.m145367h().m145372c().registerStickyObserver(this));
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145780a(ApplicationState applicationState) {
        updateState(applicationState == ApplicationState.VISIBLE);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateObserver
    public final synchronized void onApplicationStateChanged(@NotNull ApplicationState applicationState) {
        m145780a(applicationState);
    }
}
