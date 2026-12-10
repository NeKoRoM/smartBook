package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class zzcrq implements zzeiw {
    protected final zzfff zza;
    protected final zzfet zzb;
    private final zzcxl zzc;
    private final zzcxy zzd;

    @Nullable
    private final zzfch zze;
    private final zzcwf zzf;
    private final zzdav zzg;
    private final zzcyc zzh;
    private final zzdea zzi;

    protected zzcrq(zzcrp zzcrpVar) {
        this.zza = zzcrpVar.zza;
        this.zzb = zzcrpVar.zzb;
        this.zzc = zzcrpVar.zzc;
        this.zzd = zzcrpVar.zzd;
        this.zze = zzcrpVar.zze;
        this.zzf = zzcrpVar.zzf;
        this.zzg = zzcrpVar.zzg;
        this.zzh = zzcrpVar.zzh;
        this.zzi = zzcrpVar.zzi;
    }

    public void zzb() {
        this.zzc.zza(null);
    }

    public void zzk() {
        this.zzd.zzs();
        this.zzh.zza(this);
    }

    public final zzcwf zzm() {
        return this.zzf;
    }

    public final zzcxl zzn() {
        return this.zzc;
    }

    public final zzdas zzo() {
        return this.zzg.zzi();
    }

    @Nullable
    public final zzfch zzp() {
        return this.zze;
    }

    public final zzfff zzq() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzeiw
    public final void zzr() {
        this.zzi.zzt();
    }

    public final boolean zzs() {
        return this.zzb.zzaq;
    }
}
