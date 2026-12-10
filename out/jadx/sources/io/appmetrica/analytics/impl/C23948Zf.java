package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zf */
/* JADX INFO: loaded from: classes8.dex */
public final class C23948Zf implements InterfaceC23618Lk {

    /* JADX INFO: renamed from: a */
    public final C23401Cl f164295a;

    public C23948Zf(@NonNull C23401Cl c23401Cl) {
        this.f164295a = c23401Cl;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23618Lk
    /* JADX INFO: renamed from: a */
    public final void mo144351a() {
        NetworkTask networkTaskM144047c = this.f164295a.m144047c();
        if (networkTaskM144047c != null) {
            C24235ka.f165164C.getClass();
            NetworkServiceLocator.getInstance().getNetworkCore().startTask(networkTaskM144047c);
        }
    }
}
