package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24386q5 implements PermissionStrategy {

    /* JADX INFO: renamed from: a */
    public final PermissionStrategy[] f165567a;

    public C24386q5(@NotNull PermissionStrategy... permissionStrategyArr) {
        this.f165567a = permissionStrategyArr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy
    public final boolean forbidUsePermission(@NotNull String str) {
        for (PermissionStrategy permissionStrategy : this.f165567a) {
            if (permissionStrategy.forbidUsePermission(str)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String toString() {
        return "CompositePermissionStrategy(strategies=" + Arrays.toString(this.f165567a) + ')';
    }
}
