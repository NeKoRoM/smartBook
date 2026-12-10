package com.applovin.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.zr */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC5364zr {

    /* JADX INFO: renamed from: a */
    private static final Pattern f60955a = Pattern.compile("^NOTE([ \t].*)?$");

    /* JADX INFO: renamed from: a */
    public static float m54546a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54547a(C4177ah c4177ah) {
        String strM46100l = c4177ah.m46100l();
        return strM46100l != null && strM46100l.startsWith("WEBVTT");
    }

    /* JADX INFO: renamed from: b */
    public static long m54548b(String str) {
        String[] strArrM53974b = AbstractC5288xp.m53974b(str, "\\.");
        long j3 = 0;
        for (String str2 : AbstractC5288xp.m53956a(strArrM53974b[0], StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            j3 = (j3 * 60) + Long.parseLong(str2);
        }
        long j4 = j3 * 1000;
        if (strArrM53974b.length == 2) {
            j4 += Long.parseLong(strArrM53974b[1]);
        }
        return j4 * 1000;
    }

    /* JADX INFO: renamed from: b */
    public static void m54549b(C4177ah c4177ah) throws C4250ch {
        int iM46088d = c4177ah.m46088d();
        if (m54547a(c4177ah)) {
            return;
        }
        c4177ah.m46093f(iM46088d);
        throw C4250ch.m46849a("Expected WEBVTT. Got " + c4177ah.m46100l(), null);
    }
}
