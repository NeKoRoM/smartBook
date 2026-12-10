package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.uk */
/* JADX INFO: loaded from: classes9.dex */
public final class C24505uk implements PermissionExtractor {

    /* JADX INFO: renamed from: b */
    public static final String f165844b = "[SimplePermissionExtractor]";

    /* JADX INFO: renamed from: a */
    public final PermissionStrategy f165845a;

    public C24505uk(@NonNull PermissionStrategy permissionStrategy) {
        this.f165845a = permissionStrategy;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final PermissionStrategy m145899a() {
        return this.f165845a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor
    public final boolean hasPermission(@NonNull Context context, @NonNull String str) {
        if (this.f165845a.forbidUsePermission(str)) {
            return false;
        }
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }
}
