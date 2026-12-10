package com.google.android.gms.ads.initialization;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes14.dex */
public interface AdapterStatus {

    /* JADX INFO: loaded from: classes9.dex */
    public enum State {
        NOT_READY,
        READY
    }

    @NonNull
    String getDescription();

    @NonNull
    State getInitializationState();

    int getLatency();
}
