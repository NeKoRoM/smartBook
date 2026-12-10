package com.yandex.div.internal.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"", "", "a", "(Ljava/lang/Number;)Ljava/lang/Boolean;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "utils_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ConvertUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final Boolean m123529a(Number number) {
        Intrinsics.m151744j(number, "<this>");
        int iIntValue = number.intValue();
        if (iIntValue == 0) {
            return Boolean.FALSE;
        }
        if (iIntValue != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m123530b(int i3) {
        if (i3 == 0) {
            return false;
        }
        if (i3 == 1) {
            return true;
        }
        throw new IllegalArgumentException("Unable to convert " + i3 + " to boolean");
    }
}
