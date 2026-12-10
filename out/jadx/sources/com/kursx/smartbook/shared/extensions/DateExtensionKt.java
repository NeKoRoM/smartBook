package com.kursx.smartbook.shared.extensions;

import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a%\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"", "Ljava/util/Date;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/util/Date;", "date", "a", "", "year", "month", "day", "c", "(III)Ljava/lang/String;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DateExtensionKt {
    /* JADX INFO: renamed from: a */
    public static final Date m108723a(String date) throws ParseException {
        String str;
        Intrinsics.m151744j(date, "date");
        if (date.length() == 25) {
            str = "yyyy-MM-dd HH:mm:ss Z";
        } else if ((date.length() == 19 && StringsKt.m158035k0(date, "-", 0, false, 6, null) == 4) || (date.length() == 19 && StringsKt.m158035k0(date, StringUtils.PROCESS_POSTFIX_DELIMITER, 0, false, 6, null) == 2)) {
            str = Word.DATE_YYYY_MM_DD_HH_MM_SS;
        } else {
            if (date.length() != 10) {
                throw new IllegalArgumentException(date);
            }
            str = "yyyy-MM-dd";
        }
        Date date2 = new SimpleDateFormat(str, Locale.US).parse(date);
        if (date2 != null) {
            return date2;
        }
        throw new IllegalArgumentException(date);
    }

    /* JADX INFO: renamed from: b */
    public static final Date m108724b(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m108723a(str);
    }

    /* JADX INFO: renamed from: c */
    public static final String m108725c(int i3, int i4, int i5) {
        return i3 + "-" + ((i4 > 9 ? "" : "0") + i4) + "-" + ((i5 > 9 ? "" : "0") + i5);
    }
}
