package com.yandex.mobile.ads.impl;

import android.view.TextureView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface f51 extends j80 {
    /* JADX INFO: renamed from: a */
    void mo136091a();

    /* JADX INFO: renamed from: a */
    void mo136092a(@Nullable TextureView textureView);

    /* JADX INFO: renamed from: a */
    void mo136093a(@NotNull c52 c52Var);

    /* JADX INFO: renamed from: a */
    void mo136094a(@Nullable d52 d52Var);

    /* JADX INFO: renamed from: a */
    void mo136095a(@NotNull v51 v51Var);

    /* JADX INFO: renamed from: a */
    void mo136096a(@Nullable z72 z72Var);

    /* JADX INFO: renamed from: b */
    long mo136097b();

    /* JADX INFO: renamed from: c */
    void mo136098c();

    /* JADX INFO: renamed from: e */
    boolean mo136099e();

    long getAdPosition();

    float getVolume();

    boolean isPlayingAd();

    void pauseAd();

    void resumeAd();

    void setVolume(float f3);
}
