package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\b\u001a\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"", "", "c", "(C)Z", "Ljava/util/Locale;", CommonUrlParts.LOCALE, "", "f", "(CLjava/util/Locale;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "char", "", "radix", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(CI)I", "a", "(I)I", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/text/CharsKt")
public class CharsKt__CharJVMKt {
    /* JADX INFO: renamed from: a */
    public static int m157860a(int i3) {
        if (2 <= i3 && i3 < 37) {
            return i3;
        }
        throw new IllegalArgumentException("radix " + i3 + " was not in valid range " + new IntRange(2, 36));
    }

    /* JADX INFO: renamed from: b */
    public static final int m157861b(char c3, int i3) {
        return Character.digit((int) c3, i3);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m157862c(char c3) {
        return Character.isWhitespace(c3) || Character.isSpaceChar(c3);
    }

    /* JADX INFO: renamed from: d */
    public static String m157863d(char c3, Locale locale) {
        Intrinsics.m151744j(locale, "locale");
        String strValueOf = String.valueOf(c3);
        Intrinsics.m151742h(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: e */
    public static String m157864e(char c3, Locale locale) {
        Intrinsics.m151744j(locale, "locale");
        String strM157865f = m157865f(c3, locale);
        if (strM157865f.length() <= 1) {
            String strValueOf = String.valueOf(c3);
            Intrinsics.m151742h(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return !Intrinsics.m151739e(strM157865f, upperCase) ? strM157865f : String.valueOf(Character.toTitleCase(c3));
        }
        if (c3 == 329) {
            return strM157865f;
        }
        char cCharAt = strM157865f.charAt(0);
        Intrinsics.m151742h(strM157865f, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = strM157865f.substring(1);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        Intrinsics.m151742h(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }

    /* JADX INFO: renamed from: f */
    public static final String m157865f(char c3, Locale locale) {
        Intrinsics.m151744j(locale, "locale");
        String strValueOf = String.valueOf(c3);
        Intrinsics.m151742h(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
