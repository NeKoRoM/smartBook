package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ya */
/* JADX INFO: loaded from: classes14.dex */
public interface InterfaceC24599ya {
    /* JADX INFO: renamed from: a */
    C24437s4 mo145224a();

    /* JADX INFO: renamed from: a */
    void mo145225a(AppMetricaConfig appMetricaConfig, InterfaceC23728Qa interfaceC23728Qa);

    /* JADX INFO: renamed from: b */
    Handler mo145226b();

    /* JADX INFO: renamed from: c */
    C23790T1 mo145227c();

    /* JADX INFO: renamed from: d */
    C24102fb mo145228d();

    ICommonExecutor getDefaultExecutor();
}
