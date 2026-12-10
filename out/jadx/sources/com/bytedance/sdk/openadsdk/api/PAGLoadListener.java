package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import com.bytedance.sdk.openadsdk.common.InterfaceC6463wN;

/* JADX INFO: loaded from: classes11.dex */
public interface PAGLoadListener<Ad> extends InterfaceC6463wN {
    @MainThread
    void onAdLoaded(Ad ad);

    @Override // com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
    @MainThread
    void onError(int i3, String str);
}
