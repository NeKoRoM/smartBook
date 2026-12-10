package com.yandex.mobile.ads.impl;

import androidx.annotation.MainThread;
import com.monetization.ads.common.AdImpressionData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mq */
/* JADX INFO: loaded from: classes7.dex */
@MainThread
public interface InterfaceC22084mq {
    /* JADX INFO: renamed from: a */
    void mo138935a(@Nullable AdImpressionData adImpressionData);

    /* JADX INFO: renamed from: a */
    void mo138936a(@NotNull C22224p3 c22224p3);

    void onAdClicked();

    void onAdLoaded();

    void onLeftApplication();

    void onReturnedToApplication();
}
