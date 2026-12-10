package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import java.util.Set;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.remotepermissions.impl.e */
/* JADX INFO: loaded from: classes12.dex */
public final class C24699e implements PermissionStrategy {

    /* JADX INFO: renamed from: a */
    public Set f166334a = SetsKt.m151242e();

    /* JADX INFO: renamed from: a */
    public final synchronized void m146060a(@NotNull Set<String> set) {
        this.f166334a = set;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy
    public final synchronized boolean forbidUsePermission(@NotNull String str) {
        return !this.f166334a.contains(str);
    }
}
