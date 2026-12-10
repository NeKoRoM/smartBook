package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.hp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0011\u001a\u00020\u0004H&J\b\u0010\u0012\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/hp;", "", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "", "h", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "a", "", "adAvailable", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onRewardedVideoAdStarted", "onRewardedVideoAdEnded", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13561hp {
    /* JADX INFO: renamed from: a */
    void mo95251a(@Nullable IronSourceError error);

    /* JADX INFO: renamed from: a */
    void mo95252a(@Nullable IronSourceError error, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: a */
    void mo95253a(@NotNull Placement placement, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: a */
    void mo95254a(boolean adAvailable, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: b */
    void mo95255b(@NotNull Placement placement, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: d */
    void mo95256d(@NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: f */
    void mo95257f(@NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: h */
    void mo95258h(@NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: i */
    void mo95259i(@NotNull LevelPlayAdInfo adInfo);

    void onRewardedVideoAdEnded();

    void onRewardedVideoAdStarted();
}
