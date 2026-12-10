package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfga {
    private final zzfet zza;
    private final zzfew zzb;
    private final zzedp zzc;
    private final zzflr zzd;
    private final zzfkl zze;
    private final zzcnb zzf;

    @VisibleForTesting
    public zzfga(zzedp zzedpVar, zzflr zzflrVar, zzfet zzfetVar, zzfew zzfewVar, zzcnb zzcnbVar, zzfkl zzfklVar) {
        this.zza = zzfetVar;
        this.zzb = zzfewVar;
        this.zzc = zzedpVar;
        this.zzd = zzflrVar;
        this.zzf = zzcnbVar;
        this.zze = zzfklVar;
    }

    public final void zza(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb((String) it.next(), 2);
        }
    }

    public final void zzb(String str, int i3) {
        if (!this.zza.zzai) {
            this.zzd.zzc(str, this.zze);
        } else {
            this.zzc.zzd(new zzedr(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis(), this.zzb.zzb, str, i3));
        }
    }

    public final void zzc(List list, int i3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzgei.zzr((((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjI)).booleanValue() && zzcnb.zzj(str)) ? this.zzf.zzb(str, com.google.android.gms.ads.internal.client.zzbc.zze()) : zzgei.zzh(str), new zzffz(this, i3), zzcaj.zza);
        }
    }
}
