package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.Version;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class VersionUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f69976a = Pattern.compile("[-_./;:]");

    /* JADX INFO: renamed from: a */
    public static Version m62853a(String str, String str2, String str3) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.length() > 0) {
                String[] strArrSplit = f69976a.split(strTrim);
                return new Version(m62854b(strArrSplit[0]), strArrSplit.length > 1 ? m62854b(strArrSplit[1]) : 0, strArrSplit.length > 2 ? m62854b(strArrSplit[2]) : 0, strArrSplit.length > 3 ? strArrSplit[3] : null, str2, str3);
            }
        }
        return Version.m62098c();
    }

    /* JADX INFO: renamed from: b */
    protected static int m62854b(String str) {
        int length = str.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt > '9' || cCharAt < '0') {
                break;
            }
            i3 = (i3 * 10) + (cCharAt - '0');
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public static final void m62855c() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }
}
