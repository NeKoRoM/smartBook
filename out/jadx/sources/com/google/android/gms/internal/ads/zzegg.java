package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzegg implements zzefh {
    private final Context zza;
    private final zzcqh zzb;
    private final Executor zzc;

    public zzegg(Context context, zzcqh zzcqhVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcqhVar;
        this.zzc = executor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzefh
    public final /* bridge */ /* synthetic */ Object zza(zzfff zzfffVar, final zzfet zzfetVar, zzefe zzefeVar) throws zzffv, zzeiz {
        final View viewZza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhy)).booleanValue() && zzfetVar.zzag) {
            zzbpp zzbppVarZzc = ((zzfgm) zzefeVar.zzb).zzc();
            if (zzbppVarZzc == null) {
                com.google.android.gms.ads.internal.util.client.zzm.zzg("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new zzffv(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                viewZza = (View) ObjectWrapper.unwrap(zzbppVarZzc.zze());
                boolean zZzf = zzbppVarZzc.zzf();
                if (viewZza == null) {
                    throw new zzffv(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        viewZza = (View) zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzege
                            @Override // com.google.android.gms.internal.ads.zzgdp
                            public final ListenableFuture zza(Object obj) {
                                return this.zza.zzc(viewZza, zzfetVar, obj);
                            }
                        }, zzcaj.zze).get();
                    } catch (InterruptedException | ExecutionException e3) {
                        throw new zzffv(e3);
                    }
                }
            } catch (RemoteException e4) {
                throw new zzffv(e4);
            }
        } else {
            viewZza = ((zzfgm) zzefeVar.zzb).zza();
        }
        zzcqh zzcqhVar = this.zzb;
        zzcsg zzcsgVar = new zzcsg(zzfffVar, zzfetVar, zzefeVar.zza);
        final zzfgm zzfgmVar = (zzfgm) zzefeVar.zzb;
        Objects.requireNonNull(zzfgmVar);
        zzcpe zzcpeVarZza = zzcqhVar.zza(zzcsgVar, new zzcpk(viewZza, null, new zzcro() { // from class: com.google.android.gms.internal.ads.zzegf
            @Override // com.google.android.gms.internal.ads.zzcro
            public final com.google.android.gms.ads.internal.client.zzeb zza() {
                return zzfgmVar.zzb();
            }
        }, (zzfeu) zzfetVar.zzu.get(0)));
        zzcpeVarZza.zzg().zza(viewZza);
        zzcpeVarZza.zzd().zzo(new zzcmr((zzfgm) zzefeVar.zzb), this.zzc);
        ((zzegx) zzefeVar.zzc).zzc(zzcpeVarZza.zzk());
        return zzcpeVarZza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzefh
    public final void zzb(zzfff zzfffVar, zzfet zzfetVar, zzefe zzefeVar) throws zzffv {
        com.google.android.gms.ads.internal.client.zzs zzsVar;
        com.google.android.gms.ads.internal.client.zzs zzsVar2 = zzfffVar.zza.zza.zze;
        if (zzsVar2.zzn) {
            zzsVar = new com.google.android.gms.ads.internal.client.zzs(this.zza, com.google.android.gms.ads.zzb.zzd(zzsVar2.zze, zzsVar2.zzb));
        } else {
            zzsVar = (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhy)).booleanValue() && zzfetVar.zzag) ? new com.google.android.gms.ads.internal.client.zzs(this.zza, com.google.android.gms.ads.zzb.zze(zzsVar2.zze, zzsVar2.zzb)) : zzffu.zza(this.zza, zzfetVar.zzu);
        }
        com.google.android.gms.ads.internal.client.zzs zzsVar3 = zzsVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhy)).booleanValue() && zzfetVar.zzag) {
            Object obj = zzefeVar.zzb;
            ((zzfgm) obj).zzn(this.zza, zzsVar3, zzfffVar.zza.zza.zzd, zzfetVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbr.zzm(zzfetVar.zzs), (zzbpm) zzefeVar.zzc);
            return;
        }
        Object obj2 = zzefeVar.zzb;
        ((zzfgm) obj2).zzm(this.zza, zzsVar3, zzfffVar.zza.zza.zzd, zzfetVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbr.zzm(zzfetVar.zzs), (zzbpm) zzefeVar.zzc);
    }

    final /* synthetic */ ListenableFuture zzc(View view, zzfet zzfetVar, Object obj) throws Exception {
        return zzgei.zzh(zzcrc.zza(this.zza, view, zzfetVar));
    }
}
