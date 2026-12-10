package com.google.android.gms.ads.preload;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface PreloadCallback {
    void onAdsAvailable(@NonNull PreloadConfiguration preloadConfiguration);

    void onAdsExhausted(@NonNull PreloadConfiguration preloadConfiguration);
}
