package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface IModuleReporter {
    void reportAdRevenue(@NonNull AdRevenue adRevenue, boolean z2);

    void reportEvent(@NonNull ModuleEvent moduleEvent);

    void setSessionExtra(@NonNull String str, @Nullable byte[] bArr);
}
