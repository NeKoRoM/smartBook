package com.yandex.mobile.ads.impl;

import androidx.annotation.MainThread;
import com.monetization.ads.common.AdImpressionData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ur */
/* JADX INFO: loaded from: classes3.dex */
@MainThread
public interface InterfaceC22578ur {
    /* JADX INFO: renamed from: a */
    void mo141665a(@Nullable AdImpressionData adImpressionData);

    /* JADX INFO: renamed from: a */
    void mo141666a(@NotNull hl1 hl1Var);

    /* JADX INFO: renamed from: a */
    void mo141667a(@NotNull qr1 qr1Var);

    void onAdClicked();

    void onAdDismissed();

    void onAdShown();
}
