package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ja */
/* JADX INFO: loaded from: classes4.dex */
public final class C24209ja implements InterfaceC24530vj {
    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final void onCreate() {
        NetworkServiceLocator.getInstance().onCreate();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final void onDestroy() {
        NetworkServiceLocator.getInstance().onDestroy();
    }
}
