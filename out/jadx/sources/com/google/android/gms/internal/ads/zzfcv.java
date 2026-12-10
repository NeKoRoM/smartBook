package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzfcv implements zzgee {
    final /* synthetic */ zzenh zza;
    final /* synthetic */ zzfkl zzb;
    final /* synthetic */ zzfka zzc;
    final /* synthetic */ zzdgn zzd;
    final /* synthetic */ zzfcw zze;

    zzfcv(zzfcw zzfcwVar, zzenh zzenhVar, zzfkl zzfklVar, zzfka zzfkaVar, zzdgn zzdgnVar) {
        this.zza = zzenhVar;
        this.zzb = zzfklVar;
        this.zzc = zzfkaVar;
        this.zzd = zzdgnVar;
        this.zze = zzfcwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        zzfkl zzfklVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfH)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Interstitial ad failed to load", th);
        }
        final com.google.android.gms.ads.internal.client.zze zzeVarZza = this.zzd.zza().zza(th);
        synchronized (this.zze) {
            try {
                this.zze.zzi = null;
                this.zzd.zzb().zzdB(zzeVarZza);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhQ)).booleanValue()) {
                    this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfcr
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zze.zzd.zzdB(zzeVarZza);
                        }
                    });
                    this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfcs
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zze.zze.zzdB(zzeVarZza);
                        }
                    });
                }
                zzfgl.zzb(zzeVarZza.zza, th, "InterstitialAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbeg.zzc.zze()).booleanValue() || (zzfklVar = this.zzb) == null) {
                    zzfko zzfkoVar = this.zze.zzg;
                    zzfka zzfkaVar = this.zzc;
                    zzfkaVar.zza(zzeVarZza);
                    zzfkaVar.zzh(th);
                    zzfkaVar.zzg(false);
                    zzfkoVar.zzb(zzfkaVar.zzm());
                } else {
                    zzfklVar.zzc(zzeVarZza);
                    zzfka zzfkaVar2 = this.zzc;
                    zzfkaVar2.zzh(th);
                    zzfkaVar2.zzg(false);
                    zzfklVar.zza(zzfkaVar2);
                    zzfklVar.zzh();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfkl zzfklVar;
        zzdfj zzdfjVar = (zzdfj) obj;
        synchronized (this.zze) {
            try {
                this.zze.zzi = null;
                zzbce zzbceVar = zzbcn.zzhQ;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
                    zzdas zzdasVarZzo = zzdfjVar.zzo();
                    zzdasVarZzo.zza(this.zze.zzd);
                    zzdasVarZzo.zzd(this.zze.zze);
                }
                this.zza.zzb(zzdfjVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
                    this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfct
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zze.zzd.zzs();
                        }
                    });
                    this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfcu
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zze.zze.zzs();
                        }
                    });
                }
                if (!((Boolean) zzbeg.zzc.zze()).booleanValue() || (zzfklVar = this.zzb) == null) {
                    zzfko zzfkoVar = this.zze.zzg;
                    zzfka zzfkaVar = this.zzc;
                    zzfkaVar.zzb(zzdfjVar.zzq().zzb);
                    zzfkaVar.zzd(zzdfjVar.zzm().zzg());
                    zzfkaVar.zzg(true);
                    zzfkoVar.zzb(zzfkaVar.zzm());
                } else {
                    zzfklVar.zzg(zzdfjVar.zzq().zzb);
                    zzfklVar.zze(zzdfjVar.zzm().zzg());
                    zzfka zzfkaVar2 = this.zzc;
                    zzfkaVar2.zzg(true);
                    zzfklVar.zza(zzfkaVar2);
                    zzfklVar.zzh();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
