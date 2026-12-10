package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Uh */
/* JADX INFO: loaded from: classes13.dex */
public final class C23830Uh extends AbstractCallableC23757Rg {

    /* JADX INFO: renamed from: e */
    public final C23755Re f163920e;

    public C23830Uh(@NotNull C24118g0 c24118g0, @Nullable InterfaceC24004bk interfaceC24004bk, @NotNull C23755Re c23755Re) {
        super(c24118g0, interfaceC24004bk);
        this.f163920e = c23755Re;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC23757Rg
    /* JADX INFO: renamed from: a */
    public final void mo144291a(@NotNull IAppMetricaService iAppMetricaService) throws RemoteException {
        Bundle bundle = new Bundle();
        C23755Re c23755Re = this.f163920e;
        synchronized (c23755Re) {
            bundle.putParcelable("PROCESS_CFG_OBJ", c23755Re);
        }
        iAppMetricaService.resumeUserSession(bundle);
    }
}
