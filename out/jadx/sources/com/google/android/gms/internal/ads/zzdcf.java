package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class zzdcf {
    private final Set zza;
    private final Set zzb;
    private final Set zzc;
    private final Set zzd;
    private final Set zze;
    private final Set zzf;
    private final Set zzg;
    private final Set zzh;
    private final Set zzi;
    private final Set zzj;
    private final Set zzk;
    private final Set zzl;
    private final Set zzm;
    private final Set zzn;

    @Nullable
    private final zzfch zzo;
    private zzcwo zzp;

    /* synthetic */ zzdcf(zzdcd zzdcdVar, zzdce zzdceVar) {
        this.zza = zzdcdVar.zzc;
        this.zzb = zzdcdVar.zzd;
        this.zzd = zzdcdVar.zzf;
        this.zze = zzdcdVar.zzg;
        this.zzc = zzdcdVar.zze;
        this.zzf = zzdcdVar.zzh;
        this.zzg = zzdcdVar.zza;
        this.zzh = zzdcdVar.zzi;
        this.zzi = zzdcdVar.zzl;
        this.zzj = zzdcdVar.zzj;
        this.zzk = zzdcdVar.zzk;
        this.zzl = zzdcdVar.zzm;
        this.zzo = zzdcdVar.zzo;
        this.zzm = zzdcdVar.zzn;
        this.zzn = zzdcdVar.zzb;
    }

    public final zzcwo zza(Set set) {
        if (this.zzp == null) {
            this.zzp = new zzcwo(set);
        }
        return this.zzp;
    }

    @Nullable
    public final zzfch zzb() {
        return this.zzo;
    }

    public final Set zzc() {
        return this.zzm;
    }

    public final Set zzd() {
        return this.zza;
    }

    public final Set zze() {
        return this.zzh;
    }

    public final Set zzf() {
        return this.zzi;
    }

    public final Set zzg() {
        return this.zzd;
    }

    final Set zzh() {
        return this.zzc;
    }

    public final Set zzi() {
        return this.zzf;
    }

    final Set zzj() {
        return this.zzg;
    }

    final Set zzk() {
        return this.zzj;
    }

    public final Set zzl() {
        return this.zze;
    }

    public final Set zzm() {
        return this.zzl;
    }

    public final Set zzn() {
        return this.zzn;
    }

    public final Set zzo() {
        return this.zzk;
    }

    final Set zzp() {
        return this.zzb;
    }
}
