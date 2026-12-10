package com.google.firebase.storage.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes4.dex */
public class Slashes {
    /* JADX INFO: renamed from: a */
    public static String m87007a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) && !str.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) && !str.contains("//")) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1)) {
            if (!TextUtils.isEmpty(str2)) {
                if (sb.length() > 0) {
                    sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    sb.append(str2);
                } else {
                    sb.append(str2);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m87008b(String str) {
        return TextUtils.isEmpty(str) ? "" : m87009c(Uri.encode(str));
    }

    /* JADX INFO: renamed from: c */
    public static String m87009c(String str) {
        Preconditions.checkNotNull(str);
        return str.replace("%2F", UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
    }
}
