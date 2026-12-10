package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Jm */
/* JADX INFO: loaded from: classes13.dex */
public final class C23572Jm extends AbstractCallableC23757Rg {

    /* JADX INFO: renamed from: e */
    public final int f163472e;

    /* JADX INFO: renamed from: f */
    public final Bundle f163473f;

    public C23572Jm(@NotNull C24118g0 c24118g0, @Nullable InterfaceC24004bk interfaceC24004bk, int i3, @NotNull Bundle bundle) {
        super(c24118g0, interfaceC24004bk);
        this.f163472e = i3;
        this.f163473f = bundle;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC23757Rg
    /* JADX INFO: renamed from: a */
    public final void mo144291a(@NotNull IAppMetricaService iAppMetricaService) throws RemoteException {
        iAppMetricaService.reportData(this.f163472e, this.f163473f);
    }
}
