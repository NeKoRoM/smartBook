package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class cc2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f150934a = 0;

    static {
        Pattern.compile("^NOTE([ \t].*)?$");
    }

    /* JADX INFO: renamed from: a */
    public static long m134872a(String str) throws NumberFormatException {
        int i3 = u12.f159069a;
        String[] strArrSplit = str.split("\\.", 2);
        long j3 = 0;
        for (String str2 : strArrSplit[0].split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1)) {
            j3 = (j3 * 60) + Long.parseLong(str2);
        }
        long j4 = j3 * 1000;
        if (strArrSplit.length == 2) {
            j4 += Long.parseLong(strArrSplit[1]);
        }
        return j4 * 1000;
    }
}
