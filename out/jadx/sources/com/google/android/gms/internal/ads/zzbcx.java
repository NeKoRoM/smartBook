package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes12.dex */
final class zzbcx extends zzbcy {
    zzbcx() {
    }

    @Nullable
    private static final String zzb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i4 < str.length() && str.charAt(i4) == ',') {
            i4++;
        }
        while (length > 0) {
            int i5 = length - 1;
            if (str.charAt(i5) != ',') {
                break;
            }
            length = i5;
        }
        if (length < i4) {
            return null;
        }
        if (i4 != 0) {
            i3 = i4;
        } else if (length == str.length()) {
            return str;
        }
        return str.substring(i3, length);
    }

    @Override // com.google.android.gms.internal.ads.zzbcy
    public final String zza(@Nullable String str, String str2) {
        String strZzb = zzb(str);
        String strZzb2 = zzb(str2);
        if (TextUtils.isEmpty(strZzb)) {
            return strZzb2;
        }
        if (TextUtils.isEmpty(strZzb2)) {
            return strZzb;
        }
        return strZzb + StringUtils.COMMA + strZzb2;
    }
}
