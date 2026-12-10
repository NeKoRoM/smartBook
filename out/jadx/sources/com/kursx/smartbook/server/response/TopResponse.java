package com.kursx.smartbook.server.response;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/server/response/TopResponse;", "", "", "", "top100", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "", "userTop", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "", "results", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TopResponse {

    @SerializedName("results")
    @NotNull
    private final Map<String, Integer> results;

    @SerializedName("top_100")
    @NotNull
    private final List<String> top100;

    @SerializedName("user_top")
    @Nullable
    private final Integer userTop;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getResults() {
        return this.results;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getTop100() {
        return this.top100;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getUserTop() {
        return this.userTop;
    }
}
