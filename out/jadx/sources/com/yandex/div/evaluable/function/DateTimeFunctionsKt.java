package com.yandex.div.evaluable.function;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.types.DateTime;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/evaluable/types/DateTime;", "Ljava/util/Calendar;", "c", "(Lcom/yandex/div/evaluable/types/DateTime;)Ljava/util/Calendar;", "Ljava/util/Date;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/types/DateTime;)Ljava/util/Date;", "div-evaluable"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DateTimeFunctionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Calendar m122976c(DateTime dateTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(dateTime.getTimezone());
        calendar.setTimeInMillis(dateTime.getTimestampMillis());
        Intrinsics.m151743i(calendar, "calendar");
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Date m122977d(DateTime dateTime) {
        return new Date(dateTime.getTimestampMillis() - ((long) dateTime.getTimezone().getRawOffset()));
    }
}
