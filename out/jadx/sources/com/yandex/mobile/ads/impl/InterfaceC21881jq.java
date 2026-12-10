package com.yandex.mobile.ads.impl;

import androidx.annotation.MainThread;
import com.monetization.ads.common.AdImpressionData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jq */
/* JADX INFO: loaded from: classes9.dex */
@MainThread
public interface InterfaceC21881jq {
    /* JADX INFO: renamed from: a */
    void mo137817a(@Nullable AdImpressionData adImpressionData);

    /* JADX INFO: renamed from: a */
    void mo137818a(@NotNull qr1 qr1Var);

    void onAdClicked();

    void onAdDismissed();

    void onAdShown();
}
