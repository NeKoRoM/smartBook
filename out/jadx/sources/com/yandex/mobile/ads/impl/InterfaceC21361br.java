package com.yandex.mobile.ads.impl;

import androidx.annotation.MainThread;
import com.monetization.ads.common.AdImpressionData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.br */
/* JADX INFO: loaded from: classes14.dex */
@MainThread
public interface InterfaceC21361br {
    /* JADX INFO: renamed from: a */
    void mo134562a(@Nullable AdImpressionData adImpressionData);

    /* JADX INFO: renamed from: a */
    void mo134563a(@NotNull qr1 qr1Var);

    void onAdClicked();

    void onAdDismissed();

    void onAdShown();
}
