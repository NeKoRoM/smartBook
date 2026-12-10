package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.analytics.AnalyticsEvent;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.z */
/* JADX INFO: loaded from: classes14.dex */
public final class C27858z implements AnalyticsLogger {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C27821a0 f194130a;

    public C27858z(C27821a0 c27821a0) {
        this.f194130a = c27821a0;
    }

    @Override // ru.yoomoney.sdk.auth.analytics.AnalyticsLogger
    public final void onNewEvent(AnalyticsEvent event) {
        Intrinsics.m151744j(event, "event");
        InterfaceC27313f0 interfaceC27313f0 = this.f194130a.f194018c;
        if (interfaceC27313f0 == null) {
            Intrinsics.m151734B("reporter");
            interfaceC27313f0 = null;
        }
        interfaceC27313f0.mo167020c(event.toString(), null);
    }
}
