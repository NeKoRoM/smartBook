package com.google.android.gms.internal.ads;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
final class zzxl extends zzxw implements Comparable {
    private final int zze;
    private final boolean zzf;

    @Nullable
    private final String zzg;
    private final zzxp zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;

    /* JADX WARN: Multi-variable type inference failed */
    public zzxl(int i3, zzbw zzbwVar, int i4, zzxp zzxpVar, int i5, boolean z2, zzfwr zzfwrVar, int i6) {
        int i7;
        int iZzc;
        int iZzc2;
        boolean z3;
        super(i3, zzbwVar, i4);
        this.zzh = zzxpVar;
        int i8 = 1;
        int i9 = true != zzxpVar.zzL ? 16 : 24;
        this.zzg = zzyb.zzh(this.zzd.zzd);
        this.zzi = zzlo.zza(i5, false);
        int i10 = 0;
        while (true) {
            i7 = Integer.MAX_VALUE;
            if (i10 >= zzxpVar.zzn.size()) {
                i10 = Integer.MAX_VALUE;
                iZzc = 0;
                break;
            } else {
                iZzc = zzyb.zzc(this.zzd, (String) zzxpVar.zzn.get(i10), false);
                if (iZzc > 0) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.zzk = i10;
        this.zzj = iZzc;
        this.zzl = zzyb.zzb(this.zzd.zzf, 0);
        zzad zzadVar = this.zzd;
        int i11 = zzadVar.zzf;
        this.zzm = i11 == 0 || (i11 & 1) != 0;
        this.zzp = 1 == (zzadVar.zze & 1);
        this.zzq = zzadVar.zzC;
        this.zzr = zzadVar.zzD;
        this.zzs = zzadVar.zzj;
        this.zzf = zzfwrVar.zza(zzadVar);
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] strArrSplit = zzen.zza >= 24 ? configuration.getLocales().toLanguageTags().split(StringUtils.COMMA, -1) : new String[]{configuration.locale.toLanguageTag()};
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            strArrSplit[i12] = zzen.zzE(strArrSplit[i12]);
        }
        int i13 = 0;
        while (true) {
            if (i13 >= strArrSplit.length) {
                i13 = Integer.MAX_VALUE;
                iZzc2 = 0;
                break;
            } else {
                iZzc2 = zzyb.zzc(this.zzd, strArrSplit[i13], false);
                if (iZzc2 > 0) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.zzn = i13;
        this.zzo = iZzc2;
        for (int i14 = 0; i14 < zzxpVar.zzr.size(); i14++) {
            String str = this.zzd.zzo;
            if (str != null && str.equals(zzxpVar.zzr.get(i14))) {
                i7 = i14;
                break;
            }
        }
        this.zzt = i7;
        this.zzu = (i5 & 384) == 128;
        this.zzv = (i5 & 64) == 64;
        zzxp zzxpVar2 = this.zzh;
        if (!zzlo.zza(i5, zzxpVar2.zzN) || (!(z3 = this.zzf) && !zzxpVar2.zzG)) {
            i8 = 0;
        } else if (zzlo.zza(i5, false) && z3 && this.zzd.zzj != -1 && ((zzxpVar2.zzP || !z2) && (i9 & i5) != 0)) {
            i8 = 2;
        }
        this.zze = i8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzxl zzxlVar) {
        zzgaz zzgazVarZza = (this.zzf && this.zzi) ? zzyb.zzc : zzyb.zzc.zza();
        zzfzd zzfzdVarZzc = zzfzd.zzj().zzd(this.zzi, zzxlVar.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzxlVar.zzk), zzgaz.zzc().zza()).zzb(this.zzj, zzxlVar.zzj).zzb(this.zzl, zzxlVar.zzl).zzd(this.zzp, zzxlVar.zzp).zzd(this.zzm, zzxlVar.zzm).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzxlVar.zzn), zzgaz.zzc().zza()).zzb(this.zzo, zzxlVar.zzo).zzd(this.zzf, zzxlVar.zzf).zzc(Integer.valueOf(this.zzt), Integer.valueOf(zzxlVar.zzt), zzgaz.zzc().zza());
        boolean z2 = this.zzh.zzy;
        zzfzd zzfzdVarZzc2 = zzfzdVarZzc.zzd(this.zzu, zzxlVar.zzu).zzd(this.zzv, zzxlVar.zzv).zzc(Integer.valueOf(this.zzq), Integer.valueOf(zzxlVar.zzq), zzgazVarZza).zzc(Integer.valueOf(this.zzr), Integer.valueOf(zzxlVar.zzr), zzgazVarZza);
        if (Objects.equals(this.zzg, zzxlVar.zzg)) {
            zzfzdVarZzc2 = zzfzdVarZzc2.zzc(Integer.valueOf(this.zzs), Integer.valueOf(zzxlVar.zzs), zzgazVarZza);
        }
        return zzfzdVarZzc2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final /* bridge */ /* synthetic */ boolean zzc(zzxw zzxwVar) {
        String str;
        zzxl zzxlVar = (zzxl) zzxwVar;
        boolean z2 = this.zzh.zzJ;
        zzad zzadVar = this.zzd;
        int i3 = zzadVar.zzC;
        if (i3 == -1) {
            return false;
        }
        zzad zzadVar2 = zzxlVar.zzd;
        if (i3 != zzadVar2.zzC || (str = zzadVar.zzo) == null || !TextUtils.equals(str, zzadVar2.zzo)) {
            return false;
        }
        boolean z3 = this.zzh.zzI;
        int i4 = this.zzd.zzD;
        return i4 != -1 && i4 == zzxlVar.zzd.zzD && this.zzu == zzxlVar.zzu && this.zzv == zzxlVar.zzv;
    }
}
