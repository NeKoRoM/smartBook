package com.dynatrace.android.agent.conf;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes11.dex */
public class BuilderUtil {
    /* JADX INFO: renamed from: a */
    static String m61085a(String str, boolean z2) {
        String strM61086b = m61086b(str);
        if (strM61086b == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("^(https?://)?([^\\s/$.?#](?::?[^\\s?]*\\@)?[^\\s/:?]*(?::[\\d]+)?)(?:/|$)([^\\s?]*)").matcher(strM61086b);
        matcher.find();
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        String strGroup2 = matcher.group(2);
        String strGroup3 = matcher.group(3);
        if (strGroup2 == null || strGroup2.isEmpty()) {
            return null;
        }
        if (z2 && (strGroup3 == null || strGroup3.isEmpty())) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (strGroup == null) {
            strGroup = "https://";
        }
        sb.append(strGroup);
        sb.append(strGroup2);
        if (strGroup3 != null && !strGroup3.isEmpty()) {
            sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            if (strGroup3.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                sb.append((CharSequence) strGroup3, 0, strGroup3.length() - 1);
            } else {
                sb.append(strGroup3);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    static String m61086b(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() > 0) {
            return strTrim;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    static String[] m61087c(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (str != null) {
                String strTrim = str.trim();
                if (strTrim.length() > 0) {
                    arrayList.add(strTrim);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        return null;
    }
}
