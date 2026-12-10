package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class zzale {
    private static final Pattern zzd = Pattern.compile("\\s+");
    private static final zzfzt zze = zzfzt.zzp("auto", "none");
    private static final zzfzt zzf = zzfzt.zzq("dot", "sesame", "circle");
    private static final zzfzt zzg = zzfzt.zzp("filled", "open");
    private static final zzfzt zzh = zzfzt.zzq("after", "before", "outside");
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzale(int i3, int i4, int i5) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = i5;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    @Nullable
    public static zzale zza(@Nullable String str) {
        byte b3;
        int i3;
        if (str == null) {
            return null;
        }
        String strZza = zzfwa.zza(str.trim());
        if (strZza.isEmpty()) {
            return null;
        }
        zzfzt zzfztVarZzm = zzfzt.zzm(TextUtils.split(strZza, zzd));
        String str2 = (String) zzfzu.zza(zzgbq.zzb(zzh, zzfztVarZzm), "outside");
        int iHashCode = str2.hashCode();
        int i4 = -1;
        int i5 = 0;
        if (iHashCode != -1106037339) {
            if (iHashCode == 92734940 && str2.equals("after")) {
                b3 = 0;
            } else {
                b3 = -1;
            }
        } else if (str2.equals("outside")) {
            b3 = 1;
        } else {
            b3 = -1;
        }
        if (b3 != 0) {
            i3 = b3 != 1 ? 1 : -2;
        } else {
            i3 = 2;
        }
        zzgbo zzgboVarZzb = zzgbq.zzb(zze, zzfztVarZzm);
        if (zzgboVarZzb.isEmpty()) {
            zzgbo zzgboVarZzb2 = zzgbq.zzb(zzg, zzfztVarZzm);
            zzgbo zzgboVarZzb3 = zzgbq.zzb(zzf, zzfztVarZzm);
            if (!zzgboVarZzb2.isEmpty() || !zzgboVarZzb3.isEmpty()) {
                String str3 = (String) zzfzu.zza(zzgboVarZzb2, "filled");
                int i6 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                String str4 = (String) zzfzu.zza(zzgboVarZzb3, "circle");
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str4.equals("dot")) {
                        i4 = 0;
                    }
                } else if (str4.equals("sesame")) {
                    i4 = 1;
                }
                if (i4 == 0) {
                    i5 = i6;
                    i4 = 2;
                } else if (i4 != 1) {
                    i5 = i6;
                    i4 = 1;
                } else {
                    i4 = 3;
                    i5 = i6;
                }
            }
        } else {
            String str5 = (String) zzgboVarZzb.iterator().next();
            if (str5.hashCode() == 3387192 && str5.equals("none")) {
                i4 = 0;
            }
        }
        return new zzale(i4, i5, i3);
    }
}
