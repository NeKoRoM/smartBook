package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C24648e implements InterfaceC24662s {
    @Override // io.appmetrica.analytics.location.impl.InterfaceC24662s
    @NotNull
    /* JADX INFO: renamed from: a */
    public final PermissionResolutionStrategy mo146015a(@NotNull PermissionExtractor permissionExtractor) {
        return new SinglePermissionStrategy(permissionExtractor, "android.permission.ACCESS_FINE_LOCATION");
    }
}
