package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class zzadf {
    private static final Pattern zzc = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int zza = -1;
    public int zzb = -1;

    private final boolean zzc(String str) {
        Matcher matcher = zzc.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i3 = zzen.zza;
            int i4 = Integer.parseInt(strGroup, 16);
            int i5 = Integer.parseInt(matcher.group(2), 16);
            if (i4 <= 0 && i5 <= 0) {
                return false;
            }
            this.zza = i4;
            this.zzb = i5;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean zza() {
        return (this.zza == -1 || this.zzb == -1) ? false : true;
    }

    public final boolean zzb(zzbd zzbdVar) {
        for (int i3 = 0; i3 < zzbdVar.zza(); i3++) {
            zzbc zzbcVarZzb = zzbdVar.zzb(i3);
            if (zzbcVarZzb instanceof zzagf) {
                zzagf zzagfVar = (zzagf) zzbcVarZzb;
                if ("iTunSMPB".equals(zzagfVar.zzb) && zzc(zzagfVar.zzc)) {
                    return true;
                }
            } else if (zzbcVarZzb instanceof zzago) {
                zzago zzagoVar = (zzago) zzbcVarZzb;
                if ("com.apple.iTunes".equals(zzagoVar.zza) && "iTunSMPB".equals(zzagoVar.zzb) && zzc(zzagoVar.zzc)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
