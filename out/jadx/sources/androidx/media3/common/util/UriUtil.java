package androidx.media3.common.util;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class UriUtil {
    /* JADX INFO: renamed from: a */
    public static String m32918a(Uri uri, Uri uri2) {
        if (uri.isOpaque() || uri2.isOpaque()) {
            return uri2.toString();
        }
        String scheme = uri.getScheme();
        String scheme2 = uri2.getScheme();
        if (scheme != null ? !(scheme2 == null || !Ascii.m79165a(scheme, scheme2)) : scheme2 == null) {
            if (Util.m32981c(uri.getAuthority(), uri2.getAuthority())) {
                List<String> pathSegments = uri.getPathSegments();
                List<String> pathSegments2 = uri2.getPathSegments();
                int iMin = Math.min(pathSegments.size(), pathSegments2.size());
                int i3 = 0;
                for (int i4 = 0; i4 < iMin && pathSegments.get(i4).equals(pathSegments2.get(i4)); i4++) {
                    i3++;
                }
                StringBuilder sb = new StringBuilder();
                for (int i5 = i3; i5 < pathSegments.size(); i5++) {
                    sb.append("../");
                }
                while (i3 < pathSegments2.size()) {
                    sb.append(pathSegments2.get(i3));
                    if (i3 < pathSegments2.size() - 1) {
                        sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    }
                    i3++;
                }
                return sb.toString();
            }
        }
        return uri2.toString();
    }

    /* JADX INFO: renamed from: b */
    private static int[] m32919b(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i3 = iIndexOf5 + 2;
        if (i3 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i3) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    private static String m32920c(StringBuilder sb, int i3, int i4) {
        int i5;
        int iLastIndexOf;
        if (i3 >= i4) {
            return sb.toString();
        }
        if (sb.charAt(i3) == '/') {
            i3++;
        }
        int i6 = i3;
        int i7 = i6;
        while (i6 <= i4) {
            if (i6 == i4) {
                i5 = i6;
            } else if (sb.charAt(i6) == '/') {
                i5 = i6 + 1;
            } else {
                i6++;
            }
            int i8 = i7 + 1;
            if (i6 == i8 && sb.charAt(i7) == '.') {
                sb.delete(i7, i5);
                i4 -= i5 - i7;
            } else {
                if (i6 == i7 + 2 && sb.charAt(i7) == '.' && sb.charAt(i8) == '.') {
                    iLastIndexOf = sb.lastIndexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, i7 - 2) + 1;
                    int i9 = iLastIndexOf > i3 ? iLastIndexOf : i3;
                    sb.delete(i9, i5);
                    i4 -= i5 - i9;
                } else {
                    iLastIndexOf = i6 + 1;
                }
                i7 = iLastIndexOf;
            }
            i6 = i7;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m32921d(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrM32919b = m32919b(str2);
        if (iArrM32919b[0] != -1) {
            sb.append(str2);
            m32920c(sb, iArrM32919b[1], iArrM32919b[2]);
            return sb.toString();
        }
        int[] iArrM32919b2 = m32919b(str);
        if (iArrM32919b[3] == 0) {
            sb.append((CharSequence) str, 0, iArrM32919b2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrM32919b[2] == 0) {
            sb.append((CharSequence) str, 0, iArrM32919b2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i3 = iArrM32919b[1];
        if (i3 != 0) {
            int i4 = iArrM32919b2[0] + 1;
            sb.append((CharSequence) str, 0, i4);
            sb.append(str2);
            return m32920c(sb, iArrM32919b[1] + i4, i4 + iArrM32919b[2]);
        }
        if (str2.charAt(i3) == '/') {
            sb.append((CharSequence) str, 0, iArrM32919b2[1]);
            sb.append(str2);
            int i5 = iArrM32919b2[1];
            return m32920c(sb, i5, iArrM32919b[2] + i5);
        }
        int i6 = iArrM32919b2[0] + 2;
        int i7 = iArrM32919b2[1];
        if (i6 >= i7 || i7 != iArrM32919b2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrM32919b2[2] - 1);
            int i8 = iLastIndexOf == -1 ? iArrM32919b2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i8);
            sb.append(str2);
            return m32920c(sb, iArrM32919b2[1], i8 + iArrM32919b[2]);
        }
        sb.append((CharSequence) str, 0, i7);
        sb.append('/');
        sb.append(str2);
        int i9 = iArrM32919b2[1];
        return m32920c(sb, i9, iArrM32919b[2] + i9 + 1);
    }

    /* JADX INFO: renamed from: e */
    public static Uri m32922e(String str, String str2) {
        return Uri.parse(m32921d(str, str2));
    }
}
