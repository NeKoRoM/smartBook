package com.applovin.impl;

import android.text.TextUtils;
import com.json.C14170v8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.ra */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC4906ra {

    /* JADX INFO: renamed from: a */
    private static final Pattern f57778a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b */
    private static final Pattern f57779b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* JADX INFO: renamed from: a */
    public static long m51209a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f57779b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(1)));
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public static long m51210a(String str, String str2) {
        long j3;
        if (TextUtils.isEmpty(str)) {
            j3 = -1;
        } else {
            try {
                j3 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                AbstractC4791oc.m50447b("HttpUtil", "Unexpected Content-Length [" + str + C14170v8.i.f104248e);
                j3 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j3;
        }
        Matcher matcher = f57778a.matcher(str2);
        if (!matcher.matches()) {
            return j3;
        }
        try {
            long j4 = (Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(2))) - Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(1)))) + 1;
            if (j3 < 0) {
                return j4;
            }
            if (j3 == j4) {
                return j3;
            }
            AbstractC4791oc.m50452d("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + C14170v8.i.f104248e);
            return Math.max(j3, j4);
        } catch (NumberFormatException unused2) {
            AbstractC4791oc.m50447b("HttpUtil", "Unexpected Content-Range [" + str2 + C14170v8.i.f104248e);
            return j3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m51211a(long j3, long j4) {
        if (j3 == 0 && j4 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j3);
        sb.append("-");
        if (j4 != -1) {
            sb.append((j3 + j4) - 1);
        }
        return sb.toString();
    }
}
