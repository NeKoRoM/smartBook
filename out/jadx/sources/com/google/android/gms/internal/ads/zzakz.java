package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes9.dex */
final class zzakz {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;

    private zzakz(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = i5;
        this.zzd = i6;
        this.zze = i7;
        this.zzf = i8;
        this.zzg = i9;
        this.zzh = i10;
        this.zzi = i11;
        this.zzj = i12;
        this.zzk = i13;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    @Nullable
    public static zzakz zza(String str) {
        String[] strArrSplit = TextUtils.split(str.substring(7), StringUtils.COMMA);
        int i3 = 0;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i3 >= length) {
                if (i4 != -1) {
                    return new zzakz(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, length);
                }
                return null;
            }
            switch (zzfwa.zza(strArrSplit[i3].trim())) {
                case "name":
                    i4 = i3;
                    break;
                case "alignment":
                    i5 = i3;
                    break;
                case "primarycolour":
                    i6 = i3;
                    break;
                case "outlinecolour":
                    i7 = i3;
                    break;
                case "fontsize":
                    i8 = i3;
                    break;
                case "bold":
                    i9 = i3;
                    break;
                case "italic":
                    i10 = i3;
                    break;
                case "underline":
                    i11 = i3;
                    break;
                case "strikeout":
                    i12 = i3;
                    break;
                case "borderstyle":
                    i13 = i3;
                    break;
            }
            i3++;
        }
    }
}
