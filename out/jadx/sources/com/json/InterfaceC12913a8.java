package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.a8 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\nH&J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/a8;", "", "", "identifier", "", "showCounter", "", "a", "c", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "threshold", "(Ljava/lang/String;)Ljava/lang/Long;", "lastShowTime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC12913a8 {
    @Nullable
    /* JADX INFO: renamed from: a */
    Long mo90694a(@NotNull String identifier);

    /* JADX INFO: renamed from: a */
    void mo90695a(@NotNull String identifier, int showCounter);

    /* JADX INFO: renamed from: a */
    void mo90696a(@NotNull String identifier, long threshold);

    @Nullable
    /* JADX INFO: renamed from: b */
    Long mo90697b(@NotNull String identifier);

    /* JADX INFO: renamed from: b */
    void mo90698b(@NotNull String identifier, long lastShowTime);

    @Nullable
    /* JADX INFO: renamed from: c */
    Integer mo90699c(@NotNull String identifier);
}
