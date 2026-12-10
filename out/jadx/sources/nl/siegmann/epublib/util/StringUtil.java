package nl.siegmann.epublib.util;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class StringUtil {
    /* JADX INFO: renamed from: a */
    public static String m161896a(String str) {
        ArrayList arrayList = new ArrayList(Arrays.asList(str.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)));
        int i3 = 0;
        while (i3 < arrayList.size() - 1) {
            String str2 = (String) arrayList.get(i3);
            if (str2.length() == 0 || str2.equals(".")) {
                arrayList.remove(i3);
                i3--;
            } else if (str2.equals("..")) {
                int i4 = i3 - 1;
                arrayList.remove(i4);
                arrayList.remove(i4);
                i3 -= 2;
            }
            i3++;
        }
        StringBuilder sb = new StringBuilder();
        if (str.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
            sb.append('/');
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            sb.append((String) arrayList.get(i5));
            if (i5 < arrayList.size() - 1) {
                sb.append('/');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m161897b(String str) {
        return m161898c(str, "");
    }

    /* JADX INFO: renamed from: c */
    public static String m161898c(String str, String str2) {
        return str == null ? str2 : str;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m161899d(String str, String str2) {
        if (m161903h(str2)) {
            return true;
        }
        if (!m161903h(str) && str2.length() <= str.length()) {
            return str.substring(str.length() - str2.length()).toLowerCase().endsWith(str2.toLowerCase());
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m161900e(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* JADX INFO: renamed from: f */
    public static int m161901f(String... strArr) {
        int iHashCode = 31;
        for (String str : strArr) {
            iHashCode ^= String.valueOf(str).hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m161902g(String str) {
        if (m161903h(str)) {
            return true;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (!Character.isWhitespace(str.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m161903h(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m161904i(String str) {
        return !m161902g(str);
    }

    /* JADX INFO: renamed from: j */
    public static String m161905j(String str, char c3) {
        if (m161903h(str)) {
            return str;
        }
        int iIndexOf = str.indexOf(c3);
        return iIndexOf < 0 ? "" : str.substring(iIndexOf + 1);
    }

    /* JADX INFO: renamed from: k */
    public static String m161906k(String str, char c3) {
        if (m161903h(str)) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(c3);
        return iLastIndexOf < 0 ? "" : str.substring(iLastIndexOf + 1);
    }

    /* JADX INFO: renamed from: l */
    public static String m161907l(String str, char c3) {
        int iIndexOf;
        return (!m161903h(str) && (iIndexOf = str.indexOf(c3)) >= 0) ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: renamed from: m */
    public static String m161908m(String str, char c3) {
        int iLastIndexOf;
        return (!m161903h(str) && (iLastIndexOf = str.lastIndexOf(c3)) >= 0) ? str.substring(0, iLastIndexOf) : str;
    }

    /* JADX INFO: renamed from: n */
    public static String m161909n(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i3 = 0; i3 < objArr.length; i3 += 2) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(objArr[i3]);
            sb.append(": ");
            int i4 = i3 + 1;
            Object obj = i4 < objArr.length ? objArr[i4] : null;
            if (obj == null) {
                sb.append("<null>");
            } else {
                sb.append('\'');
                sb.append(obj);
                sb.append('\'');
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
