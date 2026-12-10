package com.kursx.smartbook.statistics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/UsersTopViewState;", "", "", "date", "top", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UsersTopViewState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String date;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String top;

    public UsersTopViewState(String date, String top) {
        Intrinsics.m151744j(date, "date");
        Intrinsics.m151744j(top, "top");
        this.date = date;
        this.top = top;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTop() {
        return this.top;
    }
}
