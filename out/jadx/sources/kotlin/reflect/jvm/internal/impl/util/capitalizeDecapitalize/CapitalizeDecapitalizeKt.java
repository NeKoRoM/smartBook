package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class CapitalizeDecapitalizeKt {
    /* JADX INFO: renamed from: a */
    public static final String m157687a(String str) {
        char cCharAt;
        Intrinsics.m151744j(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        String strSubstring = str.substring(1);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
        return upperCase + strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public static final String m157688b(String str) {
        char cCharAt;
        Intrinsics.m151744j(str, "<this>");
        if (str.length() == 0 || 'A' > (cCharAt = str.charAt(0)) || cCharAt >= '[') {
            return str;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        String strSubstring = str.substring(1);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
        return lowerCase + strSubstring;
    }

    /* JADX INFO: renamed from: c */
    public static final String m157689c(String str, boolean z2) {
        Integer next;
        Intrinsics.m151744j(str, "<this>");
        if (str.length() == 0 || !m157690d(str, 0, z2)) {
            return str;
        }
        if (str.length() == 1 || !m157690d(str, 1, z2)) {
            if (z2) {
                return m157688b(str);
            }
            if (str.length() <= 0) {
                return str;
            }
            char lowerCase = Character.toLowerCase(str.charAt(0));
            String strSubstring = str.substring(1);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
            return lowerCase + strSubstring;
        }
        Iterator<Integer> it = StringsKt.m158021d0(str).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (m157690d(str, next.intValue(), z2));
        Integer num = next;
        if (num == null) {
            return m157691e(str, z2);
        }
        int iIntValue = num.intValue() - 1;
        StringBuilder sb = new StringBuilder();
        String strSubstring2 = str.substring(0, iIntValue);
        Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(m157691e(strSubstring2, z2));
        String strSubstring3 = str.substring(iIntValue);
        Intrinsics.m151743i(strSubstring3, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m157690d(String str, int i3, boolean z2) {
        char cCharAt = str.charAt(i3);
        if (z2) {
            return 'A' <= cCharAt && cCharAt < '[';
        }
        return Character.isUpperCase(cCharAt);
    }

    /* JADX INFO: renamed from: e */
    private static final String m157691e(String str, boolean z2) {
        if (z2) {
            return m157692f(str);
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: f */
    public static final String m157692f(String str) {
        Intrinsics.m151744j(str, "<this>");
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "builder.toString()");
        return string;
    }
}
