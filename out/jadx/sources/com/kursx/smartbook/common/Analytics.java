package com.kursx.smartbook.common;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022.\u0010\n\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t0\b\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/common/Analytics;", "", "", "sourceLanguage", "", "c", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "", "Lkotlin/Pair;", "pairs", "a", "(Ljava/lang/String;[Lkotlin/Pair;)V", "screen", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Analytics {
    /* JADX INFO: renamed from: a */
    void mo101014a(String event, Pair... pairs);

    /* JADX INFO: renamed from: b */
    void mo101015b(String screen);

    /* JADX INFO: renamed from: c */
    void mo101016c(String sourceLanguage);
}
