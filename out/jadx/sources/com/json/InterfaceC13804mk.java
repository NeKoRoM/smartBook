package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.mk */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H&J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H&J \u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mk;", "", "Lcom/ironsource/kk;", "id", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", "", "a", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "", "adAvailable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13804mk {
    /* JADX INFO: renamed from: a */
    void m96979a(@NotNull C13666kk id);

    /* JADX INFO: renamed from: a */
    void m96980a(@NotNull C13666kk id, @NotNull IronSourceError error);

    /* JADX INFO: renamed from: a */
    void m96981a(@NotNull C13666kk id, @NotNull IronSourceError error, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: a */
    void m96982a(@NotNull C13666kk id, @NotNull Placement placement, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: a */
    void m96983a(@NotNull C13666kk id, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: a */
    void m96984a(@NotNull C13666kk id, boolean adAvailable, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: b */
    void m96985b(@NotNull C13666kk id);

    /* JADX INFO: renamed from: b */
    void m96986b(@NotNull C13666kk id, @NotNull Placement placement, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: b */
    void m96987b(@NotNull C13666kk id, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: c */
    void m96988c(@NotNull C13666kk id, @NotNull LevelPlayAdInfo adInfo);

    /* JADX INFO: renamed from: d */
    void m96989d(@NotNull C13666kk id, @NotNull LevelPlayAdInfo adInfo);
}
