package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class zzgz {
    private static final Pattern zza = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
    private static final Pattern zzb = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    public static long zza(@Nullable String str, @Nullable String str2) {
        long j3 = -1;
        if (!TextUtils.isEmpty(str)) {
            try {
                j3 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                zzdt.zzc("HttpUtil", "Unexpected Content-Length [" + str + C14170v8.i.f104248e);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j3;
        }
        Matcher matcher = zza.matcher(str2);
        if (!matcher.matches()) {
            return j3;
        }
        try {
            String strGroup = matcher.group(2);
            if (strGroup == null) {
                throw null;
            }
            long j4 = Long.parseLong(strGroup);
            String strGroup2 = matcher.group(1);
            if (strGroup2 == null) {
                throw null;
            }
            long j5 = (j4 - Long.parseLong(strGroup2)) + 1;
            if (j3 < 0) {
                return j5;
            }
            if (j3 == j5) {
                return j3;
            }
            zzdt.zzf("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + C14170v8.i.f104248e);
            return Math.max(j3, j5);
        } catch (NumberFormatException unused2) {
            zzdt.zzc("HttpUtil", "Unexpected Content-Range [" + str2 + C14170v8.i.f104248e);
            return j3;
        }
    }

    public static long zzb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = zzb.matcher(str);
        if (!matcher.matches()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }
}
