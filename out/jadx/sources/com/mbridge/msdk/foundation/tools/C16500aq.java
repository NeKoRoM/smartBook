package com.mbridge.msdk.foundation.tools;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URL;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.aq */
/* JADX INFO: loaded from: classes4.dex */
public final class C16500aq {
    /* JADX INFO: renamed from: a */
    public static String m113097a(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? "" : new URL(str).getHost();
        } catch (Exception e3) {
            C16489af.m112967b("UriUtil", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m113098a(String str, String str2) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : Uri.parse(str).getQueryParameter(str2);
        } catch (Exception e3) {
            C16489af.m112967b("UriUtil", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m113099b(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : new URL(str).getPath();
        } catch (Exception e3) {
            C16489af.m112967b("UriUtil", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m113100c(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (!URLUtil.isValidUrl(str)) {
                    if (str != null && str.length() > 5 && str.substring(0, 6).equalsIgnoreCase("tcp://")) {
                    }
                }
                return Uri.parse(str).getQueryParameterNames().size();
            }
        } catch (Exception e3) {
            C16489af.m112967b("UriUtil", e3.getMessage());
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static String m113101d(String str) {
        try {
            Uri uri = Uri.parse(str);
            return uri.getScheme() + "://" + uri.getHost() + uri.getPath();
        } catch (Exception e3) {
            C16489af.m112967b("UriUtil", e3.getMessage());
            return "";
        }
    }
}
