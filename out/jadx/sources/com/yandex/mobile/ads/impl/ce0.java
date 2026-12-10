package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class ce0 {

    /* JADX INFO: renamed from: a */
    private static final Pattern f150943a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b */
    private static final Pattern f150944b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f150945c = 0;

    /* JADX INFO: renamed from: a */
    public static long m134880a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f150944b.matcher(str);
        if (!matcher.matches()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    /* JADX INFO: renamed from: a */
    public static long m134881a(@Nullable String str, @Nullable String str2) {
        long j3;
        if (TextUtils.isEmpty(str)) {
            j3 = -1;
        } else {
            try {
                j3 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                oo0.m139503b("HttpUtil", "Unexpected Content-Length [" + str + C14170v8.i.f104248e);
                j3 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j3;
        }
        Matcher matcher = f150943a.matcher(str2);
        if (!matcher.matches()) {
            return j3;
        }
        try {
            String strGroup = matcher.group(2);
            strGroup.getClass();
            long j4 = Long.parseLong(strGroup);
            String strGroup2 = matcher.group(1);
            strGroup2.getClass();
            long j5 = (j4 - Long.parseLong(strGroup2)) + 1;
            if (j3 < 0) {
                return j5;
            }
            if (j3 == j5) {
                return j3;
            }
            oo0.m139506d("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + C14170v8.i.f104248e);
            return Math.max(j3, j5);
        } catch (NumberFormatException unused2) {
            oo0.m139503b("HttpUtil", "Unexpected Content-Range [" + str2 + C14170v8.i.f104248e);
            return j3;
        }
    }
}
