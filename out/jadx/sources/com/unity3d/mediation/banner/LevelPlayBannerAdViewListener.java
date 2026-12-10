package com.unity3d.mediation.banner;

import com.json.C13337bt;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m150671d2 = {"Lcom/unity3d/mediation/banner/LevelPlayBannerAdViewListener;", "", C13337bt.f99459f, "", "adInfo", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "onAdCollapsed", "onAdDisplayFailed", "error", "Lcom/unity3d/mediation/LevelPlayAdError;", "onAdDisplayed", "onAdExpanded", C13337bt.f99464k, C13337bt.f99455b, C13337bt.f99463j, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface LevelPlayBannerAdViewListener {
    void onAdClicked(@NotNull LevelPlayAdInfo adInfo);

    void onAdCollapsed(@NotNull LevelPlayAdInfo adInfo);

    void onAdDisplayFailed(@NotNull LevelPlayAdInfo adInfo, @NotNull LevelPlayAdError error);

    void onAdDisplayed(@NotNull LevelPlayAdInfo adInfo);

    void onAdExpanded(@NotNull LevelPlayAdInfo adInfo);

    void onAdLeftApplication(@NotNull LevelPlayAdInfo adInfo);

    void onAdLoadFailed(@NotNull LevelPlayAdError error);

    void onAdLoaded(@NotNull LevelPlayAdInfo adInfo);
}
