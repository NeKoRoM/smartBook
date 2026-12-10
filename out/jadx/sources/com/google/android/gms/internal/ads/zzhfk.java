package com.google.android.gms.internal.ads;

import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhfk extends zzhfp {
    final String zza;

    public zzhfk(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzhfp
    public final void zza(String str) {
        String str2 = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
        sb.append(str2);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(str);
        Log.d("isoparser", sb.toString());
    }
}
