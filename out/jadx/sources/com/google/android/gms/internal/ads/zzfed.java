package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzfed implements zzgee {
    final /* synthetic */ zzenh zza;
    final /* synthetic */ zzfkl zzb;
    final /* synthetic */ zzfka zzc;
    final /* synthetic */ zzfee zzd;
    final /* synthetic */ zzfeg zze;

    zzfed(zzfeg zzfegVar, zzenh zzenhVar, zzfkl zzfklVar, zzfka zzfkaVar, zzfee zzfeeVar) {
        this.zza = zzenhVar;
        this.zzb = zzfklVar;
        this.zzc = zzfkaVar;
        this.zzd = zzfeeVar;
        this.zze = zzfegVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        zzfkl zzfklVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfH)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Rewarded ad failed to load", th);
        }
        zzdow zzdowVar = (zzdow) this.zze.zze.zzd();
        final com.google.android.gms.ads.internal.client.zze zzeVarZzb = zzdowVar == null ? zzfgq.zzb(th, null) : zzdowVar.zzb().zza(th);
        synchronized (this.zze) {
            try {
                if (zzdowVar != null) {
                    zzdowVar.zza().zzdB(zzeVarZzb);
                    this.zze.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfeb
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zze.zzd.zzdB(zzeVarZzb);
                        }
                    });
                } else {
                    this.zze.zzd.zzdB(zzeVarZzb);
                    this.zze.zzk(this.zzd).zzh().zzb().zzc().zzh();
                }
                zzfgl.zzb(zzeVarZzb.zza, th, "RewardedAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbeg.zzc.zze()).booleanValue() || (zzfklVar = this.zzb) == null) {
                    zzfko zzfkoVar = this.zze.zzg;
                    zzfka zzfkaVar = this.zzc;
                    zzfkaVar.zza(zzeVarZzb);
                    zzfkaVar.zzh(th);
                    zzfkaVar.zzg(false);
                    zzfkoVar.zzb(zzfkaVar.zzm());
                } else {
                    zzfklVar.zzc(zzeVarZzb);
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
        zzdor zzdorVar = (zzdor) obj;
        synchronized (this.zze) {
            try {
                zzdorVar.zzo().zzd(this.zze.zzd);
                this.zza.zzb(zzdorVar);
                zzfeg zzfegVar = this.zze;
                Executor executor = zzfegVar.zzb;
                final zzfdw zzfdwVar = zzfegVar.zzd;
                Objects.requireNonNull(zzfdwVar);
                executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfec
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzfdwVar.zzs();
                    }
                });
                this.zze.zzd.onAdMetadataChanged();
                if (!((Boolean) zzbeg.zzc.zze()).booleanValue() || (zzfklVar = this.zzb) == null) {
                    zzfko zzfkoVar = this.zze.zzg;
                    zzfka zzfkaVar = this.zzc;
                    zzfkaVar.zzb(zzdorVar.zzq().zzb);
                    zzfkaVar.zzd(zzdorVar.zzm().zzg());
                    zzfkaVar.zzg(true);
                    zzfkoVar.zzb(zzfkaVar.zzm());
                } else {
                    zzfklVar.zzg(zzdorVar.zzq().zzb);
                    zzfklVar.zze(zzdorVar.zzm().zzg());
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
