package kotlin.text;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u0000*\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0000*\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0018*\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000!*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u0013¢\u0006\u0004\b\"\u0010#\u001a#\u0010%\u001a\u00020\u0002*\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\u0005\u001a+\u0010&\u001a\u00020\u0002*\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'\u001a#\u0010)\u001a\u00020\u0002*\u00020\u00002\u0006\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b)\u0010\u0005\u001a \u0010*\u001a\u00020\u0002*\u0004\u0018\u00010\u001d2\b\u0010\u0001\u001a\u0004\u0018\u00010\u001dH\u0087\u0004¢\u0006\u0004\b*\u0010+\u001a;\u0010/\u001a\u00020\u0002*\u00020\u00002\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b/\u00100\u001a\u0013\u00101\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b1\u00102\u001a\u001b\u00105\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b5\u00106\u001a\u0019\u00108\u001a\u00020\u0000*\u00020\u001d2\u0006\u00107\u001a\u00020\u0013¢\u0006\u0004\b8\u00109\"%\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u00000;j\b\u0012\u0004\u0012\u00020\u0000`<*\u00020:8F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, m150671d2 = {"", "other", "", "ignoreCase", "A", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "", "oldChar", "newChar", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", "H", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "K", "", "t", "([C)Ljava/lang/String;", "", "startIndex", "endIndex", "u", "([CII)Ljava/lang/String;", "", "w", "([B)Ljava/lang/String;", "x", "(Ljava/lang/String;)[B", "", "Ljava/util/regex/Pattern;", "regex", "limit", "", "M", "(Ljava/lang/CharSequence;Ljava/util/regex/Pattern;I)Ljava/util/List;", "prefix", "P", "O", "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "y", "v", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", "thisOffset", "otherOffset", "length", "D", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "r", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Locale;", CommonUrlParts.LOCALE, "s", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", C13832nb.f102296q, "F", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "Lkotlin/String$Companion;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "C", "(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/util/Comparator;", "CASE_INSENSITIVE_ORDER", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/text/StringsKt")
@SourceDebugExtension
public class StringsKt__StringsJVMKt extends StringsKt__StringNumberConversionsKt {
    /* JADX INFO: renamed from: A */
    public static boolean m157954A(String str, String str2, boolean z2) {
        if (str == null) {
            return str2 == null;
        }
        return !z2 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ boolean m157955B(String str, String str2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return StringsKt.m157954A(str, str2, z2);
    }

    /* JADX INFO: renamed from: C */
    public static Comparator m157956C(StringCompanionObject stringCompanionObject) {
        Intrinsics.m151744j(stringCompanionObject, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.m151743i(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m157957D(String str, int i3, String other, int i4, int i5, boolean z2) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(other, "other");
        return !z2 ? str.regionMatches(i3, other, i4, i5) : str.regionMatches(z2, i3, other, i4, i5);
    }

    /* JADX INFO: renamed from: F */
    public static String m157959F(CharSequence charSequence, int i3) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i3 + '.').toString());
        }
        if (i3 == 0) {
            return "";
        }
        int i4 = 1;
        if (i3 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                cArr[i5] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i3);
        if (1 <= i3) {
            while (true) {
                sb.append(charSequence);
                if (i4 == i3) {
                    break;
                }
                i4++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151741g(string);
        return string;
    }

    /* JADX INFO: renamed from: G */
    public static final String m157960G(String str, char c3, char c4, boolean z2) {
        Intrinsics.m151744j(str, "<this>");
        if (!z2) {
            String strReplace = str.replace(c3, c4);
            Intrinsics.m151743i(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (CharsKt__CharKt.m157867h(cCharAt, c3, z2)) {
                cCharAt = c4;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: H */
    public static String m157961H(String str, String oldValue, String newValue, boolean z2) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(oldValue, "oldValue");
        Intrinsics.m151744j(newValue, "newValue");
        int i3 = 0;
        int iG0 = StringsKt.m158027g0(str, oldValue, 0, z2);
        if (iG0 < 0) {
            return str;
        }
        int length = oldValue.length();
        int iD = RangesKt.m151903d(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i3, iG0);
            sb.append(newValue);
            i3 = iG0 + length;
            if (iG0 >= str.length()) {
                break;
            }
            iG0 = StringsKt.m158027g0(str, oldValue, iG0 + iD, z2);
        } while (iG0 > 0);
        sb.append((CharSequence) str, i3, str.length());
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ String m157962I(String str, char c3, char c4, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return m157960G(str, c3, c4, z2);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ String m157963J(String str, String str2, String str3, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return StringsKt.m157961H(str, str2, str3, z2);
    }

    /* JADX INFO: renamed from: K */
    public static final String m157964K(String str, String oldValue, String newValue, boolean z2) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(oldValue, "oldValue");
        Intrinsics.m151744j(newValue, "newValue");
        int iK0 = StringsKt.m158035k0(str, oldValue, 0, z2, 2, null);
        return iK0 < 0 ? str : StringsKt.m157989I0(str, iK0, oldValue.length() + iK0, newValue).toString();
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ String m157965L(String str, String str2, String str3, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return m157964K(str, str2, str3, z2);
    }

    /* JADX INFO: renamed from: M */
    public static final List m157966M(CharSequence charSequence, Pattern regex, int i3) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(regex, "regex");
        StringsKt__StringsKt.m157990J0(i3);
        if (i3 == 0) {
            i3 = -1;
        }
        String[] strArrSplit = regex.split(charSequence, i3);
        Intrinsics.m151743i(strArrSplit, "split(...)");
        return ArraysKt.m150870g(strArrSplit);
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ List m157967N(CharSequence charSequence, Pattern pattern, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return m157966M(charSequence, pattern, i3);
    }

    /* JADX INFO: renamed from: O */
    public static boolean m157968O(String str, String prefix, int i3, boolean z2) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(prefix, "prefix");
        return !z2 ? str.startsWith(prefix, i3) : StringsKt.m157957D(str, i3, prefix, 0, prefix.length(), z2);
    }

    /* JADX INFO: renamed from: P */
    public static boolean m157969P(String str, String prefix, boolean z2) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(prefix, "prefix");
        return !z2 ? str.startsWith(prefix) : StringsKt.m157957D(str, 0, prefix, 0, prefix.length(), z2);
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ boolean m157970Q(String str, String str2, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        return StringsKt.m157968O(str, str2, i3, z2);
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ boolean m157971R(String str, String str2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return StringsKt.m157969P(str, str2, z2);
    }

    /* JADX INFO: renamed from: r */
    public static String m157972r(String str) {
        Intrinsics.m151744j(str, "<this>");
        Locale locale = Locale.getDefault();
        Intrinsics.m151743i(locale, "getDefault(...)");
        return m157973s(str, locale);
    }

    /* JADX INFO: renamed from: s */
    public static final String m157973s(String str, Locale locale) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(locale, "locale");
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            Intrinsics.m151742h(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strSubstring.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            sb.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        Intrinsics.m151743i(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: t */
    public static String m157974t(char[] cArr) {
        Intrinsics.m151744j(cArr, "<this>");
        return new String(cArr);
    }

    /* JADX INFO: renamed from: u */
    public static String m157975u(char[] cArr, int i3, int i4) {
        Intrinsics.m151744j(cArr, "<this>");
        AbstractList.INSTANCE.m150808a(i3, i4, cArr.length);
        return new String(cArr, i3, i4 - i3);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m157976v(CharSequence charSequence, CharSequence charSequence2) {
        return (!(charSequence instanceof String) || charSequence2 == null) ? StringsKt__StringsKt.m158009X(charSequence, charSequence2) : ((String) charSequence).contentEquals(charSequence2);
    }

    /* JADX INFO: renamed from: w */
    public static String m157977w(byte[] bArr) {
        Intrinsics.m151744j(bArr, "<this>");
        return new String(bArr, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: x */
    public static byte[] m157978x(String str) {
        Intrinsics.m151744j(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m157979y(String str, String suffix, boolean z2) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(suffix, "suffix");
        return !z2 ? str.endsWith(suffix) : StringsKt.m157957D(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ boolean m157980z(String str, String str2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return StringsKt.m157979y(str, str2, z2);
    }
}
