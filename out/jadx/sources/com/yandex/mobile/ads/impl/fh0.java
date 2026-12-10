package com.yandex.mobile.ads.impl;

import androidx.annotation.MainThread;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@MainThread
public interface fh0 {
    void onError(@NotNull String str);

    void onInstreamAdCompleted();

    void onInstreamAdPrepared();
}
