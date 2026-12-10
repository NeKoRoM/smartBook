package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b52<T> {
    /* JADX INFO: renamed from: a */
    void mo134220a();

    /* JADX INFO: renamed from: a */
    void mo134221a(@NotNull i42<T> i42Var);

    /* JADX INFO: renamed from: a */
    void mo134222a(@Nullable t42 t42Var);

    /* JADX INFO: renamed from: b */
    long mo134223b();

    /* JADX INFO: renamed from: c */
    void mo134224c();

    long getAdPosition();

    float getVolume();

    boolean isPlayingAd();

    void pauseAd();

    void resumeAd();
}
