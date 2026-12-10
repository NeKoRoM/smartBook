package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes11.dex */
final class zzakx {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    private zzakx(int i3, int i4, int i5, int i6, int i7) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = i5;
        this.zzd = i6;
        this.zze = i7;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    @Nullable
    public static zzakx zza(String str) {
        byte b3;
        zzdb.zzd(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i3 >= length) {
                if (i4 == -1 || i5 == -1 || i7 == -1) {
                    return null;
                }
                return new zzakx(i4, i5, i6, i7, length);
            }
            switch (zzfwa.zza(strArrSplit[i3].trim())) {
                case "end":
                    b3 = 1;
                    break;
                case "text":
                    b3 = 3;
                    break;
                case "start":
                    b3 = 0;
                    break;
                case "style":
                    b3 = 2;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                i4 = i3;
            } else if (b3 == 1) {
                i5 = i3;
            } else if (b3 == 2) {
                i6 = i3;
            } else if (b3 == 3) {
                i7 = i3;
            }
            i3++;
        }
    }
}
