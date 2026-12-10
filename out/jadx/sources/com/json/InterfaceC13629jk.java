package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.jk */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/jk;", "", "Lcom/ironsource/fk;", C13672kq.f100979i, "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "", "c", "Lcom/unity3d/mediation/LevelPlayAdError;", "error", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13629jk {
    /* JADX INFO: renamed from: a */
    void m95525a(@NotNull C13482fk nativeAd, @NotNull LevelPlayAdError error);

    /* JADX INFO: renamed from: a */
    void m95526a(@NotNull C13482fk nativeAd, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: b */
    void m95527b(@NotNull C13482fk nativeAd, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: c */
    void m95528c(@NotNull C13482fk nativeAd, @NotNull LevelPlayAdInfo adInfo);
}
