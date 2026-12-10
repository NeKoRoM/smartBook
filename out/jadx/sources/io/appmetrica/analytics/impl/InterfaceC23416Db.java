package io.appmetrica.analytics.impl;

import android.location.Location;
import io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Db */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC23416Db extends LocationServiceApi {
    /* JADX INFO: renamed from: a */
    void mo144073a(@NotNull Object obj);

    /* JADX INFO: renamed from: a */
    void mo144074a(boolean z2);

    /* JADX INFO: renamed from: b */
    void mo144075b(@NotNull Object obj);

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @Nullable
    Location getLocation();

    void init();
}
