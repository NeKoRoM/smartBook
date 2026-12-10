package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.modulesapi.internal.common.AskForPermissionStrategyModuleProvider;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.B7 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23362B7 implements AskForPermissionStrategyModuleProvider {

    /* JADX INFO: renamed from: a */
    public final C24420rd f162993a = new C24420rd();

    @Override // io.appmetrica.analytics.modulesapi.internal.common.AskForPermissionStrategyModuleProvider
    @NotNull
    public final PermissionStrategy getAskForPermissionStrategy() {
        return this.f162993a;
    }
}
