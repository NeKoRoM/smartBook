package com.yandex.metrica;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface AppMetricaDeviceIDListener {

    /* JADX INFO: loaded from: classes6.dex */
    public enum Reason {
        UNKNOWN,
        NETWORK,
        INVALID_RESPONSE
    }

    void onError(@NonNull Reason reason);

    void onLoaded(@Nullable String str);
}
