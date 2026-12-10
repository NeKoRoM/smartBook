package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
public final class zzegc implements zzefb {
    private final zzcqh zza;
    private final Context zzb;
    private final zzdpn zzc;
    private final zzffo zzd;
    private final Executor zze;
    private final zzfwh zzf;
    private final zzdsh zzg;

    public zzegc(zzcqh zzcqhVar, Context context, Executor executor, zzdpn zzdpnVar, zzffo zzffoVar, zzfwh zzfwhVar, zzdsh zzdshVar) {
        this.zzb = context;
        this.zza = zzcqhVar;
        this.zze = executor;
        this.zzc = zzdpnVar;
        this.zzd = zzffoVar;
        this.zzf = zzfwhVar;
        this.zzg = zzdshVar;
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final ListenableFuture zza(final zzfff zzfffVar, final zzfet zzfetVar) {
        return zzgei.zzn(zzgei.zzh(null), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzegb
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzc(zzfffVar, zzfetVar, obj);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzefb
    public final boolean zzb(zzfff zzfffVar, zzfet zzfetVar) {
        zzfey zzfeyVar = zzfetVar.zzs;
        return (zzfeyVar == null || zzfeyVar.zza == null) ? false : true;
    }

    final /* synthetic */ ListenableFuture zzc(zzfff zzfffVar, zzfet zzfetVar, Object obj) throws Exception {
        zzbce zzbceVar = zzbcn.zzck;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            this.zzg.zza().putLong(zzdrv.RENDERING_WEBVIEW_CREATION_START.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        com.google.android.gms.ads.internal.client.zzs zzsVarZza = zzffu.zza(this.zzb, zzfetVar.zzu);
        final zzcfk zzcfkVarZza = this.zzc.zza(zzsVarZza, zzfetVar, zzfffVar.zzb.zzb);
        zzcfkVarZza.zzac(zzfetVar.zzW);
        View viewZza = (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhy)).booleanValue() && zzfetVar.zzag) ? zzcrc.zza(this.zzb, zzcfkVarZza.zzF(), zzfetVar) : new zzdpq(this.zzb, zzcfkVarZza.zzF(), (com.google.android.gms.ads.internal.util.zzat) this.zzf.apply(zzfetVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            this.zzg.zza().putLong(zzdrv.RENDERING_WEBVIEW_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        final zzcpe zzcpeVarZza = this.zza.zza(new zzcsg(zzfffVar, zzfetVar, null), new zzcpk(viewZza, zzcfkVarZza, new zzcro() { // from class: com.google.android.gms.internal.ads.zzefw
            @Override // com.google.android.gms.internal.ads.zzcro
            public final com.google.android.gms.ads.internal.client.zzeb zza() {
                return zzcfkVarZza.zzq();
            }
        }, zzffu.zzb(zzsVarZza)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbceVar)).booleanValue()) {
            this.zzg.zza().putLong(zzdrv.RENDERING_AD_COMPONENT_CREATION_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
        }
        zzcpeVarZza.zzh().zzi(zzcfkVarZza, false, null, this.zzg.zza());
        zzcxe zzcxeVarZzc = zzcpeVarZza.zzc();
        zzcxg zzcxgVar = new zzcxg() { // from class: com.google.android.gms.internal.ads.zzefx
            @Override // com.google.android.gms.internal.ads.zzcxg
            public final void zzr() {
                zzcfk zzcfkVar = zzcfkVarZza;
                if (zzcfkVar.zzN() != null) {
                    zzcfkVar.zzN().zzr();
                }
            }
        };
        zzges zzgesVar = zzcaj.zzf;
        zzcxeVarZzc.zzo(zzcxgVar, zzgesVar);
        String strZzb = zzfetVar.zzs.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfe)).booleanValue() && zzcpeVarZza.zzi().zze(true)) {
            strZzb = zzcgv.zzb(strZzb, zzcgv.zza(zzfetVar));
        }
        zzcpeVarZza.zzh();
        ListenableFuture listenableFutureZzj = zzdpm.zzj(zzcfkVarZza, zzfetVar.zzs.zzb, strZzb, this.zzg.zza());
        if (zzfetVar.zzM) {
            listenableFutureZzj.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzefy
                @Override // java.lang.Runnable
                public final void run() {
                    zzcfkVarZza.zzah();
                }
            }, this.zze);
        }
        listenableFutureZzj.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzefz
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd(zzcfkVarZza);
            }
        }, this.zze);
        return zzgei.zzm(listenableFutureZzj, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzega
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj2) {
                return zzcpeVarZza.zza();
            }
        }, zzgesVar);
    }

    final /* synthetic */ void zzd(zzcfk zzcfkVar) {
        zzcfkVar.zzab();
        zzffo zzffoVar = this.zzd;
        zzcgm zzcgmVarZzq = zzcfkVar.zzq();
        com.google.android.gms.ads.internal.client.zzga zzgaVar = zzffoVar.zza;
        if (zzgaVar != null && zzcgmVarZzq != null) {
            zzcgmVarZzq.zzs(zzgaVar);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbp)).booleanValue() || zzcfkVar.isAttachedToWindow()) {
            return;
        }
        zzcfkVar.onPause();
        zzcfkVar.zzav(true);
    }
}
