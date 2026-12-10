package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
final class zzalb {
    public final String zza;
    public final int zzb;

    @Nullable
    @ColorInt
    public final Integer zzc;

    @Nullable
    @ColorInt
    public final Integer zzd;
    public final float zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final int zzj;

    private zzalb(String str, int i3, @Nullable @ColorInt Integer num, @Nullable @ColorInt Integer num2, float f3, boolean z2, boolean z3, boolean z4, boolean z5, int i4) {
        this.zza = str;
        this.zzb = i3;
        this.zzc = num;
        this.zzd = num2;
        this.zze = f3;
        this.zzf = z2;
        this.zzg = z3;
        this.zzh = z4;
        this.zzi = z5;
        this.zzj = i4;
    }

    @Nullable
    public static zzalb zzb(String str, zzakz zzakzVar) {
        int i3;
        zzdb.zzd(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), StringUtils.COMMA);
        int length = strArrSplit.length;
        int i4 = zzakzVar.zzk;
        if (length != i4) {
            zzdt.zzf("SsaStyle", String.format(Locale.US, "Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i4), Integer.valueOf(length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[zzakzVar.zza].trim();
            int i5 = zzakzVar.zzb;
            int iZzd = i5 != -1 ? zzd(strArrSplit[i5].trim()) : -1;
            int i6 = zzakzVar.zzc;
            Integer numZzc = i6 != -1 ? zzc(strArrSplit[i6].trim()) : null;
            int i7 = zzakzVar.zzd;
            Integer numZzc2 = i7 != -1 ? zzc(strArrSplit[i7].trim()) : null;
            int i8 = zzakzVar.zze;
            float f3 = -3.4028235E38f;
            if (i8 != -1) {
                String strTrim2 = strArrSplit[i8].trim();
                try {
                    f3 = Float.parseFloat(strTrim2);
                } catch (NumberFormatException e3) {
                    zzdt.zzg("SsaStyle", "Failed to parse font size: '" + strTrim2 + "'", e3);
                }
            }
            int i9 = zzakzVar.zzf;
            boolean z2 = i9 != -1 && zze(strArrSplit[i9].trim());
            int i10 = zzakzVar.zzg;
            boolean z3 = i10 != -1 && zze(strArrSplit[i10].trim());
            int i11 = zzakzVar.zzh;
            boolean z4 = i11 != -1 && zze(strArrSplit[i11].trim());
            int i12 = zzakzVar.zzi;
            boolean z5 = i12 != -1 && zze(strArrSplit[i12].trim());
            int i13 = zzakzVar.zzj;
            if (i13 != -1) {
                String strTrim3 = strArrSplit[i13].trim();
                try {
                    int i14 = Integer.parseInt(strTrim3.trim());
                    if (i14 == 1 || i14 == 3) {
                        i3 = i14;
                    } else {
                        zzdt.zzf("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(strTrim3)));
                        i3 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
            } else {
                i3 = -1;
            }
            return new zzalb(strTrim, iZzd, numZzc, numZzc2, f3, z2, z3, z4, z5, i3);
        } catch (RuntimeException e4) {
            zzdt.zzg("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e4);
            return null;
        }
    }

    @Nullable
    @ColorInt
    public static Integer zzc(String str) {
        try {
            long j3 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            zzdb.zzd(j3 <= 4294967295L);
            return Integer.valueOf(Color.argb(zzgcr.zzb(((j3 >> 24) & 255) ^ 255), zzgcr.zzb(j3 & 255), zzgcr.zzb((j3 >> 8) & 255), zzgcr.zzb((j3 >> 16) & 255)));
        } catch (IllegalArgumentException e3) {
            zzdt.zzg("SsaStyle", "Failed to parse color expression: '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzd(String str) {
        try {
            int i3 = Integer.parseInt(str.trim());
            switch (i3) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return i3;
                default:
                    zzdt.zzf("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(str)));
                    return -1;
            }
        } catch (NumberFormatException unused) {
        }
    }

    private static boolean zze(String str) {
        try {
            int i3 = Integer.parseInt(str);
            return i3 == 1 || i3 == -1;
        } catch (NumberFormatException e3) {
            zzdt.zzg("SsaStyle", "Failed to parse boolean value: '" + str + "'", e3);
            return false;
        }
    }
}
