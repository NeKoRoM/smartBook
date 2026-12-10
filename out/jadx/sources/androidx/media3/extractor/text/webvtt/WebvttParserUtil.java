package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class WebvttParserUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f45211a = Pattern.compile("^NOTE([ \t].*)?$");

    /* JADX INFO: renamed from: a */
    public static Matcher m38251a(ParsableByteArray parsableByteArray) {
        String strM32869s;
        while (true) {
            String strM32869s2 = parsableByteArray.m32869s();
            if (strM32869s2 == null) {
                return null;
            }
            if (f45211a.matcher(strM32869s2).matches()) {
                do {
                    strM32869s = parsableByteArray.m32869s();
                    if (strM32869s == null) {
                        break;
                    }
                } while (!strM32869s.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.f45185a.matcher(strM32869s2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38252b(ParsableByteArray parsableByteArray) {
        String strM32869s = parsableByteArray.m32869s();
        return strM32869s != null && strM32869s.startsWith("WEBVTT");
    }

    /* JADX INFO: renamed from: c */
    public static float m38253c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: d */
    public static long m38254d(String str) {
        String[] strArrM32980b1 = Util.m32980b1(str, "\\.");
        long j3 = 0;
        for (String str2 : Util.m32977a1(strArrM32980b1[0], StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            j3 = (j3 * 60) + Long.parseLong(str2);
        }
        long j4 = j3 * 1000;
        if (strArrM32980b1.length == 2) {
            j4 += Long.parseLong(strArrM32980b1[1]);
        }
        return j4 * 1000;
    }

    /* JADX INFO: renamed from: e */
    public static void m38255e(ParsableByteArray parsableByteArray) {
        int iM32858f = parsableByteArray.m32858f();
        if (m38252b(parsableByteArray)) {
            return;
        }
        parsableByteArray.m32852U(iM32858f);
        throw ParserException.m32133a("Expected WEBVTT. Got " + parsableByteArray.m32869s(), null);
    }
}
