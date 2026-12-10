package com.json;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.p5 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/p5;", "", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "", "isReload", "", "a", "Lcom/unity3d/mediation/LevelPlayAdError;", "error", "c", "g", CampaignEx.JSON_KEY_AD_K, "e", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13900p5 {
    /* JADX INFO: renamed from: a */
    void mo97371a(@Nullable LevelPlayAdError error);

    /* JADX INFO: renamed from: a */
    void mo97372a(@NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: a */
    void mo97373a(@NotNull LevelPlayAdInfo adInfo, boolean isReload);

    /* JADX INFO: renamed from: c */
    void mo97374c(@NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: e */
    void mo97375e(@NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: g */
    void mo97376g(@NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: k */
    void mo97377k(@NotNull LevelPlayAdInfo adInfo);
}
