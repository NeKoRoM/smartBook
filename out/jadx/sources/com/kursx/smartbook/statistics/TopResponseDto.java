package com.kursx.smartbook.statistics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/TopResponseDto;", "", "", "", "top100", "", "userTop", "", "results", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/Map;)V", "a", "Ljava/util/List;", "getTop100", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "getUserTop", "()Ljava/lang/Integer;", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TopResponseDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List top100;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Integer userTop;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map results;

    public TopResponseDto(List top100, Integer num, Map results) {
        Intrinsics.m151744j(top100, "top100");
        Intrinsics.m151744j(results, "results");
        this.top100 = top100;
        this.userTop = num;
        this.results = results;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getResults() {
        return this.results;
    }
}
