package com.applovin.mediation;

import android.os.Bundle;

/* JADX INFO: loaded from: classes8.dex */
public interface MaxNetworkResponseInfo {

    /* JADX INFO: loaded from: classes14.dex */
    public enum AdLoadState {
        AD_LOAD_NOT_ATTEMPTED,
        AD_LOADED,
        FAILED_TO_LOAD
    }

    AdLoadState getAdLoadState();

    Bundle getCredentials();

    MaxError getError();

    long getLatencyMillis();

    MaxMediatedNetworkInfo getMediatedNetwork();

    boolean isBidding();
}
