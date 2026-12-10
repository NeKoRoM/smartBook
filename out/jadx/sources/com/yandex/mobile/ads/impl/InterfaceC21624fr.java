package com.yandex.mobile.ads.impl;

import androidx.annotation.MainThread;
import com.monetization.ads.common.AdImpressionData;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fr */
/* JADX INFO: loaded from: classes14.dex */
@MainThread
public interface InterfaceC21624fr {
    /* JADX INFO: renamed from: a */
    void mo133658a(@Nullable AdImpressionData adImpressionData);

    void closeNativeAd();

    void onAdClicked();

    void onLeftApplication();

    void onReturnedToApplication();
}
