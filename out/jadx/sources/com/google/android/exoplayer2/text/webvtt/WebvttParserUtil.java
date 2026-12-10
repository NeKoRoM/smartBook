package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class WebvttParserUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f79203a = Pattern.compile("^NOTE([ \t].*)?$");

    /* JADX INFO: renamed from: a */
    public static Matcher m72586a(ParsableByteArray parsableByteArray) {
        String strM73870s;
        while (true) {
            String strM73870s2 = parsableByteArray.m73870s();
            if (strM73870s2 == null) {
                return null;
            }
            if (f79203a.matcher(strM73870s2).matches()) {
                do {
                    strM73870s = parsableByteArray.m73870s();
                    if (strM73870s == null) {
                        break;
                    }
                } while (!strM73870s.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.f79177a.matcher(strM73870s2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m72587b(ParsableByteArray parsableByteArray) {
        String strM73870s = parsableByteArray.m73870s();
        return strM73870s != null && strM73870s.startsWith("WEBVTT");
    }

    /* JADX INFO: renamed from: c */
    public static float m72588c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: d */
    public static long m72589d(String str) {
        String[] strArrM74000V0 = Util.m74000V0(str, "\\.");
        long j3 = 0;
        for (String str2 : Util.m73998U0(strArrM74000V0[0], StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            j3 = (j3 * 60) + Long.parseLong(str2);
        }
        long j4 = j3 * 1000;
        if (strArrM74000V0.length == 2) {
            j4 += Long.parseLong(strArrM74000V0[1]);
        }
        return j4 * 1000;
    }

    /* JADX INFO: renamed from: e */
    public static void m72590e(ParsableByteArray parsableByteArray) throws ParserException {
        int iM73859f = parsableByteArray.m73859f();
        if (m72587b(parsableByteArray)) {
            return;
        }
        parsableByteArray.m73853U(iM73859f);
        throw ParserException.m67974a("Expected WEBVTT. Got " + parsableByteArray.m73870s(), null);
    }
}
