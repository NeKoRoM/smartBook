package io.appmetrica.analytics.impl;

import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gg */
/* JADX INFO: loaded from: classes14.dex */
public class C24134gg extends AbstractCallableC23757Rg {

    /* JADX INFO: renamed from: e */
    public final C23710Pg f164889e;

    public C24134gg(@NotNull C24118g0 c24118g0, @Nullable InterfaceC24004bk interfaceC24004bk, @NotNull C23710Pg c23710Pg) {
        super(c24118g0, interfaceC24004bk);
        this.f164889e = c23710Pg;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC23757Rg
    /* JADX INFO: renamed from: a */
    public final void mo144291a(@NotNull IAppMetricaService iAppMetricaService) throws RemoteException {
        C23710Pg c23710Pg = this.f164889e;
        iAppMetricaService.reportData(c23710Pg.f163719c, c23710Pg.f163717a.m144610d(c23710Pg.f163721e.m144789c()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC23757Rg
    /* JADX INFO: renamed from: a */
    public final void mo144528a(@Nullable Throwable th) {
    }
}
